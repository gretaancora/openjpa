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

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.sql.Types;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.SecondaryTable;

import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.identifier.QualifiedDBIdentifier;
import org.apache.openjpa.jdbc.meta.AmbienteVersione.Livello;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.meta.JavaTypes;
import org.apache.openjpa.persistence.jdbc.VersionColumn;
import org.apache.openjpa.persistence.jdbc.VersionColumns;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

/**
 * Test di integrazione bottom-up di {@link VersionMappingInfo#syncWith(Version)}.
 *
 * <p>Ripete, a ogni livello di {@link AmbienteVersione.Livello}, il caso che nei test di unita' e' fallito, con lo
 * stesso numero e lo stesso atteso, piu' un caso di controllo. Ai livelli guidati il test imposta le colonne della
 * versione e chiama il metodo, come nei test di unita'. Dal livello STRATEGIA le colonne le imposta la strategia e il
 * metodo e' raggiunto da {@link Version#syncMappingInfo()}, che lo strumento di mapping usa per riscrivere le
 * informazioni di mapping.</p>
 *
 * <p>Dal livello STRATEGIA le informazioni contengono gia', prima della chiamata, le colonne dichiarate dall'utente,
 * come nel flusso reale. Un esito positivo a quei livelli dice quindi che nel flusso reale la tabella non va persa,
 * non che il metodo la ricostruisca dalla sola versione.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class VersionMappingInfoSyncWithIntegrationTest {

    private static final String VERSN = "VERSN";
    private static final String STRATEGIA = "version-number";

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
    @VersionColumns({ @VersionColumn(name = "V01"), @VersionColumn(name = "V11", table = "SECONDARIA") })
    public static class PrimariaESecondaria {
        @Id
        private long id;
    }

    // ---------------------------------------------------------------- controllo

    /**
     * Ai livelli guidati, come nei test di unita', la strategia e' esplicita e si controlla anche quella; dal livello
     * STRATEGIA e' quella scelta dai default, e si controlla solo la colonna.
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @DisplayName("T01 controllo: una colonna sulla primaria")
    void t01_nominale(Livello livello) {
        AmbienteVersione ambiente = new AmbienteVersione(livello);
        if (ambiente.guidato()) {
            ambiente.version().setColumns(new Column[] { colonna(ambiente.primaria(), VERSN) });
            ambiente.version().setStrategy(strategia(STRATEGIA), null);
        }

        sincronizza(ambiente, UnaColonna.class, colonnaUtente(VERSN, null));

        List<Column> colonne = ambiente.info().getColumns();
        assertEquals(1, colonne.size(), "colonne");
        assertEquals(VERSN, nomeSemplice(colonne.get(0)), "nome della colonna");
        if (ambiente.guidato()) {
            assertEquals(STRATEGIA, ambiente.info().getStrategy(), "strategia");
        }
    }

    // ---------------------------------------------------------------- difetti

    /**
     * Senza la tabella, dalle informazioni grezze non si potrebbe piu' ricostruire il mapping.
     *
     * <p>Fallisce a tutti e cinque i livelli nello stesso modo: la seconda colonna non indica piu' alcuna tabella. Dal
     * livello STRATEGIA, prima della chiamata, le informazioni contenevano V11 con la tabella SECONDARIA; il controllo
     * T01 di getMultiTableColumns mostra che, con colonne su piu' tabelle, ogni colonna della versione sta nella
     * tabella indicata. La tabella va quindi persa nel metodo, non nel suo input.</p>
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("D10 a ogni livello: la tabella di V11 si perde, anche quando le informazioni la contenevano gia'")
    @DisplayName("T03 (D10) colonne su primaria e secondaria: resta indicata la tabella secondaria")
    void t03_primariaESecondaria(Livello livello) {
        AmbienteVersione ambiente = new AmbienteVersione(livello);
        if (ambiente.guidato()) {
            ambiente.version().setColumns(new Column[] {
                    colonna(ambiente.primaria(), "V01"), colonna(ambiente.secondaria(), "V11") });
        }

        sincronizza(ambiente, PrimariaESecondaria.class,
                colonnaUtente("V01", null), colonnaUtente("V11", "SECONDARIA"));

        List<Column> colonne = ambiente.info().getColumns();
        assertEquals(2, colonne.size(), "colonne");
        assertAll(
                () -> assertEquals("V11", nomeSemplice(colonne.get(1)), "nome della seconda colonna"),
                () -> assertEquals("SECONDARIA", tabellaIndicata(colonne.get(1)), "tabella della seconda colonna"));
    }

    // ---------------------------------------------------------------- esecuzione

    /**
     * Ai livelli guidati chiama il metodo sulla versione preparata dal test; al livello STRATEGIA registra le colonne
     * dell'utente, installa la strategia e sincronizza la versione; al livello ANNOTAZIONI risolve l'entita' e
     * sincronizza la versione.
     */
    private static void sincronizza(AmbienteVersione ambiente, Class<?> entita, Column... utente) {
        if (ambiente.guidato()) {
            ambiente.info().syncWith(ambiente.version());
            return;
        }
        if (ambiente.livello() == Livello.ANNOTAZIONI) {
            ambiente.risolvi(entita);
        } else {
            ambiente.info().setColumns(List.of(utente));
            ambiente.mappa();
        }
        ambiente.version().syncMappingInfo();
    }

    /** Colonna della versione, gia' nella sua tabella. */
    private static Column colonna(Table tabella, String nome) {
        Column colonna = tabella.addColumn(DBIdentifier.newColumn(nome));
        colonna.setJavaType(JavaTypes.INT);
        colonna.setType(Types.INTEGER);
        return colonna;
    }

    /** Colonna dichiarata dall'utente, per il livello STRATEGIA; una tabella null significa non indicata. */
    private static Column colonnaUtente(String nome, String tabella) {
        Column colonna = new Column();
        colonna.setIdentifier(DBIdentifier.newColumn(nome));
        colonna.setTableIdentifier(DBIdentifier.newTable(tabella));
        return colonna;
    }

    private static VersionStrategy strategia(String alias) {
        VersionStrategy strategia = mock(VersionStrategy.class);
        when(strategia.getAlias()).thenReturn(alias);
        return strategia;
    }

    /** La tabella indicata nella colonna grezza, separata o come prefisso del nome; null se non indicata. */
    private static String tabellaIndicata(Column grezza) {
        if (!DBIdentifier.isEmpty(grezza.getTableIdentifier())) {
            return ultimaParte(grezza.getTableIdentifier().getName());
        }
        DBIdentifier tabella = QualifiedDBIdentifier.getPath(grezza.getIdentifier()).getObjectTableName();
        return DBIdentifier.isEmpty(tabella) ? null : ultimaParte(tabella.getName());
    }

    private static String nomeSemplice(Column grezza) {
        return ultimaParte(grezza.getIdentifier().getName());
    }

    private static String ultimaParte(String nome) {
        return nome.substring(nome.lastIndexOf('.') + 1);
    }
}
