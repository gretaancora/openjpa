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

import static org.apache.openjpa.persistence.AmbienteParser.assertRifiutato;
import static org.apache.openjpa.persistence.AmbienteParser.assertRifiutatoDallaValidazione;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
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
 * Test di integrazione bottom-up di {@code XMLPersistenceMetaDataParser.parseField}, metodo privato chiamato via
 * reflection ai livelli guidati.
 *
 * <p>Ripete, a ogni livello di {@link AmbienteParser.Livello}, i casi che nei test di unita' sono falliti, con gli
 * stessi numeri e gli stessi attesi, piu' un caso di controllo. Come nei test di unita', {@link
 * PersistenceMetaDataDefaults} e' reale gia' al livello CONFIGURAZIONE. Ai livelli guidati ogni caso apre la classe
 * con startClass e poi chiama parseField; al livello DOCUMENTO il campo e' un elemento basic dentro attributes.
 * T10b non e' ripetuto: lo spy era uno strumento del test di unita' per isolare il collaboratore.</p>
 *
 * <p>Un caso che passa solo al livello DOCUMENTO e' diviso in due metodi con lo stesso numero: quello del livello
 * DOCUMENTO controlla che il rifiuto venga dalla validazione con orm_3_2.xsd, quello dei livelli guidati e'
 * disabilitato con il motivo. Un terzo metodo legge lo stesso documento con la validazione disattivata, per vedere
 * che cosa resta senza lo schema.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class XMLPersistenceMetaDataParserParseFieldIntegrationTest {

    private static final String ENTITY = "entity";
    private static final String FIELD = "FIELD";
    private static final String PROPERTY = "PROPERTY";

    public static class Persona {
        protected String ereditato;
    }

    /** nome e' sia campo sia proprieta'; soloCampo e' solo un campo; attivo e' solo una proprieta' booleana. */
    public static class Author extends Persona {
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

    // ---------------------------------------------------------------- controllo

    /**
     * Nel test di unita' la classe aveva solo il campo letto, perche' il repository finto non la popolava. Il
     * repository reale la popola "with default information" (javadoc di addMetaData): con accesso FIELD anche
     * soloCampo e' persistente per default (specifica 3.2, 2.2). Qui si controlla quindi che nome sia registrato una
     * sola volta, non il numero totale dei campi.
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @DisplayName("T01 controllo: campo trovato, con il suo tipo e l'accesso indicato")
    void t01_nominale(Livello livello) throws Throwable {
        AmbienteParser ambiente = new AmbienteParser(livello, true);

        FieldMetaData campo = esegui(ambiente, FIELD, attributi("name", "nome", "access", FIELD));

        ClassMetaData author = registrata(ambiente);
        assertNotNull(campo, "campo nome");
        assertAll(
                () -> assertEquals("nome", campo.getName(), "nome"),
                () -> assertEquals(String.class, campo.getDeclaredType(), "tipo"),
                () -> assertSame(campo, author.getDeclaredField("nome"), "campo registrato nella classe"),
                () -> assertEquals(1, Arrays.stream(author.getDeclaredFields())
                        .filter(f -> "nome".equals(f.getName())).count(), () -> "campi della classe: " + Arrays.stream(
                        author.getDeclaredFields()).map(FieldMetaData::getName).collect(Collectors.joining(", "))),
                () -> assertTrue(AccessCode.isField(campo.getAccessType()),
                        () -> "accesso: " + AccessCode.toFieldString(campo.getAccessType())));
    }

    // ---------------------------------------------------------------- difetti

    /** orm_3_2.xsd: name e' obbligatorio. */
    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO", mode = EnumSource.Mode.EXCLUDE)
    @Disabled("Difetto D6, ai livelli guidati: NullPointerException; con il documento l'XSD rifiuta name assente")
    @DisplayName("T06b (D6) name assente: rifiutato")
    void t06b_nameAssente(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello, true);

        assertRifiutato(azione(ambiente, FIELD, attributi("access", FIELD)));
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO")
    @DisplayName("T06b (D6) name assente in un documento: lo rifiuta la validazione")
    void t06b_nameAssenteNelDocumento(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello, true);

        assertRifiutatoDallaValidazione(azione(ambiente, FIELD, attributi("access", FIELD)));
    }

    @Test
    @Disabled("Difetto D6, anche in un documento non validato: NullPointerException, avvolta dall'errore di "
            + "lettura del documento")
    @DisplayName("T06b (D6) name assente in un documento non validato: rifiutato")
    void t06b_nameAssenteNelDocumentoNonValidato() throws Exception {
        assertRifiutato(azione(documentoNonValidato(), FIELD, attributi("access", FIELD)));
    }

    // ---------------------------------------------------------------- difformita'

    /** Atteso dalle classi di equivalenza del progetto: il nome deve indicare un membro della classe corrente. */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Difformita' dall'atteso del progetto, a tutti i livelli: il campo della superclasse viene accettato")
    @DisplayName("T08 name di un campo della superclasse: rifiutato")
    void t08_campoDellaSuperclasse(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello, true);

        assertRifiutato(azione(ambiente, FIELD, attributi("name", "ereditato", "access", FIELD)));
    }

    /** MetaDataDefaults.getMemberByProperty, javadoc: access indica se cercare il campo o il getter. */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Difformita' dalla javadoc di getMemberByProperty, a tutti i livelli: viene preso l'altro membro; "
            + "con T10b la causa risultava in PersistenceMetaDataDefaults")
    @DisplayName("T10 accesso che il membro non ammette (soloCampo PROPERTY, attivo FIELD): rifiutato")
    void t10_accessoImpossibile(Livello livello) {
        assertAll(
                () -> assertRifiutato(azione(new AmbienteParser(livello, true), FIELD,
                        attributi("name", "soloCampo", "access", PROPERTY))),
                () -> assertRifiutato(azione(new AmbienteParser(livello, true), PROPERTY,
                        attributi("name", "attivo", "access", FIELD))));
    }

    // ---------------------------------------------------------------- robustezza

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO", mode = EnumSource.Mode.EXCLUDE)
    @Disabled("Robustezza, ai livelli guidati: valore fuori dall'XSD accettato; con il documento lo ferma la "
            + "validazione")
    @DisplayName("T09 access diverso da PROPERTY e FIELD (\"\", \"field\"): rifiutato")
    void t09_accessNonValido(Livello livello) {
        assertAll(Stream.of("", "field").map(valore -> (Executable) () ->
                assertRifiutato(azione(new AmbienteParser(livello, true), FIELD,
                        attributi("name", "nome", "access", valore)))));
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = "DOCUMENTO")
    @DisplayName("T09 access diverso da PROPERTY e FIELD (\"\", \"field\") in un documento: lo rifiuta la validazione")
    void t09_accessNonValidoNelDocumento(Livello livello) {
        assertAll(Stream.of("", "field").map(valore -> (Executable) () ->
                assertRifiutatoDallaValidazione(azione(new AmbienteParser(livello, true), FIELD,
                        attributi("name", "nome", "access", valore)))));
    }

    @Test
    @Disabled("Robustezza, anche in un documento non validato: valore fuori dall'XSD accettato")
    @DisplayName("T09 access diverso da PROPERTY e FIELD (\"\", \"field\") in un documento non validato: rifiutato")
    void t09_accessNonValidoNelDocumentoNonValidato() {
        assertAll(Stream.of("", "field").map(valore -> (Executable) () ->
                assertRifiutato(azione(documentoNonValidato(), FIELD, attributi("name", "nome", "access", valore)))));
    }

    // ---------------------------------------------------------------- esecuzione

    /**
     * Ai livelli guidati apre subito Author con startClass, fuori dall'azione, e restituisce la chiamata di
     * parseField; al livello DOCUMENTO restituisce la lettura di un orm.xml con il campo dentro la classe.
     */
    private static Executable azione(AmbienteParser ambiente, String accessoClasse, AttributesImpl campo)
            throws Exception {
        if (!ambiente.guidato()) {
            AttributesImpl classe = attributi("class", Author.class.getName(), "access", accessoClasse);
            return () -> ambiente.leggi("orm.xml", AmbienteParser.elemento(ENTITY, classe,
                    "<attributes>" + AmbienteParser.elemento("basic", campo, null) + "</attributes>"));
        }
        apri(ambiente, accessoClasse);
        return () -> parseField(ambiente, campo);
    }

    /**
     * Ai livelli guidati restituisce il campo restituito da parseField, come nei test di unita'; al livello DOCUMENTO,
     * dove il metodo non e' chiamato dal test, quello che la classe ha registrato con il nome indicato.
     */
    private static FieldMetaData esegui(AmbienteParser ambiente, String accessoClasse, AttributesImpl campo)
            throws Throwable {
        if (ambiente.guidato()) {
            apri(ambiente, accessoClasse);
            return parseField(ambiente, campo);
        }
        azione(ambiente, accessoClasse, campo).execute();
        return registrata(ambiente).getDeclaredField(campo.getValue("name"));
    }

    private static void apri(AmbienteParser ambiente, String accessoClasse) throws Exception {
        assertTrue(ambiente.parser().startClass(ENTITY,
                attributi("class", Author.class.getName(), "access", accessoClasse)), "startClass");
        registrata(ambiente);
    }

    /** Livello DOCUMENTO con la validazione disattivata: resta solo il controllo del parser. */
    private static AmbienteParser documentoNonValidato() {
        AmbienteParser ambiente = new AmbienteParser(Livello.DOCUMENTO, true);
        ambiente.senzaValidazione();
        return ambiente;
    }

    /** Chiama il metodo privato e rilancia l'eccezione originale al posto di quella della reflection. */
    private static FieldMetaData parseField(AmbienteParser ambiente, Attributes attrs) throws Exception {
        Method metodo = XMLPersistenceMetaDataParser.class.getDeclaredMethod("parseField", Attributes.class);
        metodo.setAccessible(true);
        try {
            return (FieldMetaData) metodo.invoke(ambiente.parser(), attrs);
        } catch (InvocationTargetException e) {
            if (e.getCause() instanceof Exception) {
                throw (Exception) e.getCause();
            }
            throw (Error) e.getCause();
        }
    }

    private static AttributesImpl attributi(String... nomiEValori) {
        AttributesImpl attrs = new AttributesImpl();
        for (int i = 0; i < nomiEValori.length; i += 2) {
            attrs.addAttribute("", nomiEValori[i], nomiEValori[i], "CDATA", nomiEValori[i + 1]);
        }
        return attrs;
    }

    private static ClassMetaData registrata(AmbienteParser ambiente) {
        ClassMetaData meta = ambiente.repository().getCachedMetaData(Author.class);
        assertNotNull(meta, "Author assente dal repository");
        return meta;
    }
}
 