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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.SecondaryTable;
import jakarta.persistence.SecondaryTables;

import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.meta.AmbienteVersione.Livello;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.ColumnIO;
import org.apache.openjpa.meta.JavaTypes;
import org.apache.openjpa.persistence.jdbc.VersionColumn;
import org.apache.openjpa.persistence.jdbc.VersionColumns;
import org.apache.openjpa.util.UserException;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

/**
 * Test di integrazione bottom-up di {@link VersionMappingInfo#getMultiTableColumns(Version, Column[], boolean)}.
 *
 * <p>Ripete, a ogni livello di {@link AmbienteVersione.Livello}, i casi che nei test di unita' sono falliti, con gli
 * stessi numeri e gli stessi attesi, piu' un caso di controllo. Ai livelli guidati il test chiama il metodo e prepara
 * i template copiando dalle colonne dell'utente nome, tabella e tipo Java, come il metodo di supporto dei test di
 * unita'. Dal livello STRATEGIA il metodo e' raggiunto dal suo chiamante reale: ColumnVersionStrategy prepara i
 * template e chiama getColumns, che con colonne su piu' tabelle porta qui; si osservano le colonne e il ColumnIO che
 * la strategia ha copiato nella versione. Al livello ANNOTAZIONI ogni caso ha la sua entita'.</p>
 *
 * <p>Con adapt attivo, come nei casi di unita' ripetuti qui e come quando lo strumento di mapping genera lo
 * schema.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class VersionMappingInfoGetMultiTableColumnsIntegrationTest {

    private static final String NON_INDICATA = null;

    // ---------------------------------------------------------------- entita' del livello ANNOTAZIONI

    /** L'esempio del manuale (Version Mapping): quattro colonne su una primaria e due secondarie. */
    @Entity
    @jakarta.persistence.Table(name = "PRIMARIA")
    @SecondaryTables({ @SecondaryTable(name = "SECONDARIA"), @SecondaryTable(name = "SECONDARIA_2") })
    @VersionColumns({
            @VersionColumn(name = "V01"),
            @VersionColumn(name = "V11", table = "SECONDARIA"),
            @VersionColumn(name = "V12", table = "SECONDARIA"),
            @VersionColumn(name = "V21", table = "SECONDARIA_2") })
    public static class Nominale {
        @Id
        private long id;
    }

    @Entity
    @jakarta.persistence.Table(name = "PRIMARIA")
    @SecondaryTable(name = "SECONDARIA")
    @VersionColumns({
            @VersionColumn(name = "V01", table = "PRIMARIA"),
            @VersionColumn(name = "V11", table = "SECONDARIA"),
            @VersionColumn(name = "V02", table = "PRIMARIA") })
    public static class TabelleAlternate {
        @Id
        private long id;
    }

    @Entity
    @jakarta.persistence.Table(name = "PRIMARIA")
    @SecondaryTable(name = "SECONDARIA")
    @VersionColumns({
            @VersionColumn(name = "V01", nullable = false),
            @VersionColumn(name = "V11", table = "SECONDARIA") })
    public static class NotNullSenzaTabella {
        @Id
        private long id;
    }

    @Entity
    @jakarta.persistence.Table(name = "PRIMARIA")
    @SecondaryTable(name = "SECONDARIA")
    @VersionColumns({
            @VersionColumn(name = "V01", table = "PRIMARIA", nullable = false),
            @VersionColumn(name = "V11", table = "SECONDARIA") })
    public static class NotNullSullaPrimaria {
        @Id
        private long id;
    }

    @Entity
    @jakarta.persistence.Table(name = "PRIMARIA")
    @SecondaryTable(name = "SECONDARIA")
    @VersionColumns({
            @VersionColumn(name = "V01", table = "PRIMARIA"),
            @VersionColumn(name = "V11", table = "SECONDARIA", nullable = false) })
    public static class NotNullSullaSecondaria {
        @Id
        private long id;
    }

    @Entity
    @jakarta.persistence.Table(name = "PRIMARIA")
    @SecondaryTable(name = "SECONDARIA")
    @VersionColumns({
            @VersionColumn(name = "V01", table = "PRIMARIA", updatable = false),
            @VersionColumn(name = "V11", table = "SECONDARIA") })
    public static class V01NonAggiornabile {
        @Id
        private long id;
    }

    @Entity
    @jakarta.persistence.Table(name = "PRIMARIA")
    @SecondaryTable(name = "SECONDARIA")
    @VersionColumns({
            @VersionColumn(name = "V01", table = "PRIMARIA"),
            @VersionColumn(name = "V11", table = "SECONDARIA", updatable = false) })
    public static class V11NonAggiornabile {
        @Id
        private long id;
    }

    // ---------------------------------------------------------------- controllo

    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @DisplayName("T01 controllo: ogni colonna nella tabella indicata")
    void t01_nominale(Livello livello) {
        AmbienteVersione ambiente = new AmbienteVersione(livello);

        Column[] colonne = esegui(ambiente, Nominale.class,
                colonna("V01", NON_INDICATA, JavaTypes.INT),
                colonna("V11", "SECONDARIA", JavaTypes.INT),
                colonna("V12", "SECONDARIA", JavaTypes.INT),
                colonna("V21", "SECONDARIA_2", JavaTypes.INT));

        assertEquals(4, colonne.length, () -> "colonne restituite: " + descrivi(colonne));
        assertAll(
                () -> assertNellaTabella("PRIMARIA", "V01", colonne[0]),
                () -> assertNellaTabella("SECONDARIA", "V11", colonne[1]),
                () -> assertNellaTabella("SECONDARIA", "V12", colonne[2]),
                () -> assertNellaTabella("SECONDARIA_2", "V21", colonne[3]));
    }

    // ---------------------------------------------------------------- difetti

    /**
     * MultiColumnVersionStrategy usa lo stesso indice per le colonne dichiarate dall'utente e per quelle della
     * versione: il risultato deve seguire l'ordine dei template. Dal livello STRATEGIA i tipi Java dei template li
     * decide la strategia, quindi si controlla solo l'ordine.
     *
     * <p>Fallisce a tutti e cinque i livelli con lo stesso risultato, [V01, V02, V11]: le colonne sono raggruppate per
     * tabella anche quando il metodo e' raggiunto dalla strategia reale.</p>
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("D8 a ogni livello: colonne raggruppate per tabella (V01, V02, V11), non nell'ordine dichiarato")
    @DisplayName("T02 (D8) tabelle alternate: risultato nell'ordine dei template")
    void t02_tabelleAlternate(Livello livello) {
        AmbienteVersione ambiente = new AmbienteVersione(livello);

        Column[] colonne = esegui(ambiente, TabelleAlternate.class,
                colonna("V01", "PRIMARIA", JavaTypes.INT),
                colonna("V11", "SECONDARIA", JavaTypes.LONG),
                colonna("V02", "PRIMARIA", JavaTypes.SHORT));

        assertEquals(List.of("V01", "V11", "V02"),
                Arrays.stream(colonne).map(colonna -> colonna.getIdentifier().getName()).toList(), "ordine");
        if (ambiente.guidato()) {
            assertEquals(List.of(JavaTypes.INT, JavaTypes.LONG, JavaTypes.SHORT),
                    Arrays.stream(colonne).map(Column::getJavaType).toList(), "tipi Java");
        }
    }

    /**
     * Nell'esempio del manuale la colonna della primaria e' dichiarata senza tabella. Ai primi quattro livelli si
     * provano le due forme di tabella non indicata (NULL dall'XML, vuota dalle annotazioni); al livello ANNOTAZIONI
     * la forma e' quella che producono le annotazioni.
     *
     * <p>Fallisce a tutti e cinque i livelli, in tutte le forme: V01 risulta senza not null, anche quando viene da
     * {@code @VersionColumn(name = "V01", nullable = false)}.</p>
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("D9 a ogni livello, anche con le annotazioni: senza table si perde il not null della primaria")
    @DisplayName("T13b (D9) not null sulla colonna della primaria, tabella non indicata: applicato solo a quella")
    void t13b_notNullSullaPrimariaNonIndicata(Livello livello) {
        if (livello == Livello.ANNOTAZIONI) {
            verificaNotNullSullaPrimaria(new AmbienteVersione(livello), NON_INDICATA);
            return;
        }
        assertAll(Stream.of(NON_INDICATA, "").map(tabella -> (Executable) () ->
                verificaNotNullSullaPrimaria(new AmbienteVersione(livello), tabella)));
    }

    /**
     * Dopo getColumns ColumnVersionStrategy copia il ColumnIO nella versione e lo interroga con l'indice di ogni
     * colonna: deve descriverle tutte. Una colonna not null non accetta valori nulli in inserimento.
     *
     * <p>Fallisce a tutti e cinque i livelli. Ai livelli guidati, dopo la chiamata, le informazioni non hanno un
     * ColumnIO: resta quello dell'ultima tabella, SECONDARIA, che non ha vincoli. Dal livello STRATEGIA la versione
     * riceve quel ColumnIO nullo e {@link Version#getColumnIO()} risponde ColumnIO.UNRESTRICTED, quindi in
     * inserimento V01 accetta null.</p>
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("D7 a ogni livello: il not null di V01 si perde, nella versione resta un ColumnIO senza vincoli")
    @DisplayName("T14 (D7) ColumnIO: conserva le informazioni delle colonne di tutte le tabelle")
    void t14_columnIO(Livello livello) {
        AmbienteVersione ambiente = new AmbienteVersione(livello);
        Column v01 = colonna("V01", "PRIMARIA", JavaTypes.INT);
        v01.setNotNull(true);

        esegui(ambiente, NotNullSullaPrimaria.class, v01, colonna("V11", "SECONDARIA", JavaTypes.INT));

        ColumnIO io = ambiente.columnIO();
        assertNotNull(io, "ColumnIO dopo la chiamata");
        assertAll(
                () -> assertFalse(io.isInsertable(0, true), "la prima colonna accetta null"),
                () -> assertTrue(io.isInsertable(1, true), "la seconda colonna accetta null"));
    }

    /**
     * Fallisce a tutti e cinque i livelli nello stesso modo: V01 non accetta null e V11 si'. Il ColumnIO e' quello
     * della sola tabella SECONDARIA, in cui V11 ha indice 0.
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("D7 a ogni livello: il not null di V11 finisce su V01 (indice 0 nella sua tabella), V11 accetta null")
    @DisplayName("T14b (D7) ColumnIO: il vincolo dell'ultima tabella resta sulla sua colonna")
    void t14b_columnIOUltimaTabella(Livello livello) {
        AmbienteVersione ambiente = new AmbienteVersione(livello);
        Column v11 = colonna("V11", "SECONDARIA", JavaTypes.INT);
        v11.setNotNull(true);

        esegui(ambiente, NotNullSullaSecondaria.class, colonna("V01", "PRIMARIA", JavaTypes.INT), v11);

        ColumnIO io = ambiente.columnIO();
        assertNotNull(io, "ColumnIO dopo la chiamata");
        assertAll(
                () -> assertTrue(io.isInsertable(0, true), "la prima colonna accetta null"),
                () -> assertFalse(io.isInsertable(1, true), "la seconda colonna accetta null"));
    }

    /**
     * Manuale (Surrogate Version Mapping): updatable di VersionColumn ha il significato di Column.updatable.
     *
     * <p>Fallisce a tutti e cinque i livelli. Con V01 bloccata, ai livelli guidati non c'e' ColumnIO e dal livello
     * STRATEGIA la versione risponde con ColumnIO.UNRESTRICTED: V01 risulta aggiornabile. Con V11 bloccata, a ogni
     * livello risulta bloccata V01 e aggiornabile V11. ColumnVersionStrategy consulta isUpdatable con l'indice della
     * colonna per decidere quali colonne aggiornare: nel flusso reale non verrebbe aggiornata la versione nella
     * primaria, e verrebbe aggiornata quella che l'utente ha dichiarato non aggiornabile.</p>
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("D7 a ogni livello: updatable=false di V01 si perde, quello di V11 finisce su V01")
    @DisplayName("T14c (D7) ColumnIO: updatable=false resta sulla sua colonna (V01, poi V11)")
    void t14c_columnIONonAggiornabile(Livello livello) {
        assertAll(Stream.of("V01", "V11").map(bloccata -> (Executable) () -> {
            AmbienteVersione ambiente = new AmbienteVersione(livello);
            Column v01 = colonna("V01", "PRIMARIA", JavaTypes.INT);
            Column v11 = colonna("V11", "SECONDARIA", JavaTypes.INT);
            ("V01".equals(bloccata) ? v01 : v11).setFlag(Column.FLAG_UNUPDATABLE, true);

            esegui(ambiente, "V01".equals(bloccata) ? V01NonAggiornabile.class : V11NonAggiornabile.class, v01, v11);

            ColumnIO io = ambiente.columnIO();
            assertNotNull(io, "ColumnIO dopo la chiamata");
            assertAll("colonna non aggiornabile " + bloccata,
                    () -> assertEquals(!"V01".equals(bloccata), io.isUpdatable(0, false), "V01 aggiornabile"),
                    () -> assertEquals(!"V11".equals(bloccata), io.isUpdatable(1, false), "V11 aggiornabile"));
        }));
    }

    /**
     * Solo ai livelli guidati: con la strategia o con le annotazioni non si costruisce una classe con versione e
     * senza tabella primaria.
     *
     * <p>Fallisce ai tre livelli guidati, anche con il repository reale: la causa prima e' una NullPointerException
     * su primaryTable, nessuna eccezione della catena e' una UserException.</p>
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = { "CONFIGURAZIONE", "DEFAULT", "REPOSITORY" })
    @Disabled("D13 ai livelli guidati: NullPointerException su primaryTable invece di un errore dell'utente")
    @DisplayName("T09 (D13) classe senza tabella primaria: rifiutato")
    void t09_senzaTabellaPrimaria(Livello livello) {
        AmbienteVersione ambiente = new AmbienteVersione(livello);
        ambiente.senzaTabellaPrimaria();

        assertRifiutato(UserException.class, () -> esegui(ambiente, null,
                colonna("V01", NON_INDICATA, JavaTypes.INT),
                colonna("V11", "SECONDARIA", JavaTypes.INT)));
    }

    // ---------------------------------------------------------------- esecuzione

    /**
     * Ai livelli guidati registra le colonne dell'utente, prepara i template e chiama il metodo; al livello
     * STRATEGIA registra le colonne e installa la strategia; al livello ANNOTAZIONI risolve l'entita'. Restituisce le
     * colonne della versione, che dal livello STRATEGIA sono quelle impostate dalla strategia.
     */
    private static Column[] esegui(AmbienteVersione ambiente, Class<?> entita, Column... utente) {
        if (ambiente.livello() == Livello.ANNOTAZIONI) {
            ambiente.risolvi(entita);
            return ambiente.version().getColumns();
        }
        ambiente.info().setColumns(List.of(utente));
        if (ambiente.livello() == Livello.STRATEGIA) {
            ambiente.mappa();
            return ambiente.version().getColumns();
        }
        Column[] templates = new Column[utente.length];
        for (int i = 0; i < utente.length; i++) {
            templates[i] = new Column();
            templates[i].setIdentifier(utente[i].getIdentifier());
            templates[i].setTableIdentifier(utente[i].getTableIdentifier());
            templates[i].setJavaType(utente[i].getJavaType());
        }
        return ambiente.info().getMultiTableColumns(ambiente.version(), templates, true);
    }

    private static void verificaNotNullSullaPrimaria(AmbienteVersione ambiente, String tabella) {
        Column v01 = colonna("V01", tabella, JavaTypes.INT);
        v01.setNotNull(true);

        Column[] colonne = esegui(ambiente, NotNullSenzaTabella.class, v01,
                colonna("V11", "SECONDARIA", JavaTypes.INT));

        assertEquals(2, colonne.length, () -> "colonne restituite: " + descrivi(colonne));
        String forma = ambiente.livello() == Livello.ANNOTAZIONI ? "quella delle annotazioni"
                : tabella == null ? "NULL" : "\"" + tabella + "\"";
        assertAll("tabella non indicata: " + forma,
                () -> assertTrue(colonne[0].isNotNull(), "not null nella primaria"),
                () -> assertFalse(colonne[1].isNotNull(), "not null nella secondaria"));
    }

    /** Colonna dichiarata dall'utente; una tabella null significa non indicata. */
    private static Column colonna(String nome, String tabella, int tipoJava) {
        Column colonna = new Column();
        colonna.setIdentifier(DBIdentifier.newColumn(nome));
        colonna.setTableIdentifier(DBIdentifier.newTable(tabella));
        colonna.setJavaType(tipoJava);
        return colonna;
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
