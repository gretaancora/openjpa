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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.withSettings;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;

import org.apache.openjpa.conf.Compatibility;
import org.apache.openjpa.conf.OpenJPAConfiguration;
import org.apache.openjpa.lib.conf.IntValue;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.lib.meta.SourceTracker;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
import org.apache.openjpa.meta.MetaDataDefaults;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.meta.ValueMetaData;
import org.apache.openjpa.meta.ValueMetaDataImpl;
import org.apache.openjpa.persistence.startclass.BaseDocumento;
import org.apache.openjpa.persistence.startclass.Indirizzo;
import org.apache.openjpa.persistence.startclass.Ordine;
import org.apache.openjpa.persistence.startclass.OrdineAnnotato;
import org.apache.openjpa.persistence.startclass.OrdineSpedito;
import org.apache.openjpa.util.MetaDataException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.mockito.stubbing.Answer;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.LocatorImpl;

/**
 * Suite dopo il mutation testing (PIT) di {@link XMLPersistenceMetaDataParser#startClass}.
 *
 * <p>Parte dalla suite white box (XMLPersistenceMetaDataParserStartClassWhiteBoxTest), che resta
 * invariata per confrontare le misure prima e dopo, e aggiunge i test che uccidono i mutanti
 * sopravvissuti. Ogni test aggiunto o corretto riporta i mutanti che uccide, con la riga del sorgente.
 * L'oracolo viene dalla documentazione oppure, dove e' indicato, e' di sola robustezza. Modifiche
 * rispetto alla suite white box:
 * <ul>
 * <li>B4 corretto (riga 1159): "embeddable" si verifica anche con isEmbeddable(), per lo stesso motivo
 *     di B3, perche' isEmbeddedOnly() vale true anche per una mapped superclass;</li>
 * <li>valore restituito: la suite white box lo riteneva non documentato, ma lo definisce la Javadoc di
 *     CFMetaDataParser.startClass ("Return false to skip class element and its contents"). Lo
 *     verificano W3 (corretto, riga 1087) e W17 (riga 1179); W2 e W12 (corretti, righe 1078 e 1111), a
 *     oracolo di robustezza, ne verificano la coerenza con l'elemento corrente;</li>
 * <li>W17-W26 aggiunti: origine XML, posizione nell'elenco, stato lasciato dalla classe precedente,
 *     modalita' di lettura, campi non elencati, class loader d'ambiente, embeddable rimandato, punto
 *     di estensione per il mapping e commenti.</li>
 * </ul>
 * Mutanti del metodo ancora vivi:
 * <ul>
 * <li>1091, 1092, 1100, 1101, 1102, 1104, 1105: cambiano solo i messaggi di log, che nessuna fonte
 *     definisce;</li>
 * <li>1126: nessuna fonte dice se metadata-complete renda espliciti i campi non elencati.</li>
 * </ul>
 *
 * <p>Descrizione della suite white box di partenza:
 *
 * <p>Suite raffinata (white box) di {@link XMLPersistenceMetaDataParser#startClass}.
 *
 * <p>Contiene i test della suite black box (XMLPersistenceMetaDataParserStartClassTest, tag
 * blackbox) con le correzioni decise leggendo il codice, e i test W che coprono i rami rimasti
 * scoperti:
 * <ul>
 * <li>B3: "non embeddable" si verifica con isEmbeddable() e non con isEmbeddedOnly(). Il metodo,
 *     come il parser delle annotazioni, marca embedded-only ogni tipo che non e' un'entita' (mapped
 *     superclass ed embeddable): assunzione black box fallace sull'osservabile;</li>
 * <li>R1 tolto: input non producibile, perche' CFMetaDataParser.startElement chiama startClass solo
 *     per entity, embeddable e mapped-superclass (isClassElementName);</li>
 * <li>R3 e R5 spostati in integrazione: l'interfaccia come entita' viene rifiutata alla risoluzione
 *     dei metadati (ClassMetaData lancia MetaDataException "interface"), e l'unicita' dei nomi delle
 *     entita' e' gestita da MetaDataRepository, che tollera piu' classi con lo stesso alias.</li>
 * </ul>
 * I test W riportano il ramo coperto e la riga; l'input e' scelto dal codice, l'oracolo viene
 * dalla documentazione oppure e' di sola robustezza. La classe definita due volte nei file di
 * mapping (righe 1100-1107, isDuplicateClass) e' un caso che la specifica dichiara non definito:
 * tolta dalla logica di business del black box, qui e' coperta con oracolo di sola robustezza
 * (W15, W16), come la rilettura dello stesso elemento (W12, W14).
 * Lo stub di populate scopre i campi persistenti, come gia' nei test di parseField, perche' W8
 * richiede che la classe abbia dei campi.
 *
 * <p>Descrizione della suite black box di partenza:
 *
 * Test di unita' black box di {@link XMLPersistenceMetaDataParser#startClass}.
 *
 * <p>Ogni test e' una tupla (input, output atteso). L'output atteso viene solo da queste fonti,
 * mai dal codice o dai commenti della classe sotto test o dei collaboratori:
 * <ul>
 * <li>[S1] Jakarta Persistence 3.2: par. 12.2.2.11-13 (entity, mapped-superclass, embeddable),
 *     12.2.3.1-4 (metadata-complete, access, cacheable e name di entity), 12.2.4 e 12.2.5;</li>
 * <li>[S3] Jakarta Persistence 3.2, cap. 4: nomi delle entita' unici, identificatori riservati;</li>
 * <li>[S4] Javadoc di jakarta.persistence.Entity;</li>
 * <li>[X] orm_3_2.xsd (tipi entity, mapped-superclass, embeddable, access-type, xsd:boolean);</li>
 * <li>[J2] Javadoc SAX di Attributes; [J4] Javadoc di XMLPersistenceMetaDataParser.setAnnotationParser;
 *     [J5] Javadoc di ClassMetaData e AccessCode.</li>
 * </ul>
 *
 * <p>Configurazione comune: parser in MODE_ALL, mapping override false, nessun elemento corrente,
 * nessun elemento package nel documento, repository vuoto, attributi in un AttributesImpl reale con
 * uri "", localName = qName e type CDATA. Il parser delle annotazioni e' presente, come in un
 * ambiente JPA reale (la factory dei metadati ne fornisce sempre uno): le classi di B1-B5 non hanno
 * annotazioni, quella di B6-B8 si'.
 *
 * <p>Collaboratori: configurazione, log, repository, factory (PersistenceMetaDataFactory, il tipo che
 * il repository ha in un ambiente JPA) e default dei metadati e parser delle annotazioni sono mock
 * "stretti", con stub coerenti con il codice dei collaboratori; una chiamata
 * a un metodo senza stub lancia {@link ChiamataNonPrevista}, un Error che non viene scambiato per un
 * esito del test. ClassMetaData, che contiene il risultato, e Compatibility sono reali.
 *
 * <p>L'output si osserva sui metadati della classe nel repository: nome dell'entita' (getTypeAlias),
 * mapped superclass (isAbstract), embeddable (isEmbeddedOnly), accesso (bit FIELD e PROPERTY di
 * getAccessType), cache (getCacheEnabled, a tre stati). Il valore boolean restituito non e'
 * documentato e non viene verificato.
 */
class XMLPersistenceMetaDataParserStartClassMutationTest {

    private OpenJPAConfiguration conf;
    private PersistenceMetaDataFactory factory;
    private MetaDataRepository repository;
    private AnnotationPersistenceMetaDataParser annotazioni;
    /**
     * Modalita' del parser delle annotazioni: XMLPersistenceMetaDataParser.setMode la propaga al
     * parser delle annotazioni, quindi nel flusso reale le due modalita' coincidono.
     */
    private int modoAnnotazioni;
    private XMLPersistenceMetaDataParser parser;

    @BeforeEach
    void preparaParser() {
        preparaParser(logDisattivato(OpenJPAConfiguration.LOG_METADATA));
    }

    /** Parser, repository, factory e configurazione coerenti, con il canale di log dato. */
    private void preparaParser(Log log) {
        modoAnnotazioni = MetaDataModes.MODE_ALL;
        conf = configurazioneCoerente(log);
        factory = factoryCoerente();
        repository = repositoryCoerente(conf, factory);
        annotazioni = parserAnnotazioniCoerente();
        doReturn(annotazioni).when(factory).getAnnotationParser();
        parser = new XMLPersistenceMetaDataParser(conf);
        parser.setRepository(repository);
        parser.setClassLoader(getClass().getClassLoader());
        parser.setMode(MetaDataModes.MODE_ALL);
        parser.setMappingOverride(false);
        parser.setAnnotationParser(annotazioni);
    }

    // ---------------------------------------------------------------------------------------
    // Test di logica di business
    // ---------------------------------------------------------------------------------------

    /**
     * B1. Input: entity con class = Ordine (nome completo), name = OrdineXml, access = FIELD,
     * cacheable = true, metadata-complete = false, nell'ordine dello schema. Output: metadati di
     * Ordine registrati con nome dell'entita' OrdineXml, accesso FIELD, cache abilitata, non
     * embeddable e non mapped superclass. Fonti: X, S1 par. 12.2.3.2-4, J5.
     */
    @Test
    @DisplayName("B1 - entity con tutti gli attributi validi")
    void b1EntityTuttiGliAttributi() throws Exception {
        parser.startClass("entity", attributi(
            "name", "OrdineXml",
            "class", Ordine.class.getName(),
            "access", "FIELD",
            "cacheable", "true",
            "metadata-complete", "false"));

        verificaB1(metadati(Ordine.class));
    }

    /**
     * B2. Input: entity con il solo class = Cliente, nome semplice di una classe del package di
     * default. Output: nome dell'entita' Cliente (nome non qualificato della classe); cache non
     * impostata esplicitamente. Fonti: S4 (nome di default), S1 par. 12.2.2.11, J5 (getCacheEnabled
     * restituisce null se nessuno stato e' stato impostato e non c'e' superclasse).
     */
    @Test
    @DisplayName("B2 - entity con il solo class: nome di default")
    void b2EntitySoloClass() throws Exception {
        Class<?> cliente = Class.forName("Cliente");

        parser.startClass("entity", attributi("class", "Cliente"));

        ClassMetaData meta = metadati(cliente);
        assertAll(
            () -> assertEquals("Cliente", meta.getTypeAlias(), "nome dell'entita'"),
            () -> assertNull(meta.getCacheEnabled(), "cache non impostata esplicitamente"),
            () -> assertFalse(meta.isEmbeddedOnly(), "non embeddable"),
            () -> assertFalse(meta.isAbstract(), "non mapped superclass"));
    }

    /**
     * B3. Input: mapped-superclass con class = BaseDocumento (ha una proprieta' JavaBean) e
     * access = PROPERTY. Output: registrata come mapped superclass, non embeddable (correzione: si
     * verifica isEmbeddable(), vedi l'intestazione), accesso PROPERTY. Fonti: X, S1 par. 12.2.2.12 e 12.2.4.2.
     */
    @Test
    @DisplayName("B3 - mapped-superclass con accesso PROPERTY")
    void b3MappedSuperclass() throws Exception {
        parser.startClass("mapped-superclass", attributi(
            "class", BaseDocumento.class.getName(),
            "access", "PROPERTY"));

        ClassMetaData meta = metadati(BaseDocumento.class);
        assertAll(
            () -> assertTrue(meta.isAbstract(), "mapped superclass"),
            () -> assertFalse(meta.isEmbeddable(), "non embeddable"),
            () -> assertTrue(AccessCode.isProperty(meta.getAccessType()), "accesso PROPERTY"),
            () -> assertFalse(AccessCode.isField(meta.getAccessType()), "accesso non FIELD"));
    }

    /**
     * B4. Input: embeddable con metadata-complete = true, access = FIELD, class = Indirizzo, in
     * ordine diverso dallo schema. Output: embeddable (correzione: si verifica anche isEmbeddable(),
     * mutante della riga 1159; vedi l'intestazione), accesso FIELD. Fonti: X,
     * S1 par. 12.2.2.13 e 12.2.5, J2 (l'ordine degli attributi non e' significativo), J5.
     */
    @Test
    @DisplayName("B4 - embeddable, attributi in ordine diverso dallo schema")
    void b4Embeddable() throws Exception {
        parser.startClass("embeddable", attributi(
            "metadata-complete", "true",
            "access", "FIELD",
            "class", Indirizzo.class.getName()));

        ClassMetaData meta = metadati(Indirizzo.class);
        assertAll(
            () -> assertTrue(meta.isEmbeddable(), "embeddable"),
            () -> assertTrue(meta.isEmbeddedOnly(), "solo embeddable"),
            () -> assertTrue(AccessCode.isField(meta.getAccessType()), "accesso FIELD"),
            () -> assertFalse(AccessCode.isProperty(meta.getAccessType()), "accesso non PROPERTY"));
    }

    /**
     * B5. Input: entity con class = Ordine e cacheable = 1. Output: cache abilitata, perche' 1 e'
     * true nello spazio lessicale di xsd:boolean. Fonti: X, J5.
     */
    @Test
    @DisplayName("B5 - cacheable=1 vale true")
    @Tag("known-failures") // difetto D4
    void b5CacheableUno() throws Exception {
        parser.startClass("entity", attributi("class", Ordine.class.getName(), "cacheable", "1"));

        assertEquals(Boolean.TRUE, metadati(Ordine.class).getCacheEnabled(), "cache");
    }

    /**
     * B6. Stato: OrdineAnnotato ha @Entity(name = "OrdineAnn") e
     * @Cacheable(false). Input: entity con class = OrdineAnnotato, name = OrdineXml,
     * cacheable = true. Output: nome dell'entita' OrdineXml e cache abilitata: l'XML sovrascrive le
     * annotazioni. Fonti: J4 (prima le annotazioni, poi l'XML), S1 par. 12.2.3.3-4.
     */
    @Test
    @DisplayName("B6 - l'XML sovrascrive nome e cache delle annotazioni")
    void b6XmlSovrascriveAnnotazioni() throws Exception {
        parser.startClass("entity", attributi(
            "name", "OrdineXml",
            "class", OrdineAnnotato.class.getName(),
            "cacheable", "true"));

        ClassMetaData meta = metadati(OrdineAnnotato.class);
        assertAll(
            () -> assertEquals("OrdineXml", meta.getTypeAlias(), "nome dell'entita'"),
            () -> assertEquals(Boolean.TRUE, meta.getCacheEnabled(), "cache"));
    }

    /**
     * B7. Stato: come B6. Input: entity con il solo class = OrdineAnnotato. Output: nome
     * dell'entita' OrdineAnn e cache disabilitata: restano i valori delle annotazioni.
     * Fonti: J4, S1 par. 12.2.3.1 (senza metadata-complete l'XML sovrascrive solo cio' che specifica).
     */
    @Test
    @DisplayName("B7 - senza attributi nell'XML restano i valori delle annotazioni")
    void b7RestanoLeAnnotazioni() throws Exception {
        parser.startClass("entity", attributi("class", OrdineAnnotato.class.getName()));

        ClassMetaData meta = metadati(OrdineAnnotato.class);
        assertAll(
            () -> assertEquals("OrdineAnn", meta.getTypeAlias(), "nome dell'entita'"),
            () -> assertEquals(Boolean.FALSE, meta.getCacheEnabled(), "cache"));
    }

    /**
     * B8. Stato: come B6. Input: entity con class = OrdineAnnotato e metadata-complete = true.
     * Output: le annotazioni sono ignorate: nome dell'entita' OrdineAnnotato (default) e cache non
     * impostata esplicitamente. Fonti: S1 par. 12.2.3.1, S4, J5.
     */
    @Test
    @DisplayName("B8 - metadata-complete=true ignora le annotazioni")
    void b8MetadataCompleteIgnoraAnnotazioni() throws Exception {
        parser.startClass("entity", attributi(
            "class", OrdineAnnotato.class.getName(),
            "metadata-complete", "true"));

        ClassMetaData meta = metadati(OrdineAnnotato.class);
        assertAll(
            () -> assertEquals("OrdineAnnotato", meta.getTypeAlias(), "nome dell'entita' di default"),
            () -> assertNull(meta.getCacheEnabled(), "cache non impostata esplicitamente"));
    }

    // ---------------------------------------------------------------------------------------
    // Test white box: rami scoperti dalla suite black box
    // ---------------------------------------------------------------------------------------

    /**
     * W1. Ramo: riga 1069, XML mapping metadata complete (falso il secondo ramo dell'if). Stato:
     * il parser ha letto l'elemento xml-mapping-metadata-complete. Input: entity OrdineAnnotato senza
     * name e senza cacheable. Output: le annotazioni sono ignorate, quindi nome dell'entita' di
     * default OrdineAnnotato (non OrdineAnn) e cache non impostata (non FALSE come da @Cacheable).
     * Fonti: X (xml-mapping-metadata-complete: le annotazioni delle classi dell'unita' di persistenza
     * sono ignorate), S1 par. 12.2.1, S4, J5.
     */
    @Test
    @DisplayName("W1 - xml-mapping-metadata-complete: annotazioni ignorate")
    void w1XmlMappingMetadataComplete() throws Exception {
        parser.startSystemElement("xml-mapping-metadata-complete", new AttributesImpl());

        parser.startClass("entity", attributi("class", OrdineAnnotato.class.getName()));

        ClassMetaData meta = metadati(OrdineAnnotato.class);
        assertAll(
            () -> assertEquals("OrdineAnnotato", meta.getTypeAlias(), "nome dell'entita' di default"),
            () -> assertNull(meta.getCacheEnabled(), "cache non impostata"));
    }

    /**
     * W2. Ramo: riga 1077, classe gia' nella lista di parsing attiva. Quando il parsing di una
     * classe richiede di caricarne un'altra, PersistenceMetaDataFactory.getXMLParser mette da parte il
     * parser occupato e ne crea uno annidato, a cui passa con addToParseList le classi che il parser
     * esterno sta gia' leggendo, cosi' che quello annidato non le rilegga. Stato: Ordine nella lista.
     * Input: attributi di B1. Il comportamento e' descritto solo da commenti del codice, non da una
     * Javadoc: oracolo di sola robustezza, nessuna eccezione e stato coerente (metadati di Ordine
     * assenti, oppure con i valori di B1; valore restituito coerente con l'elemento corrente, mutante
     * della riga 1078, vedi verificaRestituitoCoerente).
     */
    @Test
    @DisplayName("W2 - classe gia' nella lista di parsing attiva")
    void w2ClasseNellaListaDiParsing() {
        parser.addToParseList(Ordine.class);

        boolean[] restituito = new boolean[1];
        Throwable lanciata = esegui(() -> restituito[0] = parser.startClass("entity", attributiB1()));

        assertAll(
            () -> assertNull(lanciata, "nessuna eccezione"),
            () -> verificaRestituitoCoerente(restituito[0]),
            () -> {
                ClassMetaData meta = repository.getCachedMetaData(Ordine.class);
                if (meta != null)
                    verificaB1(meta);
            });
    }

    /**
     * W3. Ramo: righe 1081-1084, MODE_QUERY con ParseAnnotationsForQueryMode attivo e parser delle
     * annotazioni presente. Stato: metadati di OrdineAnnotato gia' caricati in modalita' metadati.
     * Input: entity OrdineAnnotato. Output: le annotazioni della classe sono rilette in modalita'
     * query, quindi i metadati risultano caricati anche in modalita' query; il metodo restituisce true,
     * perche' il contenuto dell'elemento, dove stanno le named-query, va letto (mutante della riga
     * 1087). Fonti: Javadoc di Compatibility.getParseAnnotationsForQueryMode ("true if the annotations
     * should be re-parsed when resolving MetaData in MODE_QUERY"), di ClassMetaData.getSourceMode e di
     * CFMetaDataParser.startClass, X (named-query dentro entity).
     */
    @Test
    @DisplayName("W3 - modalita' query con rilettura delle annotazioni")
    void w3ModalitaQueryConAnnotazioni() throws Exception {
        ClassMetaData meta = metadatiGiaCaricati(OrdineAnnotato.class);
        parser.setMode(MetaDataModes.MODE_QUERY);
        conf.getCompatibilityInstance().setParseAnnotationsForQueryMode(true);

        boolean restituito = parser.startClass("entity", attributi("class", OrdineAnnotato.class.getName()));

        assertAll(
            () -> assertTrue((meta.getSourceMode() & MetaDataModes.MODE_QUERY) != 0,
                "caricati in modalita' query"),
            () -> assertTrue(restituito, "il contenuto dell'elemento va letto"));
    }

    /**
     * W4. Ramo: riga 1082 falsa, MODE_QUERY con ParseAnnotationsForQueryMode disattivato. Stato e
     * input come W3. Output: le annotazioni non sono rilette, quindi i metadati non risultano
     * caricati in modalita' query. Fonti: come W3.
     */
    @Test
    @DisplayName("W4 - modalita' query senza rilettura delle annotazioni")
    void w4ModalitaQuerySenzaAnnotazioni() throws Exception {
        ClassMetaData meta = metadatiGiaCaricati(OrdineAnnotato.class);
        parser.setMode(MetaDataModes.MODE_QUERY);
        conf.getCompatibilityInstance().setParseAnnotationsForQueryMode(false);

        parser.startClass("entity", attributi("class", OrdineAnnotato.class.getName()));

        assertEquals(0, meta.getSourceMode() & MetaDataModes.MODE_QUERY, "non caricati in modalita' query");
    }

    /**
     * W5. Ramo: riga 1083 falsa, MODE_QUERY con ParseAnnotationsForQueryMode attivo ma
     * metadata-complete = true. Stato come W3. Input: entity OrdineAnnotato con metadata-complete =
     * true. Output: le annotazioni della classe sono ignorate, quindi i metadati non risultano
     * caricati in modalita' query. Fonti: S1 par. 12.2.3.1 (metadata-complete), come W3.
     */
    @Test
    @DisplayName("W5 - modalita' query con metadata-complete")
    void w5ModalitaQueryMetadataComplete() throws Exception {
        ClassMetaData meta = metadatiGiaCaricati(OrdineAnnotato.class);
        parser.setMode(MetaDataModes.MODE_QUERY);
        conf.getCompatibilityInstance().setParseAnnotationsForQueryMode(true);

        parser.startClass("entity", attributi("class", OrdineAnnotato.class.getName(),
            "metadata-complete", "true"));

        assertEquals(0, meta.getSourceMode() & MetaDataModes.MODE_QUERY, "non caricati in modalita' query");
    }

    /**
     * W6. Ramo: riga 1091, log trace attivo. Input: attributi di B1. Output: lo stesso di B1,
     * perche' il livello di log non cambia il risultato. Fonti: come B1.
     */
    @Test
    @DisplayName("W6 - log trace attivo")
    void w6LogTraceAttivo() throws Exception {
        preparaParser(logTraceAttivo(OpenJPAConfiguration.LOG_METADATA));

        parser.startClass("entity", attributiB1());

        verificaB1(metadati(Ordine.class));
    }

    /**
     * W7. Rami: riga 1096 (metadati presenti, ma non caricati in nessuna modalita') e riga 1115
     * falsa. Stato: i metadati di Ordine sono gia' nel repository ma non sono stati caricati in
     * nessuna modalita' (modalita' NONE, quella che i parser impostano subito dopo averli creati; un
     * ClassMetaData nuovo dichiara invece META e MAPPING). Input: attributi di B1. Output: gli
     * stessi metadati, con i valori dell'XML di B1. Fonti: come B1 (l'elemento entity definisce i
     * metadati della classe), Javadoc di ClassMetaData.getSourceMode.
     */
    @Test
    @DisplayName("W7 - metadati gia' presenti ma non ancora caricati")
    void w7MetadatiPresentiNonCaricati() throws Exception {
        ClassMetaData presenti = repository.addMetaData(Ordine.class);
        presenti.setSourceMode(MetaDataModes.MODE_NONE);

        parser.startClass("entity", attributiB1());

        assertSame(presenti, metadati(Ordine.class), "gli stessi metadati");
        verificaB1(presenti);
    }

    /**
     * W8. Ramo: riga 1125, metadata-complete = true con campi persistenti. Stato: OrdineAnnotato ha
     * @Entity(name = "OrdineAnn"), @Cacheable(false) e il campo id. Input: entity OrdineAnnotato con
     * metadata-complete = true, name = OrdineXml e cacheable = true. Output: la classe e' letta e i
     * suoi metadati sono quelli dichiarati dall'XML, perche' le annotazioni sono ignorate e l'XML e'
     * l'unica fonte: nome OrdineXml e cache abilitata; il campo id resta tra i campi della classe.
     * Fonti: S1 par. 12.2.3.1 (metadata-complete), J5.
     */
    @Test
    @DisplayName("W8 - metadata-complete con campi: valgono solo i valori dell'XML")
    void w8MetadataCompleteConCampi() throws Exception {
        parser.startClass("entity", attributi(
            "class", OrdineAnnotato.class.getName(),
            "name", "OrdineXml",
            "cacheable", "true",
            "metadata-complete", "true"));

        ClassMetaData meta = metadati(OrdineAnnotato.class);
        assertAll(
            () -> assertEquals("OrdineXml", meta.getTypeAlias(), "nome dell'entita' dall'XML"),
            () -> assertEquals(Boolean.TRUE, meta.getCacheEnabled(), "cache dall'XML"),
            () -> assertNotNull(meta.getDeclaredField("id"), "il campo id resta tra i campi"));
    }

    /**
     * W9. Rami: righe 1144 e 1147, posizione nel documento nota. Stato: SAX ha comunicato riga 9 e
     * colonna 4. Input: attributi di B1. Output: i metadati hanno riga 9 e colonna 4. Fonti: Javadoc
     * di SourceTracker (getLineNumber, getColNumber) e di org.xml.sax.Locator.
     */
    @Test
    @DisplayName("W9 - posizione nel documento nota")
    void w9PosizioneNelDocumento() throws Exception {
        LocatorImpl posizione = new LocatorImpl();
        posizione.setSystemId("orm.xml");
        posizione.setLineNumber(9);
        posizione.setColumnNumber(4);
        parser.setDocumentLocator(posizione);

        parser.startClass("entity", attributiB1());

        ClassMetaData meta = metadati(Ordine.class);
        assertAll(
            () -> assertEquals(9, meta.getLineNumber(), "riga"),
            () -> assertEquals(4, meta.getColNumber(), "colonna"));
    }

    /**
     * W10. Rami: riga 1098 con modalita' mapping assente e righe 1168, 1170 e 1172 false; solo
     * MODE_META (mapping override false). Stato: metadati di Ordine presenti ma non caricati in
     * nessuna modalita' (come W7). Input: attributi di B1. Output: i valori di B1; i metadati
     * risultano caricati solo in modalita' metadati. Fonti: come B1; Javadoc di
     * ClassMetaData.getSourceMode ("The source mode this metadata has been loaded under").
     */
    @Test
    @DisplayName("W10 - solo modalita' metadati")
    void w10SoloModalitaMetadati() throws Exception {
        repository.addMetaData(Ordine.class).setSourceMode(MetaDataModes.MODE_NONE);
        parser.setMode(MetaDataModes.MODE_META);

        parser.startClass("entity", attributiB1());

        ClassMetaData meta = metadati(Ordine.class);
        int modo = meta.getSourceMode();
        assertAll(
            () -> verificaB1(meta),
            () -> assertTrue((modo & MetaDataModes.MODE_META) != 0, "caricati in modalita' metadati"),
            () -> assertEquals(0, modo & MetaDataModes.MODE_MAPPING, "non in modalita' mapping"),
            () -> assertEquals(0, modo & MetaDataModes.MODE_QUERY, "non in modalita' query"));
    }

    /**
     * W11. Ramo: riga 1142 falsa, solo MODE_MAPPING. Input: attributi di B1. Output: i metadati
     * risultano caricati in modalita' mapping e non in modalita' metadati (Javadoc di
     * ClassMetaData.getSourceMode); per il resto la documentazione non dice nulla: nessuna
     * eccezione.
     */
    @Test
    @DisplayName("W11 - solo modalita' mapping")
    void w11SoloModalitaMapping() throws Exception {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        Throwable lanciata = esegui(() -> parser.startClass("entity", attributiB1()));

        assertNull(lanciata, "nessuna eccezione");
        int modo = metadati(Ordine.class).getSourceMode();
        assertAll(
            () -> assertTrue((modo & MetaDataModes.MODE_MAPPING) != 0, "caricati in modalita' mapping"),
            () -> assertEquals(0, modo & MetaDataModes.MODE_META, "non in modalita' metadati"));
    }

    /**
     * W12. Rami: riga 1097 vera (metadati gia' caricati in modalita' metadati) e riga 1100 falsa
     * (non e' una definizione duplicata). Stato: i metadati di Ordine, con i valori di B1, sono gia'
     * stati caricati in modalita' metadati dallo stesso elemento che il parser sta leggendo (stessa
     * sorgente e stessa riga), come quando lo stesso documento viene riletto. Input: attributi di
     * B1. Il caso non e' documentato: oracolo di sola robustezza, nessuna eccezione e stato
     * coerente (gli stessi metadati, con i valori di B1; valore restituito coerente con l'elemento
     * corrente, mutante della riga 1111, vedi verificaRestituitoCoerente).
     */
    @Test
    @DisplayName("W12 - stesso elemento riletto in modalita' metadati")
    void w12ElementoRilettoModalitaMetadati() {
        ClassMetaData presenti = metadatiCaricatiDaB1(MetaDataModes.MODE_META);

        boolean[] restituito = new boolean[1];
        Throwable lanciata = esegui(() -> restituito[0] = parser.startClass("entity", attributiB1()));

        assertAll(
            () -> assertNull(lanciata, "nessuna eccezione"),
            () -> verificaRestituitoCoerente(restituito[0]),
            () -> assertSame(presenti, metadati(Ordine.class), "gli stessi metadati"),
            () -> verificaB1(presenti));
    }

    /**
     * W13. Rami: riga 1097 falsa per la modalita' (solo MODE_MAPPING) e riga 1098 falsa per la
     * sorgente. Stato: i metadati di Ordine, con i valori di B1, sono gia' stati caricati in
     * modalita' metadati, come dopo la prima passata sul documento. Input: attributi di B1, seconda
     * passata in modalita' mapping. Output: gli stessi metadati, ora caricati sia in modalita'
     * metadati sia in modalita' mapping, con i valori della prima passata. Fonti: Javadoc di
     * ClassMetaData.getSourceMode e di MetaDataModes.
     */
    @Test
    @DisplayName("W13 - seconda passata in modalita' mapping")
    void w13SecondaPassataModalitaMapping() throws Exception {
        ClassMetaData presenti = metadatiCaricatiDaB1(MetaDataModes.MODE_META);
        parser.setMode(MetaDataModes.MODE_MAPPING);

        parser.startClass("entity", attributiB1());

        int modo = presenti.getSourceMode();
        assertAll(
            () -> assertSame(presenti, metadati(Ordine.class), "gli stessi metadati"),
            () -> assertTrue((modo & MetaDataModes.MODE_META) != 0, "ancora caricati in modalita' metadati"),
            () -> assertTrue((modo & MetaDataModes.MODE_MAPPING) != 0, "caricati in modalita' mapping"),
            () -> verificaB1(presenti));
    }

    /**
     * W14. Rami: riga 1098 vera (metadati gia' caricati in modalita' mapping) e riga 1100 falsa.
     * Stato: i metadati di Ordine, con i valori di B1, sono gia' stati caricati in modalita'
     * metadati e mapping dallo stesso elemento (stessa sorgente e stessa riga). Input: attributi di
     * B1, solo MODE_MAPPING. Il caso non e' documentato: oracolo di sola robustezza, nessuna
     * eccezione e stato coerente (gli stessi metadati, con i valori di B1).
     */
    @Test
    @DisplayName("W14 - stesso elemento riletto in modalita' mapping")
    void w14ElementoRilettoModalitaMapping() {
        ClassMetaData presenti = metadatiCaricatiDaB1(MetaDataModes.MODE_META | MetaDataModes.MODE_MAPPING);
        parser.setMode(MetaDataModes.MODE_MAPPING);

        Throwable lanciata = esegui(() -> parser.startClass("entity", attributiB1()));

        assertAll(
            () -> assertNull(lanciata, "nessuna eccezione"),
            () -> assertSame(presenti, metadati(Ordine.class), "gli stessi metadati"),
            () -> verificaB1(presenti));
    }

    /**
     * W15. Rami: riga 1100 vera (definizione duplicata) e righe 1101 e 1104 vere. Stato: i metadati
     * di Ordine (nome OrdineXml, cache abilitata) sono gia' stati caricati in modalita' metadati da
     * un altro file di mapping; log warn e trace attivi. Input: seconda definizione di Ordine con
     * name = OrdineBis e cacheable = false. Per la specifica (S1, cap. 12) piu' voci per la stessa
     * classe nei file di mapping sono indefinite, quindi l'oracolo e' di sola robustezza (vedi
     * verificaDuplicato).
     */
    @Test
    @DisplayName("W15 - classe definita in un altro file di mapping, log attivo")
    void w15DefinizioneDuplicataLogAttivo() {
        preparaParser(logTraceEWarnAttivi(OpenJPAConfiguration.LOG_METADATA));
        metadatiDefinitiAltrove();

        verificaDuplicato(() -> parser.startClass("entity", attributiSecondaDefinizione()));
    }

    /**
     * W16. Rami: riga 1100 vera e righe 1101 e 1104 false. Stato e input come W15, con il log
     * disattivato. Oracolo di sola robustezza, come W15.
     */
    @Test
    @DisplayName("W16 - classe definita in un altro file di mapping, log disattivato")
    void w16DefinizioneDuplicataLogDisattivato() {
        metadatiDefinitiAltrove();

        verificaDuplicato(() -> parser.startClass("entity", attributiSecondaDefinizione()));
    }

    // ---------------------------------------------------------------------------------------
    // Test aggiunti dopo il mutation testing (PIT)
    // ---------------------------------------------------------------------------------------

    /**
     * W17. Mutanti: riga 1179 (valore restituito) e riga 1144 (setSource rimosso). Input: attributi
     * di B1. Output: true, perche' il contenuto dell'entita' va letto; i metadati risultano letti
     * dall'XML. Fonti: Javadoc di CFMetaDataParser.startClass ("Return false to skip class element and
     * its contents") e di SourceTracker.getSourceType.
     */
    @Test
    @DisplayName("W17 - contenuto da leggere e origine XML")
    void w17RestituitoEOrigine() throws Exception {
        boolean restituito = parser.startClass("entity", attributiB1());

        assertAll(
            () -> assertTrue(restituito, "il contenuto dell'elemento va letto"),
            () -> assertEquals(SourceTracker.SRC_XML, metadati(Ordine.class).getSourceType(),
                "origine dei metadati"));
    }

    /**
     * W18. Mutanti: riga 1151 (setListingIndex rimosso) e riga 1175 (contatore di posizione). Input:
     * due elementi entity di seguito, Ordine e OrdineAnnotato, il primo chiuso prima del secondo.
     * Output: le due classi risultano elencate, in posizioni consecutive. Fonte: Javadoc di
     * ClassMetaData.getListingIndex ("The index in which this class was listed in the metadata", -1 se
     * non e' elencata).
     */
    @Test
    @DisplayName("W18 - posizione delle classi nel documento")
    void w18PosizioneNellElenco() throws Exception {
        parser.startClass("entity", attributiB1());
        parser.endClass("entity");
        parser.startClass("entity", attributi("class", OrdineAnnotato.class.getName()));

        int prima = metadati(Ordine.class).getListingIndex();
        int seconda = metadati(OrdineAnnotato.class).getListingIndex();
        assertAll(
            () -> assertNotEquals(-1, prima, "prima classe elencata"),
            () -> assertEquals(prima + 1, seconda, "seconda classe subito dopo la prima"));
    }

    /**
     * W19. Mutante: riga 1070 (resetAnnotationParser rimosso). Stato: il parser ha gia' letto Ordine con
     * metadata-complete = true. Input: entity con il solo class = OrdineAnnotato. Output: come B7, nome
     * OrdineAnn e cache disabilitata, perche' metadata-complete vale solo per la classe che lo
     * dichiara. Fonti: S1 par. 12.2.3.1, J4.
     */
    @Test
    @DisplayName("W19 - metadata-complete non passa alla classe successiva")
    void w19MetadataCompleteDellaClassePrecedente() throws Exception {
        parser.startClass("entity", attributi("class", Ordine.class.getName(), "metadata-complete", "true"));
        parser.endClass("entity");

        parser.startClass("entity", attributi("class", OrdineAnnotato.class.getName()));

        ClassMetaData meta = metadati(OrdineAnnotato.class);
        assertAll(
            () -> assertEquals("OrdineAnn", meta.getTypeAlias(), "nome dell'entita' dall'annotazione"),
            () -> assertEquals(Boolean.FALSE, meta.getCacheEnabled(), "cache dall'annotazione"));
    }

    /**
     * W20. Mutante: riga 1098 (isMappingMode negato). Stato: i metadati di Ordine sono stati caricati
     * solo in modalita' mapping, come dopo W11. Input: attributi di B1, solo MODE_META. Output: gli
     * stessi metadati, con i valori di B1, ora caricati in entrambe le modalita'. E' il caso simmetrico
     * di W13. Fonti: come B1; Javadoc di ClassMetaData.getSourceMode.
     */
    @Test
    @DisplayName("W20 - passata in modalita' metadati dopo quella in modalita' mapping")
    void w20ModalitaMetadatiDopoMapping() throws Exception {
        ClassMetaData presenti = repository.addMetaData(Ordine.class);
        presenti.setSourceMode(MetaDataModes.MODE_MAPPING);
        parser.setMode(MetaDataModes.MODE_META);

        parser.startClass("entity", attributiB1());

        int modo = presenti.getSourceMode();
        assertAll(
            () -> assertSame(presenti, metadati(Ordine.class), "gli stessi metadati"),
            () -> verificaB1(presenti),
            () -> assertTrue((modo & MetaDataModes.MODE_META) != 0, "caricati in modalita' metadati"),
            () -> assertTrue((modo & MetaDataModes.MODE_MAPPING) != 0, "ancora in modalita' mapping"));
    }

    /**
     * W21. Mutante: riga 1124 (metaDataComplete negato). Input: entity con class = BaseDocumento,
     * access = FIELD, senza metadata-complete. Output: il campo numero, che non e' elencato nell'XML e
     * non ha annotazioni, non risulta dichiarato in modo esplicito. Fonte: Javadoc di
     * FieldMetaData.isExplicit ("Whether this field is explicitly declared in the metadata").
     */
    @Test
    @DisplayName("W21 - un campo non elencato non e' dichiarato in modo esplicito")
    void w21CampoNonElencato() throws Exception {
        parser.startClass("entity", attributi("class", BaseDocumento.class.getName(), "access", "FIELD"));

        FieldMetaData numero = metadati(BaseDocumento.class).getDeclaredField("numero");
        assertNotNull(numero, "campo numero tra i campi della classe");
        assertFalse(numero.isExplicit(), "campo non dichiarato in modo esplicito");
    }

    /**
     * W22. Mutante: riga 1129 (setEnvClassLoader rimosso). Stato: il parser ha un class loader
     * d'ambiente. Input: attributi di B1. Output: i metadati di Ordine hanno quel class loader. Fonti:
     * Javadoc di XMLPersistenceMetaDataParser.setEnvClassLoader ("the environmental class loader to
     * pass on to parsed metadata instances") e di ClassMetaData.getEnvClassLoader.
     */
    @Test
    @DisplayName("W22 - class loader d'ambiente")
    void w22ClassLoaderDAmbiente() throws Exception {
        ClassLoader ambiente = new ClassLoader(getClass().getClassLoader()) { };
        parser.setEnvClassLoader(ambiente);

        parser.startClass("entity", attributiB1());

        assertSame(ambiente, metadati(Ordine.class).getEnvClassLoader(), "class loader d'ambiente");
    }

    /**
     * W23. Mutante: riga 1160 (setDeferredEmbeddableAccessType rimosso). Stato: l'entita'
     * OrdineSpedito (accesso FIELD) e' stata letta prima del suo embeddable Indirizzo, quindi i
     * metadati incorporati dell'attributo indirizzo sono rimandati (deferEmbeddable, come fa il parser
     * per l'elemento embedded). Input: embeddable con class = Indirizzo e access = PROPERTY. Output,
     * quando il parser completa gli embeddable rimandati: accesso PROPERTY, quello dichiarato
     * dall'embeddable, e non quello dell'entita'. Fonte: S6 (Jakarta Persistence 3.2) par. 2.3.3.
     */
    @Test
    @DisplayName("W23 - accesso di un embeddable letto dopo l'entita' che lo contiene")
    void w23EmbeddableDopoLEntita() throws Exception {
        parser.startClass("entity", attributi("class", OrdineSpedito.class.getName(), "access", "FIELD"));
        FieldMetaData indirizzo = metadati(OrdineSpedito.class).getDeclaredField("indirizzo");
        indirizzo.setEmbedded(true);
        parser.deferEmbeddable(Indirizzo.class, indirizzo);
        parser.endClass("entity");

        parser.startClass("embeddable", attributi("class", Indirizzo.class.getName(), "access", "PROPERTY"));
        parser.endClass("embeddable");
        parser.addDeferredEmbeddableMetaData();

        int accesso = indirizzo.getEmbeddedMetaData().getAccessType();
        assertAll(
            () -> assertTrue(AccessCode.isProperty(accesso), "accesso PROPERTY"),
            () -> assertFalse(AccessCode.isField(accesso), "accesso non FIELD"));
    }

    /**
     * W24. Mutanti: riga 1170 (isMappingOverrideMode negato) e riga 1171 (startClassMapping rimosso).
     * startClassMapping e' un punto di estensione, vuoto in questa classe: nel flusso reale il parser
     * e' sempre la sottoclasse JDBC, che lo implementa. Stato: sottoclasse di prova che registra le
     * chiamate, MODE_ALL. Input: attributi di B1. Output: una chiamata, con i metadati di Ordine, che
     * non e' una mapped superclass, e gli attributi dell'elemento. Fonti: Javadoc di startClassMapping
     * ("Implement to add mapping attributes to class") e di isMappingOverrideMode.
     */
    @Test
    @DisplayName("W24 - punto di estensione per il mapping della classe")
    void w24PuntoDiEstensioneMapping() throws Exception {
        List<List<Object>> chiamate = new ArrayList<>();
        parser = new XMLPersistenceMetaDataParser(conf) {
            @Override
            protected void startClassMapping(ClassMetaData mapping, boolean mappedSuper, Attributes attrs) {
                chiamate.add(List.of(mapping, mappedSuper, attrs));
            }
        };
        parser.setRepository(repository);
        parser.setClassLoader(getClass().getClassLoader());
        parser.setMode(MetaDataModes.MODE_ALL);
        parser.setAnnotationParser(annotazioni);
        AttributesImpl attributi = attributiB1();

        parser.startClass("entity", attributi);

        assertEquals(List.of(List.of(metadati(Ordine.class), false, attributi)), chiamate,
            "chiamate a startClassMapping");
    }

    /**
     * W25. Mutante: riga 1173 (setSourceMode rimosso). Input: entity con class = Ordine e
     * metadata-complete = true, MODE_ALL. Output: i metadati risultano caricati anche in modalita'
     * query. Con metadata-complete il parser delle annotazioni non viene usato: negli altri test e' il
     * suo stub a impostare la modalita', e nasconde il mutante. Fonte: Javadoc di
     * ClassMetaData.getSourceMode ("The source mode this metadata has been loaded under").
     */
    @Test
    @DisplayName("W25 - modalita' query registrata dal parser XML")
    void w25ModalitaQueryRegistrata() throws Exception {
        parser.startClass("entity", attributi("class", Ordine.class.getName(), "metadata-complete", "true"));

        assertTrue((metadati(Ordine.class).getSourceMode() & MetaDataModes.MODE_QUERY) != 0,
            "caricati in modalita' query");
    }

    /**
     * W26. Mutante: riga 1177 (addComments rimosso). Stato: SAX ha comunicato un commento prima
     * dell'elemento. Input: attributi di B1. Output: i metadati di Ordine hanno quel commento. Fonti:
     * Javadoc di XMLMetaDataParser.getParseComments e addComments ("Add current comments to the given
     * entity") e di Commentable.getComments.
     */
    @Test
    @DisplayName("W26 - commento XML della classe")
    void w26Commento() throws Exception {
        String commento = " ordini di vendita ";
        parser.comment(commento.toCharArray(), 0, commento.length());

        parser.startClass("entity", attributiB1());

        assertEquals(List.of(commento), List.of(metadati(Ordine.class).getComments()), "commenti");
    }

    // ---------------------------------------------------------------------------------------
    // Test di robustezza: oracolo debole, un'eccezione qualsiasi e il repository invariato
    // ---------------------------------------------------------------------------------------

    /** R2. class ben formato ma la classe non esiste. Fonte: S1 par. 12.2.2.11 (definisce un'entita'). */
    @Test
    @DisplayName("R2 - classe inesistente")
    void r2ClasseInesistente() {
        verificaRifiuto(() -> parser.startClass("entity",
            attributi("class", "org.apache.openjpa.persistence.startclass.Inesistente")));
    }

    /** R4. name e' un identificatore riservato di JPQL. Fonti: S3, S4. */
    @Test
    @DisplayName("R4 - nome dell'entita' riservato")
    @Tag("known-failures") // difetto D5
    void r4NomeRiservato() {
        verificaRifiuto(() -> parser.startClass("entity",
            attributi("class", Ordine.class.getName(), "name", "ORDER")));
    }


    // ---------------------------------------------------------------------------------------
    // Input e verifiche comuni
    // ---------------------------------------------------------------------------------------

    /** Attributi non qualificati come li riporta un parser SAX: uri "", localName = qName, type CDATA. */
    private static AttributesImpl attributi(String... nomiEValori) {
        AttributesImpl attrs = new AttributesImpl();
        for (int i = 0; i < nomiEValori.length; i += 2)
            attrs.addAttribute("", nomiEValori[i], nomiEValori[i], "CDATA", nomiEValori[i + 1]);
        return attrs;
    }

    /**
     * Oracolo di robustezza sul valore restituito: true vuol dire che il contenuto dell'elemento va
     * letto (Javadoc di CFMetaDataParser.startClass), e allora l'elemento corrente deve essere Ordine,
     * a cui quel contenuto appartiene (Javadoc di currentElement). false e' sempre ammesso.
     */
    private void verificaRestituitoCoerente(boolean restituito) {
        if (restituito)
            assertSame(metadati(Ordine.class), parser.currentElement(),
                "contenuto da leggere, ma la classe non e' l'elemento corrente");
    }

    /** Attributi di B1, nell'ordine dello schema. */
    private static AttributesImpl attributiB1() {
        return attributi(
            "name", "OrdineXml",
            "class", Ordine.class.getName(),
            "access", "FIELD",
            "cacheable", "true",
            "metadata-complete", "false");
    }

    /** Output di B1: nome OrdineXml, accesso FIELD, cache abilitata, entita' (non embedded-only, non astratta). */
    private static void verificaB1(ClassMetaData meta) {
        assertAll(
            () -> assertEquals("OrdineXml", meta.getTypeAlias(), "nome dell'entita'"),
            () -> assertTrue(AccessCode.isField(meta.getAccessType()), "accesso FIELD"),
            () -> assertFalse(AccessCode.isProperty(meta.getAccessType()), "accesso non PROPERTY"),
            () -> assertEquals(Boolean.TRUE, meta.getCacheEnabled(), "cache"),
            () -> assertFalse(meta.isEmbeddedOnly(), "non embeddable"),
            () -> assertFalse(meta.isAbstract(), "non mapped superclass"));
    }

    /**
     * Metadati di Ordine con i valori di B1, gia' caricati nella modalita' data dall'elemento che il
     * parser sta leggendo: stessa sorgente (quella del documento in corso, nessuna fuori da un parse)
     * e stessa riga (9, comunicata da SAX).
     */
    private ClassMetaData metadatiCaricatiDaB1(int modo) {
        LocatorImpl posizione = new LocatorImpl();
        posizione.setLineNumber(9);
        parser.setDocumentLocator(posizione);
        ClassMetaData meta = repository.addMetaData(Ordine.class);
        meta.setTypeAlias("OrdineXml");
        meta.setCacheEnabled(Boolean.TRUE);
        meta.setSource(null, SourceTracker.SRC_XML, null);
        meta.setLineNumber(9);
        meta.setSourceMode(modo);
        return meta;
    }

    /**
     * Metadati di Ordine definiti da un altro file di mapping (altro-orm.xml, riga 3), con nome
     * OrdineXml e cache abilitata, gia' caricati in modalita' metadati; il parser e' alla riga 9.
     */
    private ClassMetaData metadatiDefinitiAltrove() {
        ClassMetaData meta = metadatiCaricatiDaB1(MetaDataModes.MODE_META);
        meta.setSource(null, SourceTracker.SRC_XML, "altro-orm.xml");
        meta.setLineNumber(3);
        return meta;
    }

    /** Seconda definizione di Ordine: nome OrdineBis, accesso FIELD, cache disabilitata. */
    private static AttributesImpl attributiSecondaDefinizione() {
        return attributi(
            "name", "OrdineBis",
            "class", Ordine.class.getName(),
            "access", "FIELD",
            "cacheable", "false");
    }

    /**
     * Oracolo di robustezza per una classe definita due volte, caso che la specifica dichiara non
     * definito: non si sceglie quale definizione prevalga. Sono accettati due esiti: un rifiuto
     * controllato (MetaDataException, il tipo che OpenJPA riserva ai metadati non validi, o la
     * SAXException dichiarata dal metodo) con il repository invariato, oppure nessuna eccezione con
     * i metadati di Ordine interamente di una delle due definizioni (nome e cache insieme, mai
     * mescolati). Ogni altra eccezione, per esempio una NullPointerException, fa fallire il test.
     */
    private void verificaDuplicato(Executable chiamata) {
        Map<String, Stato> prima = fotografiaRepository();
        Throwable lanciata = esegui(chiamata);
        if (lanciata != null) {
            assertAll(
                () -> assertTrue(lanciata instanceof MetaDataException || lanciata instanceof SAXException,
                    "atteso un rifiuto controllato; ottenuto: " + lanciata),
                () -> assertEquals(prima, fotografiaRepository(), "il repository deve restare invariato"));
            return;
        }
        ClassMetaData meta = metadati(Ordine.class);
        String nome = meta.getTypeAlias();
        Boolean cache = meta.getCacheEnabled();
        boolean prima1 = "OrdineXml".equals(nome) && Boolean.TRUE.equals(cache);
        boolean seconda = "OrdineBis".equals(nome) && Boolean.FALSE.equals(cache);
        assertTrue(prima1 || seconda, "metadati non coerenti con nessuna delle due definizioni: nome "
            + nome + ", cache " + cache);
    }

    /** Metadati della classe gia' caricati in modalita' metadati, come dopo il parsing MODE_META. */
    private ClassMetaData metadatiGiaCaricati(Class<?> cls) {
        ClassMetaData meta = repository.addMetaData(cls);
        meta.setSource(null, SourceTracker.SRC_XML, "");
        meta.setSourceMode(MetaDataModes.MODE_META);
        return meta;
    }

    private ClassMetaData metadati(Class<?> cls) {
        ClassMetaData meta = repository.getCachedMetaData(cls);
        assertNotNull(meta, "nessun metadato per " + cls.getName() + " nel repository");
        return meta;
    }

    /** Oracolo debole dei test di robustezza: un'eccezione qualsiasi e il repository invariato. */
    private void verificaRifiuto(Executable chiamata) {
        Map<String, Stato> prima = fotografiaRepository();
        Throwable lanciata = esegui(chiamata);
        Map<String, Stato> dopo = fotografiaRepository();
        assertAll(
            () -> assertTrue(lanciata instanceof Exception,
                "atteso: un'eccezione; ottenuto: " + (lanciata == null ? "nessuna eccezione" : lanciata)),
            () -> assertEquals(prima, dopo, "il repository deve restare invariato"));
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

    private Map<String, Stato> fotografiaRepository() {
        Map<String, Stato> foto = new TreeMap<>();
        for (ClassMetaData meta : repository.getMetaDatas())
            foto.put(meta.getDescribedType().getName(), Stato.di(meta));
        return foto;
    }

    /** Valori osservabili dei metadati di una classe, per confrontare lo stato prima e dopo. */
    private record Stato(String nome, int accesso, Boolean cache, boolean embeddable,
        boolean mappedSuperclass, int origine) {

        static Stato di(ClassMetaData meta) {
            return new Stato(meta.getTypeAlias(), meta.getAccessType(), meta.getCacheEnabled(),
                meta.isEmbeddedOnly(), meta.isAbstract(), meta.getSourceType());
        }
    }

    // ---------------------------------------------------------------------------------------
    // Collaboratori
    // ---------------------------------------------------------------------------------------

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
        // ClassMetaData si registra su questo valore alla creazione: e' un valore reale con il
        // default di OpenJPAConfigurationImpl.
        IntValue timeoutCache = new IntValue("DataCacheTimeout");
        timeoutCache.setDefault("-1");
        timeoutCache.set(-1);
        timeoutCache.setDynamic(true);
        doReturn(timeoutCache).when(conf).getValue("DataCacheTimeout");
        return conf;
    }

    /** Canale di log con i livelli trace e warn attivi; i messaggi vengono accettati e scartati. */
    private static Log logTraceEWarnAttivi(String canale) {
        Log log = logTraceAttivo(canale);
        doReturn(true).when(log).isWarnEnabled();
        return log;
    }

    /** Canale di log con il solo livello trace attivo; i messaggi vengono accettati e scartati. */
    private static Log logTraceAttivo(String canale) {
        Log log = logDisattivato(canale);
        doReturn(true).when(log).isTraceEnabled();
        return log;
    }

    /** Canale di log con tutti i livelli disattivati, come quello di NoneLogFactory. */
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
     * Repository con i metodi per i metadati delle classi coerenti con MetaDataRepository:
     * aggiunta (con il popolamento dei default), ricerca, elenco e rimozione condividono la stessa
     * mappa. Il livello di validazione e' quello di default di un repository reale.
     */
    private static MetaDataRepository repositoryCoerente(OpenJPAConfiguration conf,
        PersistenceMetaDataFactory factory) {
        MetaDataRepository repo = mock(MetaDataRepository.class,
            withSettings().defaultAnswer(strettoConArray("MetaDataRepository")));
        Map<Class<?>, ClassMetaData> metadati = new LinkedHashMap<>();

        doReturn(conf).when(repo).getConfiguration();
        doReturn(MetaDataRepository.VALIDATE_META | MetaDataRepository.VALIDATE_UNENHANCED)
            .when(repo).getValidate();
        doReturn(factory).when(repo).getMetaDataFactory();

        Answer<ClassMetaData> aggiungi = inv -> {
            Class<?> cls = inv.getArgument(0);
            if (cls == null || cls.isPrimitive())
                return null;
            int accesso = inv.getArguments().length > 1 ? inv.<Integer>getArgument(1) : AccessCode.UNKNOWN;
            boolean ignoraTransient = inv.getArguments().length > 2 && inv.<Boolean>getArgument(2);
            ClassMetaData meta = new ClassMetaData(cls, repo) {
                private static final long serialVersionUID = 1L;
            };
            factory.getDefaults().populate(meta, accesso, ignoraTransient);
            metadati.put(cls, meta);
            return meta;
        };
        doAnswer(aggiungi).when(repo).addMetaData(nullable(Class.class));
        doAnswer(aggiungi).when(repo).addMetaData(nullable(Class.class), anyInt());
        doAnswer(aggiungi).when(repo).addMetaData(nullable(Class.class), anyInt(), anyBoolean());
        doAnswer(inv -> metadati.get(inv.<Class<?>>getArgument(0)))
            .when(repo).getCachedMetaData(nullable(Class.class));
        doAnswer(inv -> {
            Class<?> cls = inv.getArgument(0);
            ClassMetaData meta = (cls == null) ? null : metadati.get(cls);
            if (meta == null && inv.<Boolean>getArgument(2))
                throw new MetaDataException("no-meta: " + cls);
            return meta;
        }).when(repo).getMetaData(nullable(Class.class), nullable(ClassLoader.class), anyBoolean());
        doAnswer(inv -> metadati.values().toArray(new ClassMetaData[0])).when(repo).getMetaDatas();
        doAnswer(inv -> {
            ClassMetaData meta = inv.getArgument(0);
            return meta != null && metadati.remove(meta.getDescribedType()) != null;
        }).when(repo).removeMetaData(nullable(ClassMetaData.class));
        doAnswer(inv -> metadati.remove(inv.<Class<?>>getArgument(0)) != null)
            .when(repo).removeMetaData(nullable(Class.class));
        return repo;
    }

    /**
     * Factory dei metadati con default coerenti con PersistenceMetaDataDefaults quando l'unita' di
     * persistenza non dichiara uno schema di default. populate fissa l'accesso come quel metodo per
     * classi senza annotazioni di mapping (interfacce PROPERTY, altrimenti il default FIELD), rende
     * i metadati staccabili e scopre i campi persistenti di default (vedi scopriMembriPersistenti).
     */
    private static PersistenceMetaDataFactory factoryCoerente() {
        MetaDataDefaults defaults = mock(MetaDataDefaults.class,
            withSettings().defaultAnswer(stretto("MetaDataDefaults")));
        doReturn(null).when(defaults).getDefaultSchema();
        Answer<Void> popola = inv -> {
            ClassMetaData meta = inv.getArgument(0);
            int accesso = inv.getArgument(1);
            if (AccessCode.isUnknown(accesso))
                accesso = AccessCode.isUnknown(meta.getAccessType())
                    ? (meta.getDescribedType().isInterface() ? AccessCode.PROPERTY : AccessCode.FIELD)
                    : meta.getAccessType();
            meta.setAccessType(accesso);
            meta.setDetachable(true);
            scopriMembriPersistenti(meta, accesso);
            return null;
        };
        doAnswer(popola).when(defaults).populate(nullable(ClassMetaData.class), anyInt());
        doAnswer(popola).when(defaults).populate(nullable(ClassMetaData.class), anyInt(), anyBoolean());
        PersistenceMetaDataFactory factory = mock(PersistenceMetaDataFactory.class,
            withSettings().defaultAnswer(stretto("PersistenceMetaDataFactory")));
        doReturn(defaults).when(factory).getDefaults();
        return factory;
    }

    /**
     * Membri persistenti di default, come li individuano AbstractMetaDataDefaults e
     * PersistenceMetaDataDefaults per classi senza annotazioni di mapping (S6, par. 2.3.2): con accesso
     * FIELD le variabili d'istanza non static, non transient e senza @Transient; con accesso PROPERTY
     * le proprieta' con getter e setter, senza @Transient. Ogni membro diventa un campo dichiarato
     * con il membro come supporto.
     */
    private static void scopriMembriPersistenti(ClassMetaData meta, int accesso) {
        Class<?> cls = meta.getDescribedType();
        if (cls.isInterface())
            return;
        if (AccessCode.isField(accesso)) {
            for (Field campo : cls.getDeclaredFields()) {
                int mod = campo.getModifiers();
                if (campo.isSynthetic() || Modifier.isStatic(mod) || Modifier.isTransient(mod)
                    || campo.isAnnotationPresent(Transient.class))
                    continue;
                meta.addDeclaredField(campo.getName(), Object.class).backingMember(campo);
            }
        } else if (AccessCode.isProperty(accesso)) {
            for (Method getter : cls.getDeclaredMethods()) {
                String nome = getter.getName();
                if (Modifier.isStatic(getter.getModifiers()) || getter.getParameterCount() != 0
                    || !nome.startsWith("get") || nome.length() < 4
                    || getter.isAnnotationPresent(Transient.class))
                    continue;
                try {
                    cls.getDeclaredMethod("set" + nome.substring(3), getter.getReturnType());
                } catch (NoSuchMethodException e) {
                    continue;
                }
                String proprieta = Character.toLowerCase(nome.charAt(3)) + nome.substring(4);
                meta.addDeclaredField(proprieta, Object.class).backingMember(getter);
            }
        }
    }

    /**
     * Parser delle annotazioni coerente con AnnotationPersistenceMetaDataParser per le annotazioni
     * di classe usate qui: crea i metadati se mancano (origine annotazioni) e registra mapped
     * superclass, embeddable, nome dell'entita' e cache.
     */
    private AnnotationPersistenceMetaDataParser parserAnnotazioniCoerente() {
        AnnotationPersistenceMetaDataParser annotazioni = mock(AnnotationPersistenceMetaDataParser.class,
            withSettings().defaultAnswer(stretto("AnnotationPersistenceMetaDataParser")));
        doAnswer(inv -> {
            Class<?> cls = inv.getArgument(0);
            ClassMetaData meta = repository.getCachedMetaData(cls);
            if (meta == null) {
                if (!cls.isAnnotationPresent(Entity.class) && !cls.isAnnotationPresent(Embeddable.class)
                    && !cls.isAnnotationPresent(MappedSuperclass.class))
                    return null;
                meta = repository.addMetaData(cls, AccessCode.UNKNOWN);
                meta.setSourceMode(MetaDataModes.MODE_NONE);
                meta.setSource(null, SourceTracker.SRC_ANNOTATIONS, "");
            }
            if ((modoAnnotazioni & MetaDataModes.MODE_META) != 0) {
                Entity entita = cls.getAnnotation(Entity.class);
                meta.setAbstract(cls.isAnnotationPresent(MappedSuperclass.class));
                if (entita == null)
                    meta.setEmbeddedOnly(true);
                else {
                    meta.setEmbeddedOnly(false);
                    if (!entita.name().isEmpty())
                        meta.setTypeAlias(entita.name());
                }
                Cacheable cache = cls.getAnnotation(Cacheable.class);
                if (cache != null)
                    meta.setCacheEnabled(cache.value());
            }
            meta.setSourceMode(modoAnnotazioni, true);
            return null;
        }).when(annotazioni).parse(nullable(Class.class));
        doAnswer(inv -> {
            modoAnnotazioni = inv.getArgument(0);
            return null;
        }).when(annotazioni).setMode(anyInt());
        return annotazioni;
    }

    /**
     * Come {@link #stretto}, ma i metodi protetti del repository che creano array tipizzati
     * (newFieldMetaDataArray e simili, che non si possono stubbare da questo package) restituiscono,
     * come in MetaDataRepository, un array vuoto della lunghezza richiesta; newFieldMetaData,
     * newValueMetaData e newEmbeddedClassMetaData creano i metadati richiesti.
     */
    private static Answer<Object> strettoConArray(String collaboratore) {
        Answer<Object> stretto = stretto(collaboratore);
        return inv -> {
            Method metodo = inv.getMethod();
            if ("newFieldMetaData".equals(metodo.getName()) && metodo.getParameterCount() == 3)
                return new FieldMetaData(inv.<String>getArgument(0), inv.<Class<?>>getArgument(1),
                    inv.<ClassMetaData>getArgument(2)) {
                    private static final long serialVersionUID = 1L;
                };
            if ("newValueMetaData".equals(metodo.getName()) && metodo.getParameterCount() == 1)
                return new ValueMetaDataImpl(inv.<FieldMetaData>getArgument(0)) {
                    private static final long serialVersionUID = 1L;
                };
            if ("newEmbeddedClassMetaData".equals(metodo.getName()) && metodo.getParameterCount() == 1)
                return new ClassMetaData(inv.<ValueMetaData>getArgument(0)) {
                    private static final long serialVersionUID = 1L;
                };
            if (metodo.getName().startsWith("new") && metodo.getName().endsWith("Array")
                && metodo.getReturnType().isArray() && metodo.getParameterCount() == 1)
                return Array.newInstance(metodo.getReturnType().getComponentType(),
                    inv.<Integer>getArgument(0));
            return stretto.answer(inv);
        };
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
