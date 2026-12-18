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
import static org.apache.openjpa.persistence.AmbienteParser.assertRifiutatoDallaValidazione;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Stream;

import org.apache.openjpa.event.LifecycleEvent;
import org.apache.openjpa.event.MethodLifecycleCallbacks;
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
import org.xml.sax.Attributes;
import org.xml.sax.helpers.AttributesImpl;

/**
 * Test di integrazione bottom-up di {@code XMLPersistenceMetaDataParser.startCallback}, metodo privato chiamato via
 * reflection ai livelli guidati.
 *
 * <p>Ripete, a ogni livello di {@link AmbienteParser.Livello}, i casi che nei test di unita' sono falliti, con gli
 * stessi numeri e gli stessi attesi, piu' un caso di controllo. Come nei test di unita', ai livelli guidati ogni caso
 * segue la sequenza di un parsing reale: startClass, startCallback, endClass. Al livello DOCUMENTO il callback e' un
 * elemento pre-persist dentro la classe.</p>
 *
 * <p>Un caso che passa solo al livello DOCUMENTO e' diviso in due metodi con lo stesso numero: quello del livello
 * DOCUMENTO controlla che il rifiuto venga dalla validazione con orm_3_2.xsd, quello dei livelli guidati e'
 * disabilitato con il motivo. Un terzo metodo legge lo stesso documento con la validazione disattivata, per vedere
 * che cosa resta senza lo schema.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class XMLPersistenceMetaDataParserStartCallbackIntegrationTest {

    private static final String ENTITY = "entity";
    private static final String EMBEDDABLE = "embeddable";
    private static final String PRE_PERSIST = "pre-persist";

    /** Un metodo di callback valido e quelli con le firme vietate dalla specifica (3.6.2). */
    public static class Author {
        public void primaDelSalvataggio() {
        }

        public static void statico() {
        }

        public final void finale() {
        }

        public String conRitorno() {
            return null;
        }
    }

    // ---------------------------------------------------------------- controllo

    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @DisplayName("T01 controllo: pre-persist registrato per l'evento corrispondente")
    void t01_nominale(Livello livello) throws Throwable {
        AmbienteParser ambiente = new AmbienteParser(livello);

        azione(ambiente, ENTITY, metodo("primaDelSalvataggio")).execute();

        assertEquals(Map.of(LifecycleEvent.BEFORE_PERSIST, List.of("primaDelSalvataggio")),
                registrati(ambiente, Author.class));
    }

    // ---------------------------------------------------------------- difetti

    /** Specifica 3.2, 3.6.2: il metodo di callback e' void, non static e non final. */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Difetto D5, a tutti i livelli: firme vietate dalla specifica (3.6.2) accettate; l'XSD non puo' "
            + "esprimere il vincolo")
    @DisplayName("T12 (D5) metodo static, final o con valore di ritorno: rifiutato")
    void t12_firmaNonAmmessa(Livello livello) {
        assertAll(Stream.of("statico", "finale", "conRitorno").map(valore -> (Executable) () -> {
            AmbienteParser ambiente = new AmbienteParser(livello);
            assertRifiutato(azione(ambiente, ENTITY, metodo(valore)));
        }));
    }

    /** orm_3_2.xsd: method-name e' obbligatorio. */
    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO", mode = EnumSource.Mode.EXCLUDE)
    @Disabled("Difetto D6, ai livelli guidati: NullPointerException; con il documento l'XSD rifiuta method-name "
            + "assente")
    @DisplayName("T09 (D6) method-name assente: rifiutato")
    void t09_methodNameAssente(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);

        assertRifiutato(azione(ambiente, ENTITY, new AttributesImpl()));
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO")
    @DisplayName("T09 (D6) method-name assente in un documento: lo rifiuta la validazione")
    void t09_methodNameAssenteNelDocumento(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);

        assertRifiutatoDallaValidazione(azione(ambiente, ENTITY, new AttributesImpl()));
    }

    @Test
    @Disabled("Difetto D6, anche in un documento non validato: NullPointerException, avvolta dall'errore di "
            + "lettura del documento")
    @DisplayName("T09 (D6) method-name assente in un documento non validato: rifiutato")
    void t09_methodNameAssenteNelDocumentoNonValidato() throws Exception {
        assertRifiutato(azione(documentoNonValidato(), ENTITY, new AttributesImpl()));
    }

    // ---------------------------------------------------------------- robustezza

    /** L'XSD non prevede callback per embeddable: vanno bene sia il rifiuto sia l'assenza di effetti. */
    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO", mode = EnumSource.Mode.EXCLUDE)
    @Disabled("Robustezza, ai livelli guidati: callback su embeddable registrato; con il documento lo ferma la "
            + "validazione")
    @DisplayName("T19 embeddable: nessun effetto oppure rifiuto")
    void t19_embeddable(Livello livello) throws Throwable {
        verificaEmbeddable(new AmbienteParser(livello));
    }

    @Test
    @Disabled("Robustezza, anche in un documento non validato: callback su embeddable registrato")
    @DisplayName("T19 callback su embeddable in un documento non validato: nessun effetto oppure rifiuto")
    void t19_embeddableNelDocumentoNonValidato() throws Throwable {
        verificaEmbeddable(documentoNonValidato());
    }

    private static void verificaEmbeddable(AmbienteParser ambiente) throws Throwable {
        Executable azione = azione(ambiente, EMBEDDABLE, metodo("primaDelSalvataggio"));
        try {
            azione.execute();
        } catch (Exception e) {
            assertDovutaAlValore(e);
            return;
        }

        assertEquals(Map.of(), registrati(ambiente, Author.class));
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO")
    @DisplayName("T19 callback su embeddable in un documento: lo rifiuta la validazione")
    void t19_embeddableNelDocumento(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);

        assertRifiutatoDallaValidazione(azione(ambiente, EMBEDDABLE, metodo("primaDelSalvataggio")));
    }

    // ---------------------------------------------------------------- esecuzione

    /**
     * Ai livelli guidati apre subito la classe con startClass, fuori dall'azione, e restituisce startCallback seguito
     * da endClass; al livello DOCUMENTO restituisce la lettura di un orm.xml con il callback dentro la classe.
     */
    private static Executable azione(AmbienteParser ambiente, String elem, AttributesImpl callback)
            throws Exception {
        AttributesImpl classe = new AttributesImpl();
        classe.addAttribute("", "class", "class", "CDATA", Author.class.getName());
        classe.addAttribute("", "access", "access", "CDATA", "FIELD");
        if (!ambiente.guidato()) {
            return () -> ambiente.leggi("orm.xml",
                    AmbienteParser.elemento(elem, classe, AmbienteParser.elemento(PRE_PERSIST, callback, null)));
        }
        assertTrue(ambiente.parser().startClass(elem, classe), "startClass");
        return () -> {
            startCallback(ambiente, MetaDataTag.PRE_PERSIST, callback);
            ambiente.parser().endClass(elem);
        };
    }

    /** Livello DOCUMENTO con la validazione disattivata: resta solo il controllo del parser. */
    private static AmbienteParser documentoNonValidato() {
        AmbienteParser ambiente = new AmbienteParser(Livello.DOCUMENTO);
        ambiente.senzaValidazione();
        return ambiente;
    }

    /** Chiama il metodo privato e rilancia l'eccezione originale al posto di quella della reflection. */
    private static boolean startCallback(AmbienteParser ambiente, MetaDataTag tag, Attributes attrs)
            throws Exception {
        Method metodo = XMLPersistenceMetaDataParser.class
                .getDeclaredMethod("startCallback", MetaDataTag.class, Attributes.class);
        metodo.setAccessible(true);
        try {
            return (Boolean) metodo.invoke(ambiente.parser(), tag, attrs);
        } catch (InvocationTargetException e) {
            if (e.getCause() instanceof Exception) {
                throw (Exception) e.getCause();
            }
            throw (Error) e.getCause();
        }
    }

    private static AttributesImpl metodo(String nome) {
        AttributesImpl attrs = new AttributesImpl();
        attrs.addAttribute("", "method-name", "method-name", "CDATA", nome);
        return attrs;
    }

    // ---------------------------------------------------------------- verifiche

    /** Evento -> nomi dei metodi registrati, per tutti gli eventi di OpenJPA che ne hanno almeno uno. */
    private static Map<Integer, List<String>> registrati(AmbienteParser ambiente, Class<?> tipo) {
        ClassMetaData meta = ambiente.repository().getCachedMetaData(tipo);
        assertNotNull(meta, () -> tipo.getName() + " assente dal repository");
        Map<Integer, List<String>> registrati = new TreeMap<>();
        for (int evento : LifecycleEvent.ALL_EVENTS) {
            List<String> nomi = Arrays.stream(meta.getLifecycleMetaData().getDeclaredCallbacks(evento))
                    .map(callback -> ((MethodLifecycleCallbacks) callback).getCallbackMethod().getName())
                    .toList();
            if (!nomi.isEmpty()) {
                registrati.put(evento, nomi);
            }
        }
        return registrati;
    }
}
 