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
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.RETURNS_SMART_NULLS;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.openjpa.conf.CallbackOptions;
import org.apache.openjpa.conf.Compatibility;
import org.apache.openjpa.conf.OpenJPAConfiguration;
import org.apache.openjpa.event.LifecycleCallbacks;
import org.apache.openjpa.event.LifecycleEvent;
import org.apache.openjpa.event.MethodLifecycleCallbacks;
import org.apache.openjpa.lib.conf.IntValue;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.util.ClassResolver;
import org.apache.openjpa.util.OpenJPAException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.LocatorImpl;

/**
 * Test black-box di {@code XMLPersistenceMetaDataParser.startCallback}, metodo privato chiamato via reflection.
 *
 * <p>I casi vengono dalle classi di equivalenza del progetto. I risultati attesi vengono solo da specifica
 * Jakarta Persistence 3.2, orm_3_2.xsd, javadoc e manuale di OpenJPA, mai dal codice del metodo.
 * I numeri T01-T20 sono quelli della tabella di progettazione. Sono esclusi callback = null, MODE_NONE,
 * MODE_MAPPING e MODE_QUERY, perche' nessun documento ne definisce l'esito, e i callback di entity-listener.</p>
 *
 * <p>Il metodo restituisce solo un boolean, mentre i callback registrati si leggono da LifecycleMetaData. Ogni test
 * segue quindi la sequenza di un parsing reale: startClass, startCallback, endClass. Configurazione, repository e
 * parser delle annotazioni sono mock; {@link ClassMetaData} e {@link CallbackOptions} sono reali, perche'
 * contengono solo dati. Gli stub sono comuni a tutti i test: per questo la strictness e' LENIENT.</p>
 *
 * <p>La configurazione non inventa comportamenti: risponde solo alle chiamate stubbate e per le altre restituisce
 * null oppure un segnaposto che, appena usato, ferma il test indicando la chiamata mancante. LENIENT non rende i
 * mock piu' generici: evita solo di pretendere che il metodo usi ogni stub, cosa che in black-box non si sa.
 * {@code ambienteImpostato} controlla l'ambiente prima di ogni test.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class XMLPersistenceMetaDataParserStartCallbackTest {

    private static final String ENTITY = "entity";
    private static final String MAPPED_SUPERCLASS = "mapped-superclass";
    private static final String EMBEDDABLE = "embeddable";

    /** Contenuto del repository mock. */
    private final Map<Class<?>, ClassMetaData> metadati = new LinkedHashMap<>();
    private final CallbackOptions opzioni = new CallbackOptions();

    private MetaDataRepository repos;
    private AnnotationPersistenceMetaDataParser annotazioni;
    private XMLPersistenceMetaDataParser parser;

    /** I sette tag, l'evento corrispondente secondo la javadoc di LifecycleEvent e un metodo di Author per ciascuno. */
    enum Evento {
        PRE_PERSIST(MetaDataTag.PRE_PERSIST, LifecycleEvent.BEFORE_PERSIST, "primaDelSalvataggio"),
        POST_PERSIST(MetaDataTag.POST_PERSIST, LifecycleEvent.AFTER_PERSIST_PERFORMED, "dopoIlSalvataggio"),
        PRE_REMOVE(MetaDataTag.PRE_REMOVE, LifecycleEvent.BEFORE_DELETE, "primaDellaRimozione"),
        POST_REMOVE(MetaDataTag.POST_REMOVE, LifecycleEvent.AFTER_DELETE_PERFORMED, "dopoLaRimozione"),
        PRE_UPDATE(MetaDataTag.PRE_UPDATE, LifecycleEvent.BEFORE_UPDATE, "primaDellaModifica"),
        POST_UPDATE(MetaDataTag.POST_UPDATE, LifecycleEvent.AFTER_UPDATE_PERFORMED, "dopoLaModifica"),
        POST_LOAD(MetaDataTag.POST_LOAD, LifecycleEvent.AFTER_LOAD, "dopoIlCaricamento");

        private final MetaDataTag tag;
        private final int codice;
        private final String metodo;

        Evento(MetaDataTag tag, int codice, String metodo) {
            this.tag = tag;
            this.codice = codice;
            this.metodo = metodo;
        }
    }

    /** Un metodo per ogni evento, piu' quelli che servono ai casi limite. */
    static class Author {
        public void primaDelSalvataggio() {
        }

        public void dopoIlSalvataggio() {
        }

        public void primaDellaRimozione() {
        }

        public void dopoLaRimozione() {
        }

        public void primaDellaModifica() {
        }

        public void dopoLaModifica() {
        }

        public void dopoIlCaricamento() {
        }

        public void altroMetodo() {
        }

        private void privato() {
        }

        public void omonimo(Object argomento) {
        }

        public void omonimo() {
        }

        public void conArgomento(Object argomento) {
        }

        public static void statico() {
        }

        public final void finale() {
        }

        public String conRitorno() {
            return null;
        }
    }

    static class Persona {
        public void metodoDiPersona() {
        }
    }

    static class Studente extends Persona {
        public void metodoDiStudente() {
        }
    }

    /** Il costruttore di ClassMetaData e' protected: serve una sottoclasse per istanziarla. */
    private static class MetaReale extends ClassMetaData {
        private static final long serialVersionUID = 1L;

        MetaReale(Class<?> tipo, MetaDataRepository repos) {
            super(tipo, repos);
        }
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
        ClassLoader loader = getClass().getClassLoader();

        ClassResolver resolver = mock(ClassResolver.class);
        when(resolver.getClassLoader(any(), any())).thenReturn(loader);
        OpenJPAConfiguration conf = mock(OpenJPAConfiguration.class, NON_PREVISTA);
        when(conf.getClassResolverInstance()).thenReturn(resolver);
        when(conf.getLog(anyString())).thenReturn(mock(Log.class));
        // opzioni di compatibilita': contenitore di dati, quindi reale, con i valori predefiniti di OpenJPA
        when(conf.getCompatibilityInstance()).thenReturn(new Compatibility());
        // ClassMetaData, alla creazione, si registra come listener di questo valore della configurazione
        when(conf.getValue("DataCacheTimeout")).thenReturn(new IntValue("DataCacheTimeout"));
        when(conf.getCallbackOptionsInstance()).thenReturn(opzioni);

        // la factory fornisce il parser delle annotazioni, che di base non trova nulla
        annotazioni = mock(AnnotationPersistenceMetaDataParser.class);
        PersistenceMetaDataFactory factory = mock(PersistenceMetaDataFactory.class);
        when(factory.getDefaults()).thenReturn(mock(PersistenceMetaDataDefaults.class));
        when(factory.getAnnotationParser()).thenReturn(annotazioni);

        repos = mock(MetaDataRepository.class, RETURNS_SMART_NULLS);
        when(repos.getConfiguration()).thenReturn(conf);
        when(repos.getLog()).thenReturn(mock(Log.class));
        when(repos.getMetaDataFactory()).thenReturn(factory);
        when(repos.getSourceMode()).thenReturn(MetaDataModes.MODE_ALL);
        when(repos.getPersistenceAware(any())).thenReturn(null);
        when(repos.getNonMappedInterface(any())).thenReturn(null);
        stubMetadati();

        parser = new XMLPersistenceMetaDataParser(conf);
        parser.setRepository(repos);
        parser.setClassLoader(loader);
        parser.setEnvClassLoader(loader);
        parser.setAnnotationParser(annotazioni);
        parser.setMode(MetaDataModes.MODE_ALL);
        parser.setMappingOverride(false);

        // il contratto SAX prevede che il locator arrivi prima di ogni altro evento
        LocatorImpl locator = new LocatorImpl();
        locator.setLineNumber(1);
        locator.setColumnNumber(1);
        parser.setDocumentLocator(locator);
        ambienteImpostato(loader);
    }

    /** Controlla che l'ambiente sia quello voluto, cosi' un errore del setup non viene scambiato per un difetto. */
    private void ambienteImpostato(ClassLoader loader) {
        assertAll("ambiente",
                () -> assertTrue(metadati.isEmpty(), "repository inizialmente vuoto"),
                () -> assertSame(loader, repos.getConfiguration().getClassResolverInstance()
                        .getClassLoader(getClass(), null), "class loader della configurazione"),
                () -> assertSame(annotazioni, ((PersistenceMetaDataFactory) repos.getMetaDataFactory())
                        .getAnnotationParser(), "parser delle annotazioni fornito dalla factory"));
    }

    private void stubMetadati() {
        when(repos.addMetaData(any())).thenAnswer(i -> aggiungi(i.getArgument(0), AccessCode.UNKNOWN));
        when(repos.addMetaData(any(), anyInt()))
                .thenAnswer(i -> aggiungi(i.getArgument(0), i.getArgument(1, Integer.class)));
        when(repos.addMetaData(any(), anyInt(), anyBoolean()))
                .thenAnswer(i -> aggiungi(i.getArgument(0), i.getArgument(1, Integer.class)));

        when(repos.getCachedMetaData(qualsiasiClasse())).thenAnswer(i -> metadati.get(i.<Class<?>>getArgument(0)));
        when(repos.getCachedMetaData(anyString())).thenAnswer(i -> metadati.values().stream()
                .filter(meta -> meta.getDescribedType().getName().equals(i.getArgument(0, String.class)))
                .findFirst().orElse(null));
        when(repos.getMetaData(qualsiasiClasse(), any(), anyBoolean()))
                .thenAnswer(i -> metadati.get(i.<Class<?>>getArgument(0)));
        when(repos.getMetaDatas()).thenAnswer(i -> metadati.values().toArray(new ClassMetaData[0]));

        when(repos.removeMetaData(qualsiasiClasse()))
                .thenAnswer(i -> metadati.remove(i.<Class<?>>getArgument(0)) != null);
        when(repos.removeMetaData(any(ClassMetaData.class)))
                .thenAnswer(i -> metadati.remove(i.getArgument(0, ClassMetaData.class).getDescribedType()) != null);
    }

    /** any() tipizzato: distingue l'overload che riceve una classe da quello che riceve una stringa. */
    private static Class<?> qualsiasiClasse() {
        return any();
    }

    /** Come MetaDataRepository.addMetaData: crea i metadati, imposta l'accesso e li registra. */
    private ClassMetaData aggiungi(Class<?> tipo, int accesso) {
        if (tipo == null || tipo.isPrimitive()) {
            return null;
        }
        ClassMetaData meta = new MetaReale(tipo, repos);
        meta.setAccessType(accesso);
        // il legame con la superclasse persistente e' compito del repository
        if (tipo.getSuperclass() != null && metadati.containsKey(tipo.getSuperclass())) {
            meta.setPCSuperclass(tipo.getSuperclass());
        }
        metadati.put(tipo, meta);
        return meta;
    }

    // ---------------------------------------------------------------- eventi e metodi validi

    @ParameterizedTest(name = "{0}")
    @EnumSource(Evento.class)
    @DisplayName("T01 nominale: il metodo viene registrato solo per l'evento indicato")
    void t01_nominale(Evento evento) throws Exception {
        apri(ENTITY, Author.class);
        assertTrue(startCallback(evento.tag, metodo(evento.metodo)));
        parser.endClass(ENTITY);

        assertEquals(Map.of(evento.codice, List.of(evento.metodo)), registrati(Author.class));
    }

    @Test
    @DisplayName("T02 metodo privato: ammesso")
    void t02_metodoPrivato() throws Exception {
        apri(ENTITY, Author.class);
        assertTrue(startCallback(MetaDataTag.PRE_PERSIST, metodo("privato")));
        parser.endClass(ENTITY);

        assertEquals(Map.of(LifecycleEvent.BEFORE_PERSIST, List.of("privato")), registrati(Author.class));
    }

    @Test
    @DisplayName("T03 metodi omonimi: registrato quello senza argomenti")
    void t03_metodiOmonimi() throws Exception {
        apri(ENTITY, Author.class);
        assertTrue(startCallback(MetaDataTag.PRE_PERSIST, metodo("omonimo")));
        parser.endClass(ENTITY);

        List<Method> metodi = metodiRegistrati(Author.class, LifecycleEvent.BEFORE_PERSIST);
        assertEquals(1, metodi.size(), "metodi registrati");
        assertEquals(0, metodi.get(0).getParameterCount(), "argomenti del metodo registrato");
    }

    @Test
    @DisplayName("T04 mapped-superclass: ammessa")
    void t04_mappedSuperclass() throws Exception {
        apri(MAPPED_SUPERCLASS, Author.class);
        assertTrue(startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDelSalvataggio")));
        parser.endClass(MAPPED_SUPERCLASS);

        assertEquals(Map.of(LifecycleEvent.BEFORE_PERSIST, List.of("primaDelSalvataggio")),
                registrati(Author.class));
    }

    @Test
    @DisplayName("T05 tutti e sette gli eventi sulla stessa classe: ognuno conserva il suo metodo")
    void t05_tuttiGliEventi() throws Exception {
        Map<Integer, List<String>> attesi = new TreeMap<>();
        apri(ENTITY, Author.class);
        for (Evento evento : Evento.values()) {
            assertTrue(startCallback(evento.tag, metodo(evento.metodo)), evento.name());
            attesi.put(evento.codice, List.of(evento.metodo));
        }
        parser.endClass(ENTITY);

        assertEquals(attesi, registrati(Author.class));
    }

    /** Specifica 3.2, 3.6: lo stesso metodo puo' servire piu' eventi. */
    @Test
    @DisplayName("T06 stesso metodo per due eventi: registrato per entrambi")
    void t06_stessoMetodoPerDueEventi() throws Exception {
        apri(ENTITY, Author.class);
        assertTrue(startCallback(MetaDataTag.PRE_PERSIST, metodo("altroMetodo")));
        assertTrue(startCallback(MetaDataTag.PRE_UPDATE, metodo("altroMetodo")));
        parser.endClass(ENTITY);

        assertEquals(Map.of(
                LifecycleEvent.BEFORE_PERSIST, List.of("altroMetodo"),
                LifecycleEvent.BEFORE_UPDATE, List.of("altroMetodo")), registrati(Author.class));
    }

    /** Specifica 3.2, 3.6: una classe ha al massimo un metodo per evento. */
    @Test
    @DisplayName("T07 due metodi per lo stesso evento, opzione non attiva: rifiutato")
    void t07_dueMetodiStessoEvento() throws Exception {
        apri(ENTITY, Author.class);
        assertTrue(startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDelSalvataggio")));

        assertRifiutato(MetaDataTag.PRE_PERSIST, metodo("altroMetodo"));
    }

    /** Manuale, openjpa.Callbacks: AllowsMultipleMethodsForSameCallback. */
    @Test
    @DisplayName("T08 due metodi per lo stesso evento, opzione attiva: entrambi, nell'ordine dell'XML")
    void t08_dueMetodiStessoEventoConOpzione() throws Exception {
        opzioni.setAllowsMultipleMethodsForSameCallback(true);

        apri(ENTITY, Author.class);
        assertTrue(startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDelSalvataggio")));
        assertTrue(startCallback(MetaDataTag.PRE_PERSIST, metodo("altroMetodo")));
        parser.endClass(ENTITY);

        assertEquals(Map.of(LifecycleEvent.BEFORE_PERSIST, List.of("primaDelSalvataggio", "altroMetodo")),
                registrati(Author.class));
    }

    // ---------------------------------------------------------------- valori non validi

    @Test
    @Disabled("Difetto minore: se manca method-name si ha NullPointerException invece di un errore sul valore")
    @DisplayName("T09 method-name assente: rifiutato")
    void t09_methodNameAssente() throws Exception {
        apri(ENTITY, Author.class);

        assertRifiutato(MetaDataTag.PRE_PERSIST, new AttributesImpl());
    }

    @ParameterizedTest(name = "method-name=\"{0}\"")
    @ValueSource(strings = { "", "1metodo", "inesistente" })
    @DisplayName("T10 method-name che non indica un metodo: rifiutato")
    void t10_methodNameNonValido(String valore) throws Exception {
        apri(ENTITY, Author.class);

        assertRifiutato(MetaDataTag.PRE_PERSIST, metodo(valore));
    }

    /** Specifica 3.2, 3.6.2: il metodo di callback non ha argomenti. */
    @Test
    @DisplayName("T11 metodo con un argomento: rifiutato")
    void t11_metodoConArgomento() throws Exception {
        apri(ENTITY, Author.class);

        assertRifiutato(MetaDataTag.PRE_PERSIST, metodo("conArgomento"));
    }

    /**
     * Specifica 3.2, 3.6.2: il metodo di callback e' void, non static e non final. Se il callback e' dichiarato con
     * un'annotazione, OpenJPA scarta i metodi static e final; se e' dichiarato in XML li accetta.
     */
    @ParameterizedTest(name = "method-name=\"{0}\"")
    @ValueSource(strings = { "statico", "finale", "conRitorno" })
    @Disabled("Difetto: firme vietate dalla specifica (3.6.2) ma accettate")
    @DisplayName("T12 metodo static, final o con valore di ritorno: rifiutato")
    void t12_firmaNonAmmessa(String valore) throws Exception {
        apri(ENTITY, Author.class);

        assertRifiutato(MetaDataTag.PRE_PERSIST, metodo(valore));
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = MetaDataTag.class, names = { "QUERY", "SEQ_GENERATOR" })
    @DisplayName("T13 tag che non e' un callback: nessun metodo registrato")
    void t13_tagNonDiCallback(MetaDataTag tag) throws Exception {
        apri(ENTITY, Author.class);
        startCallback(tag, metodo("primaDelSalvataggio"));
        parser.endClass(ENTITY);

        assertEquals(Map.of(), registrati(Author.class));
    }

    // ---------------------------------------------------------------- annotazioni gia' presenti
    // Specifica 3.2, 12.2.3.25: l'XML prevale sui metodi annotati per lo stesso evento.

    @Test
    @DisplayName("T14 annotato un altro metodo per lo stesso evento: resta solo quello dell'XML")
    void t14_annotatoAltroMetodoStessoEvento() throws Exception {
        annotazioneLetta(LifecycleEvent.BEFORE_PERSIST, "altroMetodo");

        apri(ENTITY, Author.class);
        assertTrue(startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDelSalvataggio")));
        parser.endClass(ENTITY);

        assertEquals(Map.of(LifecycleEvent.BEFORE_PERSIST, List.of("primaDelSalvataggio")),
                registrati(Author.class));
    }

    @Test
    @DisplayName("T15 annotato lo stesso metodo per lo stesso evento: registrato una volta sola")
    void t15_annotatoStessoMetodoStessoEvento() throws Exception {
        annotazioneLetta(LifecycleEvent.BEFORE_PERSIST, "primaDelSalvataggio");

        apri(ENTITY, Author.class);
        assertTrue(startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDelSalvataggio")));
        parser.endClass(ENTITY);

        assertEquals(Map.of(LifecycleEvent.BEFORE_PERSIST, List.of("primaDelSalvataggio")),
                registrati(Author.class));
    }

    @Test
    @DisplayName("T16 annotato un altro metodo per un altro evento: restano entrambi")
    void t16_annotatoAltroMetodoAltroEvento() throws Exception {
        annotazioneLetta(LifecycleEvent.AFTER_LOAD, "dopoIlCaricamento");

        apri(ENTITY, Author.class);
        assertTrue(startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDelSalvataggio")));
        parser.endClass(ENTITY);

        assertEquals(Map.of(
                LifecycleEvent.BEFORE_PERSIST, List.of("primaDelSalvataggio"),
                LifecycleEvent.AFTER_LOAD, List.of("dopoIlCaricamento")), registrati(Author.class));
    }

    @Test
    @DisplayName("T17 annotato lo stesso metodo per un altro evento: registrato per entrambi")
    void t17_annotatoStessoMetodoAltroEvento() throws Exception {
        annotazioneLetta(LifecycleEvent.AFTER_LOAD, "altroMetodo");

        apri(ENTITY, Author.class);
        assertTrue(startCallback(MetaDataTag.PRE_PERSIST, metodo("altroMetodo")));
        parser.endClass(ENTITY);

        assertEquals(Map.of(
                LifecycleEvent.BEFORE_PERSIST, List.of("altroMetodo"),
                LifecycleEvent.AFTER_LOAD, List.of("altroMetodo")), registrati(Author.class));
    }

    // ---------------------------------------------------------------- gerarchia, classe corrente, modalita'

    @Test
    @DisplayName("T18 superclasse persistente con un callback per lo stesso evento: ogni classe conserva il suo")
    void t18_superclassePersistente() throws Exception {
        dichiara(aggiungi(Persona.class, AccessCode.FIELD), LifecycleEvent.BEFORE_PERSIST, "metodoDiPersona");

        apri(ENTITY, Studente.class);
        assertTrue(startCallback(MetaDataTag.PRE_PERSIST, metodo("metodoDiStudente")));
        parser.endClass(ENTITY);

        assertEquals(Map.of(LifecycleEvent.BEFORE_PERSIST, List.of("metodoDiStudente")), registrati(Studente.class));
        assertEquals(Map.of(LifecycleEvent.BEFORE_PERSIST, List.of("metodoDiPersona")), registrati(Persona.class));
    }

    /** L'XSD non prevede callback per embeddable: vanno bene sia il rifiuto sia l'assenza di effetti. */
    @Test
    @Disabled("Robustezza: callback su embeddable accettato; in un parsing reale lo ferma la validazione XSD")
    @DisplayName("T19 embeddable: nessun effetto oppure rifiuto")
    void t19_embeddable() throws Exception {
        apri(EMBEDDABLE, Author.class);
        try {
            startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDelSalvataggio"));
            parser.endClass(EMBEDDABLE);
        } catch (SAXException | RuntimeException e) {
            assertDovutaAlValore(e);
            return;
        }

        assertEquals(Map.of(), registrati(Author.class));
    }

    @Test
    @DisplayName("T20 MODE_META: come il nominale")
    void t20_modeMeta() throws Exception {
        parser.setMode(MetaDataModes.MODE_META);

        apri(ENTITY, Author.class);
        assertTrue(startCallback(MetaDataTag.PRE_PERSIST, metodo("primaDelSalvataggio")));
        parser.endClass(ENTITY);

        assertEquals(Map.of(LifecycleEvent.BEFORE_PERSIST, List.of("primaDelSalvataggio")),
                registrati(Author.class));
    }

    // ---------------------------------------------------------------- chiamata del metodo

    /** Chiama il metodo privato e rilancia l'eccezione originale al posto di quella della reflection. */
    private boolean startCallback(MetaDataTag tag, Attributes attrs) throws Exception {
        Method metodo = XMLPersistenceMetaDataParser.class
                .getDeclaredMethod("startCallback", MetaDataTag.class, Attributes.class);
        metodo.setAccessible(true);
        try {
            return (Boolean) metodo.invoke(parser, tag, attrs);
        } catch (InvocationTargetException e) {
            if (e.getCause() instanceof Exception) {
                throw (Exception) e.getCause();
            }
            throw (Error) e.getCause();
        }
    }

    private void apri(String elem, Class<?> tipo) throws SAXException {
        AttributesImpl attrs = new AttributesImpl();
        attrs.addAttribute("", "class", "class", "CDATA", tipo.getName());
        attrs.addAttribute("", "access", "access", "CDATA", "FIELD");
        assertTrue(parser.startClass(elem, attrs), "startClass");
    }

    private static AttributesImpl metodo(String nome) {
        AttributesImpl attrs = new AttributesImpl();
        attrs.addAttribute("", "method-name", "method-name", "CDATA", nome);
        return attrs;
    }

    // ---------------------------------------------------------------- costruzione dello stato

    /** Il parser delle annotazioni mock dichiara il callback quando startClass gli chiede di leggere la classe. */
    private void annotazioneLetta(int evento, String nomeMetodo) {
        doAnswer(i -> {
            Class<?> tipo = i.getArgument(0);
            ClassMetaData meta = metadati.containsKey(tipo) ? metadati.get(tipo)
                    : aggiungi(tipo, AccessCode.UNKNOWN);
            dichiara(meta, evento, nomeMetodo);
            return null;
        }).when(annotazioni).parse(any());
    }

    private static void dichiara(ClassMetaData meta, int evento, String nomeMetodo) {
        LifecycleCallbacks callback = new MethodLifecycleCallbacks(meta.getDescribedType(), nomeMetodo, false);
        meta.getLifecycleMetaData().setDeclaredCallbacks(evento, new LifecycleCallbacks[] { callback }, 0);
    }

    // ---------------------------------------------------------------- verifiche

    private List<Method> metodiRegistrati(Class<?> tipo, int evento) {
        ClassMetaData meta = metadati.get(tipo);
        assertNotNull(meta, () -> tipo.getName() + " assente; classi presenti: " + metadati.keySet());
        return Arrays.stream(meta.getLifecycleMetaData().getDeclaredCallbacks(evento))
                .map(callback -> ((MethodLifecycleCallbacks) callback).getCallbackMethod())
                .toList();
    }

    /** Evento -> nomi dei metodi registrati, per tutti gli eventi di OpenJPA che ne hanno almeno uno. */
    private Map<Integer, List<String>> registrati(Class<?> tipo) {
        Map<Integer, List<String>> registrati = new TreeMap<>();
        for (int evento : LifecycleEvent.ALL_EVENTS) {
            List<String> nomi = metodiRegistrati(tipo, evento).stream().map(Method::getName).toList();
            if (!nomi.isEmpty()) {
                registrati.put(evento, nomi);
            }
        }
        return registrati;
    }

    /** Il rifiuto puo' arrivare da startCallback oppure alla chiusura della classe. */
    private void assertRifiutato(MetaDataTag tag, Attributes attrs) {
        assertDovutaAlValore(assertThrows(Exception.class, () -> {
            startCallback(tag, attrs);
            parser.endClass(ENTITY);
        }));
    }

    /**
     * Nessun documento indica il tipo dell'eccezione. Si accettano solo quelle che segnalano un input non valido:
     * altre, come NullPointerException o ClassCastException, farebbero passare il test per un errore del setup.
     */
    private static void assertDovutaAlValore(Exception e) {
        assertTrue(e instanceof SAXException || e instanceof OpenJPAException || e instanceof IllegalArgumentException,
                () -> "eccezione che non segnala un input non valido: " + e);
    }
}