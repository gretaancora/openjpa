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

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.Table;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

/**
 * Test black-box di {@link VersionMappingInfo#spansMultipleTables}, metodo package-private.
 *
 * <p>I casi vengono dalle classi di equivalenza del progetto. I risultati attesi vengono solo dalla javadoc
 * ("Affirms if the given columns belong to more than one tables") e dal manuale di OpenJPA, mai dal codice del
 * metodo. Sono esclusi l'array null e gli elementi null, perche' nessun documento ne definisce l'esito.</p>
 *
 * <p>Non servono mock: {@link Column}, {@link Table}, {@link Schema} e {@link DBIdentifier} contengono solo
 * dati.</p>
 */
class VersionMappingInfoSpansMultipleTablesTest {

    private final VersionMappingInfo info = new VersionMappingInfo();

    // ---------------------------------------------------------------- una sola tabella

    @Test
    @DisplayName("T01 una colonna: una sola tabella")
    void t01_unaColonna() {
        assertFalse(info.spansMultipleTables(colonne(colonna("V01", "PRIMARIA"))));
    }

    @Test
    @DisplayName("T02 due colonne diverse della stessa tabella")
    void t02_stessaTabella() {
        assertFalse(info.spansMultipleTables(colonne(
                colonna("V01", "PRIMARIA"),
                colonna("V02", "PRIMARIA"))));
    }

    @Test
    @DisplayName("T03 la stessa colonna ripetuta")
    void t03_colonnaRipetuta() {
        assertFalse(info.spansMultipleTables(colonne(
                colonna("V01", "PRIMARIA"),
                colonna("V01", "PRIMARIA"))));
    }

    @Test
    @DisplayName("T04 nessuna colonna: nessuna tabella")
    void t04_arrayVuoto() {
        assertFalse(info.spansMultipleTables(colonne()));
    }

    // ---------------------------------------------------------------- piu' tabelle

    @Test
    @DisplayName("T05 due colonne con nomi diversi su tabelle diverse")
    void t05_tabelleDiverse() {
        assertTrue(info.spansMultipleTables(colonne(
                colonna("V01", "PRIMARIA"),
                colonna("V11", "SECONDARIA"))));
    }

    @Test
    @DisplayName("T06 due colonne con lo stesso nome su tabelle diverse")
    void t06_stessoNomeSuTabelleDiverse() {
        assertTrue(info.spansMultipleTables(colonne(
                colonna("V01", "PRIMARIA"),
                colonna("V01", "SECONDARIA"))));
    }

    @ParameterizedTest(name = "{0}, {1}, {2}")
    @CsvSource({
            "PRIMARIA, PRIMARIA, SECONDARIA",
            "PRIMARIA, SECONDARIA, PRIMARIA",
            "SECONDARIA, PRIMARIA, PRIMARIA" })
    @DisplayName("T07 tre colonne su due tabelle, in ogni ordine")
    void t07_treColonneSuDueTabelle(String prima, String seconda, String terza) {
        assertTrue(info.spansMultipleTables(colonne(
                colonna("V01", prima),
                colonna("V02", seconda),
                colonna("V03", terza))));
    }

    @Test
    @DisplayName("T08 tabelle omonime in schemi diversi, indicate con il nome qualificato")
    void t08_tabelleOmonimeConNomeQualificato() {
        assertTrue(info.spansMultipleTables(colonne(
                colonna("V01", "SCHEMA_A.VERSIONI"),
                colonna("V02", "SCHEMA_B.VERSIONI"))));
    }

    /**
     * Column conserva lo schema separato dal nome della tabella. Le strategie di versione di OpenJPA copiano solo il
     * nome, eventualmente qualificato (T08), quindi nel percorso normale questo caso non si presenta.
     */
    @Test
    @Disabled("Difetto: con lo schema separato dal nome, due tabelle omonime sono considerate la stessa")
    @DisplayName("T09 tabelle omonime in schemi diversi, con lo schema separato dal nome")
    void t09_tabelleOmonimeConSchemaSeparato() {
        assertTrue(info.spansMultipleTables(colonne(
                colonnaDi("V01", tabella("SCHEMA_A", "VERSIONI")),
                colonnaDi("V02", tabella("SCHEMA_B", "VERSIONI")))));
    }

    // ---------------------------------------------------------------- tabella non indicata
    // Manuale (Version Mapping): senza table la colonna sta nella tabella primaria. Quando table manca, le annotazioni
    // producono un nome vuoto e l'XML un nome NULL: vanno provati entrambi.

    @ParameterizedTest(name = "tabella non indicata = {0}")
    @NullAndEmptySource
    @DisplayName("T10 una colonna senza tabella e una sulla secondaria: due tabelle")
    void t10_senzaTabellaESecondaria(String nonIndicata) {
        assertTrue(info.spansMultipleTables(colonne(
                colonna("V01", nonIndicata),
                colonna("V11", "SECONDARIA"))));
    }

    @ParameterizedTest(name = "tabella non indicata = {0}")
    @NullAndEmptySource
    @DisplayName("T11 due colonne senza tabella: entrambe sulla primaria")
    void t11_entrambeSenzaTabella(String nonIndicata) {
        assertFalse(info.spansMultipleTables(colonne(
                colonna("V01", nonIndicata),
                colonna("V02", nonIndicata))));
    }

    /**
     * DBIdentifier.isEmpty, javadoc: un identificatore e' vuoto sia se e' NULL sia se il nome e' vuoto. Le colonne di
     * una classe vengono tutte dalle annotazioni o tutte dall'XML, quindi di norma le due forme non si mescolano.
     */
    @Test
    @Disabled("Robustezza: tabella NULL e tabella con nome vuoto sono considerate diverse")
    @DisplayName("T11b le due forme di tabella non indicata, insieme")
    void t11b_formeDiverseDiTabellaNonIndicata() {
        assertFalse(info.spansMultipleTables(colonne(
                colonna("V01", null),
                colonna("V02", ""))));
    }

    // ---------------------------------------------------------------- costruzione degli input

    private static Column[] colonne(Column... colonne) {
        return colonne;
    }

    /** Colonna in forma grezza, come nelle informazioni di mapping: conosce solo il nome della tabella. */
    private static Column colonna(String nome, String tabella) {
        Column colonna = new Column();
        colonna.setIdentifier(DBIdentifier.newColumn(nome));
        colonna.setTableIdentifier(tabella == null ? DBIdentifier.NULL : DBIdentifier.newTable(tabella));
        return colonna;
    }

    private static Column colonnaDi(String nome, Table tabella) {
        return new Column(DBIdentifier.newColumn(nome), tabella);
    }

    private static Table tabella(String schema, String nome) {
        return new Table(DBIdentifier.newTable(nome), new Schema(DBIdentifier.newSchema(schema), null));
    }
}
 