/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package org.apache.openjpa.jdbc.meta;

import static org.apache.openjpa.jdbc.meta.AmbienteVersione.assertRifiutato;
import static org.apache.openjpa.jdbc.meta.AmbienteVersione.descrivi;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.sql.Types;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.SecondaryTable;

import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.meta.AmbienteVersione.Livello;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.meta.JavaTypes;
import org.apache.openjpa.persistence.jdbc.VersionColumn;
import org.apache.openjpa.persistence.jdbc.VersionColumns;
import org.apache.openjpa.util.MetaDataException;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

/**
 * Test di integrazione bottom-up di {@link VersionMappingInfo#getColumns(Version, Column[], boolean)}.
 *
 * <p>Ripete, a ogni livello di {@link AmbienteVersione.Livello}, i casi che nei test di unita' sono falliti, con gli
 * stessi numeri e gli stessi attesi, piu' un caso di controllo. Ai livelli guidati il test registra le colonne
 * dell'utente e chiama il metodo con i template dei test di unita'. Dal livello STRATEGIA il metodo e' chiamato da
 * ColumnVersionStrategy: con una sola colonna dell'utente la strategia prepara un solo template, senza tabella, come
 * quello dei test di unita'. Al livello ANNOTAZIONI ogni caso ha la sua entita'. Sempre con adapt attivo.</p>
 *
 * <p>Il controllo non e' T01 dei test di unita', che non dichiara colonne: senza colonne i default scelgono
 * NoneVersionStrategy e getColumns non verrebbe chiamato. Qui l'utente dichiara una colonna senza tabella.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class VersionMappingInfoGetColumnsIntegrationTest {

    private static final String VERSN = "VERSN";
    private static final String NON_INDICATA = null;

    // ---------------------------------------------------------------- entita' del livello ANNOTAZIONI

    @Entity
    @jakarta.persistence.Table(name = "PRIMARIA")
    @VersionColumns({ @VersionColumn(name = VERSN) })
    public static class UnaColonna {
        @Id
        private long id;
    }

    @Entity
    @jakarta.persistence.Table(name = "PRIMARIA")
    @SecondaryTable(name = "SECONDARIA")
    @VersionColumns({ @VersionColumn(name = "V11", table = "SECONDARIA") })
    public static class SoloSecondaria {
        @Id
        private long id;
    }

    @Entity
    @jakarta.persistence.Table(name = "PRIMARIA")
    @VersionColumns({ @VersionColumn(name = "V11", table = "NON_DICHIARATA") })
    public static class TabellaNonDichiarata {
        @Id
        private long id;
    }

    // ---------------------------------------------------------------- controllo

    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @DisplayName("T01 controllo: una colonna dell'utente senza tabella, nella primaria")
    void t01_unaColonnaNellaPrimaria(Livello livello) {
        AmbienteVersione ambiente = new AmbienteVersione(livello);

        Column[] colonne = esegui(ambiente, UnaColonna.class, List.of(utente(VERSN, NON_INDICATA)),
                template(VERSN, JavaTypes.INT));

        assertEquals(1, colonne.length, () -> "colonne restituite: " + descrivi(colonne));
        assertAll(
                () -> assertNellaTabella("PRIMARIA", VERSN, colonne[0]),
                () -> assertEquals(JavaTypes.INT, colonne[0].getJavaType(), "tipo Java"),
                () -> assertEquals(Types.INTEGER, colonne[0].getType(), "tipo SQL"));
    }

    // ---------------------------------------------------------------- difetti

    /**
     * Manuale, Version Mapping: la proprieta' table di VersionColumn indica la tabella della colonna. Il template non
     * ha tabella, come quello che ColumnVersionStrategy prepara quando l'utente dichiara una sola colonna.
     *
     * <p>Fallisce a tutti e cinque i livelli nello stesso modo: V11 e' nella primaria e non nella secondaria. Al
     * livello ANNOTAZIONI la colonna viene da @VersionColumn(table = "SECONDARIA"): con una sola colonna di versione
     * dichiarata su una secondaria, il mapping reale la crea nella primaria.</p>
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("D11 a ogni livello, anche con le annotazioni: la tabella indicata e' ignorata, V11 sta nella primaria")
    @DisplayName("T14 (D11) l'utente indica la tabella secondaria: colonna nella secondaria")
    void t14_tabellaSecondariaDichiarata(Livello livello) {
        AmbienteVersione ambiente = new AmbienteVersione(livello);

        Column[] colonne = esegui(ambiente, SoloSecondaria.class, List.of(utente("V11", "SECONDARIA")),
                template(VERSN, JavaTypes.INT));

        assertEquals(1, colonne.length, () -> "colonne restituite: " + descrivi(colonne));
        assertAll(
                () -> assertNellaTabella("SECONDARIA", "V11", colonne[0]),
                () -> assertNull(ambiente.primaria().getColumn(DBIdentifier.newColumn("V11")), "V11 nella primaria"));
    }

    /**
     * Fallisce a tutti e cinque i livelli: nessuna eccezione. Al livello ANNOTAZIONI la risoluzione dell'entita' va a
     * buon fine anche se @VersionColumn indica una tabella che l'entita' non dichiara. E' coerente con T14 allo stesso
     * livello: la tabella indicata non viene considerata, quindi non viene nemmeno controllata.
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("D11 a ogni livello: la tabella non dichiarata non e' segnalata, perche' come in T14 viene ignorata")
    @DisplayName("T15 (D11) l'utente indica una tabella non dichiarata: rifiutato")
    void t15_tabellaNonDichiarata(Livello livello) {
        AmbienteVersione ambiente = new AmbienteVersione(livello);

        assertRifiutato(MetaDataException.class, () -> esegui(ambiente, TabellaNonDichiarata.class,
                List.of(utente("V11", "NON_DICHIARATA")), template(VERSN, JavaTypes.INT)));
    }

    // ---------------------------------------------------------------- difformita'

    /**
     * MappingInfo.createColumns: l'utente da' tante colonne quanti sono i template, oppure nessuna. Solo ai livelli
     * guidati: ColumnVersionStrategy prepara un template per ogni colonna dell'utente, o uno solo quando l'utente ne
     * dichiara al massimo una, quindi dal livello STRATEGIA il caso non si puo' costruire.
     *
     * <p>Fallisce ai tre livelli guidati, in entrambi i casi (2 e 1, 1 e 2): nessuna eccezione, anche con il
     * repository reale. La difformita' non dipende dagli stub, ma nel flusso reale non si presenta.</p>
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = { "CONFIGURAZIONE", "DEFAULT", "REPOSITORY" })
    @Disabled("Difformita' confermata ai livelli guidati: colonne e template in numero diverso non sono rifiutati")
    @DisplayName("T13b numero di colonne diverso da quello dei template (2 e 1, poi 1 e 2), adapt attivo: rifiutato")
    void t13b_numeroDiversoConAdapt(Livello livello) {
        assertAll(Stream.of(new int[] { 2, 1 }, new int[] { 1, 2 }).map(numeri -> (Executable) () -> {
            AmbienteVersione ambiente = new AmbienteVersione(livello);
            List<Column> utente = new ArrayList<>();
            for (int i = 1; i <= numeri[0]; i++) {
                utente.add(utente("V0" + i, NON_INDICATA));
            }
            Column[] templates = new Column[numeri[1]];
            for (int i = 1; i <= numeri[1]; i++) {
                templates[i - 1] = template("V0" + i, JavaTypes.INT);
            }
            // le colonne esistono gia': l'unico problema deve essere il numero
            esistente(ambiente, "V01");
            esistente(ambiente, "V02");

            assertRifiutato(MetaDataException.class, () -> esegui(ambiente, null, utente, templates));
        }));
    }

    // ---------------------------------------------------------------- esecuzione

    /**
     * Ai livelli guidati registra le colonne dell'utente e chiama il metodo con i template; al livello STRATEGIA
     * registra le colonne e installa la strategia; al livello ANNOTAZIONI risolve l'entita'. Restituisce le colonne
     * della versione, che dal livello STRATEGIA sono quelle impostate dalla strategia.
     */
    private static Column[] esegui(AmbienteVersione ambiente, Class<?> entita, List<Column> utente,
                                   Column... templates) {
        if (ambiente.livello() == Livello.ANNOTAZIONI) {
            ambiente.risolvi(entita);
            return ambiente.version().getColumns();
        }
        ambiente.info().setColumns(utente);
        if (ambiente.livello() == Livello.STRATEGIA) {
            ambiente.mappa();
            return ambiente.version().getColumns();
        }
        return ambiente.info().getColumns(ambiente.version(), templates, true);
    }

    private static Column template(String nome, int tipoJava) {
        Column template = new Column();
        template.setIdentifier(DBIdentifier.newColumn(nome));
        template.setJavaType(tipoJava);
        return template;
    }

    /** Colonna dichiarata dall'utente; una tabella null significa non indicata. */
    private static Column utente(String nome, String tabella) {
        Column colonna = new Column();
        colonna.setIdentifier(DBIdentifier.newColumn(nome));
        colonna.setTableIdentifier(DBIdentifier.newTable(tabella));
        return colonna;
    }

    private static void esistente(AmbienteVersione ambiente, String nome) {
        ambiente.primaria().addColumn(DBIdentifier.newColumn(nome)).setType(Types.INTEGER);
    }

    /** La colonna ha il nome indicato, sta nella tabella indicata ed e' registrata in quella tabella. */
    private static void assertNellaTabella(String tabella, String nome, Column colonna) {
        assertNotNull(colonna, "colonna " + nome);
        assertNotNull(colonna.getTable(), () -> "colonna " + nome + " senza tabella");
        assertAll(
                () -> assertEquals(nome, colonna.getIdentifier().getName(), "nome della colonna"),
                () -> assertEquals(tabella, colonna.getTable().getIdentifier().getName(), "tabella della colonna " + nome),
                () -> assertSame(colonna, colonna.getTable().getColumn(colonna.getIdentifier()),
                        () -> "colonna registrata nella tabella; presenti: "
                                + Arrays.toString(colonna.getTable().getColumnNames())));
    }
}
