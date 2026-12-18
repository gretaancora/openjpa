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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.RETURNS_SMART_NULLS;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.sql.Types;
import java.util.Arrays;
import java.util.List;

import org.apache.openjpa.jdbc.conf.JDBCConfiguration;
import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.ColumnIO;
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.SchemaGroup;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.jdbc.sql.DBDictionary;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.meta.JavaTypes;
import org.apache.openjpa.util.UserException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;

/**
 * Test black-box di {@link VersionMappingInfo#getMultiTableColumns(Version, Column[], boolean)}.
 *
 * <p>I casi vengono dalle classi di equivalenza del progetto. I risultati attesi vengono solo da javadoc e manuale
 * di OpenJPA e dal contratto di {@link MappingInfo#createColumns}, il metodo ereditato che unisce template e colonne
 * dell'utente, mai dal codice di VersionMappingInfo. L'unione di template e colonne dell'utente e' gia' verificata in
 * VersionMappingInfoGetColumnsTest: qui contano la distribuzione tra le tabelle e le tabelle non valide.</p>
 *
 * <p>Classe, repository, configurazione e default di mapping sono mock. Tabelle, schemi, colonne, {@link Version},
 * {@link ClassMappingInfo} e {@link DBDictionary} sono reali, perche' contengono dati o regole sui tipi che un mock
 * dovrebbe inventare. Gli stub sono comuni a tutti i test: per questo la strictness e' LENIENT.</p>
 *
 * <p>La configurazione non inventa comportamenti: risponde solo alle chiamate stubbate e per le altre restituisce
 * null oppure un segnaposto che, appena usato, ferma il test indicando la chiamata mancante. LENIENT non rende i
 * mock piu' generici: evita solo di pretendere che il metodo usi ogni stub, cosa che in black-box non si sa.
 * {@code ambienteImpostato} controlla l'ambiente prima di ogni test.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class VersionMappingInfoGetMultiTableColumnsTest {

    private static final String NON_INDICATA = null;

    private final VersionMappingInfo info = new VersionMappingInfo();
    private final ClassMappingInfo infoClasse = new ClassMappingInfo();

    private Table primaria;
    private Table secondaria;
    private Table secondaria2;
    private ClassMapping classe;
    private MappingDefaults defaults;
    private Version version;

    /** Classe descritta dal mapping mock. */
    private static class Author {
    }

    /**
     * Risposta della configurazione alle chiamate non stubbate: null per stringhe e array, e per gli altri oggetti un
     * segnaposto di Mockito che, appena usato, ferma il test indicando la chiamata mancante. Sostituisce
     * RETURNS_DEEP_STUBS, che inventava un comportamento per qualsiasi catena di chiamate.
     */
    private static final Answer<Object> NON_PREVISTA = i -> {
        Class<?> tipo = i.getMethod().getReturnType();
        return tipo == String.class || tipo.isArray() ? null : RETURNS_SMART_NULLS.answer(i);
    };

    @BeforeEach
    void setUp() {
        SchemaGroup gruppo = new SchemaGroup();
        Schema schema = gruppo.addSchema(DBIdentifier.newSchema("SCH"));
        primaria = schema.addTable(DBIdentifier.newTable("PRIMARIA"));
        secondaria = schema.addTable(DBIdentifier.newTable("SECONDARIA"));
        secondaria2 = schema.addTable(DBIdentifier.newTable("SECONDARIA_2"));
        schema.addTable(DBIdentifier.newTable("ESTRANEA"));
        infoClasse.addSecondaryTable(DBIdentifier.newTable("SECONDARIA"));
        infoClasse.addSecondaryTable(DBIdentifier.newTable("SECONDARIA_2"));

        JDBCConfiguration conf = mock(JDBCConfiguration.class, NON_PREVISTA);
        when(conf.getLog(anyString())).thenReturn(mock(Log.class));
        when(conf.getSchema()).thenReturn(null);
        when(conf.getSchemasList()).thenReturn(new String[0]);

        defaults = mock(MappingDefaults.class);

        MappingRepository repos = mock(MappingRepository.class, RETURNS_SMART_NULLS);
        when(repos.getConfiguration()).thenReturn(conf);
        when(repos.getDBDictionary()).thenReturn(new DBDictionary());
        when(repos.getMappingDefaults()).thenReturn(defaults);
        when(repos.getSchemaGroup()).thenReturn(gruppo);
        when(repos.getLog()).thenReturn(mock(Log.class));
        when(repos.newMappingInfo(any(Version.class))).thenReturn(info);

        classe = mock(ClassMapping.class, RETURNS_SMART_NULLS);
        doReturn(Author.class).when(classe).getDescribedType();
        when(classe.getTypeAlias()).thenReturn("Author");
        when(classe.getMappingRepository()).thenReturn(repos);
        when(classe.getRepository()).thenReturn(repos);
        when(classe.getMappingInfo()).thenReturn(infoClasse);
        when(classe.getTable()).thenReturn(primaria);

        version = new Version(classe);
        when(classe.getVersion()).thenReturn(version);
        ambienteImpostato();
    }

    /** Controlla che l'ambiente sia quello voluto, cosi' un errore del setup non viene scambiato per un difetto. */
    private void ambienteImpostato() {
        assertAll("ambiente",
                () -> assertSame(version, version.getClassMapping().getVersion(), "versione coerente con la sua classe"),
                () -> assertSame(info, version.getMappingInfo(), "informazioni sotto test associate alla versione"),
                () -> assertSame(primaria, version.getClassMapping().getTable(), "tabella primaria della classe"),
                () -> assertEquals(List.of("SECONDARIA", "SECONDARIA_2"),
                        Arrays.stream(infoClasse.getSecondaryTableIdentifiers()).map(DBIdentifier::getName).toList(),
                        "tabelle secondarie dichiarate"));
    }

    // ---------------------------------------------------------------- distribuzione tra le tabelle

    /** L'esempio del manuale (Version Mapping): quattro colonne su una primaria e due secondarie. */
    @Test
    @DisplayName("T01 nominale: ogni colonna nella tabella indicata")
    void t01_nominale() {
        Column[] colonne = chiama(true,
                colonna("V01", NON_INDICATA, JavaTypes.INT),
                colonna("V11", "SECONDARIA", JavaTypes.INT),
                colonna("V12", "SECONDARIA", JavaTypes.INT),
                colonna("V21", "SECONDARIA_2", JavaTypes.INT));

        assertEquals(4, colonne.length, "colonne restituite");
        assertAll(
                () -> assertNellaTabella(primaria, "V01", colonne[0]),
                () -> assertNellaTabella(secondaria, "V11", colonne[1]),
                () -> assertNellaTabella(secondaria, "V12", colonne[2]),
                () -> assertNellaTabella(secondaria2, "V21", colonne[3]));
    }

    /**
     * MultiColumnVersionStrategy usa lo stesso indice per le colonne dichiarate dall'utente e per quelle della
     * versione: il risultato deve quindi seguire l'ordine dei template, non quello delle tabelle.
     */
    @Test
    @Disabled("Difetto: le colonne sono raggruppate per tabella, la strategia le usa nell'ordine dichiarato")
    @DisplayName("T02 tabelle alternate e tipi diversi: risultato nell'ordine dei template")
    void t02_tabelleAlternate() {
        Column[] colonne = chiama(true,
                colonna("V01", "PRIMARIA", JavaTypes.INT),
                colonna("V11", "SECONDARIA", JavaTypes.LONG),
                colonna("V02", "PRIMARIA", JavaTypes.SHORT));

        assertEquals(List.of("V01", "V11", "V02"),
                Arrays.stream(colonne).map(colonna -> colonna.getIdentifier().getName()).toList(), "ordine");
        assertEquals(List.of(JavaTypes.INT, JavaTypes.LONG, JavaTypes.SHORT),
                Arrays.stream(colonne).map(Column::getJavaType).toList(), "tipi Java");
    }

    @Test
    @DisplayName("T03 stesso nome di colonna su due tabelle: due colonne distinte")
    void t03_stessoNomeSuTabelleDiverse() {
        Column[] colonne = chiama(true,
                colonna("VERSN", "PRIMARIA", JavaTypes.INT),
                colonna("VERSN", "SECONDARIA", JavaTypes.LONG));

        assertEquals(2, colonne.length, "colonne restituite");
        assertAll(
                () -> assertNellaTabella(primaria, "VERSN", colonne[0]),
                () -> assertNellaTabella(secondaria, "VERSN", colonne[1]),
                () -> assertEquals(JavaTypes.INT, colonne[0].getJavaType(), "tipo Java nella primaria"),
                () -> assertEquals(JavaTypes.LONG, colonne[1].getJavaType(), "tipo Java nella secondaria"));
    }

    /** Senza table le annotazioni producono un nome vuoto e l'XML un nome NULL: valgono entrambi la primaria. */
    @ParameterizedTest(name = "tabella della prima colonna = {0}")
    @NullSource
    @ValueSource(strings = { "", "PRIMARIA" })
    @DisplayName("T04 i tre modi di indicare la tabella primaria")
    void t04_modiDiIndicareLaPrimaria(String tabella) {
        Column[] colonne = chiama(true,
                colonna("V01", tabella, JavaTypes.INT),
                colonna("V11", "SECONDARIA", JavaTypes.INT));

        assertEquals(2, colonne.length, "colonne restituite");
        assertAll(
                () -> assertNellaTabella(primaria, "V01", colonne[0]),
                () -> assertNellaTabella(secondaria, "V11", colonne[1]));
    }

    @ParameterizedTest(name = "{0}")
    @ValueSource(strings = { "PRIMARIA", "SECONDARIA" })
    @DisplayName("T05 piu' tabelle dichiarate, template su una sola: le altre restano vuote")
    void t05_templateSuUnaSolaTabella(String tabella) {
        Column[] colonne = chiama(true,
                colonna("V01", tabella, JavaTypes.INT),
                colonna("V02", tabella, JavaTypes.INT));

        Table usata = "PRIMARIA".equals(tabella) ? primaria : secondaria;
        Table altra = usata == primaria ? secondaria : primaria;
        assertEquals(2, colonne.length, "colonne restituite");
        assertAll(
                () -> assertNellaTabella(usata, "V01", colonne[0]),
                () -> assertNellaTabella(usata, "V02", colonne[1]),
                () -> assertEquals(0, altra.getColumns().length, "colonne dell'altra tabella"));
    }

    // ---------------------------------------------------------------- tabelle non valide
    // Messaggio bad-version-column-table: la tabella deve essere la primaria o una secondaria della classe.

    @Test
    @DisplayName("T06 tabella esistente ma non dichiarata dalla classe: rifiutato")
    void t06_tabellaNonDichiarata() {
        assertRifiutato(true,
                colonna("V01", "PRIMARIA", JavaTypes.INT),
                colonna("V11", "ESTRANEA", JavaTypes.INT));
    }

    @Test
    @DisplayName("T07 classe senza tabelle secondarie: rifiutato")
    void t07_nessunaSecondaria() {
        when(classe.getMappingInfo()).thenReturn(new ClassMappingInfo());

        assertRifiutato(true,
                colonna("V01", "PRIMARIA", JavaTypes.INT),
                colonna("V11", "SECONDARIA", JavaTypes.INT));
    }

    @Test
    @DisplayName("T08 tabella dichiarata ma assente dallo schema, adapt non attivo: rifiutato")
    void t08_tabellaAssenteDalloSchema() {
        infoClasse.addSecondaryTable(DBIdentifier.newTable("ASSENTE"));
        esistente(primaria, "V01", Types.INTEGER);

        assertRifiutato(false,
                colonna("V01", "PRIMARIA", JavaTypes.INT),
                colonna("V11", "ASSENTE", JavaTypes.INT));
    }

    @Test
    @Disabled("Difetto minore: NullPointerException, mentre getColumns segnala che la classe non e' mappata")
    @DisplayName("T09 classe senza tabella primaria: rifiutato")
    void t09_senzaTabellaPrimaria() {
        when(classe.getTable()).thenReturn(null);

        assertRifiutato(true,
                colonna("V01", NON_INDICATA, JavaTypes.INT),
                colonna("V11", "SECONDARIA", JavaTypes.INT));
    }

    // ---------------------------------------------------------------- adapt

    @Test
    @DisplayName("T10 adapt non attivo, colonne presenti: restituite quelle esistenti")
    void t10_senzaAdaptColonnePresenti() {
        Column nellaPrimaria = esistente(primaria, "V01", Types.INTEGER);
        Column nellaSecondaria = esistente(secondaria, "V11", Types.INTEGER);

        Column[] colonne = chiama(false,
                colonna("V01", "PRIMARIA", JavaTypes.INT),
                colonna("V11", "SECONDARIA", JavaTypes.INT));

        assertEquals(2, colonne.length, "colonne restituite");
        assertSame(nellaPrimaria, colonne[0]);
        assertSame(nellaSecondaria, colonne[1]);
    }

    @Test
    @DisplayName("T11 adapt non attivo, colonna assente dalla secondaria: rifiutato, schema invariato")
    void t11_senzaAdaptColonnaAssente() {
        esistente(primaria, "V01", Types.INTEGER);

        assertRifiutato(false,
                colonna("V01", "PRIMARIA", JavaTypes.INT),
                colonna("V11", "SECONDARIA", JavaTypes.INT));
        assertEquals(0, secondaria.getColumns().length, "colonne della secondaria");
    }

    // ---------------------------------------------------------------- dettagli dell'utente e default

    @Test
    @DisplayName("T12 not null indicato dall'utente sulla colonna della secondaria: applicato solo a quella")
    void t12_notNullSullaSecondaria() {
        Column v11 = colonna("V11", "SECONDARIA", JavaTypes.INT);
        v11.setNotNull(true);

        Column[] colonne = chiama(true, colonna("V01", "PRIMARIA", JavaTypes.INT), v11);

        assertEquals(2, colonne.length, "colonne restituite");
        assertAll(
                () -> assertFalse(colonne[0].isNotNull(), "not null nella primaria"),
                () -> assertTrue(colonne[1].isNotNull(), "not null nella secondaria"));
    }

    @Test
    @DisplayName("T13 not null sulla colonna della primaria, tabella esplicita: applicato solo a quella")
    void t13_notNullSullaPrimaria() {
        verificaNotNullSullaPrimaria("PRIMARIA");
    }

    /** Nell'esempio del manuale la colonna della primaria e' dichiarata proprio senza tabella. */
    @ParameterizedTest(name = "tabella della colonna = {0}")
    @NullAndEmptySource
    @Disabled("Difetto: senza table, i dettagli indicati dall'utente per la colonna della primaria vanno persi")
    @DisplayName("T13b not null sulla colonna della primaria, tabella non indicata: applicato solo a quella")
    void t13b_notNullSullaPrimariaNonIndicata(String tabella) {
        verificaNotNullSullaPrimaria(tabella);
    }

    private void verificaNotNullSullaPrimaria(String tabella) {
        Column v01 = colonna("V01", tabella, JavaTypes.INT);
        v01.setNotNull(true);

        Column[] colonne = chiama(true, v01, colonna("V11", "SECONDARIA", JavaTypes.INT));

        assertEquals(2, colonne.length, "colonne restituite");
        assertAll(
                () -> assertTrue(colonne[0].isNotNull(), "not null nella primaria"),
                () -> assertFalse(colonne[1].isNotNull(), "not null nella secondaria"));
    }

    /**
     * Dopo la chiamata ColumnVersionStrategy copia getColumnIO nella versione e lo interroga con l'indice di ogni
     * colonna: deve quindi descriverle tutte. Una colonna not null non accetta valori nulli in inserimento.
     */
    @Test
    @Disabled("Difetto: ColumnIO descrive solo l'ultima tabella, le informazioni sulle altre vanno perse")
    @DisplayName("T14 ColumnIO: conserva le informazioni delle colonne di tutte le tabelle")
    void t14_columnIO() {
        Column v01 = colonna("V01", "PRIMARIA", JavaTypes.INT);
        v01.setNotNull(true);

        chiama(true, v01, colonna("V11", "SECONDARIA", JavaTypes.INT));

        ColumnIO io = info.getColumnIO();
        assertNotNull(io, "ColumnIO dopo la chiamata");
        assertAll(
                () -> assertFalse(io.isInsertable(0, true), "la prima colonna accetta null"),
                () -> assertTrue(io.isInsertable(1, true), "la seconda colonna accetta null"));
    }

    /** Simmetrico di T14: qui la colonna con il vincolo sta nell'ultima tabella. */
    @Test
    @Disabled("Difetto: ColumnIO numera le colonne per tabella, il vincolo finisce sulla colonna sbagliata")
    @DisplayName("T14b ColumnIO: il vincolo dell'ultima tabella resta sulla sua colonna")
    void t14b_columnIOUltimaTabella() {
        Column v11 = colonna("V11", "SECONDARIA", JavaTypes.INT);
        v11.setNotNull(true);

        chiama(true, colonna("V01", "PRIMARIA", JavaTypes.INT), v11);

        ColumnIO io = info.getColumnIO();
        assertNotNull(io, "ColumnIO dopo la chiamata");
        assertAll(
                () -> assertTrue(io.isInsertable(0, true), "la prima colonna accetta null"),
                () -> assertFalse(io.isInsertable(1, true), "la seconda colonna accetta null"));
    }

    /**
     * Manuale (Surrogate Version Mapping): updatable di VersionColumn ha lo stesso significato di Column.updatable.
     * A ogni aggiornamento ColumnVersionStrategy interroga isUpdatable con l'indice della colonna.
     */
    @ParameterizedTest(name = "colonna non aggiornabile = {0}")
    @ValueSource(strings = { "V01", "V11" })
    @Disabled("Difetto: come T14 e T14b, il limite di V01 si perde e quello di V11 finisce su V01")
    @DisplayName("T14c ColumnIO: updatable=false resta sulla sua colonna")
    void t14c_columnIONonAggiornabile(String bloccata) {
        Column v01 = colonna("V01", "PRIMARIA", JavaTypes.INT);
        Column v11 = colonna("V11", "SECONDARIA", JavaTypes.INT);
        ("V01".equals(bloccata) ? v01 : v11).setFlag(Column.FLAG_UNUPDATABLE, true);

        chiama(true, v01, v11);

        ColumnIO io = info.getColumnIO();
        assertNotNull(io, "ColumnIO dopo la chiamata");
        assertAll(
                () -> assertEquals(!"V01".equals(bloccata), io.isUpdatable(0, false), "V01 aggiornabile"),
                () -> assertEquals(!"V11".equals(bloccata), io.isUpdatable(1, false), "V11 aggiornabile"));
    }

    /** MappingDefaults.populateColumns riceve la tabella: i default possono dipendere da quella. */
    @Test
    @DisplayName("T15 default di mapping: applicati con la tabella di ogni colonna")
    void t15_defaultDiMapping() {
        doAnswer(i -> {
            Table tabella = i.getArgument(1, Table.class);
            for (Column template : i.getArgument(2, Column[].class)) {
                template.setIdentifier(DBIdentifier.newColumn("VERS_" + tabella.getIdentifier().getName()));
            }
            return null;
        }).when(defaults).populateColumns(any(Version.class), any(), any());
        Column[] templates = {
                colonna("V01", "PRIMARIA", JavaTypes.INT), colonna("V11", "SECONDARIA", JavaTypes.INT) };

        Column[] colonne = info.getMultiTableColumns(version, templates, true);

        assertEquals(2, colonne.length, "colonne restituite");
        assertAll(
                () -> assertNellaTabella(primaria, "VERS_PRIMARIA", colonne[0]),
                () -> assertNellaTabella(secondaria, "VERS_SECONDARIA", colonne[1]));
    }

    // ---------------------------------------------------------------- chiamata del metodo

    /**
     * Come ColumnVersionStrategy con piu' colonne: registra quelle dell'utente e ne copia nome, tabella e tipo Java
     * nei template. Il not null non viene copiato: arriva solo dalle colonne dell'utente.
     */
    private Column[] chiama(boolean adapt, Column... utente) {
        info.setColumns(List.of(utente));
        Column[] templates = new Column[utente.length];
        for (int i = 0; i < utente.length; i++) {
            templates[i] = new Column();
            templates[i].setIdentifier(utente[i].getIdentifier());
            templates[i].setTableIdentifier(utente[i].getTableIdentifier());
            templates[i].setJavaType(utente[i].getJavaType());
        }
        return info.getMultiTableColumns(version, templates, adapt);
    }

    /** Colonna dichiarata dall'utente; una tabella null significa non indicata. */
    private static Column colonna(String nome, String tabella, int tipoJava) {
        Column colonna = new Column();
        colonna.setIdentifier(DBIdentifier.newColumn(nome));
        colonna.setTableIdentifier(DBIdentifier.newTable(tabella));
        colonna.setJavaType(tipoJava);
        return colonna;
    }

    private static Column esistente(Table tabella, String nome, int tipoSql) {
        Column colonna = tabella.addColumn(DBIdentifier.newColumn(nome));
        colonna.setType(tipoSql);
        return colonna;
    }

    // ---------------------------------------------------------------- verifiche

    private static void assertNellaTabella(Table tabella, String nome, Column colonna) {
        assertNotNull(colonna, "colonna " + nome);
        assertAll(
                () -> assertEquals(nome, colonna.getIdentifier().getName(), "nome della colonna"),
                () -> assertSame(tabella, colonna.getTable(), () -> "tabella della colonna " + nome + ": "
                        + colonna.getTableIdentifier()),
                () -> assertSame(colonna, tabella.getColumn(DBIdentifier.newColumn(nome)),
                        () -> "colonna registrata nella tabella; presenti: " + Arrays.toString(tabella.getColumnNames())));
    }

    /** UserException e' il tipo comune agli errori dovuti alle dichiarazioni dell'utente; include MetaDataException. */
    private void assertRifiutato(boolean adapt, Column... utente) {
        assertThrows(UserException.class, () -> chiama(adapt, utente));
    }
}