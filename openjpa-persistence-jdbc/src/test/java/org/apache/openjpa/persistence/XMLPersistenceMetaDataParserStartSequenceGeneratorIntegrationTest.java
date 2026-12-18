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
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.openjpa.lib.meta.SourceTracker;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
import org.apache.openjpa.meta.SequenceMetaData;
import org.apache.openjpa.persistence.AmbienteParser.Livello;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.xml.sax.helpers.AttributesImpl;

/**
 * Test di integrazione bottom-up di {@link XMLPersistenceMetaDataParser#startSequenceGenerator}.
 *
 * <p>Ripete, a ogni livello di {@link AmbienteParser.Livello}, i casi che nei test di unita' sono falliti (difetti,
 * difformita', robustezza) piu' un caso di controllo. Numeri, configurazioni e attesi sono quelli dei test di unita',
 * cosi' i risultati si confrontano direttamente. Il livello in cui un risultato cambia indica il modulo che lo
 * determina; se non cambia mai, il risultato non dipendeva dai mock.</p>
 *
 * <p>Gli stub che restano ai livelli bassi sono quelli dei test di unita', con la stessa strictness LENIENT.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class XMLPersistenceMetaDataParserStartSequenceGeneratorIntegrationTest {

    private static final String NOME = "AuthorSeq";
    private static final String SEQUENZA = "ART_SEQ";
    private static final String ENTITA = "Author";

    /** Default di initial-value e allocation-size secondo la specifica (11.1.49) e orm_3_2.xsd. */
    private static final int INITIAL_VALUE_DEFAULT = 1;
    private static final int ALLOCATION_SIZE_DEFAULT = 50;

    /** Entita' che fa da contesto al generatore; id e' la chiave primaria. */
    static class Author {
        private long id;
    }

    /** Dove si trova il sequence-generator. */
    private enum Contesto {
        RADICE, ENTITA, CHIAVE_PRIMARIA
    }

    // ---------------------------------------------------------------- controllo

    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @DisplayName("T01 controllo: nominale, ogni attributo finisce nel proprio campo")
    void t01_nominale(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);

        esegui(ambiente, Contesto.RADICE, nominale());

        SequenceMetaData meta = registrato(ambiente, NOME);
        assertAll(
                () -> assertValoriNominali(meta),
                () -> assertEquals(SourceTracker.SRC_XML, meta.getSourceType(), "origine"));
    }

    // ---------------------------------------------------------------- difetti

    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Difetto D2, a tutti i livelli: NullPointerException; con DOCUMENTO un orm.xml valido per l'XSD "
            + "fa fallire tutta la lettura")
    @DisplayName("T02 (D2) solo name: gli altri valori prendono il default")
    void t02_soloName(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);

        esegui(ambiente, Contesto.RADICE, attributi("name", NOME));

        SequenceMetaData meta = registrato(ambiente, NOME);
        assertAll(
                () -> assertEquals(SequenceMetaData.IMPL_NATIVE, meta.getSequencePlugin(), "plugin"),
                () -> assertNonImpostato(meta.getSequence(), "sequence-name"),
                () -> assertEquals(INITIAL_VALUE_DEFAULT, meta.getInitialValue(), "initial-value"),
                () -> assertEquals(ALLOCATION_SIZE_DEFAULT, meta.getAllocate(), "allocation-size"),
                () -> assertNonImpostato(meta.getSchema(), "schema"),
                () -> assertNonImpostato(meta.getCatalog(), "catalog"));
    }

    /** Specifica 3.2, 11.1.49: senza name, su un'entita' o sulla sua chiave primaria vale il nome dell'entita'. */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Difetto D1, a tutti i livelli: il generatore viene registrato con nome null")
    @DisplayName("T20 (D1) name assente dentro un'entita': vale il nome dell'entita'")
    void t20_nameAssenteInEntita(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);

        esegui(ambiente, Contesto.ENTITA, nominaleSenza("name"));

        assertUnicoGeneratore(ambiente, ENTITA);
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Difetto D1, a tutti i livelli: il generatore viene registrato con nome vuoto")
    @DisplayName("T21 (D1) name vuoto dentro un'entita': equivale ad assente")
    void t21_nameVuotoInEntita(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);

        esegui(ambiente, Contesto.ENTITA, nominaleCon("name", ""));

        assertUnicoGeneratore(ambiente, ENTITA);
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Difetto D1, a tutti i livelli: come T20, sulla chiave primaria")
    @DisplayName("T22 (D1) name assente sulla chiave primaria: vale il nome dell'entita', non del campo")
    void t22_nameAssenteSuChiavePrimaria(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);

        esegui(ambiente, Contesto.CHIAVE_PRIMARIA, nominaleSenza("name"));

        assertUnicoGeneratore(ambiente, ENTITA);
    }

    // ---------------------------------------------------------------- difformita'

    /**
     * Manuale (jpa_overview_mapping, "Sequence Generator"): sequenceName="system" usa la sequenza di sistema
     * definita da openjpa.Sequence. Dal livello CONFIGURAZIONE la sequenza di sistema e' quella reale.
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Discrepanza col manuale, a tutti i livelli: anche con la configurazione reale non si ottiene la "
            + "sequenza di sistema")
    @DisplayName("T09 sequence-name=system usa la sequenza di sistema")
    void t09_sequenceNameSystem(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);

        esegui(ambiente, Contesto.RADICE, attributi("name", NOME, "sequence-name", "system"));

        assertSame(ambiente.configurazione().getSequenceInstance(),
                registrato(ambiente, NOME).getInstance(ambiente.loader()));
    }

    /**
     * Javadoc di setMappingOverride: senza override, le informazioni lette prima restano. Al livello DOCUMENTO il
     * primo generatore viene da un primo orm.xml, il secondo da un altro; l'override resta al default (false), che
     * l'ambiente controlla.
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Difformita' dalla javadoc di setMappingOverride, a tutti i livelli: vince il secondo generatore, "
            + "con l'avviso \"Found duplicate generator\"")
    @DisplayName("T14 stesso nome gia' letto da XML, override non attivo: resta il primo")
    void t14_stessoNomeDaXmlSenzaOverride(Livello livello) throws Exception {
        AmbienteParser ambiente = new AmbienteParser(livello);
        if (ambiente.guidato()) {
            SequenceMetaData primo = ambiente.repository().addSequenceMetaData(NOME);
            primo.setSource(null, null, SourceTracker.SRC_XML);
            primo.setSequence("OLD_SEQ");
            primo.setInitialValue(5);
            primo.setAllocate(10);
            primo.setSchema("OLD_SCH");
            primo.setCatalog("OLD_CAT");
        } else {
            ambiente.leggi("primo-orm.xml", AmbienteParser.elemento("sequence-generator", vecchi(), null));
        }

        esegui(ambiente, Contesto.RADICE, nominale());

        assertVecchiValori(registrato(ambiente, NOME));
    }

    // ---------------------------------------------------------------- robustezza

    /** La specifica non fissa un minimo: il rifiuto viene dal range [1, MAX] scelto nel progetto. */
    @ParameterizedTest(name = "{0}")
    @EnumSource(Livello.class)
    @Disabled("Robustezza, a tutti i livelli: 0 e -1 vengono accettati; con DOCUMENTO li accetta anche l'XSD "
            + "(xsd:int)")
    @DisplayName("T27 allocation-size 0 o -1: rifiutato")
    void t27_allocationSizeFuoriRange(Livello livello) {
        assertAll(Stream.of("0", "-1").map(valore -> (Executable) () ->
                assertRifiutato(new AmbienteParser(livello), Contesto.RADICE, nominaleCon("allocation-size", valore))));
    }

    // ---------------------------------------------------------------- esecuzione

    /**
     * Ai livelli guidati apre il contesto e chiama il metodo; al livello DOCUMENTO legge un orm.xml che contiene il
     * generatore nello stesso contesto.
     */
    private static void esegui(AmbienteParser ambiente, Contesto contesto, AttributesImpl attrs) throws Exception {
        if (ambiente.guidato()) {
            apri(ambiente, contesto);
            ambiente.parser().startSequenceGenerator(attrs);
        } else {
            ambiente.leggi("orm.xml", inContesto(contesto, AmbienteParser.elemento("sequence-generator", attrs, null)));
        }
    }

    private static void apri(AmbienteParser ambiente, Contesto contesto) {
        if (contesto == Contesto.ENTITA) {
            ambiente.parser().pushElement(entita(ambiente));
        } else if (contesto == Contesto.CHIAVE_PRIMARIA) {
            FieldMetaData id = entita(ambiente).addDeclaredField("id", long.class);
            id.setPrimaryKey(true);
            ambiente.parser().pushElement(id);
        }
    }

    /** Entita' registrata nel repository del livello, con nome Author. */
    private static ClassMetaData entita(AmbienteParser ambiente) {
        ClassMetaData meta = ambiente.repository().addMetaData(Author.class);
        meta.setTypeAlias(ENTITA);
        return meta;
    }

    /** Accesso FIELD esplicito: senza annotazioni OpenJPA non saprebbe se usare il campo o il getter. */
    private static String inContesto(Contesto contesto, String generatore) {
        String entita = "<entity name=\"" + ENTITA + "\" class=\"" + Author.class.getName() + "\" access=\"FIELD\">";
        if (contesto == Contesto.ENTITA) {
            return entita + generatore + "</entity>";
        }
        if (contesto == Contesto.CHIAVE_PRIMARIA) {
            return entita + "<attributes><id name=\"id\">" + generatore + "</id></attributes></entity>";
        }
        return generatore;
    }

    // ---------------------------------------------------------------- attributi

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

    private static AttributesImpl vecchi() {
        return attributi(
                "name", NOME,
                "sequence-name", "OLD_SEQ",
                "catalog", "OLD_CAT",
                "schema", "OLD_SCH",
                "initial-value", "5",
                "allocation-size", "10");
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

    private static AttributesImpl attributi(String... nomiEValori) {
        AttributesImpl attrs = new AttributesImpl();
        for (int i = 0; i < nomiEValori.length; i += 2) {
            attrs.addAttribute("", nomiEValori[i], nomiEValori[i], "CDATA", nomiEValori[i + 1]);
        }
        return attrs;
    }

    // ---------------------------------------------------------------- verifiche

    private static SequenceMetaData registrato(AmbienteParser ambiente, String nome) {
        SequenceMetaData meta = ambiente.repository().getCachedSequenceMetaData(nome);
        assertNotNull(meta, () -> "generatore \"" + nome + "\" assente; presenti: " + presenti(ambiente));
        assertEquals(nome, meta.getName(), "nome del generatore");
        return meta;
    }

    private static void assertUnicoGeneratore(AmbienteParser ambiente, String nome) {
        registrato(ambiente, nome);
        assertEquals(1, ambiente.repository().getSequenceMetaDatas().length,
                () -> "generatori presenti: " + presenti(ambiente));
    }

    private static String presenti(AmbienteParser ambiente) {
        return Arrays.stream(ambiente.repository().getSequenceMetaDatas())
                .map(meta -> meta.getName() == null ? "null" : "\"" + meta.getName() + "\"")
                .collect(Collectors.joining(", ", "[", "]"));
    }

    /**
     * Rifiutato: un'eccezione la cui causa prima non e' un errore del setup (NullPointerException, Mockito). Al
     * livello DOCUMENTO l'eccezione arriva avvolta da quella del parsing.
     */
    private static void assertRifiutato(AmbienteParser ambiente, Contesto contesto, AttributesImpl attrs) {
        Exception e = assertThrows(Exception.class, () -> esegui(ambiente, contesto, attrs));
        Throwable causa = e;
        while (causa.getCause() != null && causa.getCause() != causa) {
            causa = causa.getCause();
        }
        Throwable prima = causa;
        assertFalse(prima instanceof NullPointerException || prima instanceof MockitoException,
                () -> "eccezione dovuta al setup e non al valore: " + prima);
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

    private static void assertNonImpostato(String valore, String campo) {
        assertTrue(valore == null || valore.isEmpty(), () -> campo + " doveva essere assente, invece e' " + valore);
    }
}
