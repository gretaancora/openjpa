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

import static org.apache.openjpa.persistence.AmbienteParser.assertDovutaAlValore;
import static org.apache.openjpa.persistence.AmbienteParser.assertRifiutato;
import static org.apache.openjpa.persistence.AmbienteParser.assertRifiutatoCon;
import static org.apache.openjpa.persistence.AmbienteParser.assertRifiutatoDallaValidazione;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;

import java.util.function.Supplier;
import java.util.stream.Stream;

import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Cacheable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import org.apache.openjpa.lib.meta.SourceTracker;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.persistence.AmbienteParser.Livello;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;

/**
 * Test di integrazione bottom-up di {@link XMLPersistenceMetaDataParser#startClass}.
 *
 * <p>Ripete, a ogni livello di {@link AmbienteParser.Livello}, i casi che nei test di unita' sono falliti, con gli
 * stessi numeri e gli stessi attesi, piu' i casi di controllo che servono a leggerli: T01 per l'ambiente, T16, T17
 * e T18 per le annotazioni. Ai livelli CONFIGURAZIONE e REPOSITORY il parser delle annotazioni e' lo stub dei test
 * di unita'; dal livello ANNOTAZIONI legge le annotazioni vere di {@link Annotata}.</p>
 *
 * <p>Le classi sono annidate, quindi il nome di default dell'entita' potrebbe contenere il nome della classe
 * esterna: dove il test di unita' controllava il nome di default, qui si controlla che non sia rimasto quello
 * dell'XML o dell'annotazione.</p>
 *
 * <p>Un caso che passa solo ad alcuni livelli e' diviso in due metodi con lo stesso numero: uno per i livelli in cui
 * passa e uno, disabilitato con il motivo, per gli altri. Quando a passare e' solo il livello DOCUMENTO, quel metodo
 * controlla anche che il rifiuto venga dalla validazione con orm_3_2.xsd. In quei casi un terzo metodo legge lo
 * stesso documento con la validazione disattivata, per vedere che cosa resta senza lo schema.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class XMLPersistenceMetaDataParserStartClassIntegrationTest {

    private static final String ENTITY = "entity";
    private static final String EMBEDDABLE = "embeddable";

    private static final String NOME_XML = "Autore";
    private static final String NOME_ANNOTAZIONE = "DaAnnotazione";
    private static final String NOME_PRIMA = "Prima";

    private static final String VALORE_FUORI_XSD =
            "Robustezza, ai livelli guidati: valore fuori dall'XSD accettato; con il documento lo ferma la validazione";
    private static final String VALORE_FUORI_XSD_NON_VALIDATO =
            "Robustezza, anche in un documento non validato: valore fuori dall'XSD accettato";

    /** Classe senza annotazioni, con un costruttore senza argomenti e una proprieta' JavaBean. */
    public static class Author {
        private Long id;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }
    }

    /** Annotazioni con valori tutti diversi da quelli nominali dell'XML, come lo stub dei test di unita'. */
    @Entity(name = NOME_ANNOTAZIONE)
    @Access(AccessType.PROPERTY)
    @Cacheable(false)
    public static class Annotata {
        private Long id;

        @Id
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }
    }

    /** Ammessa come entita' da JPA 3.2. */
    public static class AnnidataStatica {
        private Long id;
    }

    /** Non ammessa come entita' (specifica 3.2, 2.1): e' annidata ma non statica. */
    public class AnnidataNonStatica {
        private Long id;
    }

    // ---------------------------------------------------------------- controlli

    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @DisplayName("T01 controllo: nominale, ogni attributo finisce nel proprio campo")
    void t01_nominale(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);

        assertTrue(esegui(ambiente, ENTITY, nominale(Author.class)), "startClass");

        ClassMetaData meta = registrata(ambiente, Author.class);
        assertAll(
                () -> assertValoriNominali(meta),
                () -> assertFalse(meta.isEmbeddable(), "embeddable"),
                () -> assertEquals(SourceTracker.SRC_XML, meta.getSourceType(), "origine"));
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @DisplayName("T16 controllo: annotazioni lette e XML completo, vincono name e cacheable dell'XML")
    void t16_xmlCompletoSuAnnotazioni(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);
        annotazioni(ambiente);

        assertTrue(esegui(ambiente, ENTITY, nominale(Annotata.class)), "startClass");

        assertNominaliTranneAccess(registrata(ambiente, Annotata.class));
    }

    /** Mostra che a ogni livello le annotazioni vengono lette davvero. */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @DisplayName("T17 controllo: annotazioni lette e XML con solo class, restano i valori delle annotazioni")
    void t17_xmlParzialeSuAnnotazioni(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);
        annotazioni(ambiente);

        assertTrue(esegui(ambiente, ENTITY, attributi("class", Annotata.class.getName())), "startClass");

        assertValoriPrecedenti(registrata(ambiente, Annotata.class), NOME_ANNOTAZIONE);
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "CONFIGURAZIONE")
    @DisplayName("T18 controllo: metadata-complete=true, le annotazioni vengono ignorate")
    void t18_metadataCompleteIgnoraLeAnnotazioni(Livello livello) throws Exception {
        verificaMetadataCompleteTrue(livello);
    }

    /**
     * Come T18 dal livello REPOSITORY. Specifica 3.2, 12.2.3.1: con metadata-complete=true le annotazioni della
     * classe vengono ignorate. Il repository reale aggiunge la classe "populate it with default information"
     * (javadoc di addMetaData) e, se l'accesso e' sconosciuto, PersistenceMetaDataDefaults lo determina leggendo
     * anche @Access: nei test di unita' il repository finto non lo faceva.
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "CONFIGURAZIONE", mode = EnumSource.Mode.EXCLUDE)
    @Disabled("Difetto D14, dal livello REPOSITORY: con metadata-complete=true l'accesso e' quello di "
            + "@Access(PROPERTY), letto da PersistenceMetaDataDefaults quando il repository reale aggiunge la classe")
    @DisplayName("T18 (D14) metadata-complete=true con repository e default reali: le annotazioni vengono ignorate")
    void t18_metadataCompleteConRepositoryReale(Livello livello) throws Exception {
        verificaMetadataCompleteTrue(livello);
    }

    private static void verificaMetadataCompleteTrue(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);
        annotazioni(ambiente);

        assertTrue(esegui(ambiente, ENTITY, attributi("class", Annotata.class.getName(), "metadata-complete", "true")),
                "startClass");

        assertAnnotazioniIgnorate(registrata(ambiente, Annotata.class));
    }

    // ---------------------------------------------------------------- difetti

    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Difetto D3, a tutti i livelli: con cacheable=\"1\" la cache risulta disattivata; l'XSD accetta "
            + "il valore")
    @DisplayName("T07b (D3) cacheable=1 equivale a true")
    void t07b_cacheableUno(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);

        assertTrue(esegui(ambiente, ENTITY, nominaleCon(Author.class, "cacheable", "1")), "startClass");

        assertEquals(Boolean.TRUE, registrata(ambiente, Author.class).getCacheEnabled(), "cacheable");
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Difetto D3, a tutti i livelli: con metadata-complete=\"1\" nome e cacheable vengono dalle annotazioni; "
            + "l'XSD accetta il valore")
    @DisplayName("T18b (D3) metadata-complete=1 equivale a true")
    void t18b_metadataCompleteUno(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);
        annotazioni(ambiente);

        assertTrue(esegui(ambiente, ENTITY, attributi("class", Annotata.class.getName(), "metadata-complete", "1")),
                "startClass");

        assertAnnotazioniIgnorate(registrata(ambiente, Annotata.class));
    }

    /** Specifica 3.2, 12.2.3.2: access in XML prevale su quello definito dalle annotazioni. */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Difetto D4, a tutti i livelli: anche con il parser delle annotazioni reale l'access=FIELD dell'XML "
            + "viene sostituito da @Access(PROPERTY), mentre name e cacheable dell'XML prevalgono (T16)")
    @DisplayName("T16b (D4) annotazione @Access(PROPERTY) e access=FIELD in XML: vince FIELD")
    void t16b_accessXmlSuAnnotazione(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);
        annotazioni(ambiente);

        assertTrue(esegui(ambiente, ENTITY, nominale(Annotata.class)), "startClass");

        assertTrue(AccessCode.isField(registrata(ambiente, Annotata.class).getAccessType()), "access");
    }

    /** orm_3_2.xsd: class e' obbligatorio. */
    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO", mode = EnumSource.Mode.EXCLUDE)
    @Disabled("Difetto D6, ai livelli guidati: NullPointerException; con il documento l'XSD rifiuta class assente")
    @DisplayName("T11b (D6) class assente: SAXException")
    void t11b_classAssente(Livello livello) {
        AmbienteParser ambiente = new AmbienteParser(livello);

        assertRifiutatoCon(SAXException.class, () -> esegui(ambiente, ENTITY, nominaleSenza(Author.class, "class")));
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO")
    @DisplayName("T11b (D6) class assente in un documento: lo rifiuta la validazione")
    void t11b_classAssenteNelDocumento(Livello livello) {
        AmbienteParser ambiente = new AmbienteParser(livello);

        assertRifiutatoDallaValidazione(() -> esegui(ambiente, ENTITY, nominaleSenza(Author.class, "class")));
    }

    @Test
    @Disabled("Difetto D6, anche in un documento non validato: NullPointerException, avvolta dall'errore di "
            + "lettura del documento")
    @DisplayName("T11b (D6) class assente in un documento non validato: SAXException")
    void t11b_classAssenteNelDocumentoNonValidato() {
        AmbienteParser ambiente = documentoNonValidato();

        assertRifiutatoCon(SAXException.class, () -> esegui(ambiente, ENTITY, nominaleSenza(Author.class, "class")));
    }

    // ---------------------------------------------------------------- difformita'

    /**
     * Javadoc di setMappingOverride: con l'override attivo prevale la lettura successiva. Al livello DOCUMENTO la
     * prima versione viene da un primo orm.xml, la seconda da un altro letto con l'override attivo.
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Difformita' dalla javadoc di setMappingOverride, a tutti i livelli: resta la prima classe, con "
            + "l'avviso \"Found duplicate metadata ... Ignoring\"")
    @DisplayName("T24 classe gia' presente da XML, override attivo: vince la seconda")
    void t24_giaPresenteDaXmlConOverride(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);
        if (ambiente.guidato()) {
            ClassMetaData prima = ambiente.repository().addMetaData(Author.class, AccessCode.PROPERTY);
            prima.setSource(null, SourceTracker.SRC_XML, null);
            prima.setTypeAlias(NOME_PRIMA);
            prima.setCacheEnabled(false);
            prima.setEmbeddedOnly(false);
        } else {
            ambiente.leggi("primo-orm.xml", AmbienteParser.elemento(ENTITY, attributi(
                    "name", NOME_PRIMA,
                    "class", Author.class.getName(),
                    "access", "PROPERTY",
                    "cacheable", "false"), null));
        }
        ambiente.parser().setMappingOverride(true);

        assertTrue(esegui(ambiente, ENTITY, nominale(Author.class)), "startClass");

        assertValoriNominali(registrata(ambiente, Author.class));
    }

    // ---------------------------------------------------------------- robustezza

    /** L'XSD ammette name e cacheable solo per entity: vanno bene sia il rifiuto sia l'assenza di effetti. */
    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO", mode = EnumSource.Mode.EXCLUDE)
    @Disabled("Robustezza, ai livelli guidati: attributi fuori dall'XSD applicati; con il documento li ferma la "
            + "validazione")
    @DisplayName("T06 name e cacheable su embeddable: nessun effetto oppure rifiuto")
    void t06_attributiNonAmmessiPerEmbeddable(Livello livello) {
        verificaEmbeddableConNameECacheable(new AmbienteParser(livello));
    }

    @Test
    @Disabled("Robustezza, anche in un documento non validato: name e cacheable applicati all'embeddable")
    @DisplayName("T06 name e cacheable su embeddable in un documento non validato: nessun effetto oppure rifiuto")
    void t06_attributiNonAmmessiPerEmbeddableNelDocumentoNonValidato() {
        verificaEmbeddableConNameECacheable(documentoNonValidato());
    }

    private static void verificaEmbeddableConNameECacheable(AmbienteParser ambiente) {
        try {
            esegui(ambiente, EMBEDDABLE, embeddableConNameECacheable());
        } catch (Exception e) {
            assertDovutaAlValore(e);
            return;
        }

        ClassMetaData meta = registrata(ambiente, Author.class);
        assertAll(
                () -> assertNotEquals(NOME_XML, meta.getTypeAlias(), "name"),
                () -> assertNull(meta.getCacheEnabled(), "cacheable"));
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO")
    @DisplayName("T06 name e cacheable su embeddable in un documento: lo rifiuta la validazione")
    void t06_attributiNonAmmessiPerEmbeddableNelDocumento(Livello livello) {
        AmbienteParser ambiente = new AmbienteParser(livello);

        assertRifiutatoDallaValidazione(() -> esegui(ambiente, EMBEDDABLE, embeddableConNameECacheable()));
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO", mode = EnumSource.Mode.EXCLUDE)
    @Disabled(VALORE_FUORI_XSD)
    @DisplayName("T08 cacheable che non e' un xsd:boolean (\"\", \"yes\"): rifiutato")
    void t08_cacheableNonValido(Livello livello) {
        assertRifiutatoPerOgniValore(() -> new AmbienteParser(livello), "cacheable", "", "yes");
    }

    @Test
    @Disabled(VALORE_FUORI_XSD_NON_VALIDATO)
    @DisplayName("T08 cacheable che non e' un xsd:boolean (\"\", \"yes\") in un documento non validato: rifiutato")
    void t08_cacheableNonValidoNelDocumentoNonValidato() {
        assertRifiutatoPerOgniValore(XMLPersistenceMetaDataParserStartClassIntegrationTest::documentoNonValidato,
                "cacheable", "", "yes");
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO")
    @DisplayName("T08 cacheable che non e' un xsd:boolean (\"\", \"yes\") in un documento: lo rifiuta la validazione")
    void t08_cacheableNonValidoNelDocumento(Livello livello) {
        assertRifiutatoDallaValidazionePerOgniValore(livello, "cacheable", "", "yes");
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO", mode = EnumSource.Mode.EXCLUDE)
    @Disabled(VALORE_FUORI_XSD)
    @DisplayName("T09 metadata-complete che non e' un xsd:boolean (\"\", \"yes\"): rifiutato")
    void t09_metadataCompleteNonValido(Livello livello) {
        assertRifiutatoPerOgniValore(() -> new AmbienteParser(livello), "metadata-complete", "", "yes");
    }

    @Test
    @Disabled(VALORE_FUORI_XSD_NON_VALIDATO)
    @DisplayName("T09 metadata-complete non xsd:boolean (\"\", \"yes\") in un documento non validato: rifiutato")
    void t09_metadataCompleteNonValidoNelDocumentoNonValidato() {
        assertRifiutatoPerOgniValore(XMLPersistenceMetaDataParserStartClassIntegrationTest::documentoNonValidato,
                "metadata-complete", "", "yes");
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO")
    @DisplayName("T09 metadata-complete non xsd:boolean (\"\", \"yes\") in un documento: lo rifiuta la validazione")
    void t09_metadataCompleteNonValidoNelDocumento(Livello livello) {
        assertRifiutatoDallaValidazionePerOgniValore(livello, "metadata-complete", "", "yes");
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO", mode = EnumSource.Mode.EXCLUDE)
    @Disabled(VALORE_FUORI_XSD)
    @DisplayName("T10 access diverso da PROPERTY e FIELD (\"\", \"field\"): rifiutato")
    void t10_accessNonValido(Livello livello) {
        assertRifiutatoPerOgniValore(() -> new AmbienteParser(livello), "access", "", "field");
    }

    @Test
    @Disabled(VALORE_FUORI_XSD_NON_VALIDATO)
    @DisplayName("T10 access diverso da PROPERTY e FIELD (\"\", \"field\") in un documento non validato: rifiutato")
    void t10_accessNonValidoNelDocumentoNonValidato() {
        assertRifiutatoPerOgniValore(XMLPersistenceMetaDataParserStartClassIntegrationTest::documentoNonValidato,
                "access", "", "field");
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO")
    @DisplayName("T10 access diverso da PROPERTY e FIELD (\"\", \"field\") in un documento: lo rifiuta la validazione")
    void t10_accessNonValidoNelDocumento(Livello livello) {
        assertRifiutatoDallaValidazionePerOgniValore(livello, "access", "", "field");
    }

    /** Specifica 3.2, 2.1. */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Vietata dalla specifica ma accettata a tutti i livelli: l'XSD non puo' esprimere il vincolo")
    @DisplayName("T15 classe annidata non statica: rifiutata")
    void t15_classeAnnidataNonStatica(Livello livello) {
        AmbienteParser ambiente = new AmbienteParser(livello);

        assertRifiutato(() -> esegui(ambiente, ENTITY, nominale(AnnidataNonStatica.class)));
    }

    /**
     * Come T15, ma dopo la lettura il repository risolve i metadati, come prima dell'uso: se il rifiuto arriva qui, il
     * controllo spetta a una fase successiva e non a startClass. Il controllo iniziale fa la stessa cosa con una
     * classe annidata statica, che deve andare a buon fine: se fallisce, il problema e' dell'ambiente.
     */
    @Test
    @Disabled("Vietata dalla specifica ma accettata anche dalla risoluzione dei metadati: nessun modulo la rifiuta")
    @DisplayName("T15b come T15 al livello DOCUMENTO, con la risoluzione dei metadati: rifiutata")
    void t15b_classeAnnidataNonStaticaRisolta() throws Exception {
        AmbienteParser controllo = new AmbienteParser(Livello.DOCUMENTO);
        leggiERisolvi(controllo, AnnidataStatica.class);

        AmbienteParser ambiente = new AmbienteParser(Livello.DOCUMENTO);
        assertRifiutato(() -> leggiERisolvi(ambiente, AnnidataNonStatica.class));
    }

    // ---------------------------------------------------------------- esecuzione

    /**
     * Ai livelli guidati chiama il metodo e ne restituisce il risultato; al livello DOCUMENTO legge un orm.xml che
     * contiene l'elemento e restituisce true se la lettura termina senza errori.
     */
    private static boolean esegui(AmbienteParser ambiente, String elem, AttributesImpl attrs) throws Exception {
        if (ambiente.guidato()) {
            return ambiente.parser().startClass(elem, attrs);
        }
        ambiente.leggi("orm.xml", AmbienteParser.elemento(elem, attrs, null));
        return true;
    }

    /** Livello DOCUMENTO con la validazione disattivata: resta solo il controllo del parser. */
    private static AmbienteParser documentoNonValidato() {
        AmbienteParser ambiente = new AmbienteParser(Livello.DOCUMENTO);
        ambiente.senzaValidazione();
        return ambiente;
    }

    /** Entita' con il solo id, letta e poi risolta dal repository. */
    private static void leggiERisolvi(AmbienteParser ambiente, Class<?> tipo) throws Exception {
        ambiente.leggi("orm.xml", AmbienteParser.elemento(ENTITY,
                attributi("class", tipo.getName(), "access", "FIELD"), "<attributes><id name=\"id\"/></attributes>"));
        assertNotNull(ambiente.repository().getMetaData(tipo, ambiente.loader(), true), "metadati risolti");
    }

    /** name e cacheable, che l'XSD non ammette per embeddable. */
    private static AttributesImpl embeddableConNameECacheable() {
        return attributi(
                "name", NOME_XML,
                "class", Author.class.getName(),
                "access", "FIELD",
                "cacheable", "true");
    }

    private static void assertRifiutatoDallaValidazionePerOgniValore(Livello livello, String attributo,
                                                                     String... valori) {
        assertAll(Stream.of(valori).map(valore -> (Executable) () -> {
            AmbienteParser ambiente = new AmbienteParser(livello);
            assertRifiutatoDallaValidazione(
                    () -> esegui(ambiente, ENTITY, nominaleCon(Author.class, attributo, valore)));
        }));
    }

    /** Un ambiente nuovo per ogni valore, cosi' un valore non influenza il successivo. */
    private static void assertRifiutatoPerOgniValore(Supplier<AmbienteParser> ambienti, String attributo,
                                                     String... valori) {
        assertAll(Stream.of(valori).map(valore -> (Executable) () -> {
            AmbienteParser ambiente = ambienti.get();
            assertRifiutato(() -> esegui(ambiente, ENTITY, nominaleCon(Author.class, attributo, valore)));
        }));
    }

    /**
     * Ai livelli in cui il parser delle annotazioni e' uno stub, gli fa compilare la classe come nei test di unita':
     * annotazioni con valori tutti diversi da quelli nominali e, se la classe e' gia' nel repository, metadati
     * aggiornati invece che sostituiti. Dal livello ANNOTAZIONI non serve: le annotazioni sono quelle di Annotata.
     */
    private static void annotazioni(AmbienteParser ambiente) {
        if (ambiente.annotazioniReali()) {
            return;
        }
        doAnswer(i -> {
            Class<?> tipo = i.getArgument(0);
            ClassMetaData meta = ambiente.repository().getCachedMetaData(tipo);
            if (meta == null) {
                meta = ambiente.repository().addMetaData(tipo);
            }
            meta.setAccessType(AccessCode.EXPLICIT | AccessCode.PROPERTY);
            meta.setSource(null, SourceTracker.SRC_ANNOTATIONS, null);
            meta.setCacheEnabled(false);
            meta.setAbstract(false);
            meta.setEmbeddedOnly(false);
            meta.setTypeAlias(NOME_ANNOTAZIONE);
            return null;
        }).when(ambiente.annotazioni()).parse(any());
    }

    // ---------------------------------------------------------------- attributi

    /** I cinque attributi di entity, nell'ordine dell'XSD. */
    private static AttributesImpl nominale(Class<?> tipo) {
        return attributi(
                "name", NOME_XML,
                "class", tipo.getName(),
                "access", "FIELD",
                "cacheable", "true",
                "metadata-complete", "false");
    }

    private static AttributesImpl nominaleCon(Class<?> tipo, String nome, String valore) {
        AttributesImpl attrs = nominale(tipo);
        attrs.setValue(attrs.getIndex(nome), valore);
        return attrs;
    }

    private static AttributesImpl nominaleSenza(Class<?> tipo, String nome) {
        AttributesImpl attrs = nominale(tipo);
        attrs.removeAttribute(attrs.getIndex(nome));
        return attrs;
    }

    private static AttributesImpl attributi(String... nomiEValori) {
        AttributesImpl attrs = new AttributesImpl();
        for (int i = 0; i < nomiEValori.length; i += 2) {
            attrs.addAttribute("", nomiEValori[i], nomiEValori[i], "CDATA", nomiEValori[i + 1]);
        }
        return attrs;
    }

    // ---------------------------------------------------------------- verifiche

    private static ClassMetaData registrata(AmbienteParser ambiente, Class<?> tipo) {
        ClassMetaData meta = ambiente.repository().getCachedMetaData(tipo);
        assertNotNull(meta, () -> tipo.getName() + " assente dal repository");
        return meta;
    }

    private static void assertValoriNominali(ClassMetaData meta) {
        assertAll(
                () -> assertNominaliTranneAccess(meta),
                () -> assertTrue(AccessCode.isField(meta.getAccessType()),
                        () -> "access: " + AccessCode.toClassString(meta.getAccessType())));
    }

    private static void assertNominaliTranneAccess(ClassMetaData meta) {
        assertAll(
                () -> assertEquals(NOME_XML, meta.getTypeAlias(), "name"),
                () -> assertEquals(Boolean.TRUE, meta.getCacheEnabled(), "cacheable"),
                () -> assertFalse(meta.isAbstract(), "non e' una superclasse mappata"),
                () -> assertFalse(meta.isEmbeddedOnly(), "non e' solo incorporabile"));
    }

    private static void assertValoriPrecedenti(ClassMetaData meta, String nome) {
        assertAll(
                () -> assertEquals(nome, meta.getTypeAlias(), "name"),
                () -> assertTrue(AccessCode.isProperty(meta.getAccessType()),
                        () -> "access: " + AccessCode.toClassString(meta.getAccessType())),
                () -> assertEquals(Boolean.FALSE, meta.getCacheEnabled(), "cacheable"));
    }

    /** Nessun valore viene dalle annotazioni; l'accesso di default dipende dalla persistence unit. */
    private static void assertAnnotazioniIgnorate(ClassMetaData meta) {
        assertAll(
                () -> assertNotEquals(NOME_ANNOTAZIONE, meta.getTypeAlias(), "name"),
                () -> assertNull(meta.getCacheEnabled(), "cacheable"),
                () -> assertFalse(AccessCode.isProperty(meta.getAccessType()),
                        () -> "access: " + AccessCode.toClassString(meta.getAccessType())));
    }
}
 