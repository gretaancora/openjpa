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
 * Suite dopo il mutation testing (PIT) di VersionMappingInfo.getColumns(Version, Column[], boolean),
 * con il metodo privato di supporto getSingleTable.
 *
 * <p>Parte dalla suite white box (VersionMappingInfoGetColumnsWhiteBoxTest), che resta invariata per
 * confrontare le misure prima e dopo, e aggiunge i test che uccidono i mutanti sopravvissuti. Ogni
 * test aggiunto o corretto riporta i mutanti che uccide, con la riga del sorgente. L'oracolo viene
 * dalla documentazione oppure, dove e' indicato, e' di sola robustezza. Modifiche rispetto alla suite
 * white box:
 * <ul>
 * <li>W1 aggiunto (righe 59 e 60): template su due tabelle, non alternate;</li>
 * <li>W2 aggiunto (righe 165 e 168): un solo template, sulla secondaria dichiarata;</li>
 * <li>W3 aggiunto (riga 63): nome di default configurato con VersionColumnName, che lo stub dei
 *     default di mapping ora sa riprodurre.</li>
 * </ul>
 * Nessun mutante del metodo resta vivo.
 *
 * <p>Descrizione della suite white box di partenza:
 *
 * <p>Suite raffinata (white box) di VersionMappingInfo.getColumns(Version, Column[], boolean).
 *
 * <p>La suite black box (VersionMappingInfoGetColumnsTest, tag blackbox) copre gia' tutto il corpo
 * del metodo (righe e rami) e il suo metodo privato di supporto getSingleTable, che ha come unico
 * chiamante getColumns e ne fa parte: la suite raffinata ne riprende i test senza modifiche e senza
 * test W. Classificazione dei fallimenti, ottenuta leggendo il codice:
 * <ul>
 * <li>B8: difetto D8, nato in getMultiTableColumns, a cui getColumns delega quando i template
 *     stanno su piu' tabelle: le colonne vengono raggruppate per tabella invece di seguire l'ordine
 *     dei template;</li>
 * <li>B9: difetto D9, nato in getSingleTable: la tabella si sceglie solo dai template e quella
 *     data dall'utente viene ignorata;</li>
 * <li>R4: difetto D10, nato in getSingleTable: nessun controllo che la tabella sia la primaria o
 *     una secondaria dichiarata, controllo che invece getMultiTableColumns fa;</li>
 * <li>R5: assunzione black box fallace. La documentazione non dice cosa succede se le colonne
 *     dell'utente non sono quante i template, e il codice gestisce il caso nel metodo ereditato
 *     MappingInfo.createColumns (con adapt = true le colonne in piu' vengono scartate): l'oracolo
 *     diventa di sola robustezza. Il caso era stato classificato come difetto, poi ritirato.</li>
 * </ul>
 *
 * <p>Descrizione della suite black box di partenza:
 *
 * Test di unita' black box di VersionMappingInfo.getColumns(Version, Column[], boolean).
 *
 * Gli output attesi vengono solo dalle fonti indicate in ogni test:
 * S7 = Jakarta Persistence 3.2, cap. 2, Entity Versions; S8 = cap. 11, Version Annotation e
 * Column Annotation; M4 = manuale OpenJPA, Surrogate Version Mapping; M5 = Mapping Defaults
 * (DefaultMissingInfo, strategia none); M6 = Mapping Tool (buildSchema, validate); J9 = Javadoc di
 * getColumns; J10 = Javadoc di MappingInfo (colonne date dall'utente, createColumns e adapt);
 * J11 = Javadoc dei getter di Column e Table.
 *
 * Stato comune: la versione appartiene alla classe Ordine, con tabella primaria ORDINE e tabella
 * secondaria dichiarata ORDINE_DETTAGLIO; nello schema c'e' anche ALTRA, che la classe non
 * dichiara. DefaultMissingInfo vale true e l'utente non ha dato colonne. Il template e' VERSN,
 * INTEGER, tipo Java int, senza tabella (quindi sulla primaria, M4).
 *
 * Isolamento: schema, tabelle, colonne, template e colonne dell'utente sono oggetti reali, perche'
 * contengono solo dati. Version, ClassMapping, ClassMappingInfo, MappingRepository,
 * MappingDefaults, DBDictionary e Log sono mock stretti: ogni chiamata senza stub lancia
 * {@link ChiamataNonPrevista}. Gli stub sono coerenti con il codice di quei collaboratori; i
 * campi pubblici del mock di DBDictionary hanno i valori di default della classe reale.
 */
class VersionMappingInfoGetColumnsMutationTest {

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
     * B1. Stato: ORDINE senza VERSN. Input: template VERSN, adapt = true. Output: una colonna VERSN
     * sulla tabella ORDINE, tipo INTEGER e tipo Java int, aggiunta alla tabella.
     * Fonti: J9, J10 (con adapt si puo' modificare lo schema), M4 (tabella di default la primaria).
     */
    @Test
    @DisplayName("B1 - colonna di default creata sulla tabella primaria")
    void b1ColonnaCreataSullaPrimaria() {
        Column[] colonne = info.getColumns(versione, new Column[] { templateVersn() }, true);

        assertEquals(1, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "VERSN", ORDINE),
            () -> assertEquals(Types.INTEGER, colonne[0].getType(), "tipo SQL del template"),
            () -> assertEquals(JavaTypes.INT, colonne[0].getJavaType(), "tipo Java del template"));
    }

    /**
     * B2. Stato: ORDINE ha gia' VERSN INTEGER. Input: template VERSN, adapt = false. Output: la
     * colonna esistente; tabelle invariate. Fonti: J10 (le colonne si recuperano o si creano),
     * M6 (validate: nessuna tabella cambia).
     */
    @Test
    @DisplayName("B2 - colonna gia' presente con lo stesso tipo, senza adattare")
    void b2ColonnaEsistenteStessoTipo() {
        Column esistente = colonnaNelloSchema(ordine, "VERSN", Types.INTEGER);
        Map<String, List<String>> prima = fotografia();

        Column[] colonne = info.getColumns(versione, new Column[] { templateVersn() }, false);

        assertAll(
            () -> assertEquals(1, colonne.length, "una colonna per template"),
            () -> assertSame(esistente, colonne[0], "restituita la colonna esistente"),
            () -> assertEquals(prima, fotografia(), "le tabelle devono restare invariate"));
    }

    /**
     * B3. Stato: ORDINE senza VERSN. Input: template VERSN, adapt = false. Output: eccezione;
     * tabelle invariate. Fonti: M6 (validate: nessuna tabella cambia e un mapping che non
     * corrisponde allo schema lancia un'eccezione), J10.
     */
    @Test
    @DisplayName("B3 - colonna assente senza poter adattare lo schema")
    void b3ColonnaAssenteSenzaAdattare() {
        verificaEccezione(() -> info.getColumns(versione, new Column[] { templateVersn() }, false));
    }

    /**
     * B4. Stato: ORDINE ha VERSN TIMESTAMP (della strategia timestamp). Input: template VERSN
     * INTEGER, adapt = true. Output: la colonna VERSN di ORDINE, ora di tipo INTEGER.
     * Fonti: M6 (buildSchema adegua lo schema ai mapping), J10.
     */
    @Test
    @DisplayName("B4 - colonna di tipo diverso adattata al template")
    void b4ColonnaTipoDiversoAdattata() {
        Column esistente = colonnaNelloSchema(ordine, "VERSN", Types.TIMESTAMP);

        Column[] colonne = info.getColumns(versione, new Column[] { templateVersn() }, true);

        assertAll(
            () -> assertEquals(1, colonne.length, "una colonna per template"),
            () -> assertSame(esistente, colonne[0], "la colonna di ORDINE"),
            () -> assertEquals(Types.INTEGER, esistente.getType(), "tipo adeguato al template"));
    }

    /**
     * B5. Stato: come B4. Input: template VERSN INTEGER, adapt = false. Output: eccezione; tabelle
     * invariate. Fonti: M6 (validate).
     */
    @Test
    @DisplayName("B5 - colonna di tipo diverso senza poter adattare")
    void b5ColonnaTipoDiversoSenzaAdattare() {
        colonnaNelloSchema(ordine, "VERSN", Types.TIMESTAMP);

        verificaEccezione(() -> info.getColumns(versione, new Column[] { templateVersn() }, false));
    }

    /**
     * B6. Stato: colonna dell'utente OPTLOCK, nullable = false. Input: template VERSN,
     * adapt = true. Output: colonna OPTLOCK NOT NULL su ORDINE; VERSN non viene creata.
     * Fonti: S8 (esempio OPTLOCK, nullable), M4 (proprieta' di @Column), J10.
     */
    @Test
    @DisplayName("B6 - nome e nullable dati dall'utente")
    void b6ColonnaDellUtente() {
        info.setColumns(List.of(colonnaUtente("OPTLOCK", null, Boolean.TRUE)));

        Column[] colonne = info.getColumns(versione, new Column[] { templateVersn() }, true);

        assertEquals(1, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "OPTLOCK", ORDINE),
            () -> assertTrue(colonne[0].isNotNull(), "nullable = false: colonna NOT NULL"),
            () -> assertNull(ordine.getColumn("VERSN"), "VERSN non deve essere creata"));
    }

    /**
     * B7. Input: due template V1 e V2, adapt = true. Output: due colonne V1 e V2 nello stesso
     * ordine, entrambe su ORDINE. Fonti: M4 (piu' colonne di versione), J9.
     */
    @Test
    @DisplayName("B7 - due template sulla tabella primaria")
    void b7DueTemplateSullaPrimaria() {
        Column[] colonne = info.getColumns(versione,
            new Column[] { template("V1", null), template("V2", null) }, true);

        assertEquals(2, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "V1", ORDINE),
            () -> verificaColonna(colonne[1], "V2", ORDINE));
    }

    /**
     * B8. Input: tre template su tabelle alternate, V su ORDINE, V su ORDINE_DETTAGLIO e W su
     * ORDINE, adapt = true. Output: tre colonne nell'ordine, ognuna sulla sua tabella; le due V
     * sono colonne distinte. Fonti: M4 (colonne di versione su primaria e secondarie), J9.
     */
    @Test
    @DisplayName("B8 - template su tabelle alternate, con lo stesso nome su tabelle distinte")
    @Tag("known-failures") // difetto D8
    void b8TemplateSuTabelleAlternate() {
        Column[] colonne = info.getColumns(versione, new Column[] {
            template("V", ORDINE), template("V", DETTAGLIO), template("W", ORDINE) }, true);

        assertEquals(3, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "V", ORDINE),
            () -> verificaColonna(colonne[1], "V", DETTAGLIO),
            () -> verificaColonna(colonne[2], "W", ORDINE),
            () -> assertNotSame(colonne[0], colonne[1], "le due V sono colonne distinte"));
    }

    /**
     * B9. Stato: colonna dell'utente VERSN con table = ORDINE_DETTAGLIO, dichiarata. Input:
     * template VERSN senza tabella, adapt = true. Output: colonna VERSN su ORDINE_DETTAGLIO;
     * ORDINE invariata. Fonti: M4 (proprieta' table), J10.
     */
    @Test
    @DisplayName("B9 - tabella secondaria data dall'utente")
    @Tag("known-failures") // difetto D9
    void b9TabellaDellUtente() {
        info.setColumns(List.of(colonnaUtente("VERSN", DETTAGLIO, null)));

        Column[] colonne = info.getColumns(versione, new Column[] { templateVersn() }, true);

        assertEquals(1, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "VERSN", DETTAGLIO),
            () -> assertEquals(0, ordine.getColumns().length, "ORDINE deve restare invariata"));
    }

    /**
     * B10. Input: array di template vuoto (strategia none), adapt = true. Output: array vuoto;
     * tabelle invariate. Fonti: J9, M5 (strategia none).
     */
    @Test
    @DisplayName("B10 - nessun template")
    void b10NessunTemplate() {
        Map<String, List<String>> prima = fotografia();

        Column[] colonne = info.getColumns(versione, new Column[0], true);

        assertAll(
            () -> assertNotNull(colonne, "array restituito"),
            () -> assertEquals(0, colonne.length, "nessuna colonna"),
            () -> assertEquals(prima, fotografia(), "le tabelle devono restare invariate"));
    }

    /**
     * B11. Stato: DefaultMissingInfo = false, VERSN gia' nello schema, nessuna colonna
     * dell'utente. Input: template VERSN, adapt = false. Output: eccezione, perche' a runtime
     * servono mapping espliciti; tabelle invariate. Fonti: M5 (DefaultMissingInfo).
     */
    @Test
    @DisplayName("B11 - DefaultMissingInfo false senza mapping espliciti")
    void b11SenzaMappingEspliciti() {
        defaultMissingInfo = false;
        colonnaNelloSchema(ordine, "VERSN", Types.INTEGER);

        verificaEccezione(() -> info.getColumns(versione, new Column[] { templateVersn() }, false));
    }

    // ---------------------------------------------------------------------------------------
    // Test aggiunti dopo il mutation testing (PIT)
    // ---------------------------------------------------------------------------------------

    /**
     * W1. Mutanti: riga 59 (spansMultipleTables negato) e riga 60 (restituito null). Input: due
     * template, V1 senza tabella e V2 su ORDINE_DETTAGLIO, adapt = true. Output: due colonne
     * nell'ordine dei template, V1 su ORDINE e V2 su ORDINE_DETTAGLIO. A differenza di B8 le tabelle non
     * sono alternate, quindi il difetto D8 non si manifesta. Fonti: M4 (colonne di versione su primaria e
     * secondarie), J9.
     */
    @Test
    @DisplayName("W1 - un template sulla primaria e uno sulla secondaria")
    void w1TemplateSuDueTabelle() {
        Column[] colonne = info.getColumns(versione,
            new Column[] { template("V1", null), template("V2", DETTAGLIO) }, true);

        assertEquals(2, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "V1", ORDINE),
            () -> verificaColonna(colonne[1], "V2", DETTAGLIO));
    }

    /**
     * W2. Mutanti: riga 165 (cols == null negato) e riga 168 (restituito null), in getSingleTable.
     * Input: un solo template, VERSN su ORDINE_DETTAGLIO, secondaria dichiarata, adapt = true. Output:
     * colonna VERSN su ORDINE_DETTAGLIO; ORDINE invariata. Fonti: M4 (proprieta' table), J9.
     */
    @Test
    @DisplayName("W2 - un solo template, sulla secondaria dichiarata")
    void w2TemplateSullaSecondaria() {
        Column[] colonne = info.getColumns(versione, new Column[] { template("VERSN", DETTAGLIO) }, true);

        assertEquals(1, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "VERSN", DETTAGLIO),
            () -> assertEquals(0, ordine.getColumns().length, "ORDINE deve restare invariata"));
    }

    /**
     * W3. Mutante: riga 63 (populateColumns rimosso). Stato: VersionColumnName = OPTLOCK nei default
     * di mapping. Input: template VERSN, adapt = true. Output: colonna OPTLOCK su ORDINE; VERSN non
     * viene creata. Fonti: M5 (VersionColumnName: nome di default delle colonne di versione), Javadoc di
     * MappingDefaults.populateColumns (il nome generico del template puo' essere sostituito).
     */
    @Test
    @DisplayName("W3 - nome di default configurato con VersionColumnName")
    void w3NomeDiDefaultConfigurato() {
        nomeColonnaVersione = "OPTLOCK";

        Column[] colonne = info.getColumns(versione, new Column[] { templateVersn() }, true);

        assertEquals(1, colonne.length, "una colonna per template");
        assertAll(
            () -> verificaColonna(colonne[0], "OPTLOCK", ORDINE),
            () -> assertNull(ordine.getColumn("VERSN"), "VERSN non deve essere creata"));
    }

    // ---------------------------------------------------------------------------------------
    // Test di robustezza: un'eccezione qualsiasi e tabelle invariate
    // ---------------------------------------------------------------------------------------

    /** R1. version = null. */
    @Test
    @DisplayName("R1 - version null")
    void r1VersioneNull() {
        verificaEccezione(() -> info.getColumns(null, new Column[] { templateVersn() }, true));
    }

    /** R2. templates = null. */
    @Test
    @DisplayName("R2 - templates null")
    void r2TemplateNull() {
        verificaEccezione(() -> info.getColumns(versione, null, true));
    }

    /** R3. templates con un elemento null. */
    @Test
    @DisplayName("R3 - templates con un elemento null")
    void r3TemplateConElementoNull() {
        verificaEccezione(() -> info.getColumns(versione, new Column[] { templateVersn(), null }, true));
    }

    /** R4. Template su ALTRA, tabella dello schema che la classe non dichiara. */
    @Test
    @DisplayName("R4 - template su una tabella non dichiarata")
    @Tag("known-failures") // difetto D10
    void r4TemplateSuTabellaNonDichiarata() {
        verificaEccezione(() -> info.getColumns(versione, new Column[] { template("VERSN", ALTRA) }, true));
    }

    /**
     * R5. Due colonne dell'utente per un solo template. Correzione white box: la documentazione non
     * dice cosa succede se le colonne dell'utente non sono quante i template, e il codice gestisce
     * il caso (MappingInfo.createColumns, adapt = true). Oracolo di sola robustezza (vedi
     * verificaColonnePerTemplate).
     */
    @Test
    @DisplayName("R5 - piu' colonne dell'utente che template")
    void r5PiuColonneDelleUtenteCheTemplate() {
        info.setColumns(List.of(colonnaUtente("V1", null, null), colonnaUtente("V2", null, null)));

        verificaColonnePerTemplate(1, () -> info.getColumns(versione, new Column[] { templateVersn() }, true));
    }

    // ---------------------------------------------------------------------------------------
    // Input, stato e osservazione
    // ---------------------------------------------------------------------------------------

    private static Column templateVersn() {
        return template("VERSN", null);
    }

    /** Template come lo produce una strategia di versione numerica: INTEGER, tipo Java int. */
    private static Column template(String nome, String tabella) {
        Column col = new Column();
        col.setIdentifier(DBIdentifier.newColumn(nome));
        col.setType(Types.INTEGER);
        col.setJavaType(JavaTypes.INT);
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
     * Oracolo di sola robustezza per un numero di colonne dell'utente diverso da quello dei
     * template, caso che la documentazione non definisce: nessuna eccezione, una colonna per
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
     * VersionColumnName non impostato i nomi dei template restano quelli della strategia, altrimenti
     * ogni colonna prende quel nome (qui c'e' al piu' una colonna per tabella); se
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
