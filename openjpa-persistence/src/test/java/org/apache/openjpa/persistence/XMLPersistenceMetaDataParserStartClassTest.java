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
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.RETURNS_SMART_NULLS;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockingDetails;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.openjpa.conf.Compatibility;
import org.apache.openjpa.conf.OpenJPAConfiguration;
import org.apache.openjpa.lib.conf.IntValue;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.lib.meta.SourceTracker;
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
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.LocatorImpl;

/**
 * Test black-box di {@link XMLPersistenceMetaDataParser#startClass}.
 *
 * <p>I casi vengono dalle classi di equivalenza del progetto. I risultati attesi vengono solo da specifica
 * Jakarta Persistence 3.2, orm_3_2.xsd, javadoc e manuale di OpenJPA, mai dal codice del metodo.
 * I numeri T01-T26 sono quelli della tabella di progettazione; la lettera b isola il caso che rivela un
 * difetto. T13 (interfacce ed enum) e' stato scartato perche' il controllo spetta a ClassMetaData. MODE_NONE,
 * MODE_MAPPING e MODE_QUERY sono escluse perche' nessun documento ne definisce l'esito per questo metodo.</p>
 *
 * <p>Configurazione, repository e parser delle annotazioni sono mock. {@link ClassMetaData} e' reale, perche' e'
 * l'oggetto che il metodo compila: i test ne leggono lo stato finale. Gli stub sono comuni a tutti i test e
 * nessun test li usa tutti: per questo la strictness e' LENIENT.</p>
 *
 * <p>La configurazione non inventa comportamenti: risponde solo alle chiamate stubbate e per le altre restituisce
 * null oppure un segnaposto che, appena usato, ferma il test indicando la chiamata mancante. LENIENT non rende i
 * mock piu' generici: evita solo di pretendere che il metodo usi ogni stub, cosa che in black-box non si sa.
 * {@code ambienteImpostato} controlla l'ambiente prima di ogni test.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class XMLPersistenceMetaDataParserStartClassTest {

    private static final String ENTITY = "entity";
    private static final String MAPPED_SUPERCLASS = "mapped-superclass";
    private static final String EMBEDDABLE = "embeddable";

    private static final String NOME_XML = "Autore";
    private static final String NOME_ANNOTAZIONE = "DaAnnotazione";
    /** Senza name, l'entita' prende il nome semplice della classe. */
    private static final String NOME_DEFAULT = "Author";

    /** Contenuto del repository mock: i test controllano lo stato finale, non le chiamate ricevute. */
    private final Map<Class<?>, ClassMetaData> metadati = new LinkedHashMap<>();

    private MetaDataRepository repos;
    private AnnotationPersistenceMetaDataParser annotazioni;
    private XMLPersistenceMetaDataParser parser;

    /** Ammessa come entita' da JPA 3.2. */
    static class AnnidataStatica {
    }

    /** Non ammessa come entita': e' annidata ma non statica. */
    class AnnidataNonStatica {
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

        // startClass richiede la factory concreta e da li' ottiene il parser delle annotazioni, che di base non
        // trova nulla. Default della persistence unit: nessuno schema, accesso sconosciuto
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

    // ---------------------------------------------------------------- elemento e attributi validi

    @Test
    @DisplayName("T01 nominale: ogni attributo finisce nel proprio campo")
    void t01_nominale() throws SAXException {
        assertTrue(parser.startClass(ENTITY, nominale()));

        ClassMetaData meta = registrata(Author.class);
        assertAll(
                () -> assertValoriNominali(meta),
                () -> assertFalse(meta.isEmbeddable(), "embeddable"),
                () -> assertEquals(SourceTracker.SRC_XML, meta.getSourceType(), "origine"));
    }

    @Test
    @DisplayName("T02 solo class: gli altri valori prendono il default")
    void t02_soloClass() throws SAXException {
        assertTrue(parser.startClass(ENTITY, soloClass()));

        assertValoriDiDefault(registrata(Author.class));
    }

    @Test
    @DisplayName("T03 name vuoto equivale ad assente")
    void t03_nameVuoto() throws SAXException {
        assertTrue(parser.startClass(ENTITY, nominaleCon("name", "")));

        assertEquals(NOME_DEFAULT, registrata(Author.class).getTypeAlias(), "name");
    }

    @Test
    @DisplayName("T04 mapped-superclass con accesso PROPERTY e ordine permutato")
    void t04_mappedSuperclass() throws SAXException {
        assertTrue(parser.startClass(MAPPED_SUPERCLASS, attributi(
                "metadata-complete", "false",
                "access", "PROPERTY",
                "class", Author.class.getName())));

        ClassMetaData meta = registrata(Author.class);
        assertAll(
                () -> assertTrue(meta.isAbstract(), "superclasse mappata"),
                () -> assertTrue(AccessCode.isProperty(meta.getAccessType()), "access"));
    }

    @Test
    @DisplayName("T05 embeddable con accesso FIELD")
    void t05_embeddable() throws SAXException {
        assertTrue(parser.startClass(EMBEDDABLE, attributi("class", Author.class.getName(), "access", "FIELD")));

        ClassMetaData meta = registrata(Author.class);
        assertAll(
                () -> assertTrue(meta.isEmbeddedOnly(), "usabile solo come oggetto incorporato"),
                () -> assertTrue(meta.isEmbeddable(), "embeddable"),
                () -> assertTrue(AccessCode.isField(meta.getAccessType()), "access"));
    }

    /** L'XSD ammette name e cacheable solo per entity: vanno bene sia il rifiuto sia l'assenza di effetti. */
    @Test
    @Disabled("Robustezza: attributi fuori dall'XSD applicati lo stesso; in un parsing reale li ferma la validazione")
    @DisplayName("T06 name e cacheable su embeddable: nessun effetto oppure rifiuto")
    void t06_attributiNonAmmessiPerEmbeddable() {
        AttributesImpl attrs = attributi(
                "name", NOME_XML,
                "class", Author.class.getName(),
                "access", "FIELD",
                "cacheable", "true");
        try {
            parser.startClass(EMBEDDABLE, attrs);
        } catch (SAXException | RuntimeException e) {
            assertDovutaAlValore(e);
            return;
        }

        ClassMetaData meta = registrata(Author.class);
        assertAll(
                () -> assertEquals(NOME_DEFAULT, meta.getTypeAlias(), "name"),
                () -> assertNull(meta.getCacheEnabled(), "cacheable"));
    }

    // ---------------------------------------------------------------- cacheable, metadata-complete, access

    @ParameterizedTest(name = "cacheable=\"{0}\" -> {1}")
    @CsvSource({ "true, true", "false, false", "0, false" })
    @DisplayName("T07 cacheable: forme valide di xsd:boolean")
    void t07_cacheableValido(String valore, boolean attesa) throws SAXException {
        assertTrue(parser.startClass(ENTITY, nominaleCon("cacheable", valore)));

        assertEquals(attesa, registrata(Author.class).getCacheEnabled(), "cacheable");
    }

    @Test
    @Disabled("Difetto: 1 e' un xsd:boolean valido e vale true, ma la cache risulta disattivata")
    @DisplayName("T07b cacheable=1 equivale a true")
    void t07b_cacheableUno() throws SAXException {
        assertTrue(parser.startClass(ENTITY, nominaleCon("cacheable", "1")));

        assertEquals(Boolean.TRUE, registrata(Author.class).getCacheEnabled(), "cacheable");
    }

    @ParameterizedTest(name = "cacheable=\"{0}\"")
    @ValueSource(strings = { "", "yes" })
    @Disabled("Robustezza: valore fuori dall'XSD accettato senza errori; in un parsing reale lo ferma la validazione")
    @DisplayName("T08 cacheable che non e' un xsd:boolean: rifiutato")
    void t08_cacheableNonValido(String valore) {
        assertRifiutato(nominaleCon("cacheable", valore));
    }

    @ParameterizedTest(name = "metadata-complete=\"{0}\"")
    @ValueSource(strings = { "", "yes" })
    @Disabled("Robustezza: valore fuori dall'XSD accettato senza errori; in un parsing reale lo ferma la validazione")
    @DisplayName("T09 metadata-complete che non e' un xsd:boolean: rifiutato")
    void t09_metadataCompleteNonValido(String valore) {
        assertRifiutato(nominaleCon("metadata-complete", valore));
    }

    @ParameterizedTest(name = "access=\"{0}\"")
    @ValueSource(strings = { "", "field" })
    @Disabled("Robustezza: valore fuori dall'XSD accettato senza errori; in un parsing reale lo ferma la validazione")
    @DisplayName("T10 access diverso da PROPERTY e FIELD: rifiutato")
    void t10_accessNonValido(String valore) {
        assertRifiutato(nominaleCon("access", valore));
    }

    // ---------------------------------------------------------------- class

    @Test
    @DisplayName("T11 class vuoto: SAXException")
    void t11_classVuoto() {
        assertThrows(SAXException.class, () -> parser.startClass(ENTITY, nominaleCon("class", "")));
    }

    @Test
    @Disabled("Difetto minore: se manca class il metodo lancia NullPointerException invece di SAXException")
    @DisplayName("T11b class assente: SAXException")
    void t11b_classAssente() {
        assertThrows(SAXException.class, () -> parser.startClass(ENTITY, nominaleSenza("class")));
    }

    @ParameterizedTest(name = "class=\"{0}\"")
    @ValueSource(strings = { "com..Author", "com.example.NonEsiste", "Author" })
    @DisplayName("T12 classe mal formata, inesistente o senza package: SAXException")
    void t12_classNonCaricabile(String valore) {
        assertThrows(SAXException.class, () -> parser.startClass(ENTITY, nominaleCon("class", valore)));
    }

    @Test
    @DisplayName("T14 classe annidata statica: ammessa da JPA 3.2")
    void t14_classeAnnidataStatica() throws SAXException {
        assertTrue(parser.startClass(ENTITY, nominaleCon("class", AnnidataStatica.class.getName())));

        assertValoriNominali(registrata(AnnidataStatica.class));
    }

    /** Specifica 3.2, 2.1. Se fallisce, verificare prima che il controllo non sia previsto in una fase successiva. */
    @Test
    @Disabled("Vietata dalla specifica ma accettata; non e' detto che il controllo spetti a startClass")
    @DisplayName("T15 classe annidata non statica: rifiutata")
    void t15_classeAnnidataNonStatica() {
        assertRifiutato(nominaleCon("class", AnnidataNonStatica.class.getName()));
    }

    // ---------------------------------------------------------------- annotazioni e metadata-complete

    @Test
    @DisplayName("T16 annotazioni lette e XML completo: vincono name e cacheable dell'XML")
    void t16_xmlCompletoSuAnnotazioni() throws SAXException {
        annotazioniLette(false);

        assertTrue(parser.startClass(ENTITY, nominale()));

        assertNominaliTranneAccess(registrata(Author.class));
    }

    /** Specifica 3.2, 12.2.3.2: access in XML prevale su quello definito dalle annotazioni. */
    @Test
    @Disabled("Difetto: l'access dell'XML viene sovrascritto da quello dell'annotazione @Access")
    @DisplayName("T16b annotazione @Access(PROPERTY) e access=FIELD in XML: vince FIELD")
    void t16b_accessXmlSuAnnotazione() throws SAXException {
        annotazioniLette(false);

        assertTrue(parser.startClass(ENTITY, nominale()));

        assertTrue(AccessCode.isField(registrata(Author.class).getAccessType()), "access");
    }

    @ParameterizedTest(name = "metadata-complete={0}")
    @NullSource
    @ValueSource(strings = { "false", "0" })
    @DisplayName("T17 annotazioni lette e XML con solo class: restano i valori delle annotazioni")
    void t17_xmlParzialeSuAnnotazioni(String metadataComplete) throws SAXException {
        annotazioniLette(false);

        assertTrue(parser.startClass(ENTITY, soloClassEMetadataComplete(metadataComplete)));

        assertValoriDaAnnotazione(registrata(Author.class));
    }

    @Test
    @DisplayName("T18 metadata-complete=true: le annotazioni vengono ignorate")
    void t18_metadataCompleteIgnoraLeAnnotazioni() throws SAXException {
        annotazioniLette(false);

        assertTrue(parser.startClass(ENTITY, soloClassEMetadataComplete("true")));

        assertValoriDiDefault(registrata(Author.class));
    }

    @Test
    @Disabled("Difetto: 1 e' un xsd:boolean valido e vale true, ma le annotazioni vengono lette lo stesso")
    @DisplayName("T18b metadata-complete=1 equivale a true")
    void t18b_metadataCompleteUno() throws SAXException {
        annotazioniLette(false);

        assertTrue(parser.startClass(ENTITY, soloClassEMetadataComplete("1")));

        assertValoriDiDefault(registrata(Author.class));
    }

    /**
     * Come T18, guardando quale accesso il metodo chiede al repository stub. Javadoc di MetaDataRepository:
     * addMetaData(Class, int) popola i metadati con "the access type to use in populating metadata", mentre
     * addMetaData(Class) usa "the default access type". Javadoc di PersistenceMetaDataDefaults.populate: se l'accesso
     * e' sconosciuto "the access type is to be determined at first", in base alle annotazioni della classe. Con
     * metadata-complete=true le annotazioni vanno ignorate (specifica 3.2, 12.2.3.1): il metodo non deve quindi
     * passare AccessCode.UNKNOWN, che affiderebbe la scelta alle annotazioni. Nei test di integrazione, con repository
     * e default reali, T18 fallisce perche' l'accesso diventa quello di @Access (D14): questo test dice da che parte
     * dell'interfaccia nasce. Il primo controllo riguarda l'ambiente: senza nessuna chiamata, i never() passerebbero.
     */
    @Test
    @Disabled("Difetto D14, nel parser: con metadata-complete=true chiede ad addMetaData un accesso sconosciuto (0), "
            + "che i default reali prendono da @Access")
    @DisplayName("T18c come T18, con verify sul repository: l'accesso chiesto ad addMetaData non e' sconosciuto")
    void t18c_metadataCompleteAccessoChiestoAlRepository() throws SAXException {
        annotazioniLette(false);

        assertTrue(parser.startClass(ENTITY, soloClassEMetadataComplete("true")));

        long chiamate = mockingDetails(repos).getInvocations().stream()
                .filter(i -> "addMetaData".equals(i.getMethod().getName()) && Author.class.equals(i.getArgument(0)))
                .count();
        assertTrue(chiamate > 0, "ambiente: il metodo non ha aggiunto la classe con addMetaData");
        assertAll(
                () -> verify(repos, never()).addMetaData(eq(Author.class), eq(AccessCode.UNKNOWN)),
                () -> verify(repos, never()).addMetaData(eq(Author.class), eq(AccessCode.UNKNOWN), anyBoolean()));
    }

    /** Atteso dedotto dalla regola generale della specifica (12.1): l'XML prevale sulle annotazioni. */
    @Test
    @DisplayName("T19 annotata @MappedSuperclass, XML entity: diventa un'entita'")
    void t19_daMappedSuperclassAEntity() throws SAXException {
        annotazioniLette(true);

        assertTrue(parser.startClass(ENTITY, nominale()));

        assertNominaliTranneAccess(registrata(Author.class));
    }

    /** Atteso dedotto dalla regola generale della specifica (12.1): l'XML prevale sulle annotazioni. */
    @Test
    @DisplayName("T20 annotata @Entity, XML mapped-superclass: diventa una superclasse mappata")
    void t20_daEntityAMappedSuperclass() throws SAXException {
        annotazioniLette(false);

        assertTrue(parser.startClass(MAPPED_SUPERCLASS,
                attributi("class", Author.class.getName(), "access", "FIELD")));

        assertTrue(registrata(Author.class).isAbstract(), "superclasse mappata");
    }

    // ---------------------------------------------------------------- stato del repository

    // T21-T24: classe gia' caricata da una lettura precedente. L'atteso e' dedotto dalla javadoc di
    // setMappingOverride: una lettura successiva prevale "for the same class" solo se l'override e' attivo. La
    // precedenza dell'XML sulle annotazioni lette insieme e' verificata da T16-T20. Per T23 e T24 la specifica
    // (12.2.2.11) lascia indefinito l'esito della stessa entita' in piu' file XML.

    @Test
    @DisplayName("T21 classe gia' presente da annotazione, override non attivo: resta la prima")
    void t21_giaPresenteDaAnnotazione() throws SAXException {
        presenteDaAnnotazione(Author.class, false);

        parser.startClass(ENTITY, nominale());

        assertValoriDaAnnotazione(registrata(Author.class));
        assertEquals(1, metadati.size(), () -> "classi presenti: " + metadati.keySet());
    }

    @Test
    @DisplayName("T22 come T21 con metadata-complete=true: resta la prima")
    void t22_giaPresenteDaAnnotazioneConMetadataComplete() throws SAXException {
        presenteDaAnnotazione(Author.class, false);

        parser.startClass(ENTITY, nominaleCon("metadata-complete", "true"));

        assertValoriDaAnnotazione(registrata(Author.class));
    }

    @Test
    @DisplayName("T23 classe gia' presente da XML, override non attivo: resta la prima")
    void t23_giaPresenteDaXmlSenzaOverride() throws SAXException {
        presenteDaXml(Author.class, "Prima");

        parser.startClass(ENTITY, nominale());

        assertValoriPrecedenti(registrata(Author.class), "Prima");
    }

    @Test
    @Disabled("Difformita' dalla javadoc di setMappingOverride, non difetto: la specifica lascia il caso indefinito")
    @DisplayName("T24 classe gia' presente da XML, override attivo: vince la seconda")
    void t24_giaPresenteDaXmlConOverride() throws SAXException {
        presenteDaXml(Author.class, "Prima");
        parser.setMappingOverride(true);

        assertTrue(parser.startClass(ENTITY, nominale()));

        assertValoriNominali(registrata(Author.class));
    }

    @Test
    @DisplayName("T25 superclasse persistente: resta invariata e trasmette cacheable")
    void t25_superclassePersistente() throws SAXException {
        presenteDaXml(Persona.class, "Persona");

        assertTrue(parser.startClass(ENTITY,
                attributi("class", Studente.class.getName(), "access", "FIELD")));

        ClassMetaData studente = registrata(Studente.class);
        assertAll(
                () -> assertValoriPrecedenti(registrata(Persona.class), "Persona"),
                () -> assertTrue(AccessCode.isField(studente.getAccessType()), "access della sottoclasse"),
                () -> assertEquals(Boolean.FALSE, studente.getCacheEnabled(), "cacheable ereditato"));
    }

    // ---------------------------------------------------------------- modalita' del parser

    /** getSourceMode, javadoc: "The source mode this metadata has been loaded under". */
    @Test
    @DisplayName("T26 MODE_META: come il nominale, con la modalita' registrata nei metadati")
    void t26_modeMeta() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        assertTrue(parser.startClass(ENTITY, nominale()));

        ClassMetaData meta = registrata(Author.class);
        assertAll(
                () -> assertValoriNominali(meta),
                () -> assertEquals(MetaDataModes.MODE_META, meta.getSourceMode(), "modalita' di caricamento"));
    }

    // ---------------------------------------------------------------- costruzione degli input

    /** I cinque attributi di entity, nell'ordine dell'XSD. */
    private static AttributesImpl nominale() {
        return attributi(
                "name", NOME_XML,
                "class", Author.class.getName(),
                "access", "FIELD",
                "cacheable", "true",
                "metadata-complete", "false");
    }

    private static AttributesImpl nominaleCon(String nome, String valore) {
        AttributesImpl attrs = nominale();
        attrs.setValue(attrs.getIndex(nome), valore);
        return attrs;
    }

    private static AttributesImpl nominaleSenza(String nome) {
        AttributesImpl attrs = nominale();
        attrs.removeAttribute(attrs.getIndex(nome));
        return attrs;
    }

    private static AttributesImpl soloClass() {
        return attributi("class", Author.class.getName());
    }

    private static AttributesImpl soloClassEMetadataComplete(String valore) {
        return valore == null ? soloClass()
                : attributi("class", Author.class.getName(), "metadata-complete", valore);
    }

    private static AttributesImpl attributi(String... nomiEValori) {
        AttributesImpl attrs = new AttributesImpl();
        for (int i = 0; i < nomiEValori.length; i += 2) {
            attrs.addAttribute("", nomiEValori[i], nomiEValori[i], "CDATA", nomiEValori[i + 1]);
        }
        return attrs;
    }

    // ---------------------------------------------------------------- costruzione dello stato

    /** Il parser delle annotazioni mock compila la classe quando il metodo gli chiede di leggerla. */
    private void annotazioniLette(boolean mappedSuperclass) {
        doAnswer(i -> {
            presenteDaAnnotazione(i.getArgument(0), mappedSuperclass);
            return null;
        }).when(annotazioni).parse(any());
    }

    /**
     * Classe annotata con @Access(PROPERTY) e valori tutti diversi da quelli nominali. Come il vero parser delle
     * annotazioni, se la classe e' gia' nel repository ne aggiorna i metadati invece di sostituirli.
     */
    private void presenteDaAnnotazione(Class<?> tipo, boolean mappedSuperclass) {
        ClassMetaData meta = metadati.containsKey(tipo) ? metadati.get(tipo) : aggiungi(tipo, AccessCode.UNKNOWN);
        meta.setAccessType(AccessCode.EXPLICIT | AccessCode.PROPERTY);
        meta.setSource(null, SourceTracker.SRC_ANNOTATIONS, null);
        meta.setCacheEnabled(false);
        meta.setAbstract(mappedSuperclass);
        meta.setEmbeddedOnly(mappedSuperclass);
        if (!mappedSuperclass) {
            meta.setTypeAlias(NOME_ANNOTAZIONE);
        }
    }

    private void presenteDaXml(Class<?> tipo, String nome) {
        ClassMetaData meta = aggiungi(tipo, AccessCode.PROPERTY);
        meta.setSource(null, SourceTracker.SRC_XML, null);
        meta.setTypeAlias(nome);
        meta.setCacheEnabled(false);
        meta.setEmbeddedOnly(false);
    }

    // ---------------------------------------------------------------- verifiche

    private ClassMetaData registrata(Class<?> tipo) {
        ClassMetaData meta = metadati.get(tipo);
        assertNotNull(meta, () -> tipo.getName() + " assente; classi presenti: " + metadati.keySet());
        return meta;
    }

    private static void assertValoriNominali(ClassMetaData meta) {
        assertAll(
                () -> assertNominaliTranneAccess(meta),
                () -> assertTrue(AccessCode.isField(meta.getAccessType()), "access"));
    }

    private static void assertNominaliTranneAccess(ClassMetaData meta) {
        assertAll(
                () -> assertEquals(NOME_XML, meta.getTypeAlias(), "name"),
                () -> assertEquals(Boolean.TRUE, meta.getCacheEnabled(), "cacheable"),
                () -> assertFalse(meta.isAbstract(), "non e' una superclasse mappata"),
                () -> assertFalse(meta.isEmbeddedOnly(), "non e' solo incorporabile"));
    }

    /** L'accesso di default dipende dalla persistence unit; qui conta che non resti quello delle annotazioni. */
    private static void assertValoriDiDefault(ClassMetaData meta) {
        assertAll(
                () -> assertEquals(NOME_DEFAULT, meta.getTypeAlias(), "name"),
                () -> assertNull(meta.getCacheEnabled(), "cacheable"),
                () -> assertFalse(AccessCode.isProperty(meta.getAccessType()), "access"));
    }

    private static void assertValoriDaAnnotazione(ClassMetaData meta) {
        assertValoriPrecedenti(meta, NOME_ANNOTAZIONE);
    }

    private static void assertValoriPrecedenti(ClassMetaData meta, String nome) {
        assertAll(
                () -> assertEquals(nome, meta.getTypeAlias(), "name"),
                () -> assertTrue(AccessCode.isProperty(meta.getAccessType()), "access"),
                () -> assertEquals(Boolean.FALSE, meta.getCacheEnabled(), "cacheable"));
    }

    private void assertRifiutato(AttributesImpl attrs) {
        assertDovutaAlValore(assertThrows(Exception.class, () -> parser.startClass(ENTITY, attrs)));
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

/** Classe di primo livello con un costruttore senza argomenti e una proprieta' JavaBean. */
class Author {
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}

/** Superclasse persistente di {@link Studente}. */
class Persona {
}

class Studente extends Persona {
}
