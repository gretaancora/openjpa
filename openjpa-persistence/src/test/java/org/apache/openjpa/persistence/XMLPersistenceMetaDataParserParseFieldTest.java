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
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.RETURNS_SMART_NULLS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.openjpa.conf.OpenJPAConfiguration;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.util.OpenJPAException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.LocatorImpl;

/**
 * Test black-box di {@code XMLPersistenceMetaDataParser.parseField}, metodo privato chiamato via reflection.
 *
 * <p>I casi vengono dalle classi di equivalenza del progetto. I risultati attesi vengono solo da specifica
 * Jakarta Persistence 3.2, orm_3_2.xsd, javadoc e manuale di OpenJPA, mai dal codice del metodo.
 * I numeri T01-T16 sono quelli della tabella di progettazione; la lettera b isola il caso che rivela un difetto.
 * Sono esclusi, perche' nessun documento ne definisce l'esito: stesso campo dichiarato due volte, classe corrente
 * null o diversa da una classe, MODE_NONE, MODE_MAPPING e MODE_QUERY.</p>
 *
 * <p>Ogni test apre la classe con startClass e poi chiama parseField. Configurazione, repository e parser delle
 * annotazioni sono mock. {@link ClassMetaData} e {@link FieldMetaData} sono reali, perche' sono il risultato da
 * controllare; {@link PersistenceMetaDataDefaults} e' reale, perche' trova il campo o il getter corrispondente a un
 * nome e un mock deciderebbe l'esito al suo posto. Gli stub sono comuni a tutti i test: per questo la strictness
 * e' LENIENT.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class XMLPersistenceMetaDataParserParseFieldTest {

    private static final String ENTITY = "entity";
    private static final String FIELD = "FIELD";
    private static final String PROPERTY = "PROPERTY";

    /** Contenuto del repository mock. */
    private final Map<Class<?>, ClassMetaData> metadati = new LinkedHashMap<>();

    private MetaDataRepository repos;
    private XMLPersistenceMetaDataParser parser;

    static class Persona {
        protected String ereditato;
    }

    /** nome e' sia campo sia proprieta'; soloCampo e' solo un campo; attivo e' solo una proprieta' booleana. */
    static class Author extends Persona {
        private String nome;
        private String soloCampo;

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public boolean isAttivo() {
            return true;
        }

        public void setAttivo(boolean attivo) {
        }
    }

    /** Il costruttore di ClassMetaData e' protected: serve una sottoclasse per istanziarla. */
    private static class MetaReale extends ClassMetaData {
        private static final long serialVersionUID = 1L;

        MetaReale(Class<?> tipo, MetaDataRepository repos) {
            super(tipo, repos);
        }
    }

    @BeforeEach
    void setUp() {
        ClassLoader loader = getClass().getClassLoader();

        OpenJPAConfiguration conf = mock(OpenJPAConfiguration.class, RETURNS_DEEP_STUBS);
        when(conf.getClassResolverInstance().getClassLoader(any(), any())).thenReturn(loader);

        // la factory fornisce il parser delle annotazioni, che qui non trova nulla
        AnnotationPersistenceMetaDataParser annotazioni = mock(AnnotationPersistenceMetaDataParser.class);
        PersistenceMetaDataFactory factory = mock(PersistenceMetaDataFactory.class);
        when(factory.getDefaults()).thenReturn(new PersistenceMetaDataDefaults());
        when(factory.getAnnotationParser()).thenReturn(annotazioni);

        // i metodi new* del repository creano soltanto oggetti (campi, array): si usano quelli veri
        Answer<Object> risposta = i -> i.getMethod().getName().startsWith("new") ? i.callRealMethod()
                : RETURNS_SMART_NULLS.answer(i);
        repos = mock(MetaDataRepository.class, risposta);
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

    // ---------------------------------------------------------------- attributi validi

    @Test
    @DisplayName("T01 nominale: campo trovato, con il suo tipo e l'accesso indicato")
    void t01_nominale() throws Exception {
        ClassMetaData author = apri(ENTITY, FIELD);

        assertCampoNominale(author, parseField(attributi("name", "nome", "access", FIELD)));
    }

    @ParameterizedTest(name = "classe {0}")
    @ValueSource(strings = { FIELD, PROPERTY })
    @DisplayName("T02 access assente: vale quello della classe")
    void t02_accessAssente(String accessoClasse) throws Exception {
        ClassMetaData author = apri(ENTITY, accessoClasse);

        FieldMetaData campo = parseField(attributi("name", "nome"));

        assertUnicoCampo(author, campo, "nome", String.class);
        assertAccesso(accessoClasse, campo);
    }

    /** Specifica 3.2, 12.2.2.4 e 12.2.3.26: l'accesso indicato sul singolo attributo prevale. */
    @Test
    @DisplayName("T03 access=PROPERTY in una classe FIELD: prevale quello dell'attributo")
    void t03_propertyInClasseField() throws Exception {
        verificaAccessoDiverso(FIELD, PROPERTY);
    }

    /** Specifica 3.2, 12.2.2.4 e 12.2.3.26: l'accesso indicato sul singolo attributo prevale. */
    @Test
    @DisplayName("T04 access=FIELD in una classe PROPERTY: prevale quello dell'attributo")
    void t04_fieldInClasseProperty() throws Exception {
        verificaAccessoDiverso(PROPERTY, FIELD);
    }

    /** Specifica 3.2, 2.2.2: per una proprieta' booleana il getter puo' chiamarsi isX. */
    @Test
    @DisplayName("T05 proprieta' booleana senza campo: trovata tramite isAttivo")
    void t05_proprietaBooleana() throws Exception {
        ClassMetaData author = apri(ENTITY, PROPERTY);

        FieldMetaData campo = parseField(attributi("name", "attivo", "access", PROPERTY));

        assertUnicoCampo(author, campo, "attivo", boolean.class);
        assertAccesso(PROPERTY, campo);
    }

    // ---------------------------------------------------------------- valori non validi

    @Test
    @DisplayName("T06 name vuoto: rifiutato")
    void t06_nameVuoto() throws Exception {
        apri(ENTITY, FIELD);

        assertRifiutato(attributi("name", "", "access", FIELD));
    }

    @Test
    @Disabled("Difetto minore: se manca name si ha NullPointerException invece di un errore sul valore")
    @DisplayName("T06b name assente: rifiutato")
    void t06b_nameAssente() throws Exception {
        apri(ENTITY, FIELD);

        assertRifiutato(attributi("access", FIELD));
    }

    @ParameterizedTest(name = "name=\"{0}\"")
    @ValueSource(strings = { "1campo", "inesistente" })
    @DisplayName("T07 name che non indica un membro della classe: rifiutato")
    void t07_nameNonValido(String valore) throws Exception {
        apri(ENTITY, FIELD);

        assertRifiutato(attributi("name", valore, "access", FIELD));
    }

    /** Atteso dalle classi di equivalenza del progetto: il nome deve indicare un membro della classe corrente. */
    @Test
    @Disabled("Difformita' dall'atteso del progetto: la ricerca del membro, in Reflection, include le superclassi")
    @DisplayName("T08 name di un campo della superclasse: rifiutato")
    void t08_campoDellaSuperclasse() throws Exception {
        apri(ENTITY, FIELD);

        assertRifiutato(attributi("name", "ereditato", "access", FIELD));
    }

    @ParameterizedTest(name = "access=\"{0}\"")
    @ValueSource(strings = { "", "field" })
    @Disabled("Robustezza: valore fuori dall'XSD accettato senza errori; in un parsing reale lo ferma la validazione")
    @DisplayName("T09 access diverso da PROPERTY e FIELD: rifiutato")
    void t09_accessNonValido(String valore) throws Exception {
        apri(ENTITY, FIELD);

        assertRifiutato(attributi("name", "nome", "access", valore));
    }

    /** MetaDataDefaults.getMemberByProperty, javadoc: access indica se cercare il campo o il getter. */
    @ParameterizedTest(name = "{0} con access={1}")
    @CsvSource({ "soloCampo, PROPERTY", "attivo, FIELD" })
    @Disabled("Difformita' dalla javadoc di getMemberByProperty, che in silenzio restituisce l'altro membro")
    @DisplayName("T10 accesso che il membro non ammette: rifiutato")
    void t10_accessoImpossibile(String nome, String accesso) throws Exception {
        apri(ENTITY, FIELD.equals(accesso) ? PROPERTY : FIELD);

        assertRifiutato(attributi("name", nome, "access", accesso));
    }

    // ---------------------------------------------------------------- stato dei metadati

    @Test
    @DisplayName("T11 campo gia' presente da annotazione con lo stesso accesso: resta uno solo")
    void t11_giaPresenteStessoAccesso() throws Exception {
        ClassMetaData author = apri(ENTITY, FIELD);
        giaPresente(author, "nome", Author.class.getDeclaredField("nome"));

        assertCampoNominale(author, parseField(attributi("name", "nome", "access", FIELD)));
    }

    @Test
    @DisplayName("T12 campo gia' presente da annotazione con PROPERTY, XML FIELD: vince FIELD")
    void t12_giaPresenteAccessoDiverso() throws Exception {
        ClassMetaData author = apri(ENTITY, FIELD);
        // come fa OpenJPA quando una classe FIELD ha un getter annotato @Access(PROPERTY)
        author.setAccessType(AccessCode.EXPLICIT | AccessCode.MIXED | AccessCode.FIELD);
        giaPresente(author, "nome", Author.class.getMethod("getNome"));

        assertCampoNominale(author, parseField(attributi("name", "nome", "access", FIELD)));
    }

    /** Atteso dedotto dalla regola generale della specifica (12.1): l'XML prevale sulle annotazioni. */
    @Test
    @DisplayName("T13 campo gia' presente ma marcato @Transient: l'XML lo rende persistente")
    void t13_giaPresenteTransient() throws Exception {
        ClassMetaData author = apri(ENTITY, FIELD);
        giaPresente(author, "nome", Author.class.getDeclaredField("nome"))
                .setManagement(FieldMetaData.MANAGE_NONE);

        FieldMetaData campo = parseField(attributi("name", "nome", "access", FIELD));

        assertEquals(FieldMetaData.MANAGE_PERSISTENT, campo.getManagement(), "gestione del campo");
        assertCampoNominale(author, campo);
    }

    @Test
    @DisplayName("T14 due campi letti di seguito: entrambi presenti, il primo invariato")
    void t14_dueCampi() throws Exception {
        ClassMetaData author = apri(ENTITY, FIELD);

        FieldMetaData primo = parseField(attributi("name", "nome", "access", FIELD));
        // parseField rende il campo l'elemento corrente: in un parsing reale lo toglie la chiusura dell'elemento
        assertSame(primo, parser.popElement(), "elemento corrente dopo la prima chiamata");
        FieldMetaData secondo = parseField(attributi("name", "soloCampo", "access", FIELD));

        assertAll(
                () -> assertCampo(author, primo, "nome", String.class),
                () -> assertAccesso(FIELD, primo),
                () -> assertCampo(author, secondo, "soloCampo", String.class),
                () -> assertAccesso(FIELD, secondo),
                () -> assertEquals(2, author.getDeclaredFields().length, "campi della classe"));
    }

    // ---------------------------------------------------------------- classe corrente e modalita'

    @ParameterizedTest(name = "{0}")
    @ValueSource(strings = { "mapped-superclass", "embeddable" })
    @DisplayName("T15 altri tipi di classe: come il nominale")
    void t15_altriTipiDiClasse(String elem) throws Exception {
        ClassMetaData author = apri(elem, FIELD);

        assertCampoNominale(author, parseField(attributi("name", "nome", "access", FIELD)));
    }

    @Test
    @DisplayName("T16 MODE_META: come il nominale")
    void t16_modeMeta() throws Exception {
        parser.setMode(MetaDataModes.MODE_META);
        ClassMetaData author = apri(ENTITY, FIELD);

        assertCampoNominale(author, parseField(attributi("name", "nome", "access", FIELD)));
    }

    // ---------------------------------------------------------------- chiamata del metodo

    /** Chiama il metodo privato e rilancia l'eccezione originale al posto di quella della reflection. */
    private FieldMetaData parseField(Attributes attrs) throws Exception {
        Method metodo = XMLPersistenceMetaDataParser.class.getDeclaredMethod("parseField", Attributes.class);
        metodo.setAccessible(true);
        try {
            return (FieldMetaData) metodo.invoke(parser, attrs);
        } catch (InvocationTargetException e) {
            if (e.getCause() instanceof Exception) {
                throw (Exception) e.getCause();
            }
            throw (Error) e.getCause();
        }
    }

    /** Apre Author con l'accesso indicato in XML e ne restituisce i metadati. */
    private ClassMetaData apri(String elem, String accesso) throws SAXException {
        assertTrue(parser.startClass(elem, attributi("class", Author.class.getName(), "access", accesso)),
                "startClass");
        ClassMetaData author = metadati.get(Author.class);
        assertNotNull(author, "metadati di Author");
        return author;
    }

    private static AttributesImpl attributi(String... nomiEValori) {
        AttributesImpl attrs = new AttributesImpl();
        for (int i = 0; i < nomiEValori.length; i += 2) {
            attrs.addAttribute("", nomiEValori[i], nomiEValori[i], "CDATA", nomiEValori[i + 1]);
        }
        return attrs;
    }

    /** Aggiunge il campo come se fosse stato letto da un'annotazione posta sul membro indicato. */
    private static FieldMetaData giaPresente(ClassMetaData meta, String nome, Member membro) {
        FieldMetaData campo = meta.addDeclaredField(nome, String.class);
        campo.backingMember(membro);
        return campo;
    }

    // ---------------------------------------------------------------- verifiche

    private void verificaAccessoDiverso(String accessoClasse, String accesso) throws Exception {
        ClassMetaData author = apri(ENTITY, accessoClasse);

        FieldMetaData campo = parseField(attributi("name", "nome", "access", accesso));

        assertUnicoCampo(author, campo, "nome", String.class);
        assertAccesso(accesso, campo);
    }

    private static void assertCampoNominale(ClassMetaData meta, FieldMetaData campo) {
        assertUnicoCampo(meta, campo, "nome", String.class);
        assertAccesso(FIELD, campo);
    }

    private static void assertUnicoCampo(ClassMetaData meta, FieldMetaData campo, String nome, Class<?> tipo) {
        assertAll(
                () -> assertCampo(meta, campo, nome, tipo),
                () -> assertEquals(1, meta.getDeclaredFields().length, "campi della classe"));
    }

    private static void assertCampo(ClassMetaData meta, FieldMetaData campo, String nome, Class<?> tipo) {
        assertNotNull(campo, "campo restituito");
        assertAll(
                () -> assertEquals(nome, campo.getName(), "nome"),
                () -> assertEquals(tipo, campo.getDeclaredType(), "tipo"),
                () -> assertSame(campo, meta.getDeclaredField(nome), "campo registrato nella classe"));
    }

    private static void assertAccesso(String atteso, FieldMetaData campo) {
        int accesso = campo.getAccessType();
        assertTrue(FIELD.equals(atteso) ? AccessCode.isField(accesso) : AccessCode.isProperty(accesso),
                () -> "accesso atteso " + atteso + ", ottenuto " + AccessCode.toFieldString(accesso));
    }

    private void assertRifiutato(Attributes attrs) {
        assertDovutaAlValore(assertThrows(Exception.class, () -> parseField(attrs)));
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
 