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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.SchemaGroup;
import org.apache.openjpa.jdbc.schema.Table;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

/**
 * Suite dopo il mutation testing (PIT) di VersionMappingInfo.spansMultipleTables(Column[]).
 *
 * <p>Contiene gli stessi test della suite white box
 * (VersionMappingInfoSpansMultipleTablesWhiteBoxTest), senza modifiche: l'unico mutante vivo del
 * metodo e' equivalente. La classe c'e' perche' le suite dopo il mutation testing coprano tutti i
 * metodi e si possano misurare da sole.
 * Mutanti del metodo ancora vivi:
 * <ul>
 * <li>152 (cols.length minore o uguale a 1 cambiato in minore): equivalente. Con una sola colonna il
 *     ciclo restituisce comunque false; lo distinguerebbe solo un array con un elemento null, che
 *     nessuna strategia produce.</li>
 * </ul>
 *
 * <p>Descrizione della suite white box di partenza:
 *
 * <p>Suite raffinata (white box) di VersionMappingInfo.spansMultipleTables(Column[]).
 *
 * <p>La suite black box (VersionMappingInfoSpansMultipleTablesTest, tag blackbox) copre gia' tutto
 * il corpo del metodo (righe e rami): la suite raffinata ne riprende i test, con cinque correzioni e
 * senza test W. L'unico chiamante e' getColumns, che passa i template della strategia: colonne
 * descrittive con il solo nome della tabella, mai contenute in una tabella. Nessun fallimento deriva
 * da un difetto; tutti derivano da assunzioni black box fallaci:
 * <ul>
 * <li>B8: il metodo, come tutta VersionMappingInfo e come il modello documentato (VersionColumn.table
 *     e Column.table sono nomi), identifica le tabelle per nome. Tabelle con lo stesso nome in
 *     schemi diversi non sono distinguibili e l'output non e' definito: oracolo di sola robustezza;</li>
 * <li>R1: null e' trattato in modo esplicito come "nessuna colonna" (riga 152): oracolo di sola
 *     robustezza, con risultato false coerente con B1;</li>
 * <li>R3, R4: una colonna senza tabella (o con nome vuoto) accanto a una su ORDINE. Il risultato
 *     sceglie solo tra getMultiTableColumns e getSingleTable, che trattano entrambi la tabella
 *     assente come la primaria: oracolo di sola robustezza;</li>
 * <li>R5: i template che il metodo riceve nel flusso reale non sono mai contenuti in una tabella,
 *     quindi conta solo la tabella dichiarata: oracolo di logica, false come in B3.</li>
 * </ul>
 *
 * <p>Descrizione della suite black box di partenza:
 *
 * Test di unita' black box di VersionMappingInfo.spansMultipleTables(Column[]).
 *
 * Il metodo e' visibile solo nel package e non ha Javadoc. L'oracolo (decisione confermata) viene
 * dalla firma (nome e ritorno boolean), da J9 = Javadoc di getMultiTableColumns ("when the columns
 * are spread across multiple tables") e da M4 = manuale OpenJPA, Surrogate Version Mapping (colonne
 * di versione su primaria e secondarie): il risultato e' true se e solo se le colonne stanno su
 * almeno due tabelle distinte. Tabelle con lo stesso nome in schemi diversi sono distinte.
 *
 * Una colonna puo' avere due forme: colonna dello schema, che appartiene a un oggetto Table, o
 * colonna descrittiva, che porta solo il nome della tabella (come i template e le informazioni
 * "in raw form" di J9). Entrambe sono input del metodo.
 *
 * Stato: lo schema VENDITE contiene ORDINE e ORDINE_DETTAGLIO; lo schema STORICO contiene un'altra
 * tabella ORDINE. Non servono mock: colonne, tabelle e schemi sono oggetti reali.
 */
class VersionMappingInfoSpansMultipleTablesMutationTest {

    private static final String ORDINE = "ORDINE";
    private static final String DETTAGLIO = "ORDINE_DETTAGLIO";

    private Table ordine;
    private Table dettaglio;
    private Table ordineStorico;
    private VersionMappingInfo info;

    @BeforeEach
    void preparaStato() {
        SchemaGroup gruppo = new SchemaGroup();
        Schema vendite = gruppo.addSchema(DBIdentifier.newSchema("VENDITE"));
        Schema storico = gruppo.addSchema(DBIdentifier.newSchema("STORICO"));
        ordine = vendite.addTable(DBIdentifier.newTable(ORDINE));
        dettaglio = vendite.addTable(DBIdentifier.newTable(DETTAGLIO));
        ordineStorico = storico.addTable(DBIdentifier.newTable(ORDINE));
        info = new VersionMappingInfo();
    }

    // ---------------------------------------------------------------------------------------
    // Test di logica di business
    // ---------------------------------------------------------------------------------------

    /** B1. Array vuoto: nessuna tabella. Output: false. */
    @Test
    @DisplayName("B1 - nessuna colonna")
    void b1NessunaColonna() {
        assertFalse(info.spansMultipleTables(new Column[0]),
            "le colonne stanno su una sola tabella (o su nessuna)");
    }

    /** B2. Una colonna VERSN su ORDINE. Output: false. */
    @Test
    @DisplayName("B2 - una colonna")
    void b2UnaColonna() {
        assertFalse(info.spansMultipleTables(new Column[] { colonna(ordine, "VERSN") }),
            "le colonne stanno su una sola tabella (o su nessuna)");
    }

    /** B3. Due colonne su ORDINE con nomi diversi, V1 e V2. Output: false. */
    @Test
    @DisplayName("B3 - due colonne sulla stessa tabella")
    void b3DueColonneStessaTabella() {
        assertFalse(info.spansMultipleTables(new Column[] { colonna(ordine, "V1"), colonna(ordine, "V2") }),
            "le colonne stanno su una sola tabella (o su nessuna)");
    }

    /** B4. Colonna duplicata: la stessa colonna VERSN di ORDINE due volte. Output: false. */
    @Test
    @DisplayName("B4 - colonna duplicata sulla stessa tabella")
    void b4ColonnaDuplicata() {
        Column versn = colonna(ordine, "VERSN");
        assertFalse(info.spansMultipleTables(new Column[] { versn, versn }),
            "le colonne stanno su una sola tabella (o su nessuna)");
    }

    /** B5. V1 su ORDINE e V2 su ORDINE_DETTAGLIO. Output: true. */
    @Test
    @DisplayName("B5 - due colonne su tabelle diverse")
    void b5DueColonneTabelleDiverse() {
        assertTrue(info.spansMultipleTables(new Column[] { colonna(ordine, "V1"), colonna(dettaglio, "V2") }),
            "le colonne stanno su almeno due tabelle distinte");
    }

    /** B6. V su ORDINE e V su ORDINE_DETTAGLIO: stesso nome, tabelle diverse. Output: true. */
    @Test
    @DisplayName("B6 - stesso nome di colonna su tabelle diverse")
    void b6StessoNomeTabelleDiverse() {
        assertTrue(info.spansMultipleTables(new Column[] { colonna(ordine, "V"), colonna(dettaglio, "V") }),
            "le colonne stanno su almeno due tabelle distinte");
    }

    /** B7. Tre colonne su due tabelle, alternate: ORDINE, ORDINE_DETTAGLIO, ORDINE. Output: true. */
    @Test
    @DisplayName("B7 - tre colonne su due tabelle alternate")
    void b7TreColonneDueTabelle() {
        assertTrue(info.spansMultipleTables(new Column[] {
            colonna(ordine, "V1"), colonna(dettaglio, "V2"), colonna(ordine, "V3") }),
            "le colonne stanno su almeno due tabelle distinte");
    }

    /**
     * B8. VERSN su VENDITE.ORDINE e VERSN su STORICO.ORDINE: stesso nome, schemi diversi.
     * Correzione white box: le tabelle sono designate per nome (VersionColumn.table, Column.table),
     * quindi le due tabelle non sono distinguibili e l'output non e' definito. Oracolo di sola
     * robustezza: nessuna eccezione.
     */
    @Test
    @DisplayName("B8 - tabelle con lo stesso nome in schemi diversi")
    void b8StessoNomeSchemiDiversi() {
        Throwable lanciata = esegui(() -> info.spansMultipleTables(new Column[] {
            colonna(ordine, "VERSN"), colonna(ordineStorico, "VERSN") }));

        assertNull(lanciata, "nessuna eccezione");
    }

    /**
     * B9. Colonne descrittive, con solo il nome della tabella: V1 su ORDINE_DETTAGLIO e V2 su
     * ARCHIVIO, che nello schema non esiste. Output: true.
     */
    @Test
    @DisplayName("B9 - colonne descrittive, una su una tabella inesistente")
    void b9ColonneDescrittive() {
        assertTrue(info.spansMultipleTables(new Column[] {
            descrittiva("V1", DETTAGLIO), descrittiva("V2", "ARCHIVIO") }),
            "le colonne stanno su almeno due tabelle distinte");
    }

    // ---------------------------------------------------------------------------------------
    // Test di robustezza: un'eccezione qualsiasi e colonne invariate
    // ---------------------------------------------------------------------------------------

    /**
     * R1. cols = null. Correzione white box: il codice tratta null come "nessuna colonna" (riga
     * 152). Oracolo di sola robustezza: nessuna eccezione e risultato false, coerente con B1.
     */
    @Test
    @DisplayName("R1 - cols null")
    void r1ColsNull() {
        boolean[] risultato = new boolean[1];
        Throwable lanciata = esegui(() -> risultato[0] = info.spansMultipleTables(null));

        assertAll(
            () -> assertNull(lanciata, "nessuna eccezione"),
            () -> assertFalse(risultato[0], "nessuna colonna: nessuna tabella"));
    }

    /** R2. Un elemento null. */
    @Test
    @DisplayName("R2 - un elemento null")
    void r2ElementoNull() {
        verificaRifiuto(new Column[] { colonna(ordine, "V1"), null });
    }

    /**
     * R3. Una colonna con tabella (V1 su ORDINE) e una senza (V2 descrittiva, senza nome di
     * tabella): la colonna senza tabella andrebbe sulla tabella di default (M4), che il metodo non
     * conosce, quindi l'output non e' definito. Correzione white box: il risultato sceglie solo
     * tra getMultiTableColumns e getSingleTable, che trattano entrambi la tabella assente come la
     * primaria. Oracolo di sola robustezza: nessuna eccezione, colonne invariate.
     */
    @Test
    @DisplayName("R3 - una colonna con tabella e una senza")
    void r3UnaColonnaSenzaTabella() {
        verificaRobustezza(new Column[] { colonna(ordine, "V1"), descrittiva("V2", null) });
    }

    /**
     * R4. Nome della tabella uguale alla stringa vuota, accanto a una colonna su ORDINE. Correzione
     * white box: come R3, il nome vuoto vale come tabella assente. Oracolo di sola robustezza:
     * nessuna eccezione, colonne invariate.
     */
    @Test
    @DisplayName("R4 - nome di tabella vuoto")
    void r4NomeTabellaVuoto() {
        verificaRobustezza(new Column[] { colonna(ordine, "V1"), descrittiva("V2", "") });
    }

    /**
     * R5. V2 dichiara la tabella ORDINE ma non vi e' contenuta, accanto a V1 di ORDINE. Correzione
     * white box: i template che il metodo riceve nel flusso reale non sono mai contenuti in una
     * tabella, quindi conta solo la tabella dichiarata. Output: false, perche' entrambe le colonne
     * dichiarano ORDINE (stesso oracolo di B3).
     */
    @Test
    @DisplayName("R5 - colonna non contenuta nella sua tabella")
    void r5ColonnaNonContenuta() {
        Column fuori = new Column(DBIdentifier.newColumn("V2"), ordine);
        assertFalse(info.spansMultipleTables(new Column[] { colonna(ordine, "V1"), fuori }),
            "le due colonne dichiarano la stessa tabella");
    }

    // ---------------------------------------------------------------------------------------
    // Input e osservazione
    // ---------------------------------------------------------------------------------------

    /** Colonna dello schema: appartiene alla tabella. */
    private static Column colonna(Table tabella, String nome) {
        return tabella.addColumn(DBIdentifier.newColumn(nome));
    }

    /** Colonna descrittiva: solo il nome della tabella, nessun oggetto Table. */
    private static Column descrittiva(String nome, String tabella) {
        Column col = new Column();
        col.setIdentifier(DBIdentifier.newColumn(nome));
        if (tabella != null)
            col.setTableIdentifier(DBIdentifier.newTable(tabella));
        return col;
    }

    /** Oracolo di sola robustezza: nessuna eccezione e colonne (e tabelle) invariate. */
    private void verificaRobustezza(Column[] cols) {
        String prima = fotografia(cols);
        Throwable lanciata = esegui(() -> info.spansMultipleTables(cols));
        String dopo = fotografia(cols);
        assertAll(
            () -> assertNull(lanciata, "nessuna eccezione"),
            () -> assertEquals(prima, dopo, "le colonne devono restare invariate"));
    }

    /** Oracolo debole: un'eccezione qualsiasi e colonne (e tabelle) invariate. */
    private void verificaRifiuto(Column[] cols) {
        String prima = fotografia(cols);
        Throwable lanciata = esegui(() -> info.spansMultipleTables(cols));
        String dopo = fotografia(cols);
        assertAll(
            () -> assertTrue(lanciata instanceof Exception,
                "atteso: un'eccezione; ottenuto: " + (lanciata == null ? "nessuna eccezione" : lanciata)),
            () -> assertEquals(prima, dopo, "le colonne devono restare invariate"));
    }

    /** Nome, nome della tabella e tabella di ogni colonna; colonne di ogni tabella dello schema. */
    private String fotografia(Column[] cols) {
        List<String> righe = new ArrayList<>();
        if (cols != null)
            for (Column c : cols)
                righe.add(c == null ? "null" : c.getIdentifier() + "@" + c.getTableIdentifier() + ":"
                    + (c.getTable() == null ? "-" : c.getTable().getFullIdentifier()));
        for (Table t : new Table[] { ordine, dettaglio, ordineStorico })
            righe.add(t.getFullIdentifier() + "=" + Arrays.stream(t.getColumns())
                .map(c -> c.getIdentifier().getName()).toList());
        return String.join(" ", righe);
    }

    /** Esegue la chiamata e restituisce cio' che lancia. */
    private static Throwable esegui(Executable chiamata) {
        try {
            chiamata.execute();
            return null;
        } catch (Throwable t) {
            return t;
        }
    }
}
