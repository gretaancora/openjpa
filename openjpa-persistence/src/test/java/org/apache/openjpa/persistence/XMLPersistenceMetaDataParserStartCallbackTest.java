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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.withSettings;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PostLoad;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PostRemove;
import jakarta.persistence.PostUpdate;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreRemove;
import jakarta.persistence.PreUpdate;

import org.apache.openjpa.conf.CallbackOptions;
import org.apache.openjpa.conf.Compatibility;
import org.apache.openjpa.conf.OpenJPAConfiguration;
import org.apache.openjpa.event.LifecycleCallbacks;
import org.apache.openjpa.event.LifecycleEvent;
import org.apache.openjpa.event.MethodLifecycleCallbacks;
import org.apache.openjpa.lib.conf.IntValue;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.lib.meta.SourceTracker;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.MetaDataDefaults;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.persistence.startcallback.BaseConCallback;
import org.apache.openjpa.persistence.startcallback.IndirizzoConCallback;
import org.apache.openjpa.persistence.startcallback.OrdineAnnotatoConCallback;
import org.apache.openjpa.persistence.startcallback.OrdineConCallback;
import org.apache.openjpa.util.MetaDataException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.mockito.stubbing.Answer;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.AttributesImpl;

/**
 * Test di unita' black box di XMLPersistenceMetaDataParser.startCallback, metodo privato invocato
 * con la reflection.
 *
 * <p>Ogni test e' una tupla (input, output atteso). L'output atteso viene solo da queste fonti,
 * mai dal codice o dai commenti della classe sotto test o dei collaboratori:
 * <ul>
 * <li>[S5] Jakarta Persistence 3.2, par. 3.6 e 3.6.2: callback su entita' e mapped superclass,
 *     firma void METODO(), qualunque accesso ma non static ne' final, al piu' un metodo per evento
 *     in una classe, stesso metodo per piu' eventi;</li>
 * <li>[S1] Jakarta Persistence 3.2, par. 12.2.3.25 e 12.2.4.7: gli elementi XML sostituiscono i
 *     callback delle annotazioni per lo stesso evento;</li>
 * <li>[X] orm_3_2.xsd: pre-persist e gli altri solo in entity e mapped-superclass, al piu' uno per
 *     classe, method-name obbligatorio;</li>
 * <li>[M3] manuale OpenJPA, openjpa.Callbacks; [J4] Javadoc di setAnnotationParser;
 *     [J7] Javadoc di CFMetaDataParser.startClass e currentClassName;
 *     [J6] Javadoc di LifecycleMetaData, MethodLifecycleCallbacks e LifecycleEvent.</li>
 * </ul>
 *
 * <p>Configurazione comune: parser in MODE_ALL, mapping override false, classe corrente =
 * l'entita' OrdineConCallback senza callback, openjpa.Callbacks con i valori di default, attributi in
 * un AttributesImpl reale. La classe corrente si imposta leggendo il suo elemento con startClass:
 * per CFMetaDataParser e' startClass a ricavare il nome della classe in corso di lettura
 * (currentClassName), e non esiste un altro modo documentato. Il parser delle annotazioni e'
 * presente, come in un ambiente JPA reale.
 *
 * <p>L'output si osserva sui callback dichiarati nei metadati della classe corrente, subito dopo la
 * chiamata (getLifecycleMetaData().getDeclaredCallbacks). La corrispondenza tra eventi JPA ed eventi
 * di OpenJPA e' quella di MetaDataParsers.getEventTypes, usata da entrambi i parser; per POST_PERSIST
 * la conferma M3. Le fonti non dicono se il metodo registra il callback subito o alla chiusura
 * dell'elemento della classe: se i test di logica falliscono tutti per questo, lo chiarisce il white box.
 *
 * <p>Collaboratori: configurazione, log, repository, factory e default dei metadati sono mock
 * "stretti" con stub coerenti con il codice dei collaboratori; una chiamata senza stub lancia
 * {@link ChiamataNonPrevista}. ClassMetaData, Compatibility e CallbackOptions sono reali.
 */
class XMLPersistenceMetaDataParserStartCallbackTest {

    /** Evento di OpenJPA per ciascun callback JPA, come in MetaDataParsers.getEventTypes (default di M3). */
    private static final Map<MetaDataTag, Integer> EVENTO = new LinkedHashMap<>();
    static {
        EVENTO.put(MetaDataTag.PRE_PERSIST, LifecycleEvent.BEFORE_PERSIST);
        EVENTO.put(MetaDataTag.POST_PERSIST, LifecycleEvent.AFTER_PERSIST_PERFORMED);
        EVENTO.put(MetaDataTag.PRE_REMOVE, LifecycleEvent.BEFORE_DELETE);
        EVENTO.put(MetaDataTag.POST_REMOVE, LifecycleEvent.AFTER_DELETE_PERFORMED);
        EVENTO.put(MetaDataTag.PRE_UPDATE, LifecycleEvent.BEFORE_UPDATE);
        EVENTO.put(MetaDataTag.POST_UPDATE, LifecycleEvent.AFTER_UPDATE_PERFORMED);
        EVENTO.put(MetaDataTag.POST_LOAD, LifecycleEvent.AFTER_LOAD);
    }

    /** Annotazioni di callback e relativo tag, come le riconosce il parser delle annotazioni. */
    private static final Map<Class<? extends Annotation>, MetaDataTag> ANNOTAZIONI_CALLBACK = Map.of(
        PrePersist.class, MetaDataTag.PRE_PERSIST, PostPersist.class, MetaDataTag.POST_PERSIST,
        PreRemove.class, MetaDataTag.PRE_REMOVE, PostRemove.class, MetaDataTag.POST_REMOVE,
        PreUpdate.class, MetaDataTag.PRE_UPDATE, PostUpdate.class, MetaDataTag.POST_UPDATE,
        PostLoad.class, MetaDataTag.POST_LOAD);

    private OpenJPAConfiguration conf;
    private PersistenceMetaDataFactory factory;
    private MetaDataRepository repository;
    private AnnotationPersistenceMetaDataParser annotazioni;
    private XMLPersistenceMetaDataParser parser;
    private ClassMetaData ordine;

    @BeforeEach
    void preparaParser() throws Exception {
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
        ordine = classeCorrente("entity", OrdineConCallback.class);
    }

    // ---------------------------------------------------------------------------------------
    // Test di logica di business
    // ---------------------------------------------------------------------------------------

    /**
     * B1. Input: PRE_PERSIST, method-name = primaDiSalvare (privato). Output: l'evento "prima del
     * salvataggio" ha un solo callback, primaDiSalvare. Fonti: X, S5 par. 3.6.2 (qualunque
     * accesso), S1 par. 12.2.3.25, J6.
     */
    @Test
    @DisplayName("B1 - pre-persist su un metodo privato")
    void b1PrePersistMetodoPrivato() throws Throwable {
        startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDiSalvare"));

        assertEquals(List.of("primaDiSalvare"), callback(ordine, MetaDataTag.PRE_PERSIST),
            "callback prima del salvataggio");
    }

    /**
     * B2. Input: POST_PERSIST, method-name = dopoIlSalvataggio (pubblico). Output: callback registrato
     * sull'evento successivo alla scrittura nel database (AFTER_PERSIST_PERFORMED), perche'
     * PostPersistCallbackImmediate vale false di default. Fonti: M3, J6.
     */
    @Test
    @DisplayName("B2 - post-persist dopo la scrittura nel database")
    void b2PostPersist() throws Throwable {
        startCallback(MetaDataTag.POST_PERSIST, metodo("dopoIlSalvataggio"));

        assertEquals(List.of("dopoIlSalvataggio"),
            nomi(ordine, LifecycleEvent.AFTER_PERSIST_PERFORMED), "callback dopo la scrittura");
    }

    /**
     * B3. Input: 7 chiamate, una per evento, ciascuna con il proprio metodo (accesso privato,
     * pubblico, protetto e di package). Output: ognuno dei 7 eventi ha esattamente il suo metodo.
     * Fonti: S5 par. 3.6 (qualunque sottoinsieme di eventi), X.
     */
    @Test
    @DisplayName("B3 - tutti e 7 gli eventi sulla stessa entita'")
    void b3TuttiGliEventi() throws Throwable {
        Map<MetaDataTag, String> metodi = new LinkedHashMap<>();
        metodi.put(MetaDataTag.PRE_PERSIST, "primaDiSalvare");
        metodi.put(MetaDataTag.POST_PERSIST, "dopoIlSalvataggio");
        metodi.put(MetaDataTag.PRE_REMOVE, "primaDellaRimozione");
        metodi.put(MetaDataTag.POST_REMOVE, "dopoLaRimozione");
        metodi.put(MetaDataTag.PRE_UPDATE, "primaDellAggiornamento");
        metodi.put(MetaDataTag.POST_UPDATE, "dopoLAggiornamento");
        metodi.put(MetaDataTag.POST_LOAD, "dopoIlCaricamento");

        for (Map.Entry<MetaDataTag, String> voce : metodi.entrySet())
            startCallback(voce.getKey(), metodo(voce.getValue()));

        List<Executable> verifiche = new ArrayList<>();
        for (Map.Entry<MetaDataTag, String> voce : metodi.entrySet())
            verifiche.add(() -> assertEquals(List.of(voce.getValue()), callback(ordine, voce.getKey()),
                "callback di " + voce.getKey()));
        assertAll(verifiche);
    }

    /**
     * B4. Input: PRE_PERSIST e poi PRE_UPDATE, entrambi con method-name = primaDiSalvare. Output:
     * i due eventi hanno entrambi primaDiSalvare. Fonte: S5 par. 3.6 (lo stesso metodo puo' servire
     * piu' eventi).
     */
    @Test
    @DisplayName("B4 - stesso metodo per due eventi")
    void b4StessoMetodoPerDueEventi() throws Throwable {
        startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDiSalvare"));
        startCallback(MetaDataTag.PRE_UPDATE, metodo("primaDiSalvare"));

        assertAll(
            () -> assertEquals(List.of("primaDiSalvare"), callback(ordine, MetaDataTag.PRE_PERSIST),
                "callback prima del salvataggio"),
            () -> assertEquals(List.of("primaDiSalvare"), callback(ordine, MetaDataTag.PRE_UPDATE),
                "callback prima dell'aggiornamento"));
    }

    /**
     * B5. Stato: elemento corrente = mapped superclass BaseConCallback. Input: PRE_REMOVE,
     * method-name = primaDellaRimozione. Output: callback registrato sull'evento "prima della
     * rimozione". Fonti: S5 par. 3.6.2, S1 par. 12.2.4.7.
     */
    @Test
    @DisplayName("B5 - callback su una mapped superclass")
    void b5CallbackSuMappedSuperclass() throws Throwable {
        ClassMetaData base = classeCorrente("mapped-superclass", BaseConCallback.class);

        startCallback(MetaDataTag.PRE_REMOVE, metodo("primaDellaRimozione"));

        assertEquals(List.of("primaDellaRimozione"), callback(base, MetaDataTag.PRE_REMOVE),
            "callback prima della rimozione");
    }

    /**
     * B6. Stato: entita' con @PrePersist su daAnnotazione e @PostLoad su caricatoDaAnnotazione, gia'
     * nei metadati. Input: PRE_PERSIST, method-name = primaDiSalvareXml. Output: "prima del
     * salvataggio" ha solo primaDiSalvareXml; "dopo il caricamento" resta caricatoDaAnnotazione.
     * Fonti: J4 (le annotazioni sono lette prima dell'XML), S1 par. 12.2.3.25 (l'XML sostituisce
     * solo i callback dello stesso evento).
     */
    @Test
    @DisplayName("B6 - l'XML sostituisce l'annotazione dello stesso evento")
    void b6XmlSostituisceAnnotazioneStessoEvento() throws Throwable {
        ClassMetaData annotato = entitaAnnotata();

        startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDiSalvareXml"));

        assertAll(
            () -> assertEquals(List.of("primaDiSalvareXml"), callback(annotato, MetaDataTag.PRE_PERSIST),
                "callback prima del salvataggio"),
            () -> assertEquals(List.of("caricatoDaAnnotazione"), callback(annotato, MetaDataTag.POST_LOAD),
                "callback dopo il caricamento"));
    }

    /**
     * B7. Stato: come B6. Input: PRE_PERSIST, method-name = daAnnotazione, lo stesso metodo
     * dell'annotazione. Output: "prima del salvataggio" ha un solo callback, daAnnotazione.
     * Fonti: S1 par. 12.2.3.25, S5 par. 3.6 (al piu' un metodo per evento).
     */
    @Test
    @DisplayName("B7 - stesso metodo dell'annotazione, stesso evento: nessun duplicato")
    void b7StessoMetodoStessoEvento() throws Throwable {
        ClassMetaData annotato = entitaAnnotata();

        startCallback(MetaDataTag.PRE_PERSIST, metodo("daAnnotazione"));

        assertEquals(List.of("daAnnotazione"), callback(annotato, MetaDataTag.PRE_PERSIST),
            "callback prima del salvataggio");
    }

    /**
     * B8. Stato: come B6. Input: PRE_UPDATE, method-name = caricatoDaAnnotazione. Output:
     * caricatoDaAnnotazione e' registrato sia su "prima dell'aggiornamento" sia su "dopo il
     * caricamento". Fonti: S5 par. 3.6 (stesso metodo per piu' eventi), S1 par. 12.2.3.25.
     */
    @Test
    @DisplayName("B8 - stesso metodo dell'annotazione, evento diverso")
    void b8StessoMetodoEventoDiverso() throws Throwable {
        ClassMetaData annotato = entitaAnnotata();

        startCallback(MetaDataTag.PRE_UPDATE, metodo("caricatoDaAnnotazione"));

        assertAll(
            () -> assertEquals(List.of("caricatoDaAnnotazione"), callback(annotato, MetaDataTag.PRE_UPDATE),
                "callback prima dell'aggiornamento"),
            () -> assertEquals(List.of("caricatoDaAnnotazione"), callback(annotato, MetaDataTag.POST_LOAD),
                "callback dopo il caricamento"));
    }

    // ---------------------------------------------------------------------------------------
    // Test di robustezza: oracolo debole, un'eccezione qualsiasi e callback invariati
    // ---------------------------------------------------------------------------------------

    /** R1. method-name assente, ma obbligatorio. Fonte: X. */
    @Test
    @DisplayName("R1 - method-name assente")
    void r1MethodNameAssente() {
        verificaRifiuto(ordine, () -> startCallback(MetaDataTag.PRE_PERSIST, new AttributesImpl()));
    }

    /** R2. method-name di un metodo che non esiste. Fonte: S5 par. 3.6.2. */
    @Test
    @DisplayName("R2 - metodo inesistente")
    void r2MetodoInesistente() {
        verificaRifiuto(ordine, () -> startCallback(MetaDataTag.PRE_PERSIST, metodo("inesistente")));
    }

    /** R3. method-name di un metodo con un parametro: firma non ammessa. Fonte: S5 par. 3.6.2. */
    @Test
    @DisplayName("R3 - metodo con un parametro")
    void r3MetodoConParametro() {
        verificaRifiuto(ordine, () -> startCallback(MetaDataTag.PRE_PERSIST, metodo("conParametro")));
    }

    /** R4. method-name di un metodo static, non ammesso. Fonte: S5 par. 3.6.2. */
    @Test
    @DisplayName("R4 - metodo static")
    void r4MetodoStatic() {
        verificaRifiuto(ordine, () -> startCallback(MetaDataTag.PRE_PERSIST, metodo("statico")));
    }

    /**
     * R5. Stato: elemento corrente = embeddable IndirizzoConCallback. Input: PRE_PERSIST valido.
     * Le embeddable non hanno callback. Fonti: X, S5 par. 3.6.
     */
    @Test
    @DisplayName("R5 - callback su un'embeddable")
    void r5CallbackSuEmbeddable() throws Exception {
        ClassMetaData indirizzo = classeCorrente("embeddable", IndirizzoConCallback.class);

        verificaRifiuto(indirizzo, () -> startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDiSalvare")));
    }

    /**
     * R6. Stato: un primo PRE_PERSIST su primaDiSalvare. Input: un secondo PRE_PERSIST su un altro
     * metodo. Una classe non puo' avere piu' di un metodo per evento e lo schema ammette un solo
     * elemento per evento; AllowsMultipleMethodsForSameCallback vale false. Fonti: S5 par. 3.6, X, M3.
     */
    @Test
    @DisplayName("R6 - secondo metodo per lo stesso evento")
    void r6SecondoMetodoStessoEvento() throws Throwable {
        startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDiSalvare"));

        verificaRifiuto(ordine, () -> startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDiSalvareAltro")));
    }

    // ---------------------------------------------------------------------------------------
    // Invocazione, input e verifiche comuni
    // ---------------------------------------------------------------------------------------

    /** Invoca il metodo privato; un'eccezione lanciata dal metodo viene restituita cosi' com'e'. */
    private void startCallback(MetaDataTag callback, Attributes attrs) throws Throwable {
        Method metodo = XMLPersistenceMetaDataParser.class.getDeclaredMethod("startCallback",
            MetaDataTag.class, Attributes.class);
        metodo.setAccessible(true);
        try {
            metodo.invoke(parser, callback, attrs);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /** Attributo method-name come lo riporta un parser SAX. */
    private static AttributesImpl metodo(String nome) {
        AttributesImpl attrs = new AttributesImpl();
        attrs.addAttribute("", "method-name", "method-name", "CDATA", nome);
        return attrs;
    }

    /** Nomi dei metodi registrati come callback dichiarati per il callback JPA indicato. */
    private static List<String> callback(ClassMetaData meta, MetaDataTag tag) {
        return nomi(meta, EVENTO.get(tag));
    }

    private static List<String> nomi(ClassMetaData meta, int evento) {
        List<String> nomi = new ArrayList<>();
        LifecycleCallbacks[] callbacks = meta.getLifecycleMetaData().getDeclaredCallbacks(evento);
        if (callbacks != null)
            for (LifecycleCallbacks cb : callbacks)
                nomi.add(cb instanceof MethodLifecycleCallbacks mlc
                    ? mlc.getCallbackMethod().getName() : String.valueOf(cb));
        return nomi;
    }

    /** Callback dichiarati per ciascuno dei 7 eventi, per confrontare lo stato prima e dopo. */
    private static Map<MetaDataTag, List<String>> fotografia(ClassMetaData meta) {
        Map<MetaDataTag, List<String>> foto = new LinkedHashMap<>();
        for (MetaDataTag tag : EVENTO.keySet())
            foto.put(tag, callback(meta, tag));
        return foto;
    }

    /** Oracolo debole dei test di robustezza: un'eccezione qualsiasi e callback invariati. */
    private static void verificaRifiuto(ClassMetaData meta, Executable chiamata) {
        Map<MetaDataTag, List<String>> prima = fotografia(meta);
        Throwable lanciata = esegui(chiamata);
        Map<MetaDataTag, List<String>> dopo = fotografia(meta);
        assertAll(
            () -> assertTrue(lanciata instanceof Exception,
                "atteso: un'eccezione; ottenuto: " + (lanciata == null ? "nessuna eccezione" : lanciata)),
            () -> assertEquals(prima, dopo, "i callback devono restare invariati"));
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
    // Stato iniziale e collaboratori
    // ---------------------------------------------------------------------------------------

    /**
     * Rende cls la classe corrente leggendo il suo elemento con startClass, l'unico modo documentato:
     * CFMetaDataParser.startClass ricava il nome della classe e currentClassName restituisce "la
     * classe in corso di lettura". Restituisce i metadati registrati.
     */
    private ClassMetaData classeCorrente(String elemento, Class<?> cls) throws Exception {
        AttributesImpl attrs = new AttributesImpl();
        attrs.addAttribute("", "class", "class", "CDATA", cls.getName());
        parser.startClass(elemento, attrs);
        ClassMetaData meta = repository.getCachedMetaData(cls);
        assertNotNull(meta, "metadati di " + cls.getName() + " dopo startClass");
        return meta;
    }

    /**
     * Entita' OrdineAnnotatoConCallback come classe corrente: le sue annotazioni @PrePersist e
     * @PostLoad vengono registrate dal parser delle annotazioni prima dell'XML (J4).
     */
    private ClassMetaData entitaAnnotata() throws Exception {
        return classeCorrente("entity", OrdineAnnotatoConCallback.class);
    }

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
        // CallbackOptions contiene solo opzioni: e' reale, con i default di openjpa.Callbacks
        // (PostPersistCallbackImmediate e AllowsMultipleMethodsForSameCallback a false).
        doReturn(new CallbackOptions()).when(conf).getCallbackOptionsInstance();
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
     * usate qui: crea i metadati se mancano (origine annotazioni), registra mapped superclass,
     * embeddable, nome dell'entita' e cache, e i callback dei metodi dichiarati nella classe (un
     * MethodLifecycleCallbacks per metodo, negli eventi di MetaDataParsers.getEventTypes).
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
            registraCallbackDaAnnotazioni(cls, meta);
            meta.setSourceMode(MetaDataModes.MODE_META, true);
            return null;
        }).when(annotazioni).parse(nullable(Class.class));
        return annotazioni;
    }

    /** Callback dichiarati con le annotazioni sui metodi della classe, come li registra il parser reale. */
    private void registraCallbackDaAnnotazioni(Class<?> cls, ClassMetaData meta) {
        Map<Integer, List<LifecycleCallbacks>> perEvento = new LinkedHashMap<>();
        for (Method metodo : cls.getDeclaredMethods()) {
            for (Map.Entry<Class<? extends Annotation>, MetaDataTag> voce : ANNOTAZIONI_CALLBACK.entrySet()) {
                if (!metodo.isAnnotationPresent(voce.getKey()))
                    continue;
                for (int evento : MetaDataParsers.getEventTypes(voce.getValue(), conf))
                    perEvento.computeIfAbsent(evento, e -> new ArrayList<>())
                        .add(new MethodLifecycleCallbacks(metodo, false));
            }
        }
        for (Map.Entry<Integer, List<LifecycleCallbacks>> voce : perEvento.entrySet())
            meta.getLifecycleMetaData().setDeclaredCallbacks(voce.getKey(),
                voce.getValue().toArray(new LifecycleCallbacks[0]), 0);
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
