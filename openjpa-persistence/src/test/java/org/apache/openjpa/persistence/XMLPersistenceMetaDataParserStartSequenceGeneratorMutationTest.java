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
package org.apache.openjpa.persistence;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.withSettings;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.openjpa.conf.Compatibility;
import org.apache.openjpa.conf.OpenJPAConfiguration;
import org.apache.openjpa.lib.conf.Configurations;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.lib.meta.SourceTracker;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
import org.apache.openjpa.meta.MetaDataDefaults;
import org.apache.openjpa.meta.MetaDataFactory;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.meta.SequenceMetaData;
import org.apache.openjpa.util.MetaDataException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.mockito.stubbing.Answer;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.LocatorImpl;

/**
 * Suite dopo il mutation testing (PIT) di {@link XMLPersistenceMetaDataParser#startSequenceGenerator}.
 *
 * <p>Parte dalla suite white box (XMLPersistenceMetaDataParserStartSequenceGeneratorWhiteBoxTest), che
 * resta invariata per confrontare le misure prima e dopo, e aggiunge i test che uccidono i mutanti
 * sopravvissuti. Ogni test aggiunto o corretto riporta i mutanti che uccide, con la riga del sorgente.
 * L'oracolo viene dalla documentazione oppure, dove e' indicato, e' di sola robustezza. Modifiche
 * rispetto alla suite white box:
 * <ul>
 * <li>W5 aggiunto (riga 1289): origine XML del generatore.</li>
 * </ul>
 * Mutanti del metodo ancora vivi:
 * <ul>
 * <li>1249, 1250, 1253 (due), 1254: cambiano solo i messaggi di log, che nessuna fonte definisce;</li>
 * <li>1245, 1295: il valore restituito decide solo se leggere il contenuto dell'elemento, che per
 *     l'XSD puo' essere solo description, e nessuna fonte ne definisce l'effetto;</li>
 * <li>1259: in questa classe normalizeSequenceName restituisce il nome invariato; la normalizzazione
 *     della sottoclasse JDBC si verifica in integrazione.</li>
 * </ul>
 *
 * <p>Descrizione della suite white box di partenza:
 *
 * <p>Suite raffinata (white box) di {@link XMLPersistenceMetaDataParser#startSequenceGenerator}.
 *
 * <p>Contiene tutti i test della suite black box (XMLPersistenceMetaDataParserStartSequenceGeneratorTest,
 * tag blackbox), con le correzioni decise leggendo il codice, e i test W che coprono i rami
 * rimasti scoperti. Le correzioni:
 * <ul>
 * <li>B1, B2, B4, B10, B11 e i default di B3, B8: non si verifica piu' increment. Era un'assunzione
 *     black box fallace: J1 dice che increment vale -1 per il default, e M1 e il manuale (Migration
 *     considerations, OpenJPA 2.2.0) attribuiscono ad allocation-size sia i valori allocati in
 *     memoria sia l'INCREMENT BY della sequenza; OpenJPA lo rappresenta con allocate, che resta
 *     verificato;</li>
 * <li>R1, R2 tolti: initial-value fuori da xsd:int e allocation-size non intero sono input non
 *     producibili nel flusso reale. Il parser valida il documento con lo schema XSD (setValidating(true)
 *     nel costruttore, e uno schema c'e' sempre) e un errore di validazione interrompe la lettura
 *     (XMLMetaDataParser.error), quindi quei valori non arrivano mai al metodo;</li>
 * <li>R3 tolto e spostato all'integrazione: il plugin malformato viene accettato dal metodo e
 *     l'eventuale errore emerge solo quando la sequenza viene istanziata. E' un controllo rimandato
 *     a dopo il metodo, come per l'interfaccia dichiarata come entita' in startClass (R3); il caso
 *     era stato classificato come difetto, poi ritirato.</li>
 * </ul>
 * I test W (W1-W4) riportano il ramo coperto e la riga; l'input e' scelto dal codice, l'oracolo
 * viene dalla documentazione, oppure, dove la documentazione non dice nulla, e' di sola robustezza.
 * Il ramo seq == null della riga 1270 non e' raggiungibile: quando sequence-name manca, la
 * NullPointerException della riga 1259 arriva prima.
 *
 * <p>Descrizione della suite black box di partenza:
 *
 * <p>Ogni test e' una tupla (input, output atteso). L'output atteso viene solo da queste fonti,
 * mai dal codice o dai commenti della classe sotto test o dei collaboratori:
 * <ul>
 * <li>[S1] Jakarta Persistence 3.2, par. 12.2.2.5 e 12.2.3.12 (sequence-generator dentro
 *     entity-mappings e dentro entity) e nota 3 dello schema su entity-mappings;</li>
 * <li>[S2] Javadoc di jakarta.persistence.SequenceGenerator 3.2;</li>
 * <li>[X] orm_3_2.xsd (tipo complesso sequence-generator);</li>
 * <li>[M1] manuale OpenJPA, JPA Overview, "Sequence Generator";</li>
 * <li>[M2] manuale OpenJPA, Reference Guide, "Generators";</li>
 * <li>[J1] Javadoc di SequenceMetaData; [J2] Javadoc SAX di Attributes;
 *     [J3] Javadoc di Configurations.getClassName.</li>
 * </ul>
 *
 * <p>Configurazione comune: parser in MODE_ALL, mapping override false (default dichiarato
 * nella Javadoc), nessun elemento corrente (generatore figlio di entity-mappings), repository
 * vuoto, attributi in un AttributesImpl reale con uri "", localName = qName e type CDATA.
 *
 * <p>Collaboratori: configurazione, log, repository, factory e default dei metadati, metadati di
 * classe e di campo sono mock "stretti". Ogni metodo usato ha uno stub coerente con il codice del
 * collaboratore (non con quello della classe sotto test); una chiamata a un metodo senza stub
 * lancia {@link ChiamataNonPrevista}, un Error che non viene scambiato per un esito del test.
 * Compatibility contiene solo opzioni ed e' reale.
 *
 * <p>L'output si osserva sullo stato del repository, attraverso la sua API pubblica e i getter
 * di SequenceMetaData; il valore boolean restituito non e' documentato e non viene verificato.
 * Gli oggetti che contengono solo dati (AttributesImpl, SequenceMetaData) sono reali.
 */
class XMLPersistenceMetaDataParserStartSequenceGeneratorMutationTest {

    /** Valore del plugin con cui il parser delle annotazioni JDBC registra un @TableGenerator. */
    private static final String PLUGIN_TABLE_GENERATOR = "value-table";

    private OpenJPAConfiguration conf;
    private MetaDataRepository repository;
    private XMLPersistenceMetaDataParser parser;

    @BeforeEach
    void preparaParser() {
        preparaParser(logDisattivato(OpenJPAConfiguration.LOG_METADATA));
    }

    /** Parser, repository e configurazione coerenti, con il canale di log dato. */
    private void preparaParser(Log log) {
        conf = configurazioneCoerente(log);
        repository = repositoryCoerente(conf);
        parser = new XMLPersistenceMetaDataParser(conf);
        parser.setRepository(repository);
        parser.setClassLoader(getClass().getClassLoader());
        parser.setMode(MetaDataModes.MODE_ALL);
        parser.setMappingOverride(false);
    }

    // ---------------------------------------------------------------------------------------
    // Test di logica di business
    // ---------------------------------------------------------------------------------------

    /**
     * B1. Input: tutti gli attributi validi tranne options, nell'ordine dello schema XSD.
     * Output: un solo generatore GEN_ORD con sequenza del database SEQ_ORD, initial value 10,
     * allocate 20 (correzione: increment non si verifica, vedi l'intestazione), schema VENDITE,
     * catalog CAT1. Fonti: X, S1 par. 12.2.2.5, S2, M1, J1.
     */
    @Test
    @DisplayName("B1 - tutti gli attributi validi, in ordine XSD")
    void b1TuttiGliAttributiValidi() {
        parser.startSequenceGenerator(attributiB1());

        assertEquals(1, numeroGeneratori(), "generatori nel repository");
        verificaValoriB1(generatore("GEN_ORD"));
    }

    /**
     * B2. Input: name, sequence-name, initial-value = MIN, allocation-size = MAX, in un ordine
     * diverso da quello dello schema. Output: sequenza SEQ_ORD, initial value MIN, allocate MAX
     * (correzione: increment non si verifica). Fonti: X (xsd:int), J2 (l'ordine degli attributi non e' significativo), M1.
     */
    @Test
    @DisplayName("B2 - ordine permutato, initial-value MIN e allocation-size MAX")
    void b2OrdinePermutatoEValoriEstremi() {
        parser.startSequenceGenerator(attributi(
            "allocation-size", "2147483647",
            "initial-value", "-2147483648",
            "sequence-name", "SEQ_ORD",
            "name", "GEN_ORD"));

        assertEquals(1, numeroGeneratori(), "generatori nel repository");
        SequenceMetaData gen = generatore("GEN_ORD");
        assertAll(
            () -> assertEquals("SEQ_ORD", gen.getSequence(), "sequenza del database"),
            () -> assertEquals(Integer.MIN_VALUE, gen.getInitialValue(), "initial value"),
            () -> assertEquals(Integer.MAX_VALUE, gen.getAllocate(), "allocate"));
    }

    /**
     * B3. Input: solo name. Output: la sequenza del database e' quella di default, cioe' il nome
     * del generatore (J1, isDefaultSequence); initial value 1 o -1; allocate 50 o -1 (correzione: increment non si verifica)
     * (S2: default 1 e 50; J1: -1 significa "default"; M2: default di native 1 e 50); schema e
     * catalog non impostati. Fonti: S1 par. 12.2.3.12 (si applicano i default), S2, J1, M2.
     */
    @Test
    @DisplayName("B3 - solo name: si applicano i default")
    @Tag("known-failures") // difetto D1, D2
    void b3SoloNameDefault() {
        parser.startSequenceGenerator(attributi("name", "GEN_ORD"));

        assertEquals(1, numeroGeneratori(), "generatori nel repository");
        verificaDefault(generatore("GEN_ORD"), "GEN_ORD");
    }

    /**
     * B4. Input: name, sequence-name = SEQ_ORD, initial-value = MAX, allocation-size = 1. Output:
     * initial value MAX, allocate 1 (correzione: increment non si verifica). Fonti: X (xsd:int), M1. sequence-name non e' tra
     * le classi verificate: c'e' perche', se manca, il metodo si interrompe prima (vedi B3).
     */
    @Test
    @DisplayName("B4 - initial-value MAX e allocation-size 1")
    void b4InitialValueMaxAllocationSizeUno() {
        parser.startSequenceGenerator(attributi(
            "name", "GEN_ORD",
            "sequence-name", "SEQ_ORD",
            "initial-value", "2147483647",
            "allocation-size", "1"));

        SequenceMetaData gen = generatore("GEN_ORD");
        assertAll(
            () -> assertEquals(Integer.MAX_VALUE, gen.getInitialValue(), "initial value"),
            () -> assertEquals(1, gen.getAllocate(), "allocate"));
    }

    /**
     * B5. Input: name, sequence-name = time() (alias predefinito, con le parentesi). Output: il
     * plugin del generatore e' time. Fonti: M2 (alias time; un plugin senza argomenti va scritto
     * con "()"), J1 (getSequencePlugin), J3.
     * Si usa time e non table perche' table e' un'implementazione JDBC, assente in questo modulo.
     */
    @Test
    @DisplayName("B5 - sequence-name con un alias di plugin, time()")
    void b5PluginPredefinito() {
        parser.startSequenceGenerator(attributi("name", "GEN_ORD", "sequence-name", "time()"));

        assertEquals("time", Configurations.getClassName(generatore("GEN_ORD").getSequencePlugin()),
            "classe o alias del plugin");
    }

    /**
     * B6. Input: name, sequence-name = SeqDiProva: identificatore SQL valido e anche nome completo
     * di una classe di test esistente (package di default) che implementa Seq, scritto senza
     * parentesi. Output: e' il nome di una sequenza del database, non un plugin. Fonti: M2 (le
     * classi proprie e gli alias senza argomenti vanno scritti con "()" per distinguerli dal
     * nome di una sequenza), J1, J3.
     */
    @Test
    @DisplayName("B6 - nome di classe senza parentesi: e' una sequenza del database")
    void b6ClasseSenzaParentesiESequenzaDelDatabase() {
        parser.startSequenceGenerator(attributi("name", "GEN_ORD", "sequence-name", "SeqDiProva"));

        SequenceMetaData gen = generatore("GEN_ORD");
        assertAll(
            () -> assertEquals("SeqDiProva", gen.getSequence(), "sequenza del database"),
            () -> assertNotEquals("SeqDiProva", Configurations.getClassName(gen.getSequencePlugin()),
                "SeqDiProva non deve essere usata come plugin"));
    }

    /**
     * B7. Input: name, sequence-name = SEQ_ORD, schema = "", catalog = "", options = CACHE 20.
     * sequence-name non e' tra le classi verificate: c'e' perche', se manca, il metodo si
     * interrompe prima (vedi B3). Output: il generatore viene
     * registrato; schema e catalog non impostati (S2: "" e' il default; M1: senza schema si usa
     * quello della connessione). options non ha un corrispettivo nei metadati: il suo effetto
     * sul DDL si verifica in integrazione. Fonti: S2, M1, X.
     */
    @Test
    @DisplayName("B7 - schema e catalog vuoti, options presente")
    void b7SchemaCatalogVuotiEOptions() {
        parser.startSequenceGenerator(attributi(
            "name", "GEN_ORD",
            "sequence-name", "SEQ_ORD",
            "schema", "",
            "catalog", "",
            "options", "CACHE 20"));

        assertEquals(1, numeroGeneratori(), "generatori nel repository");
        SequenceMetaData gen = generatore("GEN_ORD");
        assertAll(
            () -> assertNonImpostato(gen.getSchema(), "schema"),
            () -> assertNonImpostato(gen.getCatalog(), "catalog"));
    }

    /**
     * B8. Stato: elemento corrente = entita' Ordine. Input: nessun attributo. Output: il
     * generatore ha il nome dell'entita', Ordine, e' registrato nel repository e ha i default di
     * B3. Fonti: S2 (sull'entita' il nome di default e' quello dell'entita'), S1 par. 12.2.3.12
     * (il generatore vale per tutta l'unita' di persistenza; si applicano i default), J1, M2.
     */
    @Test
    @DisplayName("B8 - dentro un'entita', senza name: nome dell'entita' e default")
    @Tag("known-failures") // difetto D1, D3
    void b8DentroEntitaSenzaName() {
        parser.pushElement(entitaOrdine());

        parser.startSequenceGenerator(new AttributesImpl());

        assertEquals(1, numeroGeneratori(), "generatori nel repository");
        verificaDefault(generatore("Ordine"), "Ordine");
    }

    /**
     * B9. Stato: elemento corrente = campo id (chiave primaria) dell'entita' Ordine. Input: nessun
     * attributo. Output: un generatore di nome Ordine registrato nel repository. Fonte: S2 (sulla
     * chiave primaria il nome di default e' quello dell'entita').
     */
    @Test
    @DisplayName("B9 - dentro la chiave primaria, senza name: nome dell'entita'")
    @Tag("known-failures") // difetto D1, D3
    void b9DentroChiavePrimariaSenzaName() {
        ClassMetaData ordine = entitaOrdine();
        parser.pushElement(ordine);
        parser.pushElement(chiavePrimariaDi(ordine));

        parser.startSequenceGenerator(new AttributesImpl());

        assertEquals(1, numeroGeneratori(), "generatori nel repository");
        assertNotNull(repository.getCachedSequenceMetaData("Ordine"), "generatore di nome Ordine");
    }

    /**
     * B10. Stato: GEN_ORD da annotazione (SEQ_ANN, initial value 5) e GEN_ALTRO da XML. Input:
     * come B1. Output: due generatori; GEN_ORD ha i valori di B1, GEN_ALTRO e' invariato.
     * Fonti: S1 par. 12.2.2.5 (l'XML sostituisce il generatore omonimo da annotazione),
     * S1 par. 12.2.3.12 (il generatore si aggiunge agli altri).
     */
    @Test
    @DisplayName("B10 - sostituisce il generatore omonimo da annotazione, gli altri restano")
    void b10SostituisceGeneratoreDaAnnotazione() {
        preesistente("GEN_ORD", SourceTracker.SRC_ANNOTATIONS, "SEQ_ANN", null, 5, 5);
        preesistente("GEN_ALTRO", SourceTracker.SRC_XML, "SEQ_ALTRO", null, 3, 30);
        Stato altroPrima = Stato.di(repository.getCachedSequenceMetaData("GEN_ALTRO"));

        parser.startSequenceGenerator(attributiB1());

        assertEquals(2, numeroGeneratori(), "generatori nel repository");
        verificaValoriB1(generatore("GEN_ORD"));
        assertEquals(altroPrima, Stato.di(generatore("GEN_ALTRO")), "GEN_ALTRO deve restare invariato");
    }

    /**
     * B11. Stato: GEN_ORD da annotazione, ma table generator. Input: come B1. Output: un solo
     * generatore GEN_ORD, ora il sequence generator di B1 e non piu' basato su tabella.
     * Fonti: S1 par. 12.2.2.5, S2 (il nome e' globale a tutti i tipi di generatore).
     * Lo stato e' costruito come lo registra il parser delle annotazioni JDBC
     * (AnnotationPersistenceMappingParser.parseTableGenerator), al livello di SequenceMetaData.
     */
    @Test
    @DisplayName("B11 - sostituisce il table generator omonimo da annotazione")
    void b11SostituisceTableGeneratorDaAnnotazione() {
        preesistente("GEN_ORD", SourceTracker.SRC_ANNOTATIONS, null, PLUGIN_TABLE_GENERATOR, 7, 15);

        parser.startSequenceGenerator(attributiB1());

        assertEquals(1, numeroGeneratori(), "generatori nel repository");
        SequenceMetaData gen = generatore("GEN_ORD");
        verificaValoriB1(gen);
        assertNotEquals(PLUGIN_TABLE_GENERATOR, Configurations.getClassName(gen.getSequencePlugin()),
            "GEN_ORD non deve essere piu' basato su tabella");
    }

    // ---------------------------------------------------------------------------------------
    // Test white box: rami scoperti dalla suite black box
    // ---------------------------------------------------------------------------------------

    /**
     * W1. Ramo: riga 1244, !isMappingOverrideMode() vero (ne' modalita' mapping, ne' metadati con
     * mapping override). Input: parser in MODE_META, mapping override false; attributi di B1.
     * La documentazione non dice se in questa modalita' il generatore vada letto: oracolo di sola
     * robustezza, nessuna eccezione e stato coerente (generatore assente, oppure registrato con
     * tutti i valori di B1). Fonte della modalita': Javadoc di isMappingOverrideMode e
     * setMappingOverride.
     */
    @Test
    @DisplayName("W1 - modalita' solo metadati, senza mapping override")
    void w1ModalitaSoloMetadati() {
        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(false);

        Throwable lanciata = esegui(() -> parser.startSequenceGenerator(attributiB1()));

        assertAll(
            () -> assertEquals(null, lanciata, "nessuna eccezione"),
            () -> {
                if (numeroGeneratori() > 0) {
                    assertEquals(1, numeroGeneratori(), "al piu' il generatore GEN_ORD");
                    verificaValoriB1(generatore("GEN_ORD"));
                }
            });
    }

    /**
     * W2. Rami: riga 1249 (log trace attivo) e riga 1253 (generatore gia' presente e log warn
     * attivo). Stato e input: come B10 per GEN_ORD, da annotazione, con trace e warn attivi.
     * Output: lo stesso di B10, perche' il livello di log non cambia il risultato: un solo
     * generatore GEN_ORD con i valori di B1. Fonti: S1 par. 12.2.2.5, M1, J1.
     */
    @Test
    @DisplayName("W2 - log trace e warn attivi, generatore gia' presente")
    void w2LogAttivi() {
        preparaParser(logAttivo(OpenJPAConfiguration.LOG_METADATA));
        preesistente("GEN_ORD", SourceTracker.SRC_ANNOTATIONS, "SEQ_ANN", null, 5, 5);

        parser.startSequenceGenerator(attributiB1());

        assertEquals(1, numeroGeneratori(), "generatori nel repository");
        verificaValoriB1(generatore("GEN_ORD"));
    }

    /**
     * W3. Ramo: riga 1287, elemento corrente di tipo ClassMetaData. Stato: elemento corrente =
     * entita' Ordine. Input: attributi di B1. Output: il generatore GEN_ORD registrato con i valori
     * di B1, perche' il nome del generatore e' globale all'unita' di persistenza anche se il
     * generatore e' definito dentro un'entita'. Fonti: S1 par. 12.2.3.12, specifica cap. 11
     * (SequenceGenerator: "The scope of the generator name is global to the persistence unit").
     */
    @Test
    @DisplayName("W3 - generatore dentro un'entita'")
    void w3DentroEntita() {
        parser.pushElement(entitaOrdine());

        parser.startSequenceGenerator(attributiB1());

        assertEquals(1, numeroGeneratori(), "generatori nel repository");
        verificaValoriB1(generatore("GEN_ORD"));
    }

    /**
     * W4. Ramo: riga 1291, locator presente. Stato: il parser ha ricevuto da SAX la posizione
     * riga 7, colonna 3. Input: attributi di B1. Output: il generatore ha riga 7 e colonna 3.
     * Fonti: Javadoc di SourceTracker (getLineNumber, getColNumber: posizione nel file in cui
     * l'istanza e' stata letta) e di org.xml.sax.Locator.
     */
    @Test
    @DisplayName("W4 - posizione nel documento nota")
    void w4PosizioneNelDocumento() {
        LocatorImpl posizione = new LocatorImpl();
        posizione.setLineNumber(7);
        posizione.setColumnNumber(3);
        parser.setDocumentLocator(posizione);

        parser.startSequenceGenerator(attributiB1());

        SequenceMetaData gen = generatore("GEN_ORD");
        assertAll(
            () -> assertEquals(7, gen.getLineNumber(), "riga"),
            () -> assertEquals(3, gen.getColNumber(), "colonna"));
    }

    // ---------------------------------------------------------------------------------------
    // Test aggiunti dopo il mutation testing (PIT)
    // ---------------------------------------------------------------------------------------

    /**
     * W5. Mutante: riga 1289, setSource rimosso. Stato: come B10 per GEN_ORD, gia' definito da
     * un'annotazione. Input: attributi di B1. Output: il generatore GEN_ORD risulta letto dall'XML.
     * Fonti: Javadoc di SourceTracker.getSourceType ("Return the type of source"), S1 par. 12.2.2.5
     * (l'XML sostituisce il generatore omonimo da annotazione).
     */
    @Test
    @DisplayName("W5 - origine del generatore: XML")
    void w5OrigineXml() {
        preesistente("GEN_ORD", SourceTracker.SRC_ANNOTATIONS, "SEQ_ANN", null, 5, 5);

        parser.startSequenceGenerator(attributiB1());

        assertEquals(SourceTracker.SRC_XML, generatore("GEN_ORD").getSourceType(), "origine del generatore");
    }

    // ---------------------------------------------------------------------------------------
    // Input e verifiche comuni
    // ---------------------------------------------------------------------------------------

    /** Attributi di B1, nell'ordine dello schema: name, sequence-name, catalog, schema, initial-value, allocation-size. */
    private static AttributesImpl attributiB1() {
        return attributi(
            "name", "GEN_ORD",
            "sequence-name", "SEQ_ORD",
            "catalog", "CAT1",
            "schema", "VENDITE",
            "initial-value", "10",
            "allocation-size", "20");
    }

    /** Attributi non qualificati come li riporta un parser SAX: uri "", localName = qName, type CDATA. */
    private static AttributesImpl attributi(String... nomiEValori) {
        AttributesImpl attrs = new AttributesImpl();
        for (int i = 0; i < nomiEValori.length; i += 2)
            attrs.addAttribute("", nomiEValori[i], nomiEValori[i], "CDATA", nomiEValori[i + 1]);
        return attrs;
    }

    private static void verificaValoriB1(SequenceMetaData gen) {
        assertAll(
            () -> assertEquals("SEQ_ORD", gen.getSequence(), "sequenza del database"),
            () -> assertEquals(10, gen.getInitialValue(), "initial value"),
            () -> assertEquals(20, gen.getAllocate(), "allocate"),
            () -> assertEquals("VENDITE", gen.getSchema(), "schema"),
            () -> assertEquals("CAT1", gen.getCatalog(), "catalog"));
    }

    private static void verificaDefault(SequenceMetaData gen, String nomeGeneratore) {
        assertAll(
            () -> assertTrue(gen.isDefaultSequence(), "la sequenza deve essere quella di default"),
            () -> assertEquals(nomeGeneratore, gen.getSequence(), "sequenza di default = nome del generatore"),
            () -> assertUnoTra(1, -1, gen.getInitialValue(), "initial value"),
            () -> assertUnoTra(50, -1, gen.getAllocate(), "allocate"),
            () -> assertNonImpostato(gen.getSchema(), "schema"),
            () -> assertNonImpostato(gen.getCatalog(), "catalog"));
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

    private static void assertUnoTra(int atteso1, int atteso2, int effettivo, String cosa) {
        assertTrue(effettivo == atteso1 || effettivo == atteso2,
            cosa + ": atteso " + atteso1 + " o " + atteso2 + ", ottenuto " + effettivo);
    }

    private static void assertNonImpostato(String valore, String cosa) {
        assertTrue(valore == null || valore.isEmpty(), cosa + ": atteso non impostato, ottenuto " + valore);
    }

    private SequenceMetaData generatore(String nome) {
        SequenceMetaData gen = repository.getCachedSequenceMetaData(nome);
        assertNotNull(gen, "nessun generatore di nome " + nome + " nel repository");
        return gen;
    }

    private int numeroGeneratori() {
        return repository.getSequenceMetaDatas().length;
    }

    /** Valori osservabili di un generatore, per confrontare lo stato prima e dopo la chiamata. */
    private record Stato(String sequenza, String plugin, int initialValue, int allocate,
        int increment, String schema, String catalog, int origine) {

        static Stato di(SequenceMetaData gen) {
            return new Stato(gen.getSequence(), gen.getSequencePlugin(), gen.getInitialValue(),
                gen.getAllocate(), gen.getIncrement(), gen.getSchema(), gen.getCatalog(),
                gen.getSourceType());
        }
    }

    // ---------------------------------------------------------------------------------------
    // Stato iniziale e collaboratori
    // ---------------------------------------------------------------------------------------

    /** Aggiunge al repository un generatore gia' definito, da annotazione o da XML. */
    private void preesistente(String nome, int origine, String sequenza, String plugin,
        int initialValue, int allocate) {
        SequenceMetaData gen = repository.addSequenceMetaData(nome);
        if (sequenza != null)
            gen.setSequence(sequenza);
        if (plugin != null)
            gen.setSequencePlugin(plugin);
        gen.setInitialValue(initialValue);
        gen.setAllocate(allocate);
        gen.setSource(null, null, origine);
    }

    /**
     * Repository con i metodi per i generatori coerenti con MetaDataRepository: aggiunta,
     * ricerca, elenco e rimozione condividono la stessa mappa. Non ci sono classi registrate,
     * quindi la ricerca di un nome assente non carica altri metadati. Il livello di validazione
     * e' quello di default di un repository reale.
     */
    private static MetaDataRepository repositoryCoerente(OpenJPAConfiguration conf) {
        MetaDataRepository repo = mock(MetaDataRepository.class,
            withSettings().defaultAnswer(stretto("MetaDataRepository")));
        Map<String, SequenceMetaData> generatori = new LinkedHashMap<>();
        SequenceMetaData[] sistema = new SequenceMetaData[1];

        doReturn(conf).when(repo).getConfiguration();
        doReturn(MetaDataRepository.VALIDATE_META | MetaDataRepository.VALIDATE_UNENHANCED)
            .when(repo).getValidate();
        doReturn(factorySenzaSchemaDiDefault()).when(repo).getMetaDataFactory();
        doAnswer(inv -> {
            String nome = inv.getArgument(0);
            SequenceMetaData gen = new SequenceMetaData(nome, repo);
            generatori.put(nome, gen);
            return gen;
        }).when(repo).addSequenceMetaData(nullable(String.class));
        doAnswer(inv -> generatori.get(inv.<String>getArgument(0)))
            .when(repo).getCachedSequenceMetaData(nullable(String.class));
        doAnswer(inv -> {
            String nome = inv.getArgument(0);
            boolean deveEsistere = inv.getArgument(2);
            SequenceMetaData gen = (nome == null) ? null : generatori.get(nome);
            if (gen == null && SequenceMetaData.NAME_SYSTEM.equals(nome)) {
                if (sistema[0] == null)
                    sistema[0] = new SequenceMetaData(nome, repo);
                return sistema[0];
            }
            if (gen == null && deveEsistere)
                throw new MetaDataException("no-named-sequence: " + nome);
            return gen;
        }).when(repo).getSequenceMetaData(nullable(String.class), nullable(ClassLoader.class), anyBoolean());
        doAnswer(inv -> generatori.values().toArray(new SequenceMetaData[0]))
            .when(repo).getSequenceMetaDatas();
        doAnswer(inv -> {
            SequenceMetaData gen = inv.getArgument(0);
            return gen != null && generatori.remove(gen.getName()) != null;
        }).when(repo).removeSequenceMetaData(nullable(SequenceMetaData.class));
        doAnswer(inv -> {
            String nome = inv.getArgument(0);
            return nome != null && generatori.remove(nome) != null;
        }).when(repo).removeSequenceMetaData(nullable(String.class));
        return repo;
    }

    /** Configurazione: mock stretto, con stub coerenti con OpenJPAConfigurationImpl. */
    private static OpenJPAConfiguration configurazioneCoerente(Log log) {
        OpenJPAConfiguration conf = mock(OpenJPAConfiguration.class,
            withSettings().defaultAnswer(stretto("OpenJPAConfiguration")));
        doReturn(log).when(conf).getLog(OpenJPAConfiguration.LOG_METADATA);
        // Compatibility contiene solo opzioni: e' reale, con le due opzioni che
        // PersistenceProductDerivation attiva per JPA 2.0 e successive.
        Compatibility compatibilita = new Compatibility();
        compatibilita.setAbstractMappingUniDirectional(true);
        compatibilita.setNonDefaultMappingAllowed(true);
        doReturn(compatibilita).when(conf).getCompatibilityInstance();
        return conf;
    }

    /** Canale di log con trace e warn attivi; i messaggi vengono accettati e scartati. */
    private static Log logAttivo(String canale) {
        Log log = logDisattivato(canale);
        doReturn(true).when(log).isTraceEnabled();
        doReturn(true).when(log).isWarnEnabled();
        return log;
    }

    /**
     * Canale di log con tutti i livelli disattivati, come quello di NoneLogFactory: i messaggi
     * vengono accettati e scartati.
     */
    private static Log logDisattivato(String canale) {
        Log log = mock(Log.class, withSettings().defaultAnswer(stretto("Log(" + canale + ")")));
        doReturn(false).when(log).isTraceEnabled();
        doReturn(false).when(log).isInfoEnabled();
        doReturn(false).when(log).isWarnEnabled();
        doReturn(false).when(log).isErrorEnabled();
        doReturn(false).when(log).isFatalEnabled();
        doNothing().when(log).trace(nullable(Object.class));
        doNothing().when(log).trace(nullable(Object.class), nullable(Throwable.class));
        doNothing().when(log).info(nullable(Object.class));
        doNothing().when(log).info(nullable(Object.class), nullable(Throwable.class));
        doNothing().when(log).warn(nullable(Object.class));
        doNothing().when(log).warn(nullable(Object.class), nullable(Throwable.class));
        doNothing().when(log).error(nullable(Object.class));
        doNothing().when(log).error(nullable(Object.class), nullable(Throwable.class));
        doNothing().when(log).fatal(nullable(Object.class));
        doNothing().when(log).fatal(nullable(Object.class), nullable(Throwable.class));
        return log;
    }

    /**
     * Factory dei metadati i cui default non hanno uno schema di default, come
     * PersistenceMetaDataDefaults quando l'unita' di persistenza non ne dichiara uno.
     * SequenceMetaData.setSchema la consulta quando lo schema e' null o vuoto.
     */
    private static MetaDataFactory factorySenzaSchemaDiDefault() {
        MetaDataDefaults defaults = mock(MetaDataDefaults.class,
            withSettings().defaultAnswer(stretto("MetaDataDefaults")));
        doReturn(null).when(defaults).getDefaultSchema();
        // in un ambiente JPA la factory del repository e' una PersistenceMetaDataFactory
        MetaDataFactory factory = mock(PersistenceMetaDataFactory.class,
            withSettings().defaultAnswer(stretto("PersistenceMetaDataFactory")));
        doReturn(defaults).when(factory).getDefaults();
        return factory;
    }

    /** Metadati dell'entita' Ordine: nome dell'entita' (alias del tipo) Ordine. */
    private ClassMetaData entitaOrdine() {
        ClassMetaData meta = mock(ClassMetaData.class, withSettings().defaultAnswer(stretto("ClassMetaData(Ordine)")));
        doReturn(Ordine.class).when(meta).getDescribedType();
        doReturn("Ordine").when(meta).getTypeAlias();
        doReturn(repository).when(meta).getRepository();
        return meta;
    }

    /** Metadati del campo id, chiave primaria dell'entita' indicata. */
    private FieldMetaData chiavePrimariaDi(ClassMetaData entita) {
        FieldMetaData id = mock(FieldMetaData.class, withSettings().defaultAnswer(stretto("FieldMetaData(Ordine.id)")));
        doReturn("id").when(id).getName();
        doReturn(true).when(id).isPrimaryKey();
        doReturn(long.class).when(id).getDeclaredType();
        doReturn(entita).when(id).getDefiningMetaData();
        doReturn(entita).when(id).getDeclaringMetaData();
        doReturn(repository).when(id).getRepository();
        return id;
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

    /** Classe dell'entita' Ordine usata come contesto in B8 e B9. */
    static class Ordine {
        long id;
    }
}
