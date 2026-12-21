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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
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
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.MappedSuperclass;

import org.apache.openjpa.conf.Compatibility;
import org.apache.openjpa.conf.OpenJPAConfiguration;
import org.apache.openjpa.lib.conf.IntValue;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.lib.meta.SourceTracker;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.MetaDataDefaults;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.persistence.startclass.BaseDocumento;
import org.apache.openjpa.persistence.startclass.Indirizzo;
import org.apache.openjpa.persistence.startclass.Ordine;
import org.apache.openjpa.persistence.startclass.OrdineAnnotato;
import org.apache.openjpa.persistence.startclass.Pagabile;
import org.apache.openjpa.util.MetaDataException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.mockito.stubbing.Answer;
import org.xml.sax.helpers.AttributesImpl;

/**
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
class XMLPersistenceMetaDataParserStartClassTest {

    private OpenJPAConfiguration conf;
    private PersistenceMetaDataFactory factory;
    private MetaDataRepository repository;
    private AnnotationPersistenceMetaDataParser annotazioni;
    private XMLPersistenceMetaDataParser parser;

    @BeforeEach
    void preparaParser() {
        conf = configurazioneCoerente();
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

        ClassMetaData meta = metadati(Ordine.class);
        assertAll(
                () -> assertEquals("OrdineXml", meta.getTypeAlias(), "nome dell'entita'"),
                () -> assertTrue(AccessCode.isField(meta.getAccessType()), "accesso FIELD"),
                () -> assertFalse(AccessCode.isProperty(meta.getAccessType()), "accesso non PROPERTY"),
                () -> assertEquals(Boolean.TRUE, meta.getCacheEnabled(), "cache"),
                () -> assertFalse(meta.isEmbeddedOnly(), "non embeddable"),
                () -> assertFalse(meta.isAbstract(), "non mapped superclass"));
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
     * access = PROPERTY. Output: registrata come mapped superclass, non embeddable, accesso
     * PROPERTY. Fonti: X, S1 par. 12.2.2.12 e 12.2.4.2.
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
                () -> assertFalse(meta.isEmbeddedOnly(), "non embeddable"),
                () -> assertTrue(AccessCode.isProperty(meta.getAccessType()), "accesso PROPERTY"),
                () -> assertFalse(AccessCode.isField(meta.getAccessType()), "accesso non FIELD"));
    }

    /**
     * B4. Input: embeddable con metadata-complete = true, access = FIELD, class = Indirizzo, in
     * ordine diverso dallo schema. Output: solo embeddable, accesso FIELD. Fonti: X,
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
                () -> assertTrue(meta.isEmbeddedOnly(), "embeddable"),
                () -> assertTrue(AccessCode.isField(meta.getAccessType()), "accesso FIELD"),
                () -> assertFalse(AccessCode.isProperty(meta.getAccessType()), "accesso non PROPERTY"));
    }

    /**
     * B5. Input: entity con class = Ordine e cacheable = 1. Output: cache abilitata, perche' 1 e'
     * true nello spazio lessicale di xsd:boolean. Fonti: X, J5.
     */
    @Test
    @DisplayName("B5 - cacheable=1 vale true")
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
    // Test di robustezza: oracolo debole, un'eccezione qualsiasi e il repository invariato
    // ---------------------------------------------------------------------------------------

    /** R1. elem non e' entity, mapped-superclass o embeddable. Fonte: X. */
    @Test
    @DisplayName("R1 - elemento sconosciuto")
    void r1ElementoSconosciuto() {
        verificaRifiuto(() -> parser.startClass("entita", attributi("class", Ordine.class.getName())));
    }

    /** R2. class ben formato ma la classe non esiste. Fonte: S1 par. 12.2.2.11 (definisce un'entita'). */
    @Test
    @DisplayName("R2 - classe inesistente")
    void r2ClasseInesistente() {
        verificaRifiuto(() -> parser.startClass("entity",
                attributi("class", "org.apache.openjpa.persistence.startclass.Inesistente")));
    }

    /** R3. class e' un'interfaccia, che non puo' essere un'entita'. Fonte: S4. */
    @Test
    @DisplayName("R3 - interfaccia come entita'")
    void r3InterfacciaComeEntita() {
        verificaRifiuto(() -> parser.startClass("entity", attributi("class", Pagabile.class.getName())));
    }

    /** R4. name e' un identificatore riservato di JPQL. Fonti: S3, S4. */
    @Test
    @DisplayName("R4 - nome dell'entita' riservato")
    void r4NomeRiservato() {
        verificaRifiuto(() -> parser.startClass("entity",
                attributi("class", Ordine.class.getName(), "name", "ORDER")));
    }

    /**
     * R5. Stato: nel repository l'entita' Cliente. Input: entity Ordine con name = Cliente. I nomi
     * delle entita' devono essere unici nell'unita' di persistenza. Fonte: S3.
     */
    @Test
    @DisplayName("R5 - nome dell'entita' gia' usato")
    void r5NomeGiaUsato() throws Exception {
        ClassMetaData cliente = repository.addMetaData(Class.forName("Cliente"));
        cliente.setSource(null, SourceTracker.SRC_XML, "");

        verificaRifiuto(() -> parser.startClass("entity",
                attributi("class", Ordine.class.getName(), "name", "Cliente")));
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
    private static OpenJPAConfiguration configurazioneCoerente() {
        OpenJPAConfiguration conf = mock(OpenJPAConfiguration.class,
                withSettings().defaultAnswer(stretto("OpenJPAConfiguration")));
        Log log = logDisattivato(OpenJPAConfiguration.LOG_METADATA);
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
     * classi senza annotazioni di mapping (interfacce PROPERTY, altrimenti il default FIELD) e rende
     * i metadati staccabili; la scoperta dei campi persistenti non viene riprodotta, perche' i test
     * non osservano i campi e le classi usate non ne dichiarano con annotazioni.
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
            meta.setSourceMode(MetaDataModes.MODE_META, true);
            return null;
        }).when(annotazioni).parse(nullable(Class.class));
        return annotazioni;
    }

    /**
     * Come {@link #stretto}, ma i metodi protetti del repository che creano array tipizzati
     * (newFieldMetaDataArray e simili, che non si possono stubbare da questo package) restituiscono,
     * come in MetaDataRepository, un array vuoto della lunghezza richiesta.
     */
    private static Answer<Object> strettoConArray(String collaboratore) {
        Answer<Object> stretto = stretto(collaboratore);
        return inv -> {
            Method metodo = inv.getMethod();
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
