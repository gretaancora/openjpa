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
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.RETURNS_SMART_NULLS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockingDetails;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.openjpa.conf.OpenJPAConfiguration;
import org.apache.openjpa.conf.OpenJPAConfigurationImpl;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.meta.SequenceMetaData;
import org.apache.openjpa.util.OpenJPAException;
import org.junit.jupiter.api.function.Executable;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.stubbing.Answer;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.LocatorImpl;

/**
 * Ambiente dei test di integrazione bottom-up di {@link XMLPersistenceMetaDataParser}.
 *
 * <p>I livelli sono cumulativi: ognuno sostituisce con il modulo reale uno degli stub usati nei test di unita'.
 * Lo stesso caso di test si esegue a ogni livello: il livello in cui il risultato cambia indica il modulo che lo
 * determina.</p>
 */
final class AmbienteParser {

    /** Livelli di integrazione, dal piu' interno al piu' esterno. */
    enum Livello {
        /**
         * Configurazione reale ({@link OpenJPAConfigurationImpl} con la specifica JPA). Repository, factory, default
         * e parser delle annotazioni restano gli stub dei test di unita'; i default sono reali se lo erano nei test di
         * unita' del metodo.
         */
        CONFIGURAZIONE,
        /**
         * In piu': repository, factory e default reali. Il parser delle annotazioni resta lo stub dei test di unita':
         * di base non trova nulla, e un test puo' fargli simulare le annotazioni come nei test di unita'.
         */
        REPOSITORY,
        /** In piu': parser delle annotazioni reale. */
        ANNOTAZIONI,
        /**
         * In piu': il parser e' creato dalla factory e configurato come fa la factory prima di leggere un orm.xml;
         * legge un documento vero, validato con orm_3_2.xsd. Il test non chiama piu' il metodo: lo raggiunge con
         * gli eventi SAX del documento.
         */
        DOCUMENTO
    }

    private final Livello livello;
    private final boolean defaultReali;
    private final ClassLoader loader = AmbienteParser.class.getClassLoader();
    private final OpenJPAConfigurationImpl conf;
    private final AnnotationPersistenceMetaDataParser annotazioni;
    private final MetaDataRepository repos;
    private final XMLPersistenceMetaDataParser parser;

    /** Cartella dei documenti del livello DOCUMENTO, creata alla prima lettura. */
    private Path cartella;

    /** Contenuto del repository finto, usato solo al livello CONFIGURAZIONE. */
    private final Map<Class<?>, ClassMetaData> classi = new LinkedHashMap<>();
    private final Map<String, SequenceMetaData> sequenze = new LinkedHashMap<>();

    /** Il costruttore di ClassMetaData e' protected: serve una sottoclasse per istanziarla. */
    private static final class MetaReale extends ClassMetaData {
        private static final long serialVersionUID = 1L;

        MetaReale(Class<?> tipo, MetaDataRepository repos) {
            super(tipo, repos);
        }
    }

    AmbienteParser(Livello livello) {
        this(livello, false);
    }

    /**
     * @param defaultReali al livello CONFIGURAZIONE usa {@link PersistenceMetaDataDefaults} reale invece di un
     * mock: serve ai metodi i cui test di unita' usavano gia' i default reali, cosi' quel livello non ha piu' stub
     * del test di unita'. Dal livello REPOSITORY i default sono comunque reali, perche' vengono dalla factory.
     */
    AmbienteParser(Livello livello, boolean defaultReali) {
        this.livello = livello;
        this.defaultReali = defaultReali;

        // come un'applicazione JPA: derivazioni di prodotto attive, specifica JPA; nessuna proprieta' globale
        conf = new OpenJPAConfigurationImpl(true, false);
        conf.setSpecification(PersistenceProductDerivation.SPEC_JPA);

        if (livello == Livello.CONFIGURAZIONE) {
            annotazioni = mock(AnnotationPersistenceMetaDataParser.class);
            repos = repositoryFinto();
        } else {
            repos = conf.newMetaDataRepositoryInstance();
            PersistenceMetaDataFactory factory = (PersistenceMetaDataFactory) repos.getMetaDataFactory();
            if (livello == Livello.REPOSITORY) {
                annotazioni = mock(AnnotationPersistenceMetaDataParser.class);
                factory.setAnnotationParser(annotazioni);
            } else {
                annotazioni = factory.getAnnotationParser();
            }
        }
        parser = livello == Livello.DOCUMENTO ? parserDellaFactory() : parserGuidato();
        ambienteImpostato();
    }

    Livello livello() {
        return livello;
    }

    /** Vero se il test chiama direttamente il metodo; falso al livello DOCUMENTO. */
    boolean guidato() {
        return livello != Livello.DOCUMENTO;
    }

    OpenJPAConfiguration configurazione() {
        return conf;
    }

    MetaDataRepository repository() {
        return repos;
    }

    /** Il parser delle annotazioni del livello: lo stub dei test di unita' oppure quello reale della factory. */
    AnnotationPersistenceMetaDataParser annotazioni() {
        return annotazioni;
    }

    /** Vero dal livello ANNOTAZIONI in su. */
    boolean annotazioniReali() {
        return livello == Livello.ANNOTAZIONI || livello == Livello.DOCUMENTO;
    }

    XMLPersistenceMetaDataParser parser() {
        return parser;
    }

    ClassLoader loader() {
        return loader;
    }

    /**
     * Solo al livello DOCUMENTO: scrive un orm.xml con il corpo indicato e lo legge con parse(URL), come fa
     * PersistenceMetaDataFactory. Il parser ridefinisce parse(URL) e parse(File), non parse(Reader): leggere da una
     * stringa salterebbe la scelta dello schema in base alla versione del documento.
     */
    void leggi(String nome, String corpo) throws IOException {
        assertEquals(Livello.DOCUMENTO, livello, "solo il livello DOCUMENTO legge documenti");
        if (cartella == null) {
            cartella = Files.createTempDirectory("orm-integrazione");
            cartella.toFile().deleteOnExit();
        }
        Path file = cartella.resolve(nome);
        Files.writeString(file, documento(corpo), StandardCharsets.UTF_8);
        file.toFile().deleteOnExit();
        parser.parse(file.toUri().toURL());
    }

    /**
     * Solo al livello DOCUMENTO: i documenti successivi vengono letti senza validarli con lo schema, tramite
     * setValidating di XMLMetaDataParser ("Whether this is a validating parser"), pubblico. La factory non lo fa:
     * serve a vedere che cosa resta quando la validazione non c'e', per esempio se il parser viene usato da solo.
     */
    void senzaValidazione() {
        assertEquals(Livello.DOCUMENTO, livello, "solo il livello DOCUMENTO legge documenti");
        parser.setValidating(false);
        assertFalse(parser.isValidating(), "validazione disattivata");
    }

    /** Documento orm.xml 3.2. Senza xsi:schemaLocation: lo schema lo fornisce il parser, senza andare in rete. */
    static String documento(String corpo) {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
                + "<entity-mappings xmlns=\"https://jakarta.ee/xml/ns/persistence/orm\" version=\"3.2\">\n"
                + corpo + "\n"
                + "</entity-mappings>\n";
    }

    /** Elemento XML con gli attributi indicati e il contenuto indicato (vuoto se null). */
    static String elemento(String nome, Attributes attrs, String contenuto) {
        StringBuilder xml = new StringBuilder("<").append(nome);
        for (int i = 0; i < attrs.getLength(); i++) {
            xml.append(' ').append(attrs.getQName(i)).append("=\"").append(escape(attrs.getValue(i))).append('"');
        }
        if (contenuto == null || contenuto.isEmpty()) {
            return xml.append("/>").toString();
        }
        return xml.append('>').append(contenuto).append("</").append(nome).append('>').toString();
    }

    // ---------------------------------------------------------------- rifiuto di un input non valido

    /** Eccezioni che segnalano un input non valido; nessun documento indica quale delle tre usare. */
    private static final List<Class<? extends Throwable>> SEGNALI =
            List.of(SAXException.class, OpenJPAException.class, IllegalArgumentException.class);

    /** L'azione rifiuta l'input: vedi {@link #assertDovutaAlValore(Throwable)}. */
    static void assertRifiutato(Executable azione) {
        assertDovutaAlValore(assertThrows(Exception.class, azione), SEGNALI);
    }

    /** Come {@link #assertRifiutato(Executable)}, quando il documento indica l'eccezione da usare. */
    static void assertRifiutatoCon(Class<? extends Throwable> segnale, Executable azione) {
        assertDovutaAlValore(assertThrows(Exception.class, azione), List.of(segnale));
    }

    static void assertDovutaAlValore(Throwable e) {
        assertDovutaAlValore(e, SEGNALI);
    }

    /**
     * Solo al livello DOCUMENTO: l'input viene rifiutato dalla validazione con orm_3_2.xsd, prima che il parser lo
     * elabori. Gli errori di validazione dello schema hanno un codice che inizia per "cvc-" (per esempio
     * cvc-complex-type.4, attributo obbligatorio mancante).
     */
    static void assertRifiutatoDallaValidazione(Executable azione) {
        Throwable e = assertThrows(Exception.class, azione);
        assertTrue(catena(e).stream().anyMatch(t -> String.valueOf(t.getMessage()).contains("cvc-")),
                () -> "il rifiuto non viene dalla validazione dello schema: " + e);
    }

    /**
     * Nella catena delle cause c'e' un'eccezione che segnala un input non valido, e la causa prima non e' un errore
     * di programmazione (NullPointerException, ClassCastException) ne' del setup (Mockito). Al livello DOCUMENTO
     * l'eccezione del metodo arriva avvolta da quelle della lettura: per questo si guarda tutta la catena.
     */
    private static void assertDovutaAlValore(Throwable e, List<Class<? extends Throwable>> segnali) {
        List<Throwable> catena = catena(e);
        Throwable radice = catena.get(catena.size() - 1);
        assertAll("eccezione " + e,
                () -> assertFalse(radice instanceof NullPointerException || radice instanceof ClassCastException
                        || radice instanceof MockitoException, () -> "causa prima che non dipende dal valore: " + radice),
                () -> assertTrue(catena.stream().anyMatch(t -> segnali.stream().anyMatch(s -> s.isInstance(t))),
                        () -> "nessuna eccezione della catena segnala un input non valido; attese: " + segnali));
    }

    /** L'eccezione seguita dalle sue cause, fino alla causa prima. */
    private static List<Throwable> catena(Throwable e) {
        List<Throwable> catena = new ArrayList<>();
        for (Throwable t = e; t != null && !catena.contains(t); t = t.getCause()) {
            catena.add(t);
        }
        return catena;
    }

    private static String escape(String valore) {
        return valore.replace("&", "&amp;").replace("<", "&lt;").replace("\"", "&quot;");
    }

    // ---------------------------------------------------------------- costruzione

    /** Il parser configurato dal test, come nei test di unita'. */
    private XMLPersistenceMetaDataParser parserGuidato() {
        XMLPersistenceMetaDataParser p = new XMLPersistenceMetaDataParser(conf);
        p.setRepository(repos);
        p.setClassLoader(loader);
        p.setEnvClassLoader(loader);
        p.setAnnotationParser(annotazioni);
        p.setMode(MetaDataModes.MODE_ALL);
        p.setMappingOverride(false);

        // il contratto SAX prevede che il locator arrivi prima di ogni altro evento
        LocatorImpl locator = new LocatorImpl();
        locator.setLineNumber(1);
        locator.setColumnNumber(1);
        p.setDocumentLocator(locator);
        return p;
    }

    /**
     * Il parser della factory, configurato come fa PersistenceMetaDataFactory prima di leggere un orm.xml: class
     * loader e modalita' metadata con mapping (la factory aggiunge il mapping se non e' in modalita' strict).
     */
    private XMLPersistenceMetaDataParser parserDellaFactory() {
        XMLPersistenceMetaDataParser p = ((PersistenceMetaDataFactory) repos.getMetaDataFactory()).getXMLParser();
        p.setClassLoader(loader);
        p.setEnvClassLoader(loader);
        p.setMode(MetaDataModes.MODE_META | MetaDataModes.MODE_MAPPING);
        return p;
    }

    /** Il repository dei test di unita': un mock che conserva lo stato in due mappe; usa la configurazione reale. */
    private MetaDataRepository repositoryFinto() {
        PersistenceMetaDataFactory factory = mock(PersistenceMetaDataFactory.class);
        when(factory.getDefaults())
                .thenReturn(defaultReali ? new PersistenceMetaDataDefaults() : mock(PersistenceMetaDataDefaults.class));
        when(factory.getAnnotationParser()).thenReturn(annotazioni);

        // i metodi new* creano soltanto oggetti (campi, array): si usano quelli veri
        Answer<Object> risposta = i -> i.getMethod().getName().startsWith("new") ? i.callRealMethod()
                : RETURNS_SMART_NULLS.answer(i);
        MetaDataRepository finto = mock(MetaDataRepository.class, risposta);
        when(finto.getConfiguration()).thenReturn(conf);
        when(finto.getLog()).thenReturn(conf.getLog(OpenJPAConfiguration.LOG_METADATA));
        when(finto.getMetaDataFactory()).thenReturn(factory);
        when(finto.getSourceMode()).thenReturn(MetaDataModes.MODE_ALL);
        when(finto.getPersistenceAware(any())).thenReturn(null);
        when(finto.getNonMappedInterface(any())).thenReturn(null);

        when(finto.addMetaData(any())).thenAnswer(i -> aggiungi(finto, i.getArgument(0), AccessCode.UNKNOWN));
        when(finto.addMetaData(any(), anyInt()))
                .thenAnswer(i -> aggiungi(finto, i.getArgument(0), i.getArgument(1, Integer.class)));
        when(finto.addMetaData(any(), anyInt(), anyBoolean()))
                .thenAnswer(i -> aggiungi(finto, i.getArgument(0), i.getArgument(1, Integer.class)));
        when(finto.getCachedMetaData(qualsiasiClasse())).thenAnswer(i -> classi.get(i.<Class<?>>getArgument(0)));
        when(finto.getCachedMetaData(anyString())).thenAnswer(i -> classi.values().stream()
                .filter(meta -> meta.getDescribedType().getName().equals(i.getArgument(0, String.class)))
                .findFirst().orElse(null));
        when(finto.getMetaData(qualsiasiClasse(), any(), anyBoolean()))
                .thenAnswer(i -> classi.get(i.<Class<?>>getArgument(0)));
        when(finto.getMetaDatas()).thenAnswer(i -> classi.values().toArray(new ClassMetaData[0]));
        when(finto.removeMetaData(qualsiasiClasse()))
                .thenAnswer(i -> classi.remove(i.<Class<?>>getArgument(0)) != null);
        when(finto.removeMetaData(any(ClassMetaData.class)))
                .thenAnswer(i -> classi.remove(i.getArgument(0, ClassMetaData.class).getDescribedType()) != null);

        when(finto.addSequenceMetaData(any())).thenAnswer(i -> {
            String nome = i.getArgument(0, String.class);
            SequenceMetaData nuovo = new SequenceMetaData(nome, finto);
            sequenze.put(nome, nuovo);
            return nuovo;
        });
        when(finto.getCachedSequenceMetaData(any())).thenAnswer(i -> sequenze.get(i.getArgument(0, String.class)));
        when(finto.getSequenceMetaData(any(), any(), anyBoolean()))
                .thenAnswer(i -> sequenze.get(i.getArgument(0, String.class)));
        when(finto.getSequenceMetaDatas()).thenAnswer(i -> sequenze.values().toArray(new SequenceMetaData[0]));
        when(finto.removeSequenceMetaData(anyString()))
                .thenAnswer(i -> sequenze.remove(i.getArgument(0, String.class)) != null);
        when(finto.removeSequenceMetaData(any(SequenceMetaData.class)))
                .thenAnswer(i -> sequenze.remove(i.getArgument(0, SequenceMetaData.class).getName()) != null);
        return finto;
    }

    /** any() tipizzato: distingue l'overload che riceve una classe da quello che riceve una stringa. */
    private static Class<?> qualsiasiClasse() {
        return any();
    }

    /** Come MetaDataRepository.addMetaData: crea i metadati, imposta l'accesso e li registra. */
    private ClassMetaData aggiungi(MetaDataRepository finto, Class<?> tipo, int accesso) {
        if (tipo == null || tipo.isPrimitive()) {
            return null;
        }
        ClassMetaData meta = new MetaReale(tipo, finto);
        meta.setAccessType(accesso);
        if (tipo.getSuperclass() != null && classi.containsKey(tipo.getSuperclass())) {
            meta.setPCSuperclass(tipo.getSuperclass());
        }
        classi.put(tipo, meta);
        return meta;
    }

    /** Controlla l'ambiente del livello: cosi' un errore del setup non viene scambiato per un difetto. */
    private void ambienteImpostato() {
        boolean reale = livello != Livello.CONFIGURAZIONE;
        boolean annotazioniReali = annotazioniReali();
        assertAll("ambiente " + livello,
                () -> assertSame(conf, repos.getConfiguration(), "configurazione del repository"),
                () -> assertEquals(reale, !mockingDetails(repos).isMock(), "repository reale"),
                () -> assertTrue(repos.getMetaDataFactory() instanceof PersistenceMetaDataFactory, "factory JPA"),
                () -> assertEquals(reale || defaultReali,
                        !mockingDetails(repos.getMetaDataFactory().getDefaults()).isMock(), "default reali"),
                () -> assertEquals(annotazioniReali, !mockingDetails(annotazioni).isMock(),
                        "parser delle annotazioni reale"),
                () -> assertFalse(parser.getMappingOverride(), "override delle informazioni gia' lette"),
                () -> assertEquals(0, repos.getSequenceMetaDatas().length, "nessun generatore registrato"),
                () -> assertEquals(0, repos.getMetaDatas().length, "nessuna classe registrata"));
    }
}
