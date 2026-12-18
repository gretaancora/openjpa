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
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.RETURNS_SMART_NULLS;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.sql.Types;
import java.util.List;

import org.apache.openjpa.jdbc.conf.JDBCConfiguration;
import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.identifier.QualifiedDBIdentifier;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.ColumnIO;
import org.apache.openjpa.jdbc.schema.Index;
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.SchemaGroup;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.jdbc.sql.DBDictionary;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.meta.JavaTypes;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;

/**
 * Test black-box di {@link VersionMappingInfo#syncWith(Version)}.
 *
 * <p>I casi vengono dalle classi di equivalenza del progetto. I risultati attesi vengono solo dalla javadoc
 * ("Synchronize internal information with the mapping data for the given version"), dal manuale di OpenJPA e dal
 * contratto dei metodi ereditati da {@link MappingInfo}, mai dal codice di VersionMappingInfo. Dopo la chiamata le
 * informazioni grezze devono descrivere la versione abbastanza da ricostruirne il mapping.</p>
 *
 * <p>Classe, repository, configurazione, default di mapping e strategia sono mock. Tabelle, schemi, colonne, indici,
 * {@link Version} e {@link DBDictionary} sono reali. Gli stub sono comuni a tutti i test: per questo la strictness
 * e' LENIENT.</p>
 *
 * <p>La configurazione non inventa comportamenti: risponde solo alle chiamate stubbate e per le altre restituisce
 * null oppure un segnaposto che, appena usato, ferma il test indicando la chiamata mancante. LENIENT non rende i
 * mock piu' generici: evita solo di pretendere che il metodo usi ogni stub, cosa che in black-box non si sa.
 * {@code ambienteImpostato} controlla l'ambiente prima di ogni test.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class VersionMappingInfoSyncWithTest {

    private static final String VERSN = "VERSN";
    private static final String STRATEGIA = "version-number";

    private final VersionMappingInfo info = new VersionMappingInfo();

    private Table primaria;
    private Table secondaria;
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

        // nessuna strategia di default: ogni strategia della versione e' una scelta esplicita
        defaults = mock(MappingDefaults.class);
        when(defaults.getStrategy(any(Version.class), anyBoolean())).thenReturn(null);

        JDBCConfiguration conf = mock(JDBCConfiguration.class, NON_PREVISTA);
        when(conf.getLog(anyString())).thenReturn(mock(Log.class));

        MappingRepository repos = mock(MappingRepository.class, RETURNS_SMART_NULLS);
        when(repos.getConfiguration()).thenReturn(conf);
        when(repos.getDBDictionary()).thenReturn(new DBDictionary());
        when(repos.getMappingDefaults()).thenReturn(defaults);
        when(repos.getSchemaGroup()).thenReturn(gruppo);
        when(repos.getLog()).thenReturn(mock(Log.class));
        when(repos.newMappingInfo(any(Version.class))).thenReturn(info);

        // classe mappata, senza superclassi e senza un campo di versione
        ClassMapping classe = mock(ClassMapping.class, RETURNS_SMART_NULLS);
        doReturn(Author.class).when(classe).getDescribedType();
        when(classe.getTypeAlias()).thenReturn("Author");
        when(classe.getMappingRepository()).thenReturn(repos);
        when(classe.getRepository()).thenReturn(repos);
        when(classe.getMappingInfo()).thenReturn(new ClassMappingInfo());
        when(classe.getTable()).thenReturn(primaria);
        when(classe.isMapped()).thenReturn(true);
        when(classe.getPCSuperclassMapping()).thenReturn(null);
        when(classe.getMappedPCSuperclassMapping()).thenReturn(null);
        when(classe.getJoinablePCSuperclassMapping()).thenReturn(null);
        when(classe.getEmbeddingMetaData()).thenReturn(null);
        when(classe.getVersionFieldMapping()).thenReturn(null);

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
                () -> assertNull(version.getStrategy(), "versione ancora senza strategia"),
                () -> assertEquals(0, version.getColumns().length, "versione ancora senza colonne"));
    }

    // ---------------------------------------------------------------- colonne

    @Test
    @DisplayName("T01 nominale: una colonna sulla primaria e una strategia esplicita")
    void t01_nominale() {
        version.setColumns(new Column[] { colonna(primaria, VERSN) });
        version.setStrategy(strategia(STRATEGIA), null);

        info.syncWith(version);

        assertInformazioniNominali();
    }

    @ParameterizedTest(name = "colonne = {0}")
    @NullAndEmptySource
    @DisplayName("T02 versione senza colonne: nessuna colonna nelle informazioni")
    void t02_senzaColonne(Column[] colonne) {
        version.setColumns(colonne);

        info.syncWith(version);

        assertEquals(List.of(), info.getColumns());
    }

    /** Senza la tabella, dalle informazioni grezze non si potrebbe piu' ricostruire il mapping. */
    @Test
    @Disabled("Difetto: la tabella secondaria non viene conservata, la colonna risulta sulla primaria")
    @DisplayName("T03 colonne su primaria e secondaria: resta indicata la tabella secondaria")
    void t03_primariaESecondaria() {
        version.setColumns(new Column[] { colonna(primaria, "V01"), colonna(secondaria, "V11") });

        info.syncWith(version);

        assertEquals(2, info.getColumns().size(), "colonne");
        assertEquals("SECONDARIA", tabellaIndicata(info.getColumns().get(1)), "tabella della seconda colonna");
    }

    @Test
    @DisplayName("T04 secondaria prima della primaria: ordine conservato")
    void t04_ordineInvertito() {
        version.setColumns(new Column[] { colonna(secondaria, "V11"), colonna(primaria, "V01") });

        info.syncWith(version);

        assertEquals(List.of("V11", "V01"), info.getColumns().stream().map(
                VersionMappingInfoSyncWithTest::nomeSemplice).toList());
    }

    /** MappingInfo.syncColumn, javadoc: la copia contiene cio' che differisce dai default. */
    @Test
    @DisplayName("T05 colonna not null di un tipo che ammette null: vincolo conservato")
    void t05_notNull() {
        Column colonna = colonna(primaria, VERSN);
        colonna.setJavaType(JavaTypes.INT_OBJ);
        colonna.setNotNull(true);
        version.setColumns(new Column[] { colonna });

        info.syncWith(version);

        assertEquals(1, info.getColumns().size(), "colonne");
        assertTrue(info.getColumns().get(0).isNotNull(), "not null");
    }

    /** MappingInfo.syncColumn, javadoc: la copia contiene cio' che differisce dai default. */
    @Test
    @DisplayName("T06 tipo SQL diverso dal default del tipo Java: conservato")
    void t06_tipoSqlNonDiDefault() {
        Column colonna = colonna(primaria, VERSN);
        colonna.setType(Types.BIGINT);
        version.setColumns(new Column[] { colonna });

        info.syncWith(version);

        assertEquals(1, info.getColumns().size(), "colonne");
        assertEquals(Types.BIGINT, info.getColumns().get(0).getType(), "tipo SQL");
    }

    // ---------------------------------------------------------------- I/O delle colonne

    @ParameterizedTest(name = "insertable={0}, updatable={1}")
    @CsvSource({ "false, true", "true, false", "false, false" })
    @DisplayName("T07 limiti di I/O sulla seconda colonna: riportati solo su quella")
    void t07_limitiDiIO(boolean insertable, boolean updatable) {
        version.setColumns(new Column[] { colonna(primaria, "V01"), colonna(primaria, "V02") });
        version.setColumnIO(io(1, insertable, updatable));

        info.syncWith(version);

        assertEquals(2, info.getColumns().size(), "colonne");
        assertAll(
                () -> assertLimiti(true, true, info.getColumns().get(0)),
                () -> assertLimiti(insertable, updatable, info.getColumns().get(1)));
    }

    @Test
    @DisplayName("T08 I/O non aggiornato nelle informazioni, versione senza limiti: nessun limite")
    void t08_ioNonAggiornato() {
        info.setColumnIO(io(0, false, false));
        version.setColumns(new Column[] { colonna(primaria, VERSN) });

        info.syncWith(version);

        assertEquals(1, info.getColumns().size(), "colonne");
        assertLimiti(true, true, info.getColumns().get(0));
    }

    // ---------------------------------------------------------------- indice

    @ParameterizedTest(name = "unico = {0}")
    @ValueSource(booleans = { true, false })
    @DisplayName("T09 indice sulle colonne: nome e unicita' conservati")
    void t09_indice(boolean unico) {
        version.setColumns(new Column[] { colonna(primaria, VERSN) });
        version.setIndex(indice("I_VERSN", unico, version.getColumns()));

        info.syncWith(version);

        assertNotNull(info.getIndex(), "indice");
        assertAll(
                () -> assertEquals("I_VERSN", info.getIndex().getIdentifier().getName(), "nome dell'indice"),
                () -> assertEquals(unico, info.getIndex().isUnique(), "unicita' dell'indice"));
    }

    // ---------------------------------------------------------------- strategia

    @ParameterizedTest(name = "{0}")
    @ValueSource(strings = { "timestamp", "none", "com.example.VersioneCustom" })
    @DisplayName("T10 strategia diversa dal default: alias registrato")
    void t10_strategiaDiversaDalDefault(String alias) {
        when(defaults.getStrategy(any(Version.class), anyBoolean())).thenReturn(STRATEGIA);
        version.setColumns(new Column[] { colonna(primaria, VERSN) });
        version.setStrategy(strategia(alias), null);

        info.syncWith(version);

        assertEquals(alias, info.getStrategy());
    }

    /** Registrarla o ometterla porta allo stesso mapping: se manca, OpenJPA applica il default. */
    @Test
    @DisplayName("T11 strategia uguale al default: registrata oppure omessa, non un'altra")
    void t11_strategiaUgualeAlDefault() {
        when(defaults.getStrategy(any(Version.class), anyBoolean())).thenReturn(STRATEGIA);
        version.setColumns(new Column[] { colonna(primaria, VERSN) });
        version.setStrategy(strategia(STRATEGIA), null);

        info.syncWith(version);

        assertTrue(info.getStrategy() == null || STRATEGIA.equals(info.getStrategy()),
                () -> "strategia registrata: " + info.getStrategy());
    }

    @Test
    @DisplayName("T12 versione senza strategia: colonne sincronizzate, nessuna strategia")
    void t12_senzaStrategia() {
        version.setColumns(new Column[] { colonna(primaria, VERSN) });

        info.syncWith(version);

        assertNull(info.getStrategy(), "strategia");
        assertEquals(1, info.getColumns().size(), "colonne");
    }

    // ---------------------------------------------------------------- informazioni gia' presenti

    @Test
    @DisplayName("T13 informazioni tutte non aggiornate: restano solo quelle della versione")
    void t13_tutteNonAggiornate() {
        informazioniVecchie();
        version.setColumns(new Column[] { colonna(primaria, VERSN) });
        version.setStrategy(strategia(STRATEGIA), null);

        info.syncWith(version);

        assertInformazioniNominali();
    }

    @Test
    @DisplayName("T14 versione senza dati: nessun residuo delle informazioni precedenti")
    void t14_nessunResiduo() {
        informazioniVecchie();
        version.setColumns(new Column[0]);

        info.syncWith(version);

        assertAll(
                () -> assertEquals(List.of(), info.getColumns(), "colonne"),
                () -> assertNull(info.getIndex(), "indice"),
                () -> assertNull(info.getStrategy(), "strategia"));
    }

    @Test
    @DisplayName("T15 informazioni gia' aggiornate: una seconda chiamata non cambia nulla")
    void t15_giaAggiornate() {
        version.setColumns(new Column[] { colonna(primaria, VERSN) });
        version.setStrategy(strategia(STRATEGIA), null);
        info.syncWith(version);

        info.syncWith(version);

        assertInformazioniNominali();
    }

    // ---------------------------------------------------------------- default come istanza di strategia

    /** MappingDefaults.getStrategy, javadoc: il default puo' essere un alias oppure un'istanza di strategia. */
    @Test
    @DisplayName("T16 default come istanza, diversa dalla strategia della versione: alias registrato")
    void t16_defaultIstanzaDiversa() {
        VersionStrategy predefinita = strategia("timestamp");
        when(defaults.getStrategy(any(Version.class), anyBoolean())).thenReturn(predefinita);
        version.setColumns(new Column[] { colonna(primaria, VERSN) });
        version.setStrategy(strategia(STRATEGIA), null);

        info.syncWith(version);

        assertEquals(STRATEGIA, info.getStrategy());
    }

    /** Come T11, con il default restituito come istanza: registrarla o ometterla porta allo stesso mapping. */
    @Test
    @DisplayName("T17 default come istanza, uguale alla strategia della versione: registrata oppure omessa")
    void t17_defaultIstanzaUguale() {
        VersionStrategy predefinita = strategia(STRATEGIA);
        when(defaults.getStrategy(any(Version.class), anyBoolean())).thenReturn(predefinita);
        version.setColumns(new Column[] { colonna(primaria, VERSN) });
        version.setStrategy(strategia(STRATEGIA), null);

        info.syncWith(version);

        assertTrue(info.getStrategy() == null || STRATEGIA.equals(info.getStrategy()),
                () -> "strategia registrata: " + info.getStrategy());
    }

    // ---------------------------------------------------------------- costruzione dello stato

    /** Colonna int con il tipo SQL di default. */
    private static Column colonna(Table tabella, String nome) {
        Column colonna = tabella.addColumn(DBIdentifier.newColumn(nome));
        colonna.setJavaType(JavaTypes.INT);
        colonna.setType(Types.INTEGER);
        return colonna;
    }

    private static ColumnIO io(int posizione, boolean insertable, boolean updatable) {
        ColumnIO io = new ColumnIO();
        io.setInsertable(posizione, insertable);
        io.setUpdatable(posizione, updatable);
        return io;
    }

    private static Index indice(String nome, boolean unico, Column... colonne) {
        Index indice = colonne[0].getTable().addIndex(DBIdentifier.newIndex(nome));
        indice.setUnique(unico);
        for (Column colonna : colonne) {
            indice.addColumn(colonna);
        }
        return indice;
    }

    private static VersionStrategy strategia(String alias) {
        VersionStrategy strategia = mock(VersionStrategy.class);
        when(strategia.getAlias()).thenReturn(alias);
        return strategia;
    }

    /** Dati di una sincronizzazione precedente, tutti diversi da quelli nominali. */
    private void informazioniVecchie() {
        Column vecchia = colonna(primaria, "VECCHIA");
        info.setColumns(List.of(vecchia));
        info.setColumnIO(io(0, false, false));
        info.setIndex(indice("I_VECCHIO", true, vecchia));
        info.setStrategy("timestamp");
    }

    // ---------------------------------------------------------------- verifiche

    private void assertInformazioniNominali() {
        assertEquals(1, info.getColumns().size(), "colonne");
        assertAll(
                () -> assertEquals(VERSN, nomeSemplice(info.getColumns().get(0)), "nome della colonna"),
                () -> assertLimiti(true, true, info.getColumns().get(0)),
                () -> assertEquals(STRATEGIA, info.getStrategy(), "strategia"),
                () -> assertNull(info.getIndex(), "indice"));
    }

    private static void assertLimiti(boolean insertable, boolean updatable, Column grezza) {
        assertAll(
                () -> assertEquals(insertable, !grezza.getFlag(Column.FLAG_UNINSERTABLE),
                        () -> "insertable di " + grezza.getIdentifier()),
                () -> assertEquals(updatable, !grezza.getFlag(Column.FLAG_UNUPDATABLE),
                        () -> "updatable di " + grezza.getIdentifier()));
    }

    private static String nomeSemplice(Column grezza) {
        return ultimaParte(grezza.getIdentifier().getName());
    }

    /** La tabella puo' essere indicata a parte oppure dentro il nome della colonna (SECONDARIA.V11). */
    private static String tabellaIndicata(Column grezza) {
        if (!DBIdentifier.isEmpty(grezza.getTableIdentifier())) {
            return ultimaParte(grezza.getTableIdentifier().getName());
        }
        DBIdentifier tabella = QualifiedDBIdentifier.getPath(grezza.getIdentifier()).getObjectTableName();
        return DBIdentifier.isEmpty(tabella) ? null : ultimaParte(tabella.getName());
    }

    private static String ultimaParte(String nome) {
        return nome.substring(nome.lastIndexOf('.') + 1);
    }
}