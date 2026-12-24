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
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.withSettings;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;

import org.apache.openjpa.conf.Compatibility;
import org.apache.openjpa.conf.OpenJPAConfiguration;
import org.apache.openjpa.enhance.Reflection;
import org.apache.openjpa.lib.conf.IntValue;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.lib.meta.SourceTracker;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
import org.apache.openjpa.meta.JavaTypes;
import org.apache.openjpa.meta.MetaDataDefaults;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.meta.ValueMetaData;
import org.apache.openjpa.meta.ValueMetaDataImpl;
import org.apache.openjpa.persistence.parsefield.BaseProdotto;
import org.apache.openjpa.persistence.parsefield.Confezione;
import org.apache.openjpa.persistence.parsefield.Dimensioni;
import org.apache.openjpa.persistence.parsefield.Prodotto;
import org.apache.openjpa.persistence.parsefield.ProdottoFornito;
import org.apache.openjpa.util.MetaDataException;
import org.apache.openjpa.util.UserException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.mockito.stubbing.Answer;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;

/**
 * Suite dopo il mutation testing (PIT) di XMLPersistenceMetaDataParser.parseField, metodo privato
 * invocato con la reflection.
 *
 * <p>Parte dalla suite white box (XMLPersistenceMetaDataParserParseFieldWhiteBoxTest), che resta
 * invariata per confrontare le misure prima e dopo, e aggiunge i test che uccidono i mutanti
 * sopravvissuti. Ogni test aggiunto o corretto riporta i mutanti che uccide, con la riga del sorgente.
 * L'oracolo viene dalla documentazione oppure, dove e' indicato, e' di sola robustezza. Modifiche
 * rispetto alla suite white box:
 * <ul>
 * <li>W5-W9, W11 e W12 aggiunti: cambio di accesso di un attributo gia' presente, attributo con un
 *     convertitore, relazioni senza cascade, posizione nell'elenco, commenti e punto di estensione per
 *     il mapping;</li>
 * <li>W10 aggiunto (righe 1527 e 1532): elemento corrente e valore restituito. Il metodo non ha una
 *     Javadoc, quindi per il valore restituito l'oracolo viene dalla firma, come in
 *     spansMultipleTables.</li>
 * </ul>
 * Mutanti del metodo ancora vivi:
 * <ul>
 * <li>1518, 1519, 1520: raggiungibili solo con un'entita' su java.lang.Object (W4), caso che la
 *     specifica non definisce.</li>
 * </ul>
 *
 * <p>Descrizione della suite white box di partenza:
 *
 * <p>Suite raffinata (white box) di XMLPersistenceMetaDataParser.parseField, metodo privato invocato
 * con la reflection.
 *
 * <p>Contiene i test della suite black box (XMLPersistenceMetaDataParserParseFieldTest, tag
 * blackbox) con le correzioni decise leggendo il codice, e i test W che coprono i rami rimasti
 * scoperti. Test tolti perche' il loro input e' impossibile nel flusso reale:
 * <ul>
 * <li>R1 (name assente): in orm_3_2.xsd name e' obbligatorio e il parser valida sempre il
 *     documento con lo schema;</li>
 * <li>R5 (access non valido): in orm_3_2.xsd access e' un'enumerazione con soli PROPERTY e
 *     FIELD;</li>
 * <li>R6 (nessuna classe corrente): lo schema ammette gli elementi degli attributi solo dentro una
 *     classe, e il parser chiama il metodo solo mentre legge una classe.</li>
 * </ul>
 * R3 e R4 passano all'oracolo di sola robustezza: l'attributo access dell'XML corrisponde
 * all'annotazione Access, e per S6 par. 2.3.2 il comportamento e' indefinito se Access(PROPERTY)
 * annota un campo o Access(FIELD) un getter. R3 non lancia eccezioni e lascia uno stato coerente; R4
 * rifiuta l'input solo dopo aver aggiunto il campo prezzo (difetto D7, rifiuto non atomico).
 * I test W riportano il ramo coperto e la riga; l'input e' scelto dal codice, l'oracolo viene dalla
 * documentazione oppure e' di sola robustezza. Il parser delle annotazioni segue la modalita' che
 * XMLPersistenceMetaDataParser.setMode gli propaga, come AnnotationPersistenceMetaDataParser.
 *
 * <p>Descrizione della suite black box di partenza:
 *
 * Test di unita' black box di XMLPersistenceMetaDataParser.parseField, metodo privato invocato con
 * la reflection. Riceve gli attributi comuni agli elementi degli attributi (id, basic, version...):
 * name e access.
 *
 * <p>Ogni test e' una tupla (input, output atteso). L'output atteso viene solo da queste fonti,
 * mai dal codice o dai commenti della classe sotto test o dei collaboratori:
 * <ul>
 * <li>[S6] Jakarta Persistence 3.2, par. 2.3.1-2.3.2: membri persistenti di default per accesso
 *     FIELD e PROPERTY; l'accesso si puo' cambiare per un singolo attributo;</li>
 * <li>[S1] Jakarta Persistence 3.2, cap. 12 e par. 12.2.3.26 (e gli analoghi di mapped-superclass ed
 *     embeddable): l'XML sovrascrive le annotazioni e l'elemento dell'attributo sostituisce la
 *     mappatura del campo o della proprieta' indicata;</li>
 * <li>[X] orm_3_2.xsd: name obbligatorio, access in {PROPERTY, FIELD};</li>
 * <li>[J7] Javadoc di CFMetaDataParser (classe corrente stabilita da startClass);
 *     [J8] Javadoc di ClassMetaData.getDeclaredField e di FieldMetaData.getManagement e
 *     getAccessType.</li>
 * </ul>
 *
 * <p>Configurazione comune: parser in MODE_ALL, mapping override false, classe corrente = l'entita'
 * Prodotto senza annotazioni di mapping, letta con startClass (accesso FIELD di default), attributi
 * in un AttributesImpl reale. Il parser delle annotazioni e' presente, come in un ambiente JPA reale.
 *
 * <p>L'output si osserva sui campi dichiarati nei metadati della classe (getDeclaredField): presenza,
 * gestione (persistente) e accesso. Il FieldMetaData restituito dal metodo non e' documentato e non
 * viene verificato.
 *
 * <p>Collaboratori: configurazione, log, repository, factory e default dei metadati e parser delle
 * annotazioni sono mock "stretti" con stub coerenti con il codice dei collaboratori; una chiamata
 * senza stub lancia {@link ChiamataNonPrevista}. ClassMetaData, FieldMetaData e Compatibility sono
 * reali.
 */
class XMLPersistenceMetaDataParserParseFieldMutationTest {

    private OpenJPAConfiguration conf;
    private PersistenceMetaDataFactory factory;
    private MetaDataRepository repository;
    private AnnotationPersistenceMetaDataParser annotazioni;
    /**
     * Modalita' del parser delle annotazioni: XMLPersistenceMetaDataParser.setMode la propaga al
     * parser delle annotazioni, quindi nel flusso reale le due modalita' coincidono.
     */
    private int modoAnnotazioni;
    private XMLPersistenceMetaDataParser parser;

    @BeforeEach
    void preparaParser() {
        modoAnnotazioni = MetaDataModes.MODE_ALL;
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
    }

    // ---------------------------------------------------------------------------------------
    // Test di logica di business
    // ---------------------------------------------------------------------------------------

    /**
     * B1. Input: name = descrizione (solo campo). Output: campo descrizione nei metadati di Prodotto,
     * persistente, accesso FIELD come la classe. Fonti: X, S1 par. 12.2.3.26, S6, J8.
     */
    @Test
    @DisplayName("B1 - campo senza access: prende l'accesso della classe")
    void b1CampoSenzaAccess() throws Throwable {
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, null);

        parseField(attributi("name", "descrizione"));

        verificaCampo(prodotto, "descrizione", AccessCode.FIELD);
    }

    /**
     * B2. Input: name = codice, access = FIELD. Output: campo codice persistente, accesso FIELD.
     * Fonti: X, S6 par. 2.3.2, J8.
     */
    @Test
    @DisplayName("B2 - access=FIELD su un campo")
    void b2AccessField() throws Throwable {
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, null);

        parseField(attributi("name", "codice", "access", "FIELD"));

        verificaCampo(prodotto, "codice", AccessCode.FIELD);
    }

    /**
     * B4. Stato: Prodotto letta con access = PROPERTY. Input: name = prezzo (solo proprieta').
     * Output: campo prezzo persistente, accesso PROPERTY. Fonti: S6 par. 2.3.2, J8.
     */
    @Test
    @DisplayName("B4 - proprieta' in una classe con accesso PROPERTY")
    void b4ProprietaInClasseProperty() throws Throwable {
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, "PROPERTY");

        parseField(attributi("name", "prezzo"));

        verificaCampo(prodotto, "prezzo", AccessCode.PROPERTY);
    }

    /**
     * B5. Stato: come B4. Input: name = descrizione (solo campo), access = FIELD. Output: campo
     * descrizione persistente, accesso FIELD. Fonti: S6 par. 2.3.2, J8.
     */
    @Test
    @DisplayName("B5 - access=FIELD in una classe con accesso PROPERTY")
    void b5AccessFieldSuClasseProperty() throws Throwable {
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, "PROPERTY");

        parseField(attributi("name", "descrizione", "access", "FIELD"));

        verificaCampo(prodotto, "descrizione", AccessCode.FIELD);
    }

    /**
     * B6. Input: name = nota, campo annotato @Transient. Output: campo nota persistente, perche'
     * senza metadata-complete l'XML sovrascrive le annotazioni e l'elemento dell'attributo
     * sostituisce la mappatura del campo indicato. Fonti: S1 cap. 12 e par. 12.2.3.26, J8.
     */
    @Test
    @DisplayName("B6 - l'XML rende persistente un campo @Transient")
    void b6CampoTransientMappatoInXml() throws Throwable {
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, null);

        parseField(attributi("name", "nota"));

        verificaCampo(prodotto, "nota", AccessCode.FIELD);
    }

    /**
     * B7. Stato: come B4, poi una prima chiamata con name = descrizione, access = FIELD (l'input di
     * B5), seguita dalla chiusura del suo elemento (si torna alla classe come elemento corrente,
     * come dopo &lt;basic name="descrizione" access="FIELD"/&gt;). Input: name = codice, senza
     * access. Output: descrizione resta con accesso FIELD e codice prende l'accesso PROPERTY della
     * classe: l'accesso esplicito del primo attributo non passa al secondo, e il secondo non altera
     * il primo. Fonti: S6 par. 2.3.2, S1 par. 12.2.3.26, J8.
     */
    @Test
    @DisplayName("B7 - l'accesso esplicito di un attributo non passa al successivo")
    void b7SecondoCampoStessaClasse() throws Throwable {
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, "PROPERTY");
        parseField(attributi("name", "descrizione", "access", "FIELD"));
        chiudiElementoAttributo(prodotto);

        parseField(attributi("name", "codice"));

        assertAll(
            () -> verificaCampo(prodotto, "descrizione", AccessCode.FIELD),
            () -> verificaCampo(prodotto, "codice", AccessCode.PROPERTY));
    }

    /**
     * B8. Stato: classe corrente = mapped superclass BaseProdotto. Input: name = revisione. Output:
     * campo revisione persistente nei metadati di BaseProdotto. Fonti: S1 par. 12.2.4, J8.
     */
    @Test
    @DisplayName("B8 - campo di una mapped superclass")
    void b8CampoMappedSuperclass() throws Throwable {
        ClassMetaData base = classeCorrente("mapped-superclass", BaseProdotto.class, null);

        parseField(attributi("name", "revisione"));

        verificaCampo(base, "revisione", AccessCode.FIELD);
    }

    /**
     * B9. Stato: classe corrente = embeddable Dimensioni. Input: name = larghezza. Output: campo
     * larghezza persistente nei metadati di Dimensioni. Fonti: S1 par. 12.2.5, J8.
     */
    @Test
    @DisplayName("B9 - campo di un'embeddable")
    void b9CampoEmbeddable() throws Throwable {
        ClassMetaData dimensioni = classeCorrente("embeddable", Dimensioni.class, null);

        parseField(attributi("name", "larghezza"));

        verificaCampo(dimensioni, "larghezza", AccessCode.FIELD);
    }

    // ---------------------------------------------------------------------------------------
    // Test white box: rami scoperti dalla suite black box
    // ---------------------------------------------------------------------------------------

    /**
     * W1. Ramo: riga 1530 falsa, solo MODE_META con mapping override false. Stato: Prodotto letta
     * in questa modalita'. Input: l'input di B1 (name = descrizione). Output: lo stesso di B1, campo
     * descrizione persistente con accesso FIELD. Fonti: come B1.
     */
    @Test
    @DisplayName("W1 - solo modalita' metadati")
    void w1SoloModalitaMetadati() throws Throwable {
        parser.setMode(MetaDataModes.MODE_META);
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, null);

        parseField(attributi("name", "descrizione"));

        verificaCampo(prodotto, "descrizione", AccessCode.FIELD);
    }

    /**
     * W2. Ramo: riga 1523 falsa, solo MODE_MAPPING. Stato: Prodotto letta in questa modalita'.
     * Input: l'input di B1. La documentazione non dice cosa debba fare la lettura di un attributo in
     * modalita' mapping: oracolo di sola robustezza, nessuna eccezione e campo descrizione ancora
     * persistente con accesso FIELD.
     */
    @Test
    @DisplayName("W2 - solo modalita' mapping")
    void w2SoloModalitaMapping() throws Throwable {
        parser.setMode(MetaDataModes.MODE_MAPPING);
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, null);

        Throwable lanciata = esegui(() -> parseField(attributi("name", "descrizione")));

        assertNull(lanciata, "nessuna eccezione");
        verificaCampo(prodotto, "descrizione", AccessCode.FIELD);
    }

    /**
     * W3. Ramo: riga 1501 vera per il tipo dichiarato Object. Stato: classe corrente = Confezione,
     * con l'attributo generico contenuto (tipo T, Object dopo la cancellazione dei tipi). Input:
     * name = contenuto. Output: campo contenuto persistente con accesso FIELD come la classe.
     * Fonti: S6 par. 2.3.2, S1 par. 12.2.3.26, J8.
     */
    @Test
    @DisplayName("W3 - attributo di tipo generico")
    void w3AttributoGenerico() throws Throwable {
        ClassMetaData confezione = classeCorrente("entity", Confezione.class, null);

        parseField(attributi("name", "contenuto"));

        verificaCampo(confezione, "contenuto", AccessCode.FIELD);
    }

    /**
     * W4. Rami: riga 1503 falsa, riga 1516 vera, righe 1517-1520. Stato: classe corrente = entity
     * con class = java.lang.Object, che lo schema accetta e di cui la specifica non definisce il
     * comportamento. Input: name = valore. Oracolo di sola robustezza (vedi verificaRobustezza).
     */
    @Test
    @DisplayName("W4 - entita' dichiarata su java.lang.Object")
    void w4EntitaSuObject() throws Throwable {
        ClassMetaData oggetto = classeCorrente("entity", Object.class, null);

        verificaRobustezza(oggetto, "valore", () -> parseField(attributi("name", "valore")));
    }

    // ---------------------------------------------------------------------------------------
    // Test aggiunti dopo il mutation testing (PIT)
    // ---------------------------------------------------------------------------------------

    /**
     * W5. Mutante: riga 1502 (confronto degli accessi negato). Stato: come B4, classe con accesso
     * PROPERTY esplicito; codice, che e' sia campo sia proprieta', e' gia' tra gli attributi con
     * accesso PROPERTY. Input: name = codice, access = FIELD. Output: campo codice persistente,
     * accesso FIELD. Fonti: S6 par. 2.3.2, J8.
     */
    @Test
    @DisplayName("W5 - access=FIELD su un attributo gia' presente con accesso PROPERTY")
    void w5CambiaAccessoDiUnAttributoPresente() throws Throwable {
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, "PROPERTY");

        parseField(attributi("name", "codice", "access", "FIELD"));

        verificaCampo(prodotto, "codice", AccessCode.FIELD);
    }

    /**
     * W6. Mutante: riga 1501 (confronto con Object negato). Stato: classe corrente = ProdottoFornito;
     * il parser delle annotazioni ha gia' riconosciuto colore, di tipo interfaccia, come valore di base,
     * perche' un convertitore con autoApply = true lo mappa su una colonna (parseBasic imposta il tipo
     * OBJECT). Input: name = colore. Output: colore resta un valore di base, non una relazione con
     * un'altra entita': l'XML non dice nulla sul tipo e il convertitore continua ad applicarsi. Fonte:
     * Javadoc di jakarta.persistence.Converter.autoApply.
     */
    @Test
    @DisplayName("W6 - attributo di tipo interfaccia con un convertitore")
    void w6AttributoConConvertitore() throws Throwable {
        ClassMetaData prodotto = classeCorrente("entity", ProdottoFornito.class, null);
        FieldMetaData colore = prodotto.getDeclaredField("colore");
        colore.setDeclaredTypeCode(JavaTypes.OBJECT);

        parseField(attributi("name", "colore"));

        assertFalse(colore.isDeclaredTypePC(), "colore non e' una relazione");
    }

    /**
     * W7. Mutante: riga 1511 (setCascadeNone sul campo rimosso). Stato: classe corrente =
     * ProdottoFornito. Input: name = fornitore, relazione annotata @Transient che l'XML rende
     * persistente (come B6), senza cascade. Output: nessuna operazione si propaga alla relazione.
     * Fonti: Javadoc di ManyToOne.cascade ("By default no operations are cascaded") e di ValueMetaData
     * (CASCADE_NONE).
     */
    @Test
    @DisplayName("W7 - relazione senza cascade")
    void w7RelazioneSenzaCascade() throws Throwable {
        ClassMetaData prodotto = classeCorrente("entity", ProdottoFornito.class, null);

        parseField(attributi("name", "fornitore"));

        verificaNessunCascade(prodotto.getDeclaredField("fornitore"), "fornitore");
    }

    /**
     * W8. Mutanti: righe 1512 e 1513 (setCascadeNone su chiave ed elemento rimossi). Stato: come W7.
     * Input: name = perReparto, mappa con entita' come chiave e come valore, senza cascade. Output:
     * nessuna operazione si propaga ne' alla chiave ne' al valore. Fonti: Javadoc di OneToMany.cascade
     * (nessun cascade di default; per una mappa cascade riguarda il valore) e di ValueMetaData.
     */
    @Test
    @DisplayName("W8 - mappa di entita' senza cascade")
    void w8MappaSenzaCascade() throws Throwable {
        ClassMetaData prodotto = classeCorrente("entity", ProdottoFornito.class, null);

        parseField(attributi("name", "perReparto"));

        FieldMetaData perReparto = prodotto.getDeclaredField("perReparto");
        assertAll(
            () -> verificaNessunCascade(perReparto.getKey(), "chiave"),
            () -> verificaNessunCascade(perReparto.getElement(), "valore"));
    }

    /**
     * W9. Mutanti: righe 1523 e 1524 (posizione non registrata) e riga 1526 (contatore di posizione).
     * Input: codice e poi descrizione, con il primo elemento chiuso prima del secondo. Output: i due
     * attributi risultano elencati, in posizioni consecutive. Fonte: Javadoc di
     * FieldMetaData.getListingIndex ("The index in which this field was listed in the metadata", -1 se
     * non e' elencato).
     */
    @Test
    @DisplayName("W9 - posizione degli attributi nel documento")
    void w9PosizioneNellElenco() throws Throwable {
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, null);

        parseField(attributi("name", "codice"));
        chiudiElementoAttributo(prodotto);
        parseField(attributi("name", "descrizione"));

        int primo = prodotto.getDeclaredField("codice").getListingIndex();
        int secondo = prodotto.getDeclaredField("descrizione").getListingIndex();
        assertAll(
            () -> assertNotEquals(-1, primo, "primo attributo elencato"),
            () -> assertEquals(primo + 1, secondo, "secondo attributo subito dopo il primo"));
    }

    /**
     * W10. Mutanti: riga 1527 (pushElement rimosso) e riga 1532 (restituito null). Input: name =
     * descrizione. Output: i metadati di descrizione sono l'elemento corrente e il valore restituito.
     * Fonti: Javadoc di currentElement ("Return the current element being parsed. May be a class
     * metadata, field metadata..."); per il valore restituito la firma del metodo, che legge un campo e
     * restituisce un FieldMetaData (stesso criterio di spansMultipleTables).
     */
    @Test
    @DisplayName("W10 - il campo letto e' l'elemento corrente e il valore restituito")
    void w10ElementoCorrenteERestituito() throws Throwable {
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, null);

        FieldMetaData restituito = parseField(attributi("name", "descrizione"));

        FieldMetaData descrizione = prodotto.getDeclaredField("descrizione");
        assertNotNull(descrizione, "campo descrizione nei metadati");
        assertAll(
            () -> assertSame(descrizione, parser.currentElement(), "elemento corrente"),
            () -> assertSame(descrizione, restituito, "valore restituito"));
    }

    /**
     * W11. Mutante: riga 1528 (addComments rimosso). Stato: SAX ha comunicato un commento prima
     * dell'elemento. Input: name = descrizione. Output: i metadati di descrizione hanno quel commento.
     * Fonti: Javadoc di XMLMetaDataParser.getParseComments e addComments ("Add current comments to the
     * given entity") e di Commentable.getComments.
     */
    @Test
    @DisplayName("W11 - commento XML dell'attributo")
    void w11Commento() throws Throwable {
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, null);
        String commento = " testo libero ";
        parser.comment(commento.toCharArray(), 0, commento.length());

        parseField(attributi("name", "descrizione"));

        assertEquals(List.of(commento), List.of(prodotto.getDeclaredField("descrizione").getComments()),
            "commenti");
    }

    /**
     * W12. Mutanti: riga 1530 (isMappingOverrideMode negato) e riga 1531 (startFieldMapping rimosso).
     * startFieldMapping e' un punto di estensione, vuoto in questa classe: nel flusso reale il parser e'
     * sempre la sottoclasse JDBC, che lo implementa. Stato: sottoclasse di prova che registra le
     * chiamate, MODE_ALL. Input: name = descrizione. Output: una chiamata, con i metadati di
     * descrizione e gli attributi dell'elemento. Fonti: Javadoc di startFieldMapping ("Implement to add
     * field mapping data. Does nothing by default") e di isMappingOverrideMode.
     */
    @Test
    @DisplayName("W12 - punto di estensione per il mapping dell'attributo")
    void w12PuntoDiEstensioneMapping() throws Throwable {
        List<List<Object>> chiamate = new ArrayList<>();
        parser = new XMLPersistenceMetaDataParser(conf) {
            @Override
            protected void startFieldMapping(FieldMetaData field, Attributes attrs) {
                chiamate.add(List.of(field, attrs));
            }
        };
        parser.setRepository(repository);
        parser.setClassLoader(getClass().getClassLoader());
        parser.setMode(MetaDataModes.MODE_ALL);
        parser.setAnnotationParser(annotazioni);
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, null);
        AttributesImpl attributi = attributi("name", "descrizione");

        parseField(attributi);

        assertEquals(List.of(List.of(prodotto.getDeclaredField("descrizione"), attributi)), chiamate,
            "chiamate a startFieldMapping");
    }

    // ---------------------------------------------------------------------------------------
    // Test di robustezza: oracolo debole, un'eccezione qualsiasi e i campi invariati
    // ---------------------------------------------------------------------------------------

    /** R2. name non e' un membro della classe. Fonte: S1 par. 12.2.3.26. */
    @Test
    @DisplayName("R2 - membro inesistente")
    void r2MembroInesistente() throws Exception {
        classeCorrente("entity", Prodotto.class, null);

        verificaRifiuto(() -> parseField(attributi("name", "inesistente")));
    }

    /**
     * R3. access = PROPERTY su un nome che e' solo un campo: non c'e' un getter. Correzione white
     * box: l'attributo access dell'XML corrisponde all'annotazione Access (S1 cap. 12), e per S6
     * par. 2.3.2 il comportamento e' indefinito se Access(PROPERTY) annota un campo. Oracolo di sola
     * robustezza (vedi verificaRobustezza).
     */
    @Test
    @DisplayName("R3 - PROPERTY su un nome che e' solo un campo")
    void r3PropertySuSoloCampo() throws Exception {
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, null);

        verificaRobustezza(prodotto, "descrizione",
            () -> parseField(attributi("name", "descrizione", "access", "PROPERTY")));
    }

    /**
     * R4. access = FIELD su un nome che e' solo una proprieta': non c'e' un campo. Correzione white
     * box: per S6 par. 2.3.2 il comportamento e' indefinito se Access(FIELD) annota un getter.
     * Oracolo di sola robustezza (vedi verificaRobustezza): un rifiuto controllato deve lasciare i
     * campi invariati.
     */
    @Test
    @DisplayName("R4 - FIELD su un nome che e' solo una proprieta'")
    @Tag("known-failures") // difetto D7
    void r4FieldSuSoloProprieta() throws Exception {
        ClassMetaData prodotto = classeCorrente("entity", Prodotto.class, null);

        verificaRobustezza(prodotto, "prezzo",
            () -> parseField(attributi("name", "prezzo", "access", "FIELD")));
    }

    // ---------------------------------------------------------------------------------------
    // Invocazione, input e verifiche comuni
    // ---------------------------------------------------------------------------------------

    /** Invoca il metodo privato; un'eccezione lanciata dal metodo viene restituita cosi' com'e'. */
    private FieldMetaData parseField(Attributes attrs) throws Throwable {
        Method metodo = XMLPersistenceMetaDataParser.class.getDeclaredMethod("parseField",
            Attributes.class);
        metodo.setAccessible(true);
        try {
            return (FieldMetaData) metodo.invoke(parser, attrs);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /**
     * Chiusura dell'elemento di un attributo: toglie dalla pila degli elementi (popElement) quelli
     * aperti sopra la classe, finche' la classe torna a essere l'elemento corrente (currentElement).
     */
    private void chiudiElementoAttributo(ClassMetaData classe) {
        for (int i = 0; i < 10 && parser.currentElement() != classe; i++)
            parser.popElement();
        assertEquals(classe, parser.currentElement(), "la classe torna a essere l'elemento corrente");
    }

    /**
     * Rende cls la classe corrente leggendo il suo elemento con startClass, come per startCallback
     * (J7); accesso = valore dell'attributo access della classe, o null se assente.
     */
    private ClassMetaData classeCorrente(String elemento, Class<?> cls, String accesso) throws Exception {
        AttributesImpl attrs = attributi("class", cls.getName());
        if (accesso != null)
            attrs.addAttribute("", "access", "access", "CDATA", accesso);
        parser.startClass(elemento, attrs);
        ClassMetaData meta = repository.getCachedMetaData(cls);
        assertNotNull(meta, "metadati di " + cls.getName() + " dopo startClass");
        return meta;
    }

    /** Attributi non qualificati come li riporta un parser SAX: uri "", localName = qName, type CDATA. */
    private static AttributesImpl attributi(String... nomiEValori) {
        AttributesImpl attrs = new AttributesImpl();
        for (int i = 0; i < nomiEValori.length; i += 2)
            attrs.addAttribute("", nomiEValori[i], nomiEValori[i], "CDATA", nomiEValori[i + 1]);
        return attrs;
    }

    /** Il campo esiste nei metadati della classe, e' persistente e ha l'accesso indicato. */
    private static void verificaCampo(ClassMetaData meta, String nome, int accesso) {
        FieldMetaData campo = meta.getDeclaredField(nome);
        assertNotNull(campo, "campo " + nome + " nei metadati di " + meta.getDescribedType().getSimpleName());
        assertAll(
            () -> assertEquals(FieldMetaData.MANAGE_PERSISTENT, campo.getManagement(),
                "campo " + nome + " persistente"),
            () -> assertEquals(AccessCode.isField(accesso), AccessCode.isField(campo.getAccessType()),
                "campo " + nome + ": accesso FIELD"),
            () -> assertEquals(AccessCode.isProperty(accesso), AccessCode.isProperty(campo.getAccessType()),
                "campo " + nome + ": accesso PROPERTY"));
    }

    /** Il valore e' una relazione e nessuna operazione le si propaga. */
    private static void verificaNessunCascade(ValueMetaData valore, String nome) {
        assertTrue(valore.isDeclaredTypePC(), nome + ": e' una relazione");
        assertAll(
            () -> assertEquals(ValueMetaData.CASCADE_NONE, valore.getCascadePersist(), nome + ": persist"),
            () -> assertEquals(ValueMetaData.CASCADE_NONE, valore.getCascadeAttach(), nome + ": merge"),
            () -> assertEquals(ValueMetaData.CASCADE_NONE, valore.getCascadeDelete(), nome + ": remove"),
            () -> assertEquals(ValueMetaData.CASCADE_NONE, valore.getCascadeRefresh(), nome + ": refresh"),
            () -> assertEquals(ValueMetaData.CASCADE_NONE, valore.getCascadeDetach(), nome + ": detach"));
    }

    /** Oracolo debole dei test di robustezza: un'eccezione qualsiasi e i campi invariati. */
    private void verificaRifiuto(Executable chiamata) {
        Map<String, List<String>> prima = fotografia();
        Throwable lanciata = esegui(chiamata);
        Map<String, List<String>> dopo = fotografia();
        assertAll(
            () -> assertTrue(lanciata instanceof Exception,
                "atteso: un'eccezione; ottenuto: " + (lanciata == null ? "nessuna eccezione" : lanciata)),
            () -> assertEquals(prima, dopo, "i campi delle classi devono restare invariati"));
    }

    /**
     * Oracolo di robustezza per un caso che la specifica non definisce. Sono accettati due esiti: un
     * rifiuto controllato (UserException, il tipo che OpenJPA usa per gli errori dell'utente e da
     * cui deriva MetaDataException, o la SAXException dichiarata dal metodo) con i campi invariati,
     * oppure nessuna eccezione con il campo dichiarato nei metadati della classe. Ogni altra
     * eccezione, per esempio una NullPointerException, fa fallire il test.
     */
    private void verificaRobustezza(ClassMetaData meta, String nome, Executable chiamata) {
        Map<String, List<String>> prima = fotografia();
        Throwable lanciata = esegui(chiamata);
        if (lanciata != null) {
            assertAll(
                () -> assertTrue(lanciata instanceof UserException || lanciata instanceof SAXException,
                    "atteso un rifiuto controllato; ottenuto: " + lanciata),
                () -> assertEquals(prima, fotografia(), "i campi delle classi devono restare invariati"));
            return;
        }
        assertNotNull(meta.getDeclaredField(nome), "campo " + nome + " dichiarato");
    }

    /** Campi dichiarati di ogni classe nel repository, con gestione e accesso. */
    private Map<String, List<String>> fotografia() {
        Map<String, List<String>> foto = new TreeMap<>();
        for (ClassMetaData meta : repository.getMetaDatas())
            foto.put(meta.getDescribedType().getName(), Arrays.stream(meta.getDeclaredFields())
                .map(f -> f.getName() + ":" + f.getManagement() + ":" + f.getAccessType())
                .sorted().toList());
        return foto;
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
    // Collaboratori
    // ---------------------------------------------------------------------------------------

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
        // come MetaDataRepository: il log del repository e' il canale openjpa.MetaData della configurazione
        doReturn(conf.getLog(OpenJPAConfiguration.LOG_METADATA)).when(repo).getLog();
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
     * classi senza annotazioni di mapping (interfacce PROPERTY, altrimenti il default FIELD), scopre
     * i membri persistenti come PersistenceMetaDataDefaults e rende i metadati staccabili.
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
            scopriMembriPersistenti(meta, accesso);
            meta.setDetachable(true);
            return null;
        };
        doAnswer(popola).when(defaults).populate(nullable(ClassMetaData.class), anyInt());
        doAnswer(popola).when(defaults).populate(nullable(ClassMetaData.class), anyInt(), anyBoolean());
        // getMemberByProperty come in PersistenceMetaDataDefaults per classi senza @Access sui membri:
        // con accesso FIELD il campo (o il getter se il campo manca), con PROPERTY il getter (o il campo
        // se il getter manca); errore se non esiste nessuno dei due.
        doAnswer(inv -> {
            ClassMetaData meta = inv.getArgument(0);
            String proprieta = inv.getArgument(1);
            int accesso = inv.getArgument(2);
            Class<?> cls = meta.getDescribedType();
            Field campo = Reflection.findField(cls, proprieta, false);
            Method getter = Reflection.findGetter(cls, proprieta, false);
            int codice = AccessCode.isUnknown(accesso) ? meta.getAccessType() : accesso;
            if (campo == null && getter == null)
                throw new UserException("access-no-property: " + cls.getName() + "." + proprieta);
            if (AccessCode.isField(codice))
                return campo == null ? getter : campo;
            if (AccessCode.isProperty(codice))
                return getter == null ? campo : getter;
            throw new IllegalStateException("access-none: " + cls.getName() + "." + proprieta);
        }).when(defaults).getMemberByProperty(nullable(ClassMetaData.class), nullable(String.class),
            anyInt(), anyBoolean());
        PersistenceMetaDataFactory factory = mock(PersistenceMetaDataFactory.class,
            withSettings().defaultAnswer(stretto("PersistenceMetaDataFactory")));
        doReturn(defaults).when(factory).getDefaults();
        return factory;
    }

    /**
     * Membri persistenti di default, come li individuano AbstractMetaDataDefaults e
     * PersistenceMetaDataDefaults per classi senza annotazioni di mapping (S6, par. 2.3.2): con accesso
     * FIELD le variabili d'istanza non static, non transient e senza @Transient; con accesso PROPERTY
     * le proprieta' con getter e setter, senza @Transient. Ogni membro diventa un campo dichiarato
     * con il membro come supporto.
     */
    private static void scopriMembriPersistenti(ClassMetaData meta, int accesso) {
        Class<?> cls = meta.getDescribedType();
        if (cls.isInterface())
            return;
        if (AccessCode.isField(accesso)) {
            for (Field campo : cls.getDeclaredFields()) {
                int mod = campo.getModifiers();
                if (campo.isSynthetic() || Modifier.isStatic(mod) || Modifier.isTransient(mod)
                    || campo.isAnnotationPresent(Transient.class))
                    continue;
                meta.addDeclaredField(campo.getName(), Object.class).backingMember(campo);
            }
        } else if (AccessCode.isProperty(accesso)) {
            for (Method getter : cls.getDeclaredMethods()) {
                String nome = getter.getName();
                if (Modifier.isStatic(getter.getModifiers()) || getter.getParameterCount() != 0
                    || !nome.startsWith("get") || nome.length() < 4
                    || getter.isAnnotationPresent(Transient.class))
                    continue;
                try {
                    cls.getDeclaredMethod("set" + nome.substring(3), getter.getReturnType());
                } catch (NoSuchMethodException e) {
                    continue;
                }
                String proprieta = Character.toLowerCase(nome.charAt(3)) + nome.substring(4);
                meta.addDeclaredField(proprieta, Object.class).backingMember(getter);
            }
        }
    }

    /**
     * Parser delle annotazioni coerente con AnnotationPersistenceMetaDataParser per le annotazioni
     * di classe usate qui: crea i metadati se mancano (origine annotazioni) e registra mapped
     * superclass, embeddable, nome dell'entita' e cache.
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
            if ((modoAnnotazioni & MetaDataModes.MODE_META) != 0) {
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
            }
            meta.setSourceMode(modoAnnotazioni, true);
            return null;
        }).when(annotazioni).parse(nullable(Class.class));
        doAnswer(inv -> {
            modoAnnotazioni = inv.getArgument(0);
            return null;
        }).when(annotazioni).setMode(anyInt());
        return annotazioni;
    }

    /**
     * Come {@link #stretto}, ma i metodi protetti del repository che creano oggetti (non si possono
     * stubbare da questo package) si comportano come in MetaDataRepository: newFieldMetaData crea i
     * metadati del campo, newValueMetaData quelli del suo valore, newFieldMetaDataArray e simili un
     * array vuoto della lunghezza richiesta.
     */
    private static Answer<Object> strettoConArray(String collaboratore) {
        Answer<Object> stretto = stretto(collaboratore);
        return inv -> {
            Method metodo = inv.getMethod();
            if ("newFieldMetaData".equals(metodo.getName()) && metodo.getParameterCount() == 3)
                return new FieldMetaData(inv.<String>getArgument(0), inv.<Class<?>>getArgument(1),
                    inv.<ClassMetaData>getArgument(2)) {
                    private static final long serialVersionUID = 1L;
                };
            if ("newValueMetaData".equals(metodo.getName()) && metodo.getParameterCount() == 1)
                return new ValueMetaDataImpl(inv.<FieldMetaData>getArgument(0)) {
                    private static final long serialVersionUID = 1L;
                };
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
