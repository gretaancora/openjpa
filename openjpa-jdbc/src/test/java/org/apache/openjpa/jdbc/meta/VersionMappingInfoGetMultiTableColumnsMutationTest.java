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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.withSettings;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.sql.Types;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.SchemaGroup;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.jdbc.sql.DBDictionary;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.meta.JavaTypes;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.mockito.stubbing.Answer;


/**
 * Suite dopo il mutation testing (PIT) di VersionMappingInfo.getMultiTableColumns(Version, Column[],
 * boolean).
 *
 * <p>Parte dalla suite white box (VersionMappingInfoGetMultiTableColumnsWhiteBoxTest), che resta
 * invariata per confrontare le misure prima e dopo, e aggiunge i test che uccidono i mutanti
 * sopravvissuti. Ogni test aggiunto o corretto riporta i mutanti che uccide, con la riga del sorgente.
 * L'oracolo viene dalla documentazione oppure, dove e' indicato, e' di sola robustezza. Modifiche
 * rispetto alla suite white box:
 * <ul>
 * <li>W1 aggiunto (riga 101): nome di default configurato con VersionColumnName, che lo stub dei
 *     default di mapping ora sa riprodurre.</li>
 * </ul>
 * Nessun mutante del metodo resta vivo.
 *
 * <p>Descrizione della suite white box di partenza:
 *
 * <p>Suite raffinata (white box) di VersionMappingInfo.getMultiTableColumns(Version, Column[],
 * boolean).
 *
 * <p>La suite black box (VersionMappingInfoGetMultiTableColumnsTest, tag blackbox) copre gia' tutto
 * il corpo del metodo (righe e rami): la suite raffinata ne riprende i test, con una correzione e
 * senza test W. Classificazione dei fallimenti, ottenuta leggendo il codice:
 * <ul>
 * <li>B7: difetto D8, nato in questo metodo: i template vengono raggruppati per tabella e le
 *     colonne restituite tabella per tabella, perdendo l'ordine dei template;</li>
 * <li>B9: assunzione black box fallace. La tabella del template e quella dell'utente sono in
 *     conflitto, caso che si ottiene solo con una strategia personalizzata e che nessun documento
 *     risolve: l'oracolo diventa di sola robustezza. Il caso era stato classificato come difetto,
 *     poi ritirato;</li>
 * <li>R5: assunzione black box fallace. La documentazione non dice cosa succede se le colonne
 *     dell'utente non sono quante i template, e il codice gestisce il caso nel metodo ereditato
 *     MappingInfo.createColumns (con adapt = true le colonne in piu' vengono scartate): l'oracolo
 *     diventa di sola robustezza. Il caso era stato classificato come difetto, poi ritirato;</li>
 * <li>R6: assunzione black box fallace. La Javadoc descrive quando il metodo si usa (colonne su piu'
 *     tabelle) ma non vieta altri input, e il codice tratta una tabella sola come un unico gruppo.
 *     L'output non e' documentato: l'oracolo diventa di sola robustezza (nessuna eccezione, una
 *     colonna per template, tutte sulla tabella primaria).</li>
 * </ul>
 *
 * <p>Descrizione della suite black box di partenza:
 *
 * Test di unita' black box di VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
 *
 * Gli output attesi vengono solo dalle fonti indicate in ogni test:
 * S8 = Jakarta Persistence 3.2, cap. 11, Column Annotation (nullable); M4 = manuale OpenJPA,
 * Surrogate Version Mapping (piu' colonne di versione su primaria e secondarie, confrontate
 * elemento per elemento, ciascuna con la propria definizione); M5 = Mapping Defaults
 * (DefaultMissingInfo); M6 = Mapping Tool (buildSchema, validate); J9 = Javadoc di
 * getMultiTableColumns ("when the columns are spread across multiple tables"); J10 = Javadoc di
 * MappingInfo (colonne date dall'utente, createColumns e adapt); J11 = Javadoc dei getter di
 * Column e Table.
 *
 * Stato comune: la versione (surrogata, senza campo di versione) appartiene alla classe Ordine,
 * con tabella primaria ORDINE e tabella secondaria dichiarata ORDINE_DETTAGLIO; nello schema c'e'
 * anche ALTRA, che la classe non dichiara. DefaultMissingInfo vale true e l'utente non ha dato
 * colonne. I template di base sono V1 senza tabella (quindi sulla primaria, M4) e V2 su
 * ORDINE_DETTAGLIO, INTEGER con tipo Java int.
 *
 * Isolamento: come nel test di getColumns. Schema, tabelle, colonne, template e colonne
 * dell'utente sono oggetti reali, perche' contengono solo dati. Version, ClassMapping,
 * ClassMappingInfo, MappingRepository, MappingDefaults, DBDictionary e Log sono mock stretti: ogni
 * chiamata senza stub lancia {@link ChiamataNonPrevista}. Gli stub sono coerenti con il codice di
 * quei collaboratori; i campi pubblici del mock di DBDictionary hanno i valori di default della
 * classe reale.
 */
class VersionMappingInfoGetMultiTableColumnsMutationTest {

    private static final String ORDINE = "ORDINE";
    private static final String DETTAGLIO = "ORDINE_DETTAGLIO";
    private static final String ALTRA = "ALTRA";

    private SchemaGroup gruppo;
    private Table ordine;
    private Table dettaglio;
    private boolean defaultMissingInfo;
    /** VersionColumnName dei default di mapping; null = non impostato, come nello stato comune. */
    private String nomeColonnaVersione;

    private Version versione;
    private VersionMappingInfo info;

    @BeforeEach
    void preparaStato() throws Exception {
        gruppo = new SchemaGroup();
        Schema schema = gruppo.addSchema(DBIdentifier.NULL);
        ordine = schema.addTable(DBIdentifier.newTable(ORDINE));
        dettaglio = schema.addTable(DBIdentifier.newTable(DETTAGLIO));
        schema.addTable(DBIdentifier.newTable(ALTRA));
        defaultMissingInfo = true;

        versione = versioneCoerente();
        info = new VersionMappingInfo();
    }


    // ---------------------------------------------------------------------------------------
    // Test di logica di business
    // ---------------------------------------------------------------------------------------

    /**
     * B1. Stato: colonne assenti. Input: template di base, adapt = true. Output: V1 su ORDINE
     * (tabella di default) e V2 su ORDINE_DETTAGLIO, nell'ordine dei template, aggiunte alle
     * tabelle. Fonti: M4, J9, J10.
     */
    @Test
    @DisplayName("B1 - colonne create sulla primaria e sulla secondaria")
    void b1ColonneCreateSuDueTabelle() {
        Column[] colonne = info.getMultiTableColumns(versione, templateBase(), true);

        assertEquals(2, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "V1", ORDINE),
            () -> verificaColonna(colonne[1], "V2", DETTAGLIO),
            () -> assertEquals(Types.INTEGER, colonne[0].getType(), "tipo SQL del template V1"),
            () -> assertEquals(JavaTypes.INT, colonne[0].getJavaType(), "tipo Java del template V1"),
            () -> assertEquals(Types.INTEGER, colonne[1].getType(), "tipo SQL del template V2"),
            () -> assertEquals(JavaTypes.INT, colonne[1].getJavaType(), "tipo Java del template V2"));
    }

    /**
     * B2. Stato: V1 su ORDINE e V2 su ORDINE_DETTAGLIO gia' presenti, INTEGER. Input: template di
     * base, adapt = false. Output: le colonne esistenti, nell'ordine; tabelle invariate.
     * Fonti: J10, M6 (validate: nessuna tabella cambia).
     */
    @Test
    @DisplayName("B2 - colonne gia' presenti con lo stesso tipo, senza adattare")
    void b2ColonneEsistentiStessoTipo() {
        Column v1 = colonnaNelloSchema(ordine, "V1", Types.INTEGER);
        Column v2 = colonnaNelloSchema(dettaglio, "V2", Types.INTEGER);
        Map<String, List<String>> prima = fotografia();

        Column[] colonne = info.getMultiTableColumns(versione, templateBase(), false);

        assertAll(
            () -> assertEquals(2, colonne.length, "una colonna per template"),
            () -> assertSame(v1, colonne[0], "posizione 0: la colonna V1 esistente"),
            () -> assertSame(v2, colonne[1], "posizione 1: la colonna V2 esistente"),
            () -> assertEquals(prima, fotografia(), "le tabelle devono restare invariate"));
    }

    /**
     * B3. Stato: colonne assenti. Input: template di base, adapt = false. Output: eccezione;
     * tabelle invariate. Fonti: M6 (validate).
     */
    @Test
    @DisplayName("B3 - colonne assenti senza poter adattare lo schema")
    void b3ColonneAssentiSenzaAdattare() {
        verificaEccezione(() -> info.getMultiTableColumns(versione, templateBase(), false));
    }

    /**
     * B4. Stato: V2 presente su ORDINE_DETTAGLIO come TIMESTAMP, V1 assente. Input: template di
     * base, adapt = true. Output: V1 creata su ORDINE; V2 e' la colonna esistente, ora INTEGER.
     * Fonti: M6 (buildSchema adegua lo schema ai mapping), J10.
     */
    @Test
    @DisplayName("B4 - colonna di tipo diverso adattata al template")
    void b4ColonnaTipoDiversoAdattata() {
        Column v2 = colonnaNelloSchema(dettaglio, "V2", Types.TIMESTAMP);

        Column[] colonne = info.getMultiTableColumns(versione, templateBase(), true);

        assertEquals(2, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "V1", ORDINE),
            () -> assertSame(v2, colonne[1], "posizione 1: la colonna V2 esistente"),
            () -> assertEquals(Types.INTEGER, v2.getType(), "tipo di V2 adeguato al template"));
    }

    /**
     * B5. Stato: come B4. Input: template di base, adapt = false. Output: eccezione; tabelle
     * invariate. Fonti: M6 (validate).
     */
    @Test
    @DisplayName("B5 - colonna di tipo diverso senza poter adattare")
    void b5ColonnaTipoDiversoSenzaAdattare() {
        colonnaNelloSchema(dettaglio, "V2", Types.TIMESTAMP);

        verificaEccezione(() -> info.getMultiTableColumns(versione, templateBase(), false));
    }

    /**
     * B6. Input: tipi diversi tra le colonne, V1 INTEGER/int su ORDINE e V2 FLOAT/double su
     * ORDINE_DETTAGLIO (come nell'esempio del manuale), adapt = true. Output: ogni colonna ha il
     * tipo SQL e il tipo Java del suo template. Fonti: M4 (definizione indipendente per ogni
     * colonna di versione).
     */
    @Test
    @DisplayName("B6 - tipi diversi tra le colonne")
    void b6TipiDiversiTraLeColonne() {
        Column[] colonne = info.getMultiTableColumns(versione, new Column[] {
            template("V1", null, Types.INTEGER, JavaTypes.INT),
            template("V2", DETTAGLIO, Types.FLOAT, JavaTypes.DOUBLE) }, true);

        assertEquals(2, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "V1", ORDINE),
            () -> verificaColonna(colonne[1], "V2", DETTAGLIO),
            () -> assertEquals(Types.INTEGER, colonne[0].getType(), "tipo SQL di V1"),
            () -> assertEquals(JavaTypes.INT, colonne[0].getJavaType(), "tipo Java di V1"),
            () -> assertEquals(Types.FLOAT, colonne[1].getType(), "tipo SQL di V2"),
            () -> assertEquals(JavaTypes.DOUBLE, colonne[1].getJavaType(), "tipo Java di V2"));
    }

    /**
     * B7. Input: tabelle alternate e stesso nome su tabelle distinte, V su ORDINE, V su
     * ORDINE_DETTAGLIO e W su ORDINE, adapt = true. Output: tre colonne nell'ordine dei template,
     * ognuna sulla sua tabella; le due V sono colonne distinte. Fonti: M4, J9.
     */
    @Test
    @DisplayName("B7 - template su tabelle alternate, con lo stesso nome su tabelle distinte")
    @Tag("known-failures") // difetto D8
    void b7TemplateSuTabelleAlternate() {
        Column[] colonne = info.getMultiTableColumns(versione, new Column[] {
            template("V", ORDINE), template("V", DETTAGLIO), template("W", ORDINE) }, true);

        assertEquals(3, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "V", ORDINE),
            () -> verificaColonna(colonne[1], "V", DETTAGLIO),
            () -> verificaColonna(colonne[2], "W", ORDINE),
            () -> assertNotSame(colonne[0], colonne[1], "le due V sono colonne distinte"));
    }

    /**
     * B8. Stato: colonne dell'utente A su ORDINE con nullable = false e B su ORDINE_DETTAGLIO.
     * Input: template di base, adapt = true. Output: A NOT NULL su ORDINE e B su
     * ORDINE_DETTAGLIO, nell'ordine; V1 e V2 non vengono create. Fonti: M4 (proprieta' di
     * @Column), S8 (nullable), J10.
     */
    @Test
    @DisplayName("B8 - nomi e nullable dati dall'utente")
    void b8ColonneDellUtente() {
        info.setColumns(List.of(colonnaUtente("A", ORDINE, Boolean.TRUE), colonnaUtente("B", DETTAGLIO, null)));

        Column[] colonne = info.getMultiTableColumns(versione, templateBase(), true);

        assertEquals(2, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "A", ORDINE),
            () -> verificaColonna(colonne[1], "B", DETTAGLIO),
            () -> assertTrue(colonne[0].isNotNull(), "nullable = false: A e' NOT NULL"),
            () -> assertNull(ordine.getColumn("V1"), "V1 non deve essere creata"),
            () -> assertNull(dettaglio.getColumn("V2"), "V2 non deve essere creata"));
    }

    /**
     * B9. Stato: colonne dell'utente V1 senza tabella e V2 con table = ORDINE_DETTAGLIO. Input:
     * template V1 e V2 entrambi su ORDINE, adapt = true. Output: V1 su ORDINE e V2 su
     * ORDINE_DETTAGLIO: le colonne risultano distribuite su due tabelle per scelta dell'utente.
     * Fonti: M4 (proprieta' table), J10. Correzione white box: il template indica per V2 una tabella
     * diversa da quella dell'utente, conflitto che si ottiene solo con una strategia personalizzata
     * (quelle di OpenJPA copiano nei template la tabella dell'utente) e che nessun documento risolve.
     * Oracolo di sola robustezza (vedi verificaColonnePerTemplate); il caso era stato classificato
     * come difetto, poi ritirato.
     */
    @Test
    @DisplayName("B9 - tabella secondaria data dall'utente")
    void b9TabellaDellUtente() {
        info.setColumns(List.of(colonnaUtente("V1", null, null), colonnaUtente("V2", DETTAGLIO, null)));

        verificaColonnePerTemplate(2, () -> info.getMultiTableColumns(versione,
            new Column[] { template("V1", ORDINE), template("V2", ORDINE) }, true));
    }

    /**
     * B10. Stato: DefaultMissingInfo = false, V1 su ORDINE e V2 su ORDINE_DETTAGLIO gia' nello
     * schema, nessuna colonna dell'utente. Input: template di base, adapt = false. Output:
     * eccezione, perche' a runtime servono mapping espliciti; tabelle invariate.
     * Fonti: M5 (DefaultMissingInfo).
     */
    @Test
    @DisplayName("B10 - DefaultMissingInfo false senza mapping espliciti")
    void b10SenzaMappingEspliciti() {
        defaultMissingInfo = false;
        colonnaNelloSchema(ordine, "V1", Types.INTEGER);
        colonnaNelloSchema(dettaglio, "V2", Types.INTEGER);

        verificaEccezione(() -> info.getMultiTableColumns(versione, templateBase(), false));
    }

    // ---------------------------------------------------------------------------------------
    // Test aggiunti dopo il mutation testing (PIT)
    // ---------------------------------------------------------------------------------------

    /**
     * W1. Mutante: riga 101 (populateColumns rimosso). Stato: VersionColumnName = OPTLOCK nei default
     * di mapping. Input: template di base, adapt = true. Output: OPTLOCK su ORDINE e OPTLOCK su
     * ORDINE_DETTAGLIO, nell'ordine; V1 e V2 non vengono create. Fonti: M5 (VersionColumnName: nome di
     * default delle colonne di versione), Javadoc di MappingDefaults.populateColumns (il nome generico
     * del template puo' essere sostituito).
     */
    @Test
    @DisplayName("W1 - nome di default configurato con VersionColumnName")
    void w1NomeDiDefaultConfigurato() {
        nomeColonnaVersione = "OPTLOCK";

        Column[] colonne = info.getMultiTableColumns(versione, templateBase(), true);

        assertEquals(2, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "OPTLOCK", ORDINE),
            () -> verificaColonna(colonne[1], "OPTLOCK", DETTAGLIO),
            () -> assertNull(ordine.getColumn("V1"), "V1 non deve essere creata"),
            () -> assertNull(dettaglio.getColumn("V2"), "V2 non deve essere creata"));
    }

    // ---------------------------------------------------------------------------------------
    // Test di robustezza: un'eccezione qualsiasi e tabelle invariate
    // ---------------------------------------------------------------------------------------

    /** R1. vers = null. */
    @Test
    @DisplayName("R1 - version null")
    void r1VersioneNull() {
        verificaEccezione(() -> info.getMultiTableColumns(null, templateBase(), true));
    }

    /** R2. templates = null. */
    @Test
    @DisplayName("R2 - templates null")
    void r2TemplateNull() {
        verificaEccezione(() -> info.getMultiTableColumns(versione, null, true));
    }

    /** R3. templates con un elemento null. */
    @Test
    @DisplayName("R3 - templates con un elemento null")
    void r3TemplateConElementoNull() {
        verificaEccezione(() -> info.getMultiTableColumns(versione,
            new Column[] { template("V1", null), null }, true));
    }

    /** R4. Un template su ALTRA, tabella dello schema che la classe non dichiara, e uno su ORDINE. */
    @Test
    @DisplayName("R4 - template su una tabella non dichiarata")
    void r4TemplateSuTabellaNonDichiarata() {
        verificaEccezione(() -> info.getMultiTableColumns(versione,
            new Column[] { template("V1", ORDINE), template("V2", ALTRA) }, true));
    }

    /**
     * R5. Tre colonne dell'utente per due template. Correzione white box: la documentazione non dice
     * cosa succede se le colonne dell'utente non sono quante i template, e il codice gestisce il
     * caso (MappingInfo.createColumns, adapt = true). Oracolo di sola robustezza (vedi
     * verificaColonnePerTemplate).
     */
    @Test
    @DisplayName("R5 - piu' colonne dell'utente che template")
    void r5PiuColonneDellUtenteCheTemplate() {
        info.setColumns(List.of(colonnaUtente("A", ORDINE, null), colonnaUtente("B", DETTAGLIO, null),
            colonnaUtente("C", ORDINE, null)));

        verificaColonnePerTemplate(2, () -> info.getMultiTableColumns(versione, templateBase(), true));
    }

    /**
     * R6. La classe ha due tabelle, ma tutti i template (V1, V2) sono su ORDINE: il metodo e'
     * usato fuori dal caso descritto dalla Javadoc (colonne distribuite su piu' tabelle), con un
     * output che le fonti non definiscono. Correzione white box: la Javadoc descrive l'uso del
     * metodo ma non vieta questo input, quindi l'oracolo e' di sola robustezza: nessuna eccezione,
     * una colonna per template, tutte su ORDINE.
     */
    @Test
    @DisplayName("R6 - template tutti sulla stessa tabella")
    void r6TemplateTuttiSullaStessaTabella() {
        Column[][] risultato = new Column[1][];
        Throwable lanciata = esegui(() -> risultato[0] = info.getMultiTableColumns(versione,
            new Column[] { template("V1", ORDINE), template("V2", ORDINE) }, true));

        assertNull(lanciata, "nessuna eccezione");
        Column[] colonne = risultato[0];
        assertEquals(2, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "V1", ORDINE),
            () -> verificaColonna(colonne[1], "V2", ORDINE));
    }


    // ---------------------------------------------------------------------------------------
    // Input, stato e osservazione
    // ---------------------------------------------------------------------------------------

    /** Template di base: V1 senza tabella (sulla primaria) e V2 su ORDINE_DETTAGLIO. */
    private static Column[] templateBase() {
        return new Column[] { template("V1", null), template("V2", DETTAGLIO) };
    }

    /** Template come lo produce una strategia di versione numerica: INTEGER, tipo Java int. */
    private static Column template(String nome, String tabella) {
        return template(nome, tabella, Types.INTEGER, JavaTypes.INT);
    }

    private static Column template(String nome, String tabella, int tipo, int tipoJava) {
        Column col = new Column();
        col.setIdentifier(DBIdentifier.newColumn(nome));
        col.setType(tipo);
        col.setJavaType(tipoJava);
        if (tabella != null)
            col.setTableIdentifier(DBIdentifier.newTable(tabella));
        return col;
    }

    /** Colonna data dall'utente, come da @VersionColumn: nome, tabella e nullable opzionali. */
    private static Column colonnaUtente(String nome, String tabella, Boolean notNull) {
        Column col = new Column();
        col.setIdentifier(DBIdentifier.newColumn(nome));
        if (tabella != null)
            col.setTableIdentifier(DBIdentifier.newTable(tabella));
        if (notNull != null)
            col.setNotNull(notNull);
        return col;
    }

    private static Column colonnaNelloSchema(Table tabella, String nome, int tipo) {
        Column col = tabella.addColumn(DBIdentifier.newColumn(nome));
        col.setType(tipo);
        return col;
    }

    /** Nome e tabella della colonna restituita, e presenza della stessa colonna nella tabella. */
    private void verificaColonna(Column col, String nome, String tabella) {
        assertNotNull(col, "colonna " + nome + " restituita");
        assertAll(
            () -> assertEquals(nome, col.getIdentifier().getName(), "nome della colonna"),
            () -> assertNotNull(col.getTable(), "colonna " + nome + " in una tabella"),
            () -> assertEquals(tabella, col.getTable().getIdentifier().getName(),
                "tabella della colonna " + nome),
            () -> assertSame(col, col.getTable().getColumn(DBIdentifier.newColumn(nome)),
                "la colonna " + nome + " e' quella della tabella"));
    }

    /**
     * Oracolo di sola robustezza per i casi in cui le colonne dell'utente e i template non
     * corrispondono (numero o tabella), che la documentazione non definisce: nessuna eccezione, una colonna per
     * template, ognuna contenuta in una tabella della classe (ORDINE o ORDINE_DETTAGLIO).
     */
    private void verificaColonnePerTemplate(int template, Callable<Column[]> chiamata) {
        Column[][] risultato = new Column[1][];
        Throwable lanciata = esegui(() -> risultato[0] = chiamata.call());
        assertNull(lanciata, "nessuna eccezione");
        Column[] colonne = risultato[0];
        assertEquals(template, colonne.length, "una colonna per template");
        List<Executable> verifiche = new ArrayList<>();
        for (Column col : colonne)
            verifiche.add(() -> {
                assertNotNull(col, "colonna creata");
                assertNotNull(col.getTable(), "colonna su una tabella");
                assertTrue(List.of(ORDINE, DETTAGLIO).contains(col.getTable().getIdentifier().getName()),
                    "tabella della classe, invece: " + col.getTable().getIdentifier());
                assertSame(col, col.getTable().getColumn(col.getIdentifier()), "colonna contenuta nella tabella");
            });
        assertAll(verifiche);
    }

    /** Oracolo dei casi con eccezione: un'eccezione qualsiasi e tabelle invariate. */
    private void verificaEccezione(Executable chiamata) {
        Map<String, List<String>> prima = fotografia();
        Throwable lanciata = esegui(chiamata);
        Map<String, List<String>> dopo = fotografia();
        assertAll(
            () -> assertTrue(lanciata instanceof Exception,
                "atteso: un'eccezione; ottenuto: " + (lanciata == null ? "nessuna eccezione" : lanciata)),
            () -> assertEquals(prima, dopo, "le tabelle devono restare invariate"));
    }

    /** Colonne di ogni tabella dello schema, con tipo SQL, dimensione e NOT NULL. */
    private Map<String, List<String>> fotografia() {
        Map<String, List<String>> foto = new TreeMap<>();
        for (Schema schema : gruppo.getSchemas())
            for (Table tabella : schema.getTables())
                foto.put(tabella.getIdentifier().getName(), Arrays.stream(tabella.getColumns())
                    .map(c -> c.getIdentifier().getName() + ":" + c.getType() + ":" + c.getSize()
                        + ":" + c.isNotNull())
                    .sorted().toList());
        return foto;
    }

    /** Esegue la chiamata e restituisce cio' che lancia; un collaboratore senza stub non e' un esito. */
    private static Throwable esegui(Executable chiamata) {
        try {
            chiamata.execute();
            return null;
        } catch (ChiamataNonPrevista e) {
            throw e;
        } catch (Throwable t) {
            return t;
        }
    }

    // ---------------------------------------------------------------------------------------
    // Collaboratori
    // ---------------------------------------------------------------------------------------

    /** Versione della classe Ordine, con i collaboratori coerenti con lo stato comune. */
    private Version versioneCoerente() throws Exception {
        Log log = logDisattivato();
        DBDictionary dizionario = dizionarioCoerente();
        MappingDefaults defaults = defaultsCoerenti(dizionario);

        MappingRepository repository = mock(MappingRepository.class,
            withSettings().defaultAnswer(stretto("MappingRepository")));
        doReturn(defaults).when(repository).getMappingDefaults();
        doReturn(dizionario).when(repository).getDBDictionary();
        doReturn(log).when(repository).getLog();

        ClassMappingInfo infoClasse = mock(ClassMappingInfo.class,
            withSettings().defaultAnswer(stretto("ClassMappingInfo")));
        doReturn(new DBIdentifier[] { DBIdentifier.newTable(DETTAGLIO) })
            .when(infoClasse).getSecondaryTableIdentifiers();

        ClassMapping classe = mock(ClassMapping.class, withSettings().defaultAnswer(stretto("ClassMapping Ordine")));
        doReturn(ordine).when(classe).getTable();
        doReturn(infoClasse).when(classe).getMappingInfo();
        doReturn(repository).when(classe).getRepository();
        doReturn(repository).when(classe).getMappingRepository();
        doReturn(null).when(classe).getVersionFieldMapping();

        Version vers = mock(Version.class, withSettings().defaultAnswer(stretto("Version di Ordine")));
        doReturn(classe).when(vers).getClassMapping();
        doReturn(repository).when(vers).getRepository();
        doReturn(repository).when(vers).getMappingRepository();
        return vers;
    }

    /**
     * Default di mapping JPA per una versione surrogata, senza campo di versione: come
     * PersistenceMappingDefaults, che in quel caso delega a MappingDefaultsImpl. Con
     * VersionColumnName non impostato i nomi dei template restano quelli della strategia; se
     * DefaultMissingInfo e' false il nome viene reso valido e univoco nella tabella (correctName).
     */
    private MappingDefaults defaultsCoerenti(DBDictionary dizionario) {
        MappingDefaults defaults = mock(MappingDefaults.class, withSettings().defaultAnswer(stretto("MappingDefaults")));
        doAnswer(inv -> defaultMissingInfo).when(defaults).defaultMissingInfo();
        doAnswer(inv -> {
            Version vers = inv.getArgument(0);
            Table tabella = inv.getArgument(1);
            Column[] cols = inv.getArgument(2);
            if (vers.getClassMapping().getVersionFieldMapping() != null && cols.length == 1)
                throw new IllegalStateException("caso non previsto dallo stato comune");
            for (Column col : cols) {
                if (nomeColonnaVersione != null)
                    col.setIdentifier(DBIdentifier.newColumn(nomeColonnaVersione));
                DBIdentifier nome = col.getIdentifier();
                if (!defaultMissingInfo) {
                    nome = dizionario.getValidColumnName(nome, tabella, true);
                    col.setIdentifier(nome);
                    tabella.addCorrectedColumnName(nome, true);
                }
            }
            return null;
        }).when(defaults).populateColumns(nullable(Version.class), nullable(Table.class), nullable(Column[].class));
        return defaults;
    }

    /** Mock di DBDictionary con i campi pubblici ai valori di default della classe reale. */
    private static DBDictionary dizionarioCoerente() throws Exception {
        DBDictionary dizionario = mock(DBDictionary.class, withSettings().defaultAnswer(stretto("DBDictionary")));
        DBDictionary reale = new DBDictionary();
        for (Class<?> c = DBDictionary.class; c != Object.class; c = c.getSuperclass())
            for (Field campo : c.getDeclaredFields())
                if (Modifier.isPublic(campo.getModifiers()) && !Modifier.isStatic(campo.getModifiers())
                    && !Modifier.isFinal(campo.getModifiers()))
                    campo.set(dizionario, campo.get(reale));
        // nome valido e univoco nella tabella, come DBIdentifierUtilImpl.makeIdentifierValid per
        // nomi brevi che non sono parole riservate: se e' gia' usato si aggiunge un numero
        doAnswer(inv -> {
            DBIdentifier nome = inv.getArgument(0);
            Table tabella = inv.getArgument(1);
            boolean univoco = inv.getArgument(2);
            if (DBIdentifier.isNull(nome) || !univoco || tabella == null)
                return nome;
            DBIdentifier valido = nome;
            for (int i = 1; tabella.isNameTaken(valido); i++)
                valido = DBIdentifier.append(nome, Integer.toString(i));
            return valido;
        }).when(dizionario).getValidColumnName(nullable(DBIdentifier.class), nullable(Table.class), anyBoolean());
        // parole non ammesse come nomi di colonna: quelle che endConfiguration carica dalla risorsa
        // sql-invalid-column-names.rsrc in un dizionario configurato
        Set<String> paroleNonAmmesse = new HashSet<>(paroleNonAmmesseComeColonne());
        dizionario.invalidColumnWordSet = paroleNonAmmesse;
        doReturn(paroleNonAmmesse).when(dizionario).getInvalidColumnWordSet();
        // con la regola di default (parole riservate non delimitate) normalize restituisce il nome
        doAnswer(inv -> inv.getArgument(0)).when(dizionario).normalize(nullable(DBIdentifier.class));
        return dizionario;
    }

    /** Parole della risorsa sql-invalid-column-names.rsrc, separate da virgole su una riga. */
    private static List<String> paroleNonAmmesseComeColonne() throws Exception {
        try (InputStream in = DBDictionary.class.getResourceAsStream("sql-invalid-column-names.rsrc")) {
            String riga = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8)).readLine();
            return Arrays.asList(riga.split(","));
        }
    }

    /** Log con tutti i livelli disattivati; le scritture non fanno nulla. */
    private static Log logDisattivato() {
        Log log = mock(Log.class, withSettings().defaultAnswer(stretto("Log")));
        doReturn(false).when(log).isTraceEnabled();
        doReturn(false).when(log).isInfoEnabled();
        doReturn(false).when(log).isWarnEnabled();
        doReturn(false).when(log).isErrorEnabled();
        doReturn(false).when(log).isFatalEnabled();
        doNothing().when(log).trace(any());
        doNothing().when(log).info(any());
        doNothing().when(log).warn(any());
        doNothing().when(log).error(any());
        doNothing().when(log).fatal(any());
        return log;
    }

    /** Risposta di default dei mock: ogni chiamata senza stub fallisce in modo riconoscibile. */
    private static Answer<Object> stretto(String collaboratore) {
        return inv -> {
            Method metodo = inv.getMethod();
            if ("toString".equals(metodo.getName()) && metodo.getParameterCount() == 0)
                return collaboratore;
            if ("hashCode".equals(metodo.getName()) && metodo.getParameterCount() == 0)
                return System.identityHashCode(inv.getMock());
            if ("equals".equals(metodo.getName()) && metodo.getParameterCount() == 1)
                return inv.getMock() == inv.getArgument(0);
            throw new ChiamataNonPrevista(collaboratore + "." + metodo.getName()
                + Arrays.toString(inv.getArguments()));
        };
    }

    /**
     * Chiamata a un metodo di un collaboratore che non ha uno stub. E' un Error, non
     * un'eccezione: segnala che va aggiunto uno stub coerente, non e' un esito del test.
     */
    static final class ChiamataNonPrevista extends AssertionError {
        private static final long serialVersionUID = 1L;

        ChiamataNonPrevista(String chiamata) {
            super("Chiamata a un collaboratore senza stub: " + chiamata
                + ". Va aggiunto uno stub coerente con il codice del collaboratore.");
        }
    }
}
