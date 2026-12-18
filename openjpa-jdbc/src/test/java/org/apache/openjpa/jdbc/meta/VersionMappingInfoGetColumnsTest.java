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
import static org.junit.jupiter.api.Assertions.assertNull;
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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import org.apache.openjpa.jdbc.conf.JDBCConfiguration;
import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.SchemaGroup;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.jdbc.sql.DBDictionary;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.meta.JavaTypes;
import org.apache.openjpa.util.MetaDataException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;

/**
 * Test black-box di {@link VersionMappingInfo#getColumns(Version, Column[], boolean)}.
 *
 * <p>I casi vengono dalle classi di equivalenza del progetto. I risultati attesi vengono solo da javadoc e manuale
 * di OpenJPA e dal contratto di {@link MappingInfo#createColumns}, il metodo ereditato che unisce template e colonne
 * dell'utente, mai dal codice di VersionMappingInfo.</p>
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
class VersionMappingInfoGetColumnsTest {

    private static final String VERSN = "VERSN";
    private static final String NON_INDICATA = null;

    private final VersionMappingInfo info = new VersionMappingInfo();
    private final ClassMappingInfo infoClasse = new ClassMappingInfo();

    private Table primaria;
    private Table secondaria;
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
        infoClasse.addSecondaryTable(DBIdentifier.newTable("SECONDARIA"));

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
                () -> assertEquals(List.of("SECONDARIA"), Arrays.stream(infoClasse.getSecondaryTableIdentifiers())
                        .map(DBIdentifier::getName).toList(), "tabelle secondarie dichiarate"));
    }

    // ---------------------------------------------------------------- adapt e stato della tabella

    static Stream<Arguments> tipi() {
        return Stream.of(
                Arguments.of("int", JavaTypes.INT, Types.INTEGER),
                Arguments.of("Long", JavaTypes.LONG_OBJ, Types.BIGINT),
                Arguments.of("LocalDateTime", JavaTypes.LOCAL_DATETIME, Types.TIMESTAMP));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("tipi")
    @DisplayName("T01 nominale: adapt attivo, colonna assente: creata nella tabella primaria")
    void t01_nominale(String nome, int tipoJava, int tipoSql) {
        Column[] colonne = info.getColumns(version, templates(template(VERSN, tipoJava)), true);

        assertEquals(1, colonne.length, "colonne restituite");
        assertAll(
                () -> assertNellaTabella(primaria, VERSN, colonne[0]),
                () -> assertEquals(tipoJava, colonne[0].getJavaType(), "tipo Java"),
                () -> assertEquals(tipoSql, colonne[0].getType(), "tipo SQL"),
                () -> assertEquals(0, secondaria.getColumns().length, "colonne della secondaria"));
    }

    @Test
    @DisplayName("T02 adapt non attivo, colonna presente: restituita quella esistente")
    void t02_senzaAdaptColonnaPresente() {
        Column esistente = esistente(primaria, VERSN, Types.INTEGER);
        info.setColumns(List.of(utente(VERSN, NON_INDICATA)));

        Column[] colonne = info.getColumns(version, templates(template(VERSN, JavaTypes.INT)), false);

        assertEquals(1, colonne.length, "colonne restituite");
        assertSame(esistente, colonne[0]);
        assertEquals(1, primaria.getColumns().length, "colonne della primaria");
    }

    @Test
    @DisplayName("T03 adapt non attivo, colonna assente: rifiutato, lo schema resta invariato")
    void t03_senzaAdaptColonnaAssente() {
        info.setColumns(List.of(utente(VERSN, NON_INDICATA)));

        assertRifiutato(false, template(VERSN, JavaTypes.INT));
        assertEquals(0, primaria.getColumns().length, "colonne della primaria");
    }

    @Test
    @DisplayName("T04 adapt attivo, colonna presente con lo stesso tipo: riusata, non duplicata")
    void t04_conAdaptColonnaPresente() {
        Column esistente = esistente(primaria, VERSN, Types.INTEGER);

        Column[] colonne = info.getColumns(version, templates(template(VERSN, JavaTypes.INT)), true);

        assertEquals(1, colonne.length, "colonne restituite");
        assertSame(esistente, colonne[0]);
        assertEquals(1, primaria.getColumns().length, "colonne della primaria");
    }

    @Test
    @DisplayName("T05 adapt attivo, colonna presente con tipo incompatibile: adattata al template")
    void t05_conAdaptTipoIncompatibile() {
        Column esistente = esistente(primaria, VERSN, Types.DATE);

        Column[] colonne = info.getColumns(version, templates(template(VERSN, JavaTypes.INT)), true);

        assertEquals(1, colonne.length, "colonne restituite");
        assertAll(
                () -> assertSame(esistente, colonne[0]),
                () -> assertEquals(Types.INTEGER, colonne[0].getType(), "tipo SQL"),
                () -> assertEquals(JavaTypes.INT, colonne[0].getJavaType(), "tipo Java"));
    }

    @Test
    @DisplayName("T06 adapt non attivo, colonna presente con tipo incompatibile: rifiutato, tipo invariato")
    void t06_senzaAdaptTipoIncompatibile() {
        Column esistente = esistente(primaria, VERSN, Types.DATE);
        info.setColumns(List.of(utente(VERSN, NON_INDICATA)));

        assertRifiutato(false, template(VERSN, JavaTypes.INT));
        assertEquals(Types.DATE, esistente.getType(), "tipo SQL");
    }

    @Test
    @DisplayName("T07 colonna omonima nella secondaria: creata nella primaria, l'altra invariata")
    void t07_omonimaNellaSecondaria() {
        Column altra = esistente(secondaria, VERSN, Types.VARCHAR);

        Column[] colonne = info.getColumns(version, templates(template(VERSN, JavaTypes.INT)), true);

        assertEquals(1, colonne.length, "colonne restituite");
        assertAll(
                () -> assertNellaTabella(primaria, VERSN, colonne[0]),
                () -> assertNellaTabella(secondaria, VERSN, altra),
                () -> assertEquals(Types.VARCHAR, altra.getType(), "tipo SQL della colonna nella secondaria"));
    }

    // ---------------------------------------------------------------- colonne dell'utente

    @Test
    @DisplayName("T08 nome indicato dall'utente: prevale su quello del template")
    void t08_nomeUtente() {
        info.setColumns(List.of(utente("REVISIONE", "PRIMARIA")));

        Column[] colonne = info.getColumns(version, templates(template(VERSN, JavaTypes.INT)), true);

        assertEquals(1, colonne.length, "colonne restituite");
        assertNellaTabella(primaria, "REVISIONE", colonne[0]);
        assertNull(primaria.getColumn(DBIdentifier.newColumn(VERSN)), "colonna con il nome del template");
    }

    @Test
    @DisplayName("T09 dimensione e not null indicati dall'utente: prevalgono sul template")
    void t09_dettagliUtente() {
        Column utente = utente(VERSN, NON_INDICATA);
        utente.setSize(Integer.MAX_VALUE);
        utente.setNotNull(true);
        info.setColumns(List.of(utente));
        Column template = template(VERSN, JavaTypes.INT);
        template.setSize(10);
        template.setNotNull(false);

        Column[] colonne = info.getColumns(version, templates(template), true);

        assertEquals(1, colonne.length, "colonne restituite");
        assertAll(
                () -> assertEquals(Integer.MAX_VALUE, colonne[0].getSize(), "dimensione"),
                () -> assertTrue(colonne[0].isNotNull(), "not null"));
    }

    @Test
    @DisplayName("T10 dettagli non indicati dall'utente: restano quelli del template")
    void t10_dettagliNonIndicati() {
        info.setColumns(List.of(utente(VERSN, NON_INDICATA)));
        Column template = template(VERSN, JavaTypes.INT);
        template.setSize(10);
        template.setNotNull(true);

        Column[] colonne = info.getColumns(version, templates(template), true);

        assertEquals(1, colonne.length, "colonne restituite");
        assertAll(
                () -> assertEquals(10, colonne[0].getSize(), "dimensione"),
                () -> assertTrue(colonne[0].isNotNull(), "not null"));
    }

    @Test
    @DisplayName("T11 colonna dell'utente senza nome, adapt attivo: vale il nome del template")
    void t11_senzaNomeConAdapt() {
        info.setColumns(List.of(utente(null, NON_INDICATA)));

        Column[] colonne = info.getColumns(version, templates(template(VERSN, JavaTypes.INT)), true);

        assertEquals(1, colonne.length, "colonne restituite");
        assertNellaTabella(primaria, VERSN, colonne[0]);
    }

    @Test
    @DisplayName("T12 colonna dell'utente senza nome, adapt non attivo: rifiutato")
    void t12_senzaNomeSenzaAdapt() {
        esistente(primaria, VERSN, Types.INTEGER);
        info.setColumns(List.of(utente(null, NON_INDICATA)));

        assertRifiutato(false, template(VERSN, JavaTypes.INT));
    }

    /** MappingInfo.createColumns: l'utente da' tante colonne quanti sono i template, oppure nessuna se c'e' adapt. */
    @ParameterizedTest(name = "{0} dell''utente, {1} template")
    @CsvSource({ "2, 1", "1, 2" })
    @DisplayName("T13 numero di colonne diverso da quello dei template, adapt non attivo: rifiutato")
    void t13_numeroDiverso(int diUtente, int diTemplate) {
        verificaNumeroDiverso(diUtente, diTemplate, false);
    }

    @ParameterizedTest(name = "{0} dell''utente, {1} template")
    @CsvSource({ "2, 1", "1, 2" })
    @Disabled("Difformita' dal contratto di MappingInfo.createColumns: le colonne dell'utente sono ignorate")
    @DisplayName("T13b numero di colonne diverso da quello dei template, adapt attivo: rifiutato")
    void t13b_numeroDiversoConAdapt(int diUtente, int diTemplate) {
        verificaNumeroDiverso(diUtente, diTemplate, true);
    }

    private void verificaNumeroDiverso(int diUtente, int diTemplate, boolean adapt) {
        List<Column> utente = new ArrayList<>();
        for (int i = 1; i <= diUtente; i++) {
            utente.add(utente("V0" + i, NON_INDICATA));
        }
        info.setColumns(utente);
        Column[] templates = new Column[diTemplate];
        for (int i = 1; i <= diTemplate; i++) {
            templates[i - 1] = template("V0" + i, JavaTypes.INT);
        }
        // le colonne esistono gia': l'unico problema deve essere il numero
        esistente(primaria, "V01", Types.INTEGER);
        esistente(primaria, "V02", Types.INTEGER);

        assertRifiutato(adapt, templates);
    }

    /**
     * Manuale, Version Mapping: la proprieta' table di VersionColumn indica la tabella della colonna. Il template non
     * ha tabella, come quello che ColumnVersionStrategy prepara quando l'utente dichiara una sola colonna. La
     * specifica JPA (11.1.57) consiglia la tabella primaria per portabilita', ma non vieta le altre.
     */
    @Test
    @Disabled("Difetto rispetto al manuale di OpenJPA: la tabella indicata e' ignorata, vale sempre la primaria")
    @DisplayName("T14 l'utente indica la tabella secondaria: colonna nella secondaria")
    void t14_tabellaSecondariaDichiarata() {
        info.setColumns(List.of(utente("V11", "SECONDARIA")));

        Column[] colonne = info.getColumns(version, templates(template(VERSN, JavaTypes.INT)), true);

        assertEquals(1, colonne.length, "colonne restituite");
        assertNellaTabella(secondaria, "V11", colonne[0]);
        assertEquals(0, primaria.getColumns().length, "colonne della primaria");
    }

    @Test
    @Disabled("Stessa causa di T14: una tabella non dichiarata e' ignorata in silenzio invece di essere segnalata")
    @DisplayName("T15 l'utente indica una tabella non dichiarata: rifiutato")
    void t15_tabellaNonDichiarata() {
        info.setColumns(List.of(utente("V11", "NON_DICHIARATA")));

        assertRifiutato(true, template(VERSN, JavaTypes.INT));
    }

    // ---------------------------------------------------------------- template e default

    @Test
    @DisplayName("T16 due template sulla stessa tabella: due colonne nell'ordine dei template")
    void t16_dueTemplate() {
        Column[] colonne = info.getColumns(version,
                templates(template("V02", JavaTypes.INT), template("V01", JavaTypes.LONG)), true);

        assertEquals(2, colonne.length, "colonne restituite");
        assertAll(
                () -> assertNellaTabella(primaria, "V02", colonne[0]),
                () -> assertNellaTabella(primaria, "V01", colonne[1]),
                () -> assertEquals(JavaTypes.INT, colonne[0].getJavaType(), "tipo Java della prima"),
                () -> assertEquals(JavaTypes.LONG, colonne[1].getJavaType(), "tipo Java della seconda"));
    }

    @Test
    @DisplayName("T17 nessun template: nessuna colonna")
    void t17_nessunTemplate() {
        assertEquals(0, info.getColumns(version, templates(), true).length, "colonne restituite");
        assertEquals(0, primaria.getColumns().length, "colonne della primaria");
    }

    /** Come fa la strategia di versione con piu' colonne: i template copiano nome e tabella dalle colonne utente. */
    @Test
    @DisplayName("T18 template su primaria e secondaria: ogni colonna nella sua tabella")
    void t18_templateSuDueTabelle() {
        info.setColumns(List.of(utente("V01", NON_INDICATA), utente("V11", "SECONDARIA")));

        Column[] colonne = info.getColumns(version, templates(
                suTabella(template("V01", JavaTypes.INT), NON_INDICATA),
                suTabella(template("V11", JavaTypes.INT), "SECONDARIA")), true);

        assertEquals(2, colonne.length, "colonne restituite");
        assertAll(
                () -> assertNellaTabella(primaria, "V01", colonne[0]),
                () -> assertNellaTabella(secondaria, "V11", colonne[1]));
    }

    /** MappingDefaults.populateColumns, javadoc: i default possono sostituire il nome generico del template. */
    @Test
    @DisplayName("T19 default di mapping: il nome che impostano viene usato")
    void t19_defaultDiMapping() {
        doAnswer(i -> {
            i.getArgument(2, Column[].class)[0].setIdentifier(DBIdentifier.newColumn("VERSIONE_DEFAULT"));
            return null;
        }).when(defaults).populateColumns(any(Version.class), any(), any());

        Column[] colonne = info.getColumns(version, templates(template(VERSN, JavaTypes.INT)), true);

        assertEquals(1, colonne.length, "colonne restituite");
        assertNellaTabella(primaria, "VERSIONE_DEFAULT", colonne[0]);
    }

    @Test
    @DisplayName("T20 classe senza tabella primaria: rifiutato")
    void t20_senzaTabellaPrimaria() {
        when(classe.getTable()).thenReturn(null);

        assertRifiutato(true, template(VERSN, JavaTypes.INT));
    }

    // ---------------------------------------------------------------- costruzione degli input

    private static Column[] templates(Column... templates) {
        return templates;
    }

    private static Column template(String nome, int tipoJava) {
        Column template = new Column();
        template.setIdentifier(DBIdentifier.newColumn(nome));
        template.setJavaType(tipoJava);
        return template;
    }

    private static Column suTabella(Column colonna, String tabella) {
        colonna.setTableIdentifier(DBIdentifier.newTable(tabella));
        return colonna;
    }

    /** Colonna dichiarata dall'utente; un nome null significa non indicato. */
    private static Column utente(String nome, String tabella) {
        Column colonna = new Column();
        colonna.setIdentifier(DBIdentifier.newColumn(nome));
        return suTabella(colonna, tabella);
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

    private void assertRifiutato(boolean adapt, Column... templates) {
        assertThrows(MetaDataException.class, () -> info.getColumns(version, templates, adapt));
    }
}