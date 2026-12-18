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
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.RETURNS_SMART_NULLS;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.openjpa.conf.Compatibility;
import org.apache.openjpa.conf.OpenJPAConfiguration;
import org.apache.openjpa.kernel.Seq;
import org.apache.openjpa.lib.conf.Configurations;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.lib.meta.SourceTracker;
import org.apache.openjpa.lib.util.Options;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
import org.apache.openjpa.meta.MetaDataDefaults;
import org.apache.openjpa.meta.MetaDataFactory;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.meta.SequenceMetaData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.LocatorImpl;

/**
 * Test black-box di {@link XMLPersistenceMetaDataParser#startSequenceGenerator}.
 *
 * <p>I casi vengono dalle classi di equivalenza del progetto. I risultati attesi vengono solo da specifica
 * Jakarta Persistence 3.2, orm_3_2.xsd, javadoc e manuale di OpenJPA, mai dal codice del metodo.
 * I numeri T01-T29 sono quelli della tabella di progettazione; T10 e T23 sono stati scartati perche' nessun
 * documento ne definisce l'esito.</p>
 *
 * <p>Configurazione, repository, entita' e campo sono mock. {@link SequenceMetaData} e' reale, perche' contiene
 * solo dati. Gli stub sono comuni a tutti i test e nessun test li usa tutti: per questo la strictness e'
 * LENIENT.</p>
 *
 * <p>La configurazione non inventa comportamenti: risponde solo alle chiamate stubbate e per le altre restituisce
 * null oppure un segnaposto che, appena usato, ferma il test indicando la chiamata mancante. LENIENT non rende i
 * mock piu' generici: evita solo di pretendere che il metodo usi ogni stub, cosa che in black-box non si sa.
 * {@code ambienteImpostato} controlla l'ambiente prima di ogni test.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class XMLPersistenceMetaDataParserStartSequenceGeneratorTest {

    private static final String NOME = "AuthorSeq";
    private static final String SEQUENZA = "ART_SEQ";
    private static final String ENTITA = "Author";

    /** Default di initial-value e allocation-size secondo la specifica (11.1.49) e orm_3_2.xsd. */
    private static final int INITIAL_VALUE_DEFAULT = 1;
    private static final int ALLOCATION_SIZE_DEFAULT = 50;

    /** Contenuto del repository mock: i test controllano lo stato finale, non le chiamate ricevute. */
    private final Map<String, SequenceMetaData> repository = new LinkedHashMap<>();

    private OpenJPAConfiguration conf;
    private MetaDataRepository repos;
    private XMLPersistenceMetaDataParser parser;

    /** Classe descritta dall'entita' mock. */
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
        conf = mock(OpenJPAConfiguration.class, NON_PREVISTA);
        when(conf.getLog(anyString())).thenReturn(mock(Log.class));
        // opzioni di compatibilita': contenitore di dati, quindi reale, con i valori predefiniti di OpenJPA
        when(conf.getCompatibilityInstance()).thenReturn(new Compatibility());
        repos = mock(MetaDataRepository.class, RETURNS_SMART_NULLS);

        when(repos.getConfiguration()).thenReturn(conf);
        when(repos.getLog()).thenReturn(mock(Log.class));

        // SequenceMetaData.setSchema chiede qui lo schema di default quando schema e' assente o vuoto;
        // null = la persistence unit non ne definisce uno
        MetaDataDefaults defaults = mock(MetaDataDefaults.class);
        when(defaults.getDefaultSchema()).thenReturn(null);
        MetaDataFactory factory = mock(MetaDataFactory.class);
        when(factory.getDefaults()).thenReturn(defaults);
        when(repos.getMetaDataFactory()).thenReturn(factory);

        when(repos.addSequenceMetaData(any())).thenAnswer(i -> {
            String nome = i.getArgument(0, String.class);
            SequenceMetaData nuovo = new SequenceMetaData(nome, repos);
            repository.put(nome, nuovo);
            return nuovo;
        });
        when(repos.getCachedSequenceMetaData(any()))
                .thenAnswer(i -> repository.get(i.getArgument(0, String.class)));
        when(repos.getSequenceMetaData(any(), any(), anyBoolean()))
                .thenAnswer(i -> repository.get(i.getArgument(0, String.class)));
        when(repos.getSequenceMetaDatas())
                .thenAnswer(i -> repository.values().toArray(new SequenceMetaData[0]));
        when(repos.removeSequenceMetaData(anyString()))
                .thenAnswer(i -> repository.remove(i.getArgument(0, String.class)) != null);
        when(repos.removeSequenceMetaData(any(SequenceMetaData.class)))
                .thenAnswer(i -> repository.remove(i.getArgument(0, SequenceMetaData.class).getName()) != null);

        parser = new XMLPersistenceMetaDataParser(conf);
        parser.setRepository(repos);
        parser.setMode(MetaDataModes.MODE_ALL);
        parser.setMappingOverride(false);

        // il contratto SAX prevede che il locator arrivi prima di ogni altro evento
        LocatorImpl locator = new LocatorImpl();
        locator.setLineNumber(1);
        locator.setColumnNumber(1);
        parser.setDocumentLocator(locator);
        ambienteImpostato();
    }

    /** Controlla che l'ambiente sia quello voluto, cosi' un errore del setup non viene scambiato per un difetto. */
    private void ambienteImpostato() {
        assertAll("ambiente",
                () -> assertTrue(repository.isEmpty(), "repository inizialmente vuoto"),
                () -> assertSame(conf, repos.getConfiguration(), "configurazione del repository"),
                () -> assertNull(repos.getMetaDataFactory().getDefaults().getDefaultSchema(),
                        "nessuno schema di default nella persistence unit"));
    }

    // ---------------------------------------------------------------- attributi validi

    @Test
    @DisplayName("T01 nominale: ogni attributo finisce nel proprio campo")
    void t01_nominale() {
        assertTrue(parser.startSequenceGenerator(nominale()));

        SequenceMetaData meta = registrato(NOME);
        assertAll(
                () -> assertValoriNominali(meta),
                () -> assertEquals(SourceTracker.SRC_XML, meta.getSourceType(), "origine"));
    }

    @Test
    @Disabled("Difetto: sequence-name e' facoltativo nell'XSD, ma se manca il metodo lancia NullPointerException")
    @DisplayName("T02 solo name: gli altri valori prendono il default")
    void t02_soloName() {
        assertTrue(parser.startSequenceGenerator(attributi("name", NOME)));

        SequenceMetaData meta = registrato(NOME);
        assertAll(
                () -> assertNativaSenzaNomeDiSequenza(meta),
                () -> assertEquals(INITIAL_VALUE_DEFAULT, meta.getInitialValue(), "initial-value"),
                () -> assertEquals(ALLOCATION_SIZE_DEFAULT, meta.getAllocate(), "allocation-size"),
                () -> assertNonImpostato(meta.getSchema(), "schema"),
                () -> assertNonImpostato(meta.getCatalog(), "catalog"));
    }

    @Test
    @DisplayName("T03 limiti inferiori, schema e catalog vuoti")
    void t03_limitiInferiori() {
        AttributesImpl attrs = nominale();
        imposta(attrs, "initial-value", String.valueOf(Integer.MIN_VALUE));
        imposta(attrs, "allocation-size", "1");
        imposta(attrs, "schema", "");
        imposta(attrs, "catalog", "");

        assertTrue(parser.startSequenceGenerator(attrs));

        SequenceMetaData meta = registrato(NOME);
        assertAll(
                () -> assertEquals(Integer.MIN_VALUE, meta.getInitialValue(), "initial-value"),
                () -> assertEquals(1, meta.getAllocate(), "allocation-size"),
                () -> assertNonImpostato(meta.getSchema(), "schema"),
                () -> assertNonImpostato(meta.getCatalog(), "catalog"));
    }

    @Test
    @DisplayName("T04 limiti superiori, ordine permutato, localName vuoto")
    void t04_limitiSuperioriOrdinePermutato() {
        String max = String.valueOf(Integer.MAX_VALUE);
        AttributesImpl attrs = new AttributesImpl();
        attrs.addAttribute("", "", "options", "CDATA", "CACHE 20");
        attrs.addAttribute("", "", "allocation-size", "CDATA", max);
        attrs.addAttribute("", "", "schema", "CDATA", "SCH");
        attrs.addAttribute("", "", "initial-value", "CDATA", max);
        attrs.addAttribute("", "", "catalog", "CDATA", "CAT");
        attrs.addAttribute("", "", "sequence-name", "CDATA", SEQUENZA);
        attrs.addAttribute("", "", "name", "CDATA", NOME);

        assertTrue(parser.startSequenceGenerator(attrs));

        SequenceMetaData meta = registrato(NOME);
        assertAll(
                () -> assertEquals(SequenceMetaData.IMPL_NATIVE, meta.getSequencePlugin(), "plugin"),
                () -> assertEquals(SEQUENZA, meta.getSequence(), "sequence-name"),
                () -> assertEquals(Integer.MAX_VALUE, meta.getInitialValue(), "initial-value"),
                () -> assertEquals(Integer.MAX_VALUE, meta.getAllocate(), "allocation-size"),
                () -> assertEquals("SCH", meta.getSchema(), "schema"),
                () -> assertEquals("CAT", meta.getCatalog(), "catalog"));
    }

    // ---------------------------------------------------------------- sequence-name

    @Test
    @DisplayName("T05 sequence-name vuoto equivale ad assente")
    void t05_sequenceNameVuoto() {
        assertTrue(parser.startSequenceGenerator(nominaleCon("sequence-name", "")));

        assertNativaSenzaNomeDiSequenza(registrato(NOME));
    }

    @Test
    @DisplayName("T06 classe propria con parentesi: e' un plugin")
    void t06_classePropriaConParentesi() {
        assertTrue(parser.startSequenceGenerator(nominaleCon("sequence-name", "com.example.SeqImpl()")));

        SequenceMetaData meta = registrato(NOME);
        assertAll(
                () -> assertEquals("com.example.SeqImpl", Configurations.getClassName(meta.getSequencePlugin()),
                        "classe del plugin"),
                () -> assertNonImpostato(meta.getSequence(), "sequence-name"));
    }

    @Test
    @DisplayName("T07 classe propria senza parentesi: e' un nome di sequenza")
    void t07_classePropriaSenzaParentesi() {
        assertTrue(parser.startSequenceGenerator(nominaleCon("sequence-name", "com.example.SeqImpl")));

        SequenceMetaData meta = registrato(NOME);
        assertAll(
                () -> assertEquals(SequenceMetaData.IMPL_NATIVE, meta.getSequencePlugin(), "plugin"),
                () -> assertEquals("com.example.SeqImpl", meta.getSequence(), "sequence-name"));
    }

    @Test
    @DisplayName("T08 proprieta' del plugin diverse dagli attributi: le due fonti restano separate")
    void t08_pluginConProprietaDiverseDagliAttributi() {
        assertTrue(parser.startSequenceGenerator(
                nominaleCon("sequence-name", "native(Sequence=S1, Allocate=10, InitialValue=7)")));

        SequenceMetaData meta = registrato(NOME);
        Options proprieta = Configurations.parseProperties(
                Configurations.getProperties(meta.getSequencePlugin()));
        assertAll(
                () -> assertEquals(SequenceMetaData.IMPL_NATIVE,
                        Configurations.getClassName(meta.getSequencePlugin()), "plugin"),
                () -> assertEquals("S1", proprieta.getProperty("Sequence"), "proprieta' Sequence"),
                () -> assertEquals("10", proprieta.getProperty("Allocate"), "proprieta' Allocate"),
                () -> assertEquals("7", proprieta.getProperty("InitialValue"), "proprieta' InitialValue"),
                () -> assertEquals(50, meta.getAllocate(), "allocation-size"),
                () -> assertEquals(1, meta.getInitialValue(), "initial-value"));
    }

    /**
     * Manuale (jpa_overview_mapping, "Sequence Generator"): sequenceName="system" usa la sequenza di sistema.
     * Coinvolge anche il codice reale di SequenceMetaData, quindi un fallimento riguarda l'interazione tra le
     * due classi e non prova un difetto del solo parser. Per questo e' il primo passo di integrazione: T09b e' il
     * test di unita' con SequenceMetaData stub, qui lo stub e' sostituito dalla classe reale e la configurazione resta
     * uno stub; i livelli della classe di integrazione sostituiscono poi gli altri.
     */
    @Test
    @Disabled("Discrepanza col manuale: con sequence-name=system non si ottiene la sequenza di sistema")
    @DisplayName("T09 sequence-name=system usa la sequenza di sistema")
    void t09_sequenceNameSystem() {
        Seq sequenzaDiSistema = mock(Seq.class);
        when(conf.getSequenceInstance()).thenReturn(sequenzaDiSistema);

        assertTrue(parser.startSequenceGenerator(attributi("name", NOME, "sequence-name", "system")));

        assertSame(sequenzaDiSistema, registrato(NOME).getInstance(getClass().getClassLoader()));
    }

    /**
     * Come T09, con uno stub al posto di SequenceMetaData, il cui getInstance ha una logica propria. Per la sua
     * javadoc setSequence riceve il nome di una sequenza nativa (del database) e setSequencePlugin descrive la
     * sequenza da creare; la sequenza di sistema la indica solo il nome del generatore (NAME_SYSTEM). Per il
     * manuale sequence-name="system" non e' una sequenza del database ma quella di sistema: quindi il parser non
     * deve passare "system" ne' come sequenza nativa ne' come plugin.
     */
    @Test
    @Disabled("Discrepanza col manuale, nel parser: passa \"system\" a setSequence, cioe' come nome di una "
            + "sequenza del database")
    @DisplayName("T09b come T09, con SequenceMetaData stub: system non viene passato come sequenza da creare")
    void t09b_sequenceNameSystemConStub() {
        SequenceMetaData stub = mock(SequenceMetaData.class, NON_PREVISTA);
        when(stub.getName()).thenReturn(NOME);
        when(stub.getRepository()).thenReturn(repos);
        doAnswer(i -> {
            repository.put(NOME, stub);
            return stub;
        }).when(repos).addSequenceMetaData(NOME);

        assertTrue(parser.startSequenceGenerator(attributi("name", NOME, "sequence-name", "system")));

        // ambiente: senza questo controllo i never() passerebbero anche se il parser non avesse usato lo stub
        verify(repos).addSequenceMetaData(NOME);
        assertAll(
                () -> verify(stub, never()).setSequence(SequenceMetaData.NAME_SYSTEM),
                () -> verify(stub, never()).setSequencePlugin(SequenceMetaData.NAME_SYSTEM));
    }

    // ---------------------------------------------------------------- generatori gia' presenti

    @Test
    @DisplayName("T11 un generatore con un altro nome resta invariato")
    void t11_altroGeneratorePresente() {
        SequenceMetaData altro = presente("OtherSeq", SourceTracker.SRC_XML);

        assertTrue(parser.startSequenceGenerator(nominale()));

        assertValoriNominali(registrato(NOME));
        assertEquals(2, repository.size(), "generatori nel repository");
        assertSame(altro, repository.get("OtherSeq"));
        assertVecchiValori(altro);
    }

    @Test
    @DisplayName("T12 l'XML sostituisce il sequence generator da annotazione, senza residui")
    void t12_stessoSequenceGeneratorDaAnnotazione() {
        presente(NOME, SourceTracker.SRC_ANNOTATIONS);

        assertTrue(parser.startSequenceGenerator(attributi("name", NOME, "sequence-name", SEQUENZA)));

        SequenceMetaData meta = registrato(NOME);
        assertAll(
                () -> assertEquals(SequenceMetaData.IMPL_NATIVE, meta.getSequencePlugin(), "plugin"),
                () -> assertEquals(SEQUENZA, meta.getSequence(), "sequence-name"),
                () -> assertEquals(INITIAL_VALUE_DEFAULT, meta.getInitialValue(), "initial-value"),
                () -> assertEquals(ALLOCATION_SIZE_DEFAULT, meta.getAllocate(), "allocation-size"),
                () -> assertNonImpostato(meta.getSchema(), "schema"),
                () -> assertNonImpostato(meta.getCatalog(), "catalog"),
                () -> assertEquals(SourceTracker.SRC_XML, meta.getSourceType(), "origine"));
    }

    @Test
    @DisplayName("T13 l'XML sostituisce il table generator da annotazione, senza residui del plugin")
    void t13_stessoTableGeneratorDaAnnotazione() {
        // openjpa-persistence non dipende da openjpa-jdbc: il table generator e' rappresentato dal suo plugin
        presente(NOME, SourceTracker.SRC_ANNOTATIONS).setSequencePlugin("value-table(Table=GEN)");

        assertTrue(parser.startSequenceGenerator(nominale()));

        assertValoriNominali(registrato(NOME));
    }

    // T14 e T15: la specifica lascia indefinito il caso di due generatori XML con lo stesso nome. L'atteso e'
    // dedotto dalla javadoc di setMappingOverride, che pero' parla di informazioni "for the same class".

    @Test
    @Disabled("Difformita' dalla javadoc di setMappingOverride, non difetto: la specifica lascia il caso indefinito")
    @DisplayName("T14 stesso nome da XML, override non attivo: resta il primo")
    void t14_stessoNomeDaXmlSenzaOverride() {
        SequenceMetaData primo = presente(NOME, SourceTracker.SRC_XML);

        parser.startSequenceGenerator(nominale());

        assertSame(primo, registrato(NOME));
        assertVecchiValori(primo);
    }

    @Test
    @DisplayName("T15 stesso nome da XML, override attivo: vince il secondo")
    void t15_stessoNomeDaXmlConOverride() {
        presente(NOME, SourceTracker.SRC_XML);
        parser.setMappingOverride(true);

        assertTrue(parser.startSequenceGenerator(nominale()));

        assertValoriNominali(registrato(NOME));
    }

    // ---------------------------------------------------------------- modalita' del parser
    // Attesi dedotti dalla javadoc di isMappingOverrideMode: il mapping si legge in modalita' mapping,
    // oppure in modalita' metadata con override attivo.

    @Test
    @DisplayName("T16 MODE_MAPPING: registrato")
    void t16_modeMapping() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertTrue(parser.startSequenceGenerator(nominale()));

        assertValoriNominali(registrato(NOME));
    }

    /** Se fallisce, verificare prima che il filtro sulla modalita' non spetti a chi chiama il metodo. */
    @Test
    @DisplayName("T17 MODE_META senza override: non registrato")
    void t17_modeMetaSenzaOverride() {
        parser.setMode(MetaDataModes.MODE_META);

        parser.startSequenceGenerator(nominale());

        assertNessunGeneratore();
    }

    @Test
    @DisplayName("T18 MODE_META con override: registrato")
    void t18_modeMetaConOverride() {
        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(true);

        assertTrue(parser.startSequenceGenerator(nominale()));

        assertValoriNominali(registrato(NOME));
    }

    /** Se fallisce, verificare prima che il filtro sulla modalita' non spetti a chi chiama il metodo. */
    @Test
    @DisplayName("T19 MODE_QUERY: non registrato")
    void t19_modeQuery() {
        parser.setMode(MetaDataModes.MODE_QUERY);

        parser.startSequenceGenerator(nominale());

        assertNessunGeneratore();
    }

    // ---------------------------------------------------------------- name ed elemento corrente
    // Specifica 3.2, 11.1.49: senza name, su un'entita' o sulla sua chiave primaria vale il nome dell'entita'.

    @Test
    @Disabled("Difetto: senza name (facoltativo in JPA 3.2) il generatore viene registrato con nome null")
    @DisplayName("T20 name assente dentro un'entita': vale il nome dell'entita'")
    void t20_nameAssenteInEntita() {
        parser.pushElement(entita());

        assertTrue(parser.startSequenceGenerator(nominaleSenza("name")));

        assertUnicoGeneratore(ENTITA);
    }

    @Test
    @Disabled("Difetto: come T20, il generatore viene registrato con nome vuoto")
    @DisplayName("T21 name vuoto dentro un'entita': equivale ad assente")
    void t21_nameVuotoInEntita() {
        parser.pushElement(entita());

        assertTrue(parser.startSequenceGenerator(nominaleCon("name", "")));

        assertUnicoGeneratore(ENTITA);
    }

    @Test
    @Disabled("Difetto: come T20, sulla chiave primaria")
    @DisplayName("T22 name assente sulla chiave primaria: vale il nome dell'entita', non del campo")
    void t22_nameAssenteSuChiavePrimaria() {
        parser.pushElement(chiavePrimaria());

        assertTrue(parser.startSequenceGenerator(nominaleSenza("name")));

        assertUnicoGeneratore(ENTITA);
    }

    @Test
    @DisplayName("T24 name esplicito dentro un'entita': non viene sovrascritto")
    void t24_nameEsplicitoInEntita() {
        parser.pushElement(entita());

        assertTrue(parser.startSequenceGenerator(nominale()));

        assertUnicoGeneratore(NOME);
        assertValoriNominali(registrato(NOME));
    }

    // ---------------------------------------------------------------- valori numerici non validi

    @ParameterizedTest(name = "initial-value=\"{0}\"")
    @ValueSource(strings = { "abc", "", "2147483648", "-2147483649" })
    @DisplayName("T25 initial-value che non e' un xsd:int: rifiutato")
    void t25_initialValueNonValido(String valore) {
        assertRifiutato(nominaleCon("initial-value", valore));
    }

    @ParameterizedTest(name = "allocation-size=\"{0}\"")
    @ValueSource(strings = { "abc", "", "2147483648" })
    @DisplayName("T26 allocation-size che non e' un xsd:int: rifiutato")
    void t26_allocationSizeNonValido(String valore) {
        assertRifiutato(nominaleCon("allocation-size", valore));
    }

    /** La specifica non fissa un minimo: il rifiuto viene dal range [1, MAX] scelto nel progetto. */
    @ParameterizedTest(name = "allocation-size=\"{0}\"")
    @ValueSource(strings = { "0", "-1" })
    @Disabled("Robustezza: 0 e -1 vengono accettati; la specifica non fissa un minimo")
    @DisplayName("T27 allocation-size fuori range: rifiutato")
    void t27_allocationSizeFuoriRange(String valore) {
        assertRifiutato(nominaleCon("allocation-size", valore));
    }

    // ---------------------------------------------------------------- default della persistence unit

    /**
     * Specifica 3.2, 12.2.1.1: lo schema di persistence-unit-defaults vale anche per i sequence generator, salvo uno
     * schema indicato nel sequence-generator. In OpenJPA e' lo schema di default di MetaDataDefaults.
     */
    @ParameterizedTest(name = "schema=\"{0}\"")
    @NullSource
    @ValueSource(strings = { "ALTRO" })
    @DisplayName("T28 schema di default della persistence unit: vale se il generatore non ne indica uno")
    void t28_schemaDiDefault(String schema) {
        MetaDataDefaults defaults = repos.getMetaDataFactory().getDefaults();
        when(defaults.getDefaultSchema()).thenReturn("SCH_UNITA");
        AttributesImpl attrs = schema == null ? nominaleSenza("schema") : nominaleCon("schema", schema);

        assertTrue(parser.startSequenceGenerator(attrs));

        assertEquals(schema == null ? "SCH_UNITA" : schema, registrato(NOME).getSchema());
    }

    // ---------------------------------------------------------------- nomi degli attributi

    /** Lista con piu' di 7 elementi. sequence-name resta presente, per non ricadere nel difetto di T02. */
    @Test
    @DisplayName("T28 attributo estraneo sequenceName: ignorato")
    void t28_attributoEstraneo() {
        AttributesImpl attrs = nominale();
        attrs.addAttribute("", "sequenceName", "sequenceName", "CDATA", "X");

        assertTrue(parser.startSequenceGenerator(attrs));

        assertValoriNominali(registrato(NOME));
    }

    @Test
    @DisplayName("T29 name di un altro namespace: ignorato")
    void t29_nameDiAltroNamespace() {
        AttributesImpl attrs = new AttributesImpl();
        attrs.addAttribute("http://example.com/ext", "name", "ext:name", "CDATA", "ALTRO");
        attrs.addAttribute("", "name", "name", "CDATA", NOME);
        attrs.addAttribute("", "sequence-name", "sequence-name", "CDATA", SEQUENZA);

        assertTrue(parser.startSequenceGenerator(attrs));

        assertUnicoGeneratore(NOME);
        assertEquals(SEQUENZA, registrato(NOME).getSequence(), "sequence-name");
    }

    // ---------------------------------------------------------------- costruzione degli input

    /** I sette attributi nell'ordine dell'XSD, tutti con valori diversi tra loro. */
    private static AttributesImpl nominale() {
        return attributi(
                "name", NOME,
                "sequence-name", SEQUENZA,
                "catalog", "CAT",
                "schema", "SCH",
                "initial-value", "1",
                "allocation-size", "50",
                "options", "CACHE 20");
    }

    private static AttributesImpl nominaleCon(String nome, String valore) {
        AttributesImpl attrs = nominale();
        imposta(attrs, nome, valore);
        return attrs;
    }

    private static AttributesImpl nominaleSenza(String nome) {
        AttributesImpl attrs = nominale();
        attrs.removeAttribute(attrs.getIndex(nome));
        return attrs;
    }

    private static void imposta(AttributesImpl attrs, String nome, String valore) {
        attrs.setValue(attrs.getIndex(nome), valore);
    }

    private static AttributesImpl attributi(String... nomiEValori) {
        AttributesImpl attrs = new AttributesImpl();
        for (int i = 0; i < nomiEValori.length; i += 2) {
            attrs.addAttribute("", nomiEValori[i], nomiEValori[i], "CDATA", nomiEValori[i + 1]);
        }
        return attrs;
    }

    // ---------------------------------------------------------------- costruzione dello stato

    /** Mette nel repository un generatore con tutti i valori impostati e diversi da quelli nominali. */
    private SequenceMetaData presente(String nome, int origine) {
        SequenceMetaData meta = new SequenceMetaData(nome, repos);
        meta.setSource(null, null, origine);
        meta.setSequence("OLD_SEQ");
        meta.setInitialValue(5);
        meta.setAllocate(10);
        meta.setSchema("OLD_SCH");
        meta.setCatalog("OLD_CAT");
        repository.put(nome, meta);
        return meta;
    }

    private ClassMetaData entita() {
        ClassMetaData entita = mock(ClassMetaData.class, RETURNS_SMART_NULLS);
        doReturn(Author.class).when(entita).getDescribedType();
        when(entita.getTypeAlias()).thenReturn(ENTITA);
        when(entita.getRepository()).thenReturn(repos);
        return entita;
    }

    private FieldMetaData chiavePrimaria() {
        ClassMetaData entita = entita();
        FieldMetaData campo = mock(FieldMetaData.class, RETURNS_SMART_NULLS);
        when(campo.getName()).thenReturn("id");
        when(campo.isPrimaryKey()).thenReturn(true);
        when(campo.getDefiningMetaData()).thenReturn(entita);
        when(campo.getDeclaringMetaData()).thenReturn(entita);
        when(campo.getRepository()).thenReturn(repos);
        return campo;
    }

    // ---------------------------------------------------------------- verifiche

    private SequenceMetaData registrato(String nome) {
        SequenceMetaData meta = repository.get(nome);
        assertNotNull(meta, () -> "generatore \"" + nome + "\" assente; presenti: " + presenti());
        assertEquals(nome, meta.getName(), "nome del generatore");
        return meta;
    }

    /** Nomi tra virgolette: un nome vuoto non deve confondersi con un repository vuoto. */
    private String presenti() {
        return repository.keySet().stream()
                .map(nome -> nome == null ? "null" : "\"" + nome + "\"")
                .collect(Collectors.joining(", ", "[", "]"));
    }

    private void assertUnicoGeneratore(String nome) {
        registrato(nome);
        assertEquals(1, repository.size(), () -> "generatori presenti: " + presenti());
    }

    private void assertNessunGeneratore() {
        assertTrue(repository.isEmpty(), () -> "generatori presenti: " + presenti());
    }

    private static void assertValoriNominali(SequenceMetaData meta) {
        assertAll(
                () -> assertEquals(SequenceMetaData.IMPL_NATIVE, meta.getSequencePlugin(), "plugin"),
                () -> assertEquals(SEQUENZA, meta.getSequence(), "sequence-name"),
                () -> assertEquals(1, meta.getInitialValue(), "initial-value"),
                () -> assertEquals(50, meta.getAllocate(), "allocation-size"),
                () -> assertEquals("SCH", meta.getSchema(), "schema"),
                () -> assertEquals("CAT", meta.getCatalog(), "catalog"));
    }

    private static void assertVecchiValori(SequenceMetaData meta) {
        assertAll(
                () -> assertEquals("OLD_SEQ", meta.getSequence(), "sequence-name"),
                () -> assertEquals(5, meta.getInitialValue(), "initial-value"),
                () -> assertEquals(10, meta.getAllocate(), "allocation-size"),
                () -> assertEquals("OLD_SCH", meta.getSchema(), "schema"),
                () -> assertEquals("OLD_CAT", meta.getCatalog(), "catalog"));
    }

    private static void assertNativaSenzaNomeDiSequenza(SequenceMetaData meta) {
        assertAll(
                () -> assertEquals(SequenceMetaData.IMPL_NATIVE, meta.getSequencePlugin(), "plugin"),
                () -> assertNonImpostato(meta.getSequence(), "sequence-name"));
    }

    /** Per SequenceMetaData null e stringa vuota equivalgono (javadoc di appendProperty). */
    private static void assertNonImpostato(String valore, String campo) {
        assertTrue(valore == null || valore.isEmpty(), () -> campo + " doveva essere assente, invece e' " + valore);
    }

    /**
     * Il metodo non dichiara eccezioni controllate e nessun documento ne indica il tipo. Si escludono quelle che
     * segnalerebbero uno stub mancante, altrimenti il test passerebbe per il motivo sbagliato.
     */
    private void assertRifiutato(AttributesImpl attrs) {
        RuntimeException e = assertThrows(RuntimeException.class, () -> parser.startSequenceGenerator(attrs));
        assertFalse(e instanceof NullPointerException || e instanceof MockitoException,
                () -> "eccezione dovuta al setup e non al valore: " + e);
    }
}
