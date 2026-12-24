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
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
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
import java.nio.charset.StandardCharsets;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.meta.strats.SuperclassVersionStrategy;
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
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.mockito.stubbing.Answer;

/**
 * Suite dopo il mutation testing (PIT) di VersionMappingInfo.syncWith(Version).
 *
 * <p>Parte dalla suite white box (VersionMappingInfoSyncWithWhiteBoxTest), che resta invariata per
 * confrontare le misure prima e dopo, e aggiunge i test che uccidono i mutanti sopravvissuti. Ogni
 * test aggiunto o corretto riporta i mutanti che uccide, con la riga del sorgente. L'oracolo viene
 * dalla documentazione oppure, dove e' indicato, e' di sola robustezza. Modifiche rispetto alla suite
 * white box:
 * <ul>
 * <li>W5 aggiunto (riga 124): strategia residua con una versione che delega alla superclasse.</li>
 * </ul>
 * Nessun mutante del metodo resta vivo.
 *
 * <p>Descrizione della suite white box di partenza:
 *
 * <p>Suite raffinata (white box) di VersionMappingInfo.syncWith(Version).
 *
 * <p>Contiene i test della suite black box (VersionMappingInfoSyncWithTest, tag blackbox) con le
 * correzioni decise leggendo il codice, e i test W che coprono i rami rimasti scoperti. L'unico
 * chiamante del metodo in OpenJPA e' Version.syncMappingInfo, che passa la versione stessa.
 * Classificazione dei fallimenti:
 * <ul>
 * <li>B4, B5, B6: difetto D11, attribuito a syncWith con meccanismo in MappingInfo.syncColumns
 *     (ereditato): ogni colonna viene confrontata con la sua stessa tabella, quindi la tabella delle
 *     colonne sulla secondaria non viene mai registrata, e syncWith non compensa;</li>
 * <li>B8: difetto D12, attribuito a syncWith con meccanismo in MappingInfo.syncColumn (ereditato):
 *     NOT NULL viene registrato solo per tipi Java non primitivi, ma le strategie di versione non
 *     marcano mai il template come NOT NULL, quindi il vincolo va perso;</li>
 * <li>R1 tolto: input impossibile nel flusso reale, perche' l'unico chiamante passa sempre la
 *     versione stessa;</li>
 * <li>R3 tolto: input impossibile nel flusso reale, perche' le colonne della versione vengono da
 *     getColumns e createColumns, che non restituiscono mai elementi null;</li>
 * <li>R2: assunzione black box fallace. Il codice gestisce in modo esplicito la versione senza
 *     strategia (riga 133): l'oracolo diventa di sola robustezza;</li>
 * <li>R4: assunzione black box fallace sulla responsabilita'. syncWith riporta il mapping cosi'
 *     com'e'; rifiutare una colonna su una tabella estranea tocca a chi crea il mapping
 *     (getColumns, D10): l'oracolo diventa di sola robustezza.</li>
 * </ul>
 * I test W riportano il ramo coperto e la riga; l'oracolo viene dalla documentazione oppure e' di
 * sola robustezza.
 *
 * <p>Descrizione della suite black box di partenza:
 *
 * Test di unita' black box di VersionMappingInfo.syncWith(Version).
 *
 * Gli output attesi vengono solo dalle fonti indicate in ogni test:
 * J9 = Javadoc di VersionMappingInfo (informazioni "in raw form": colonne e tabelle non fanno
 * parte dello SchemaGroup di runtime, sono "structs with the relevant pieces of information filled
 * in") e di syncWith (allinea le informazioni interne ai dati di mapping della versione);
 * J10 = Javadoc di MappingInfo (getStrategy, getColumns, getIndex, getColumnIO, syncColumns,
 * syncIndex); J13 = Javadoc di Version e di Strategy.getAlias; M4, M5 = manuale OpenJPA (tabella
 * di default la primaria, strategia di default version-number, insertable/updatable/nullable);
 * S8 = Jakarta Persistence 3.2, cap. 11, Column Annotation (nullable).
 *
 * Regola sui valori di default (decisione confermata): un valore uguale al default documentato
 * (tabella primaria, strategia version-number) puo' essere registrato oppure omesso; un valore
 * diverso dal default deve essere registrato.
 *
 * Stato comune: versione surrogata della classe Ordine, con tabella primaria ORDINE e secondaria
 * ORDINE_DETTAGLIO; ALTRA e' nello schema ma non e' della classe. Strategia version-number, una
 * colonna VERSN INTEGER su ORDINE, I/O standard, nessun indice. Le informazioni partono vuote.
 *
 * Isolamento: schema, tabelle, colonne, ColumnIO e Index sono oggetti reali, perche' contengono
 * solo dati; la strategia custom e' una classe di prova reale. Version, VersionStrategy (per gli
 * alias predefiniti), ClassMapping, ClassMappingInfo, MappingRepository, MappingDefaults,
 * DBDictionary e Log sono mock stretti: ogni chiamata senza stub lancia
 * {@link ChiamataNonPrevista}. Gli stub sono coerenti con il codice di quei collaboratori.
 */
class VersionMappingInfoSyncWithMutationTest {

    private static final String ORDINE = "ORDINE";
    private static final String DETTAGLIO = "ORDINE_DETTAGLIO";
    private static final String ALTRA = "ALTRA";

    private Table ordine;
    private Table dettaglio;
    private Table altra;
    private MappingRepository repository;
    private ClassMapping classe;
    private VersionMappingInfo info;

    @BeforeEach
    void preparaStato() throws Exception {
        SchemaGroup gruppo = new SchemaGroup();
        Schema schema = gruppo.addSchema(DBIdentifier.NULL);
        ordine = schema.addTable(DBIdentifier.newTable(ORDINE));
        dettaglio = schema.addTable(DBIdentifier.newTable(DETTAGLIO));
        altra = schema.addTable(DBIdentifier.newTable(ALTRA));
        preparaCollaboratori();
        info = new VersionMappingInfo();
    }

    // ---------------------------------------------------------------------------------------
    // Test di logica di business
    // ---------------------------------------------------------------------------------------

    /**
     * B1. Stato comune. Output: strategia version-number oppure nessuna (e' il default); una
     * colonna grezza VERSN, che non e' la colonna dello schema, con tabella ORDINE oppure nessuna
     * (e' la primaria); nessun indice. Fonti: J9, J10, J13, M4, M5.
     */
    @Test
    @DisplayName("B1 - versione comune in informazioni nuove")
    void b1VersioneComune() {
        Column versn = colonna(ordine, "VERSN", Types.INTEGER);

        info.syncWith(versione("version-number", new Column[] { versn }, null, null));

        List<Column> grezze = info.getColumns();
        assertEquals(1, grezze.size(), "una colonna grezza per colonna della versione");
        assertAll(
            () -> assertTrue(info.getStrategy() == null || "version-number".equals(info.getStrategy()),
                "strategia di default: version-number oppure omessa, invece: " + info.getStrategy()),
            () -> verificaGrezza(grezze.get(0), "VERSN", null),
            () -> assertNotSame(versn, grezze.get(0), "la colonna grezza non e' quella dello schema"),
            () -> assertNull(info.getIndex(), "nessun indice"));
    }

    /**
     * B2. Versione con strategia state-comparison e nessuna colonna. Output: strategia
     * state-comparison; nessuna colonna grezza. Fonti: J10, J13, M5.
     */
    @Test
    @DisplayName("B2 - strategia predefinita senza colonne")
    void b2StrategiaSenzaColonne() {
        info.syncWith(versione("state-comparison", new Column[0], null, null));

        assertAll(
            () -> assertEquals("state-comparison", info.getStrategy(), "strategia"),
            () -> assertEquals(0, info.getColumns().size(), "nessuna colonna grezza"));
    }

    /**
     * B3. Versione con strategia custom (classe esistente che implementa una strategia). Output:
     * strategia = nome completo della classe. Fonti: J13 (getAlias), J10.
     */
    @Test
    @DisplayName("B3 - strategia custom")
    void b3StrategiaCustom() {
        Version vers = versione(new StrategiaVersioneDiProva(),
            new Column[] { colonna(ordine, "VERSN", Types.INTEGER) }, null, null);

        info.syncWith(vers);

        assertEquals(StrategiaVersioneDiProva.class.getName(), info.getStrategy(), "strategia");
    }

    /**
     * B4. Colonne V1 su ORDINE e V2 su ORDINE_DETTAGLIO. Output: colonne grezze V1 e V2
     * nell'ordine; V2 con tabella ORDINE_DETTAGLIO. Fonti: J9, J10, M4.
     */
    @Test
    @DisplayName("B4 - colonne sulla primaria e sulla secondaria")
    @Tag("known-failures") // difetto D11
    void b4ColonneSuDueTabelle() {
        info.syncWith(versione("version-numbers", new Column[] {
            colonna(ordine, "V1", Types.INTEGER), colonna(dettaglio, "V2", Types.INTEGER) }, null, null));

        List<Column> grezze = info.getColumns();
        assertEquals(2, grezze.size(), "una colonna grezza per colonna della versione");
        assertAll(
            () -> verificaGrezza(grezze.get(0), "V1", null),
            () -> verificaGrezza(grezze.get(1), "V2", DETTAGLIO));
    }

    /**
     * B5. Ordine invertito: V2 su ORDINE_DETTAGLIO, poi V1 su ORDINE. Output: colonne grezze nello
     * stesso ordine. Fonti: J10, M4.
     */
    @Test
    @DisplayName("B5 - ordine invertito tra secondaria e primaria")
    @Tag("known-failures") // difetto D11
    void b5OrdineInvertito() {
        info.syncWith(versione("version-numbers", new Column[] {
            colonna(dettaglio, "V2", Types.INTEGER), colonna(ordine, "V1", Types.INTEGER) }, null, null));

        List<Column> grezze = info.getColumns();
        assertEquals(2, grezze.size(), "una colonna grezza per colonna della versione");
        assertAll(
            () -> verificaGrezza(grezze.get(0), "V2", DETTAGLIO),
            () -> verificaGrezza(grezze.get(1), "V1", null));
    }

    /**
     * B6. Stesso nome su tabelle distinte: V su ORDINE e V su ORDINE_DETTAGLIO. Output: due colonne
     * grezze V, la seconda con tabella ORDINE_DETTAGLIO. Fonti: J10, M4.
     */
    @Test
    @DisplayName("B6 - stesso nome su tabelle distinte")
    @Tag("known-failures") // difetto D11
    void b6StessoNomeSuTabelleDistinte() {
        info.syncWith(versione("version-numbers", new Column[] {
            colonna(ordine, "V", Types.INTEGER), colonna(dettaglio, "V", Types.INTEGER) }, null, null));

        List<Column> grezze = info.getColumns();
        assertEquals(2, grezze.size(), "una colonna grezza per colonna della versione");
        assertAll(
            () -> verificaGrezza(grezze.get(0), "V", null),
            () -> verificaGrezza(grezze.get(1), "V", DETTAGLIO));
    }

    /**
     * B7. I/O con due colonne: V1 ne' insertable ne' updatable; V2 insertable e updatable, ma non
     * con valori null. Output: I/O delle informazioni uguale a quello della versione, flag per
     * flag. Fonti: J10 (getColumnIO), J13 (getColumnIO), M4 (insertable, updatable).
     */
    @Test
    @DisplayName("B7 - I/O delle colonne")
    void b7ColumnIO() {
        ColumnIO io = new ColumnIO();
        io.setInsertable(0, false);
        io.setUpdatable(0, false);
        io.setNullInsertable(1, false);
        io.setNullUpdatable(1, false);

        info.syncWith(versione("version-numbers", new Column[] {
            colonna(ordine, "V1", Types.INTEGER), colonna(dettaglio, "V2", Types.INTEGER) }, io, null));

        verificaIO(io, 2);
    }

    /**
     * B8. VERSN NOT NULL. Output: la colonna grezza VERSN e' NOT NULL. Fonti: J10, S8 (nullable),
     * M4.
     */
    @Test
    @DisplayName("B8 - colonna NOT NULL")
    @Tag("known-failures") // difetto D12
    void b8ColonnaNotNull() {
        Column versn = colonna(ordine, "VERSN", Types.INTEGER);
        versn.setNotNull(true);

        info.syncWith(versione("version-number", new Column[] { versn }, null, null));

        assertEquals(1, info.getColumns().size(), "una colonna grezza");
        assertTrue(info.getColumns().get(0).isNotNull(), "la colonna grezza VERSN e' NOT NULL");
    }

    /**
     * B9. Indice unico IDX_VERSN sulle colonne della versione. Output: indice grezzo IDX_VERSN,
     * unico. Fonti: J10 (syncIndex), J13 (getIndex).
     */
    @Test
    @DisplayName("B9 - indice unico")
    void b9IndiceUnico() {
        Column versn = colonna(ordine, "VERSN", Types.INTEGER);
        Index idx = indice(ordine, "IDX_VERSN", true, versn);

        info.syncWith(versione("version-number", new Column[] { versn }, null, idx));

        Index grezzo = info.getIndex();
        assertNotNull(grezzo, "indice grezzo registrato");
        assertAll(
            () -> assertEquals("IDX_VERSN", grezzo.getIdentifier().getName(), "nome dell'indice"),
            () -> assertTrue(grezzo.isUnique(), "indice unico"));
    }

    // Informazioni gia' presenti nell'istanza. La versione usata e' "timestamp": una colonna VERSN
    // TIMESTAMP su ORDINE, non updatable (valori diversi dal default, quindi da registrare).

    /**
     * B10. Alcuni dati non aggiornati, ma non l'I/O: strategia version-number e colonna VECCHIA,
     * I/O gia' uguale a quello della versione. Output: strategia timestamp, colonna grezza VERSN
     * (VECCHIA sparisce), VERSN non updatable. Fonti: J9 (syncWith), J10, J13.
     */
    @Test
    @DisplayName("B10 - alcuni dati non aggiornati, ma non l'I/O")
    void b10DatiNonAggiornatiTranneIO() {
        info.setStrategy("version-number");
        info.setColumns(List.of(grezza("VECCHIA", null)));
        info.setColumnIO(ioNonUpdatable());

        info.syncWith(versioneTimestamp(null));

        verificaVersioneTimestamp();
    }

    /**
     * B11. Alcuni dati non aggiornati, tra cui l'I/O: strategia version-number e I/O senza
     * restrizioni; colonna VERSN gia' aggiornata. Output: strategia timestamp, colonna grezza
     * VERSN, VERSN non updatable. Fonti: J9 (syncWith), J10, J13.
     */
    @Test
    @DisplayName("B11 - alcuni dati non aggiornati, tra cui l'I/O")
    void b11DatiNonAggiornatiConIO() {
        info.setStrategy("version-number");
        info.setColumns(List.of(grezza("VERSN", null)));
        info.setColumnIO(new ColumnIO());

        info.syncWith(versioneTimestamp(null));

        verificaVersioneTimestamp();
    }

    /**
     * B12. Tutti i dati non aggiornati: strategia version-number, colonna VECCHIA, I/O senza
     * restrizioni e indice IDX_VECCHIO unico; la versione ha l'indice IDX_VERSN non unico. Output:
     * strategia timestamp, colonna grezza VERSN non updatable, indice grezzo IDX_VERSN non unico.
     * Fonti: J9 (syncWith), J10, J13.
     */
    @Test
    @DisplayName("B12 - tutti i dati non aggiornati")
    void b12TuttiIDatiNonAggiornati() {
        info.setStrategy("version-number");
        info.setColumns(List.of(grezza("VECCHIA", null)));
        info.setColumnIO(new ColumnIO());
        info.setIndex(indiceGrezzo("IDX_VECCHIO", true));
        Version vers = versioneTimestamp("IDX_VERSN");

        info.syncWith(vers);

        Index grezzo = info.getIndex();
        assertAll(
            () -> verificaVersioneTimestamp(),
            () -> assertNotNull(grezzo, "indice grezzo registrato"),
            () -> assertEquals("IDX_VERSN", grezzo == null ? null : grezzo.getIdentifier().getName(),
                "nome dell'indice"),
            () -> assertFalse(grezzo != null && grezzo.isUnique(), "indice non unico"));
    }

    /**
     * B13. Dati residui non presenti nella versione: oltre a VERSN c'e' la colonna EXTRA, e c'e'
     * l'indice IDX_VECCHIO, mentre la versione non ha indici. Output: solo la colonna grezza VERSN,
     * nessun indice. Fonti: J9 (syncWith), J10, J13 (getIndex: null se non c'e').
     */
    @Test
    @DisplayName("B13 - dati residui non presenti nella versione")
    void b13DatiResidui() {
        info.setStrategy("timestamp");
        info.setColumns(List.of(grezza("VERSN", null), grezza("EXTRA", null)));
        info.setColumnIO(ioNonUpdatable());
        info.setIndex(indiceGrezzo("IDX_VECCHIO", false));

        info.syncWith(versioneTimestamp(null));

        assertAll(
            () -> verificaVersioneTimestamp(),
            () -> assertNull(info.getIndex(), "l'indice residuo deve sparire"));
    }

    // ---------------------------------------------------------------------------------------
    // Test white box: rami scoperti dalla suite black box
    // ---------------------------------------------------------------------------------------

    /**
     * W1. Ramo: riga 134 vera. Stato: la versione usa SuperclassVersionStrategy, cioe' una
     * sottoclasse che si appoggia alla versione della superclasse; VERSN su ORDINE. La
     * documentazione non dice se una strategia che delega alla superclasse vada registrata: oracolo
     * di sola robustezza, nessuna eccezione, una colonna grezza VERSN, strategia assente oppure
     * "superclass".
     */
    @Test
    @DisplayName("W1 - strategia che delega alla superclasse")
    void w1StrategiaDellaSuperclasse() {
        Version vers = versione(new SuperclassVersionStrategy(),
            new Column[] { colonna(ordine, "VERSN", Types.INTEGER) }, null, null);

        Throwable lanciata = esegui(() -> info.syncWith(vers));

        assertAll(
            () -> assertNull(lanciata, "nessuna eccezione"),
            () -> verificaUnicaGrezza("VERSN"),
            () -> assertTrue(info.getStrategy() == null || "superclass".equals(info.getStrategy()),
                "strategia assente oppure superclass, invece: " + info.getStrategy()));
    }

    /**
     * W2. Ramo: riga 142 vera (classe non mappata, strategia diversa da none). Stato: la classe non
     * e' mappata; strategia timestamp, VERSN TIMESTAMP su ORDINE. Output: strategia timestamp
     * registrata, perche' e' diversa dal default (regola sui default della suite black box) e fa
     * parte dei dati di mapping con cui le informazioni si allineano. Fonti: J9, J13, M5.
     */
    @Test
    @DisplayName("W2 - classe non mappata con versione mappata")
    void w2ClasseNonMappata() {
        doReturn(false).when(classe).isMapped();

        info.syncWith(versione("timestamp", new Column[] { colonna(ordine, "VERSN", Types.TIMESTAMP) },
            null, null));

        assertAll(
            () -> assertEquals("timestamp", info.getStrategy(), "strategia"),
            () -> verificaUnicaGrezza("VERSN"));
    }

    /**
     * W3. Rami: riga 142 falsa per la strategia none, riga 143 falsa. Stato: la classe non e'
     * mappata; strategia none, nessuna colonna. La documentazione non dice se none vada registrata
     * per una classe non mappata: oracolo di sola robustezza, nessuna eccezione, strategia assente
     * oppure "none".
     */
    @Test
    @DisplayName("W3 - classe non mappata senza versione")
    void w3ClasseNonMappataSenzaVersione() {
        doReturn(false).when(classe).isMapped();

        Throwable lanciata = esegui(() -> info.syncWith(versione("none", new Column[0], null, null)));

        assertAll(
            () -> assertNull(lanciata, "nessuna eccezione"),
            () -> assertTrue(info.getStrategy() == null || "none".equals(info.getStrategy()),
                "strategia assente oppure none, invece: " + info.getStrategy()));
    }

    /**
     * W4. Ramo: riga 144 falsa. Stato: la classe e' mappata e ha una superclasse persistente
     * unibile; strategia none, nessuna colonna (le strategie a colonna rifiutano le sottoclassi con
     * superclasse unibile). La documentazione non dice se vada registrata: oracolo di sola
     * robustezza, nessuna eccezione, strategia assente oppure "none".
     */
    @Test
    @DisplayName("W4 - sottoclasse mappata con superclasse unibile")
    void w4SottoclasseConSuperclasseUnibile() {
        ClassMapping superclasse = mock(ClassMapping.class,
            withSettings().defaultAnswer(stretto("ClassMapping superclasse")));
        doReturn(superclasse).when(classe).getJoinablePCSuperclassMapping();

        Throwable lanciata = esegui(() -> info.syncWith(versione("none", new Column[0], null, null)));

        assertAll(
            () -> assertNull(lanciata, "nessuna eccezione"),
            () -> assertTrue(info.getStrategy() == null || "none".equals(info.getStrategy()),
                "strategia assente oppure none, invece: " + info.getStrategy()));
    }

    // ---------------------------------------------------------------------------------------
    // Test aggiunti dopo il mutation testing (PIT)
    // ---------------------------------------------------------------------------------------

    /**
     * W5. Mutante: riga 124 (clear rimosso). Stato: le informazioni hanno gia' la strategia timestamp.
     * Input: la versione di W1, che delega alla superclasse. Output: la strategia residua sparisce,
     * perche' non e' quella della versione; come in W1 sono ammesse strategia assente oppure
     * "superclass". In B10-B13 la strategia viene riscritta comunque, quindi il residuo non si vede.
     * Fonti: J9 (syncWith), J10, come B13.
     */
    @Test
    @DisplayName("W5 - strategia residua, versione che delega alla superclasse")
    void w5StrategiaResidua() {
        info.setStrategy("timestamp");
        Version vers = versione(new SuperclassVersionStrategy(),
            new Column[] { colonna(ordine, "VERSN", Types.INTEGER) }, null, null);

        info.syncWith(vers);

        assertAll(
            () -> assertTrue(info.getStrategy() == null || "superclass".equals(info.getStrategy()),
                "strategia assente oppure superclass, invece: " + info.getStrategy()),
            () -> verificaUnicaGrezza("VERSN"));
    }

    // ---------------------------------------------------------------------------------------
    // Test di robustezza: un'eccezione qualsiasi e informazioni invariate
    // ---------------------------------------------------------------------------------------

    /**
     * R2. Versione senza strategia. Correzione white box: il codice gestisce il caso in modo
     * esplicito (riga 133) e la documentazione non ne fissa l'output, quindi l'oracolo e' di sola
     * robustezza: nessuna eccezione, nessuna strategia registrata (il mapping non ne ha), una colonna
     * grezza VERSN.
     */
    @Test
    @DisplayName("R2 - versione senza strategia")
    void r2VersioneSenzaStrategia() {
        Version vers = versione((VersionStrategy) null,
            new Column[] { colonna(ordine, "VERSN", Types.INTEGER) }, null, null);

        Throwable lanciata = esegui(() -> info.syncWith(vers));

        assertAll(
            () -> assertNull(lanciata, "nessuna eccezione"),
            () -> assertNull(info.getStrategy(), "nessuna strategia registrata"),
            () -> verificaUnicaGrezza("VERSN"));
    }

    /**
     * R4. Colonna della versione su ALTRA, tabella che non e' della classe. Correzione white box:
     * syncWith riporta il mapping cosi' com'e', e rifiutare la colonna tocca a chi crea il mapping
     * (getColumns, D10). Oracolo di sola robustezza: nessuna eccezione, una colonna grezza VERSN,
     * strategia version-number oppure omessa (e' il default).
     */
    @Test
    @DisplayName("R4 - colonna su una tabella estranea alla classe")
    void r4ColonnaSuTabellaEstranea() {
        Version vers = versione("version-number",
            new Column[] { colonna(altra, "VERSN", Types.INTEGER) }, null, null);

        Throwable lanciata = esegui(() -> info.syncWith(vers));

        assertAll(
            () -> assertNull(lanciata, "nessuna eccezione"),
            () -> verificaUnicaGrezza("VERSN"),
            () -> assertTrue(info.getStrategy() == null || "version-number".equals(info.getStrategy()),
                "strategia version-number oppure omessa, invece: " + info.getStrategy()));
    }

    // ---------------------------------------------------------------------------------------
    // Input, stato e osservazione
    // ---------------------------------------------------------------------------------------

    /** Colonna reale della tabella, con tipo Java int (o Timestamp per TIMESTAMP). */
    private static Column colonna(Table tabella, String nome, int tipo) {
        Column col = tabella.addColumn(DBIdentifier.newColumn(nome));
        col.setType(tipo);
        col.setJavaType(tipo == Types.TIMESTAMP ? JavaTypes.DATE : JavaTypes.INT);
        return col;
    }

    private static Index indice(Table tabella, String nome, boolean unico, Column... colonne) {
        Index idx = tabella.addIndex(DBIdentifier.newIndex(nome));
        idx.setUnique(unico);
        for (Column col : colonne)
            idx.addColumn(col);
        return idx;
    }

    /** Colonna grezza, come la contengono le informazioni: nome e tabella, fuori dallo schema. */
    private static Column grezza(String nome, String tabella) {
        Column col = new Column();
        col.setIdentifier(DBIdentifier.newColumn(nome));
        if (tabella != null)
            col.setTableIdentifier(DBIdentifier.newTable(tabella));
        return col;
    }

    private static Index indiceGrezzo(String nome, boolean unico) {
        Index idx = new Index();
        idx.setIdentifier(DBIdentifier.newIndex(nome));
        idx.setUnique(unico);
        return idx;
    }

    private static ColumnIO ioNonUpdatable() {
        ColumnIO io = new ColumnIO();
        io.setUpdatable(0, false);
        return io;
    }

    /** Versione "timestamp": VERSN TIMESTAMP su ORDINE, non updatable, con l'indice indicato. */
    private Version versioneTimestamp(String nomeIndice) {
        Column versn = colonna(ordine, "VERSN", Types.TIMESTAMP);
        Index idx = nomeIndice == null ? null : indice(ordine, nomeIndice, false, versn);
        return versione("timestamp", new Column[] { versn }, ioNonUpdatable(), idx);
    }

    /** Dopo la sincronizzazione con la versione "timestamp". */
    private void verificaVersioneTimestamp() {
        List<Column> grezze = info.getColumns();
        assertAll(
            () -> assertEquals("timestamp", info.getStrategy(), "strategia"),
            () -> assertEquals(List.of("VERSN"), grezze.stream().map(c -> c.getIdentifier().getName()).toList(),
                "colonne grezze"),
            () -> verificaIO(ioNonUpdatable(), 1));
    }

    /**
     * Colonna grezza: nome; tabella secondaria registrata; per la primaria va bene sia la tabella
     * ORDINE sia nessuna tabella (default, M4).
     */
    private static void verificaGrezza(Column grezza, String nome, String tabellaSecondaria) {
        String tabella = DBIdentifier.isNull(grezza.getTableIdentifier()) ? null
            : grezza.getTableIdentifier().getName();
        assertAll(
            () -> assertEquals(nome, grezza.getIdentifier().getName(), "nome della colonna grezza"),
            () -> {
                if (tabellaSecondaria != null)
                    assertEquals(tabellaSecondaria, tabella, "tabella della colonna grezza " + nome);
                else
                    assertTrue(tabella == null || ORDINE.equals(tabella),
                        "colonna " + nome + " sulla primaria: tabella ORDINE oppure omessa, invece: " + tabella);
            });
    }

    /** I/O delle informazioni uguale a quello atteso per le prime n colonne, flag per flag. */
    private void verificaIO(ColumnIO atteso, int n) {
        ColumnIO io = info.getColumnIO();
        assertNotNull(io, "I/O registrato, perche' ha valori diversi dal default");
        List<Executable> controlli = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int col = i;
            for (boolean conNull : new boolean[] { false, true }) {
                controlli.add(() -> assertEquals(atteso.isInsertable(col, conNull), io.isInsertable(col, conNull),
                    "insertable della colonna " + col + (conNull ? " con valore null" : "")));
                controlli.add(() -> assertEquals(atteso.isUpdatable(col, conNull), io.isUpdatable(col, conNull),
                    "updatable della colonna " + col + (conNull ? " con valore null" : "")));
            }
        }
        assertAll(controlli);
    }

    /** Le informazioni contengono una sola colonna grezza, con il nome dato. */
    private void verificaUnicaGrezza(String nome) {
        List<Column> grezze = info.getColumns();
        assertEquals(List.of(nome), grezze.stream().map(c -> c.getIdentifier().getName()).toList(),
            "colonne grezze");
    }

    /** Oracolo debole: un'eccezione qualsiasi e informazioni invariate. */
    private void verificaRifiuto(Executable chiamata) {
        info.setStrategy("timestamp");
        info.setColumns(List.of(grezza("VECCHIA", null)));
        info.setColumnIO(ioNonUpdatable());
        info.setIndex(indiceGrezzo("IDX_VECCHIO", true));
        String prima = fotografia();

        Throwable lanciata = esegui(chiamata);

        String dopo = fotografia();
        assertAll(
            () -> assertTrue(lanciata instanceof Exception,
                "atteso: un'eccezione; ottenuto: " + (lanciata == null ? "nessuna eccezione" : lanciata)),
            () -> assertEquals(prima, dopo, "le informazioni devono restare invariate"));
    }

    /** Strategia, colonne grezze, indice e I/O delle prime colonne. */
    private String fotografia() {
        StringBuilder sb = new StringBuilder("strategia=").append(info.getStrategy()).append(" colonne=");
        for (Column c : info.getColumns())
            sb.append(c.getIdentifier()).append('@').append(c.getTableIdentifier()).append(':')
                .append(c.isNotNull()).append(' ');
        Index idx = info.getIndex();
        sb.append("indice=").append(idx == null ? null : idx.getIdentifier() + ":" + idx.isUnique());
        ColumnIO io = info.getColumnIO();
        sb.append(" io=");
        for (int i = 0; io != null && i < 3; i++)
            sb.append(io.isInsertable(i, false)).append(io.isInsertable(i, true))
                .append(io.isUpdatable(i, false)).append(io.isUpdatable(i, true)).append(' ');
        return sb.toString();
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

    private void preparaCollaboratori() throws Exception {
        Log log = logDisattivato();
        DBDictionary dizionario = dizionarioCoerente();
        MappingDefaults defaults = mock(MappingDefaults.class, withSettings().defaultAnswer(stretto("MappingDefaults")));

        repository = mock(MappingRepository.class, withSettings().defaultAnswer(stretto("MappingRepository")));
        doReturn(defaults).when(repository).getMappingDefaults();
        doReturn(dizionario).when(repository).getDBDictionary();
        doReturn(log).when(repository).getLog();

        ClassMappingInfo infoClasse = mock(ClassMappingInfo.class,
            withSettings().defaultAnswer(stretto("ClassMappingInfo")));
        doReturn(new DBIdentifier[] { DBIdentifier.newTable(DETTAGLIO) })
            .when(infoClasse).getSecondaryTableIdentifiers();

        classe = mock(ClassMapping.class, withSettings().defaultAnswer(stretto("ClassMapping Ordine")));
        doReturn(ordine).when(classe).getTable();
        doReturn(infoClasse).when(classe).getMappingInfo();
        doReturn(repository).when(classe).getRepository();
        doReturn(repository).when(classe).getMappingRepository();
        doReturn(null).when(classe).getVersionFieldMapping();
        // la classe e' mappata: ha una tabella primaria e una strategia diversa da "none"
        doReturn(true).when(classe).isMapped();
        // Ordine non ha superclassi persistenti
        doReturn(null).when(classe).getJoinablePCSuperclassMapping();
    }

    private Version versione(String alias, Column[] colonne, ColumnIO io, Index idx) {
        VersionStrategy strategia = mock(VersionStrategy.class,
            withSettings().defaultAnswer(stretto("VersionStrategy " + alias)));
        doReturn(alias).when(strategia).getAlias();
        return versione(strategia, colonne, io, idx);
    }

    /** Versione della classe Ordine con strategia, colonne, I/O e indice dati. */
    private Version versione(VersionStrategy strategia, Column[] colonne, ColumnIO io, Index idx) {
        Version vers = mock(Version.class, withSettings().defaultAnswer(stretto("Version di Ordine")));
        doReturn(classe).when(vers).getClassMapping();
        doReturn(repository).when(vers).getRepository();
        doReturn(repository).when(vers).getMappingRepository();
        doReturn(strategia).when(vers).getStrategy();
        doReturn(colonne).when(vers).getColumns();
        doReturn(io).when(vers).getColumnIO();
        doReturn(idx).when(vers).getIndex();
        return vers;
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
        // tipo JDBC preferito per un tipo Java, come getJDBCType senza LOB e senza precisione,
        // con getPreferredType che restituisce il tipo stesso; solo i tipi usati nei test
        doAnswer(inv -> {
            int tipoJava = inv.getArgument(0);
            boolean lob = inv.getArgument(1);
            if (!lob)
                switch (tipoJava) {
                    case JavaTypes.INT:
                    case JavaTypes.INT_OBJ:
                        return Types.INTEGER;
                    case JavaTypes.LONG:
                    case JavaTypes.LONG_OBJ:
                        return Types.BIGINT;
                    case JavaTypes.SHORT:
                    case JavaTypes.SHORT_OBJ:
                        return Types.SMALLINT;
                    case JavaTypes.DATE:
                    case JavaTypes.INSTANT:
                        return Types.TIMESTAMP;
                    default:
                        break;
                }
            throw new IllegalStateException("tipo Java non previsto dallo stub: " + tipoJava);
        }).when(dizionario).getJDBCType(anyInt(), anyBoolean());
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
