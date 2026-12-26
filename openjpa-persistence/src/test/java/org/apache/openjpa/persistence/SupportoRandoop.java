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

import java.util.Map;
import java.util.StringJoiner;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PostLoad;
import jakarta.persistence.PrePersist;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Transient;
import org.apache.openjpa.conf.OpenJPAConfigurationImpl;
import org.apache.openjpa.event.LifecycleEvent;
import org.apache.openjpa.lib.log.AbstractLog;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.SequenceMetaData;
import org.apache.openjpa.meta.ValueMetaData;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.LocatorImpl;

/**
 * Classe di supporto per i test che Randoop genera su XMLPersistenceMetaDataParser.
 *
 * <p>Fornisce a Randoop quello che da solo non sa costruire: un parser funzionante, gli attributi
 * degli elementi XML e le classi Java che l'XML nomina. Randoop sceglie quali di questi metodi
 * chiamare, li combina con i metodi sotto test e scrive le asserzioni.
 *
 * <p>Ogni valore importante ha un suo metodo senza parametri (ordine(), campoCodice()...), perche'
 * Randoop sceglie i metodi con la stessa probabilita': cosi' prova valori diversi invece di riusare
 * quasi sempre il primo.
 *
 * <p>Non contiene valori attesi e non chiama i metodi sotto test. Il metodo stato riassume in una
 * stringa cio' che il parser ha registrato: Randoop lo usa per le asserzioni, perche' ignora gli
 * osservatori che restituiscono int o boolean.
 */
public final class SupportoRandoop {

    private static final Class<?>[] CLASSI =
        { Documento.class, Ordine.class, Cliente.class, Ascoltatore.class };

    /** Configurazioni condivise fra i parser: crearle ogni volta rallenterebbe la generazione. */
    private static final OpenJPAConfigurationImpl LOG_SPENTO = configurazione(false);
    private static final OpenJPAConfigurationImpl LOG_ATTIVO = configurazione(true);

    private static final int TUTTO =
        MetaDataModes.MODE_META | MetaDataModes.MODE_MAPPING | MetaDataModes.MODE_QUERY;

    private SupportoRandoop() {
    }

    // ---------------------------------------- classi di prova

    /** Superclasse mappata, con un callback annotato. */
    @MappedSuperclass
    public static class Documento {

        private long numero;

        @PrePersist
        void dallaBase() {
        }
    }

    /** Entita' con annotazioni. Ha gli stessi campi e metodi di Cliente, che non ne ha. */
    @Entity(name = "OrdineAnn")
    @Cacheable(false)
    @SequenceGenerator(name = "GEN_ORD", sequenceName = "SEQ_ANN")
    public static class Ordine extends Documento {

        @Id
        private long codice;
        private String descrizione;
        @Transient
        private Cliente relazione;
        @Transient
        private Map<Cliente, Cliente> mappa;

        public long getCodice() {
            return codice;
        }

        public void setCodice(long codice) {
            this.codice = codice;
        }

        @PostLoad
        void annotato() {
        }

        void primaDiSalvare() {
        }

        public void conParametro(int valore) {
        }
    }

    /** Classe senza annotazioni. */
    public static class Cliente {

        private long codice;
        private String descrizione;
        private Ordine relazione;
        private Map<Ordine, Ordine> mappa;

        public long getCodice() {
            return codice;
        }

        public void setCodice(long codice) {
            this.codice = codice;
        }

        void annotato() {
        }

        void primaDiSalvare() {
        }

        public void conParametro(int valore) {
        }
    }

    /** Ascoltatore: i suoi metodi ricevono l'entita'. */
    public static class Ascoltatore {

        @PrePersist
        public void annotato(Object entita) {
        }

        public void primaDiSalvare(Object entita) {
        }
    }

    // ---------------------------------------- input: parser

    /** Parser che legge metadati, mapping e query. */
    public static XMLPersistenceMetaDataParser parser() {
        return parser(LOG_SPENTO, TUTTO, false);
    }

    /** Come parser(), con tutti i livelli di log attivi; i messaggi vengono scartati. */
    public static XMLPersistenceMetaDataParser parserConLog() {
        return parser(LOG_ATTIVO, TUTTO, false);
    }

    /** Parser che legge solo i metadati. */
    public static XMLPersistenceMetaDataParser parserMetadati() {
        return parser(LOG_SPENTO, MetaDataModes.MODE_META, false);
    }

    /** Parser che legge solo il mapping, con l'override del mapping attivo. */
    public static XMLPersistenceMetaDataParser parserMapping() {
        return parser(LOG_SPENTO, MetaDataModes.MODE_MAPPING, true);
    }

    /** Parser che legge solo le query. */
    public static XMLPersistenceMetaDataParser parserQuery() {
        return parser(LOG_SPENTO, MetaDataModes.MODE_QUERY, false);
    }

    // ---------------------------------------- input: attributi pronti, uno per elemento XML

    /** Attributi di un elemento che nomina Documento (mapped-superclass, entity...). */
    public static AttributesImpl documento() {
        return con(new AttributesImpl(), "class", Documento.class.getName());
    }

    /** Attributi di un elemento che nomina Ordine. */
    public static AttributesImpl ordine() {
        return con(new AttributesImpl(), "class", Ordine.class.getName());
    }

    /** Attributi di un elemento che nomina Cliente. */
    public static AttributesImpl cliente() {
        return con(new AttributesImpl(), "class", Cliente.class.getName());
    }

    /** Attributi di entity-listener. */
    public static AttributesImpl ascoltatore() {
        return con(new AttributesImpl(), "class", Ascoltatore.class.getName());
    }

    /** Attributi di id, basic o transient per un campo semplice con getter e setter. */
    public static AttributesImpl campoCodice() {
        return nome(cliente(), "codice");
    }

    /** Attributi di id, basic o transient per un campo semplice senza getter. */
    public static AttributesImpl campoDescrizione() {
        return nome(ordine(), "descrizione");
    }

    /** Attributi di id, basic o transient per un campo che si riferisce a un'altra classe. */
    public static AttributesImpl campoRelazione() {
        return nome(cliente(), "relazione");
    }

    /** Attributi di id, basic o transient per una mappa. */
    public static AttributesImpl campoMappa() {
        return nome(ordine(), "mappa");
    }

    /** Attributi di un callback (pre-persist, post-load...) che l'annotazione non dichiara. */
    public static AttributesImpl callback() {
        return Callback.metodo(ordine(), "primaDiSalvare");
    }

    /** Attributi di un callback gia' dichiarato con un'annotazione. */
    public static AttributesImpl callbackAnnotato() {
        return Callback.metodo(ascoltatore(), "annotato");
    }

    /** Attributi di sequence-generator. */
    public static AttributesImpl generatore() {
        return sequenza(nome(ordine(), "GEN_ORD"), "SEQ_ORD");
    }

    // ---------------------------------------- input: modifiche agli attributi, una per attributo

    /** Imposta name: il nome di un campo, di un generatore o di un'entita'. */
    public static AttributesImpl nome(AttributesImpl attributi, String nome) {
        return con(attributi, "name", nome);
    }

    /** Sta a parte perche' Randoop associa i valori alle classi: qui servono nomi di metodi. */
    public static final class Callback {

        private Callback() {
        }

        /** Imposta method-name. */
        public static AttributesImpl metodo(AttributesImpl attributi, String nome) {
            return con(attributi, "method-name", nome);
        }
    }

    public static AttributesImpl accesso(AttributesImpl attributi, boolean property) {
        return con(attributi, "access", property ? "PROPERTY" : "FIELD");
    }

    public static AttributesImpl metadataComplete(AttributesImpl attributi, boolean valore) {
        return con(attributi, "metadata-complete", String.valueOf(valore));
    }

    public static AttributesImpl cacheable(AttributesImpl attributi, boolean valore) {
        return con(attributi, "cacheable", String.valueOf(valore));
    }

    public static AttributesImpl sequenza(AttributesImpl attributi, String nome) {
        return con(attributi, "sequence-name", nome);
    }

    public static AttributesImpl initialValue(AttributesImpl attributi, int valore) {
        return con(attributi, "initial-value", String.valueOf(valore));
    }

    public static AttributesImpl allocationSize(AttributesImpl attributi, int valore) {
        return con(attributi, "allocation-size", String.valueOf(valore));
    }

    public static AttributesImpl schema(AttributesImpl attributi, String valore) {
        return con(attributi, "schema", valore);
    }

    public static AttributesImpl catalog(AttributesImpl attributi, String valore) {
        return con(attributi, "catalog", valore);
    }

    /** Copia degli attributi con uno in piu', o con il nuovo valore se c'era gia'. */
    private static AttributesImpl con(AttributesImpl attributi, String nome, String valore) {
        AttributesImpl copia = new AttributesImpl(attributi);
        int indice = copia.getIndex(nome);
        if (indice >= 0)
            copia.setValue(indice, valore);
        else
            copia.addAttribute("", nome, nome, "CDATA", valore);
        return copia;
    }

    private static XMLPersistenceMetaDataParser parser(OpenJPAConfigurationImpl conf, int modo,
                                                       boolean override) {
        XMLPersistenceMetaDataParser parser = new XMLPersistenceMetaDataParser(conf);
        parser.getRepository(); // crea il repository, che altrimenti nascerebbe alla prima lettura
        parser.setMode(modo);
        parser.setMappingOverride(override);
        LocatorImpl posizione = new LocatorImpl(); // la posizione nel file, che SAX fornisce sempre
        posizione.setLineNumber(12);
        posizione.setColumnNumber(5);
        parser.setDocumentLocator(posizione);
        return parser;
    }

    /** Configurazione reale: la sola specifica JPA, come quando OpenJPA legge un persistence.xml. */
    private static OpenJPAConfigurationImpl configurazione(boolean logAttivo) {
        OpenJPAConfigurationImpl conf = new OpenJPAConfigurationImpl();
        conf.setLogFactory(canale -> new LogMuto(logAttivo));
        conf.setSpecification("jpa 3.2");
        return conf;
    }

    // ---------------------------------------- osservatori

    /** Elemento corrente, classi di prova e sequenze presenti nel repository del parser. */
    public static String stato(XMLPersistenceMetaDataParser parser) {
        StringJoiner righe = new StringJoiner("; ");
        righe.add("corrente=" + nome(parser.currentElement()));
        for (Class<?> classe : CLASSI) {
            ClassMetaData meta = parser.getRepository().getCachedMetaData(classe);
            if (meta != null)
                righe.add(stato(meta));
        }
        for (SequenceMetaData sequenza : parser.getRepository().getSequenceMetaDatas())
            righe.add(stato(sequenza));
        return righe.toString();
    }

    private static String nome(Object elemento) {
        if (elemento instanceof ClassMetaData)
            return ((ClassMetaData) elemento).getDescribedType().getSimpleName();
        if (elemento instanceof FieldMetaData)
            return ((FieldMetaData) elemento).getName();
        return String.valueOf(elemento);
    }

    private static String stato(ClassMetaData meta) {
        StringJoiner s = new StringJoiner(" ", meta.getDescribedType().getSimpleName() + "{", "}");
        s.add("alias=" + meta.getTypeAlias()).add("access=" + meta.getAccessType());
        s.add("abstract=" + meta.isAbstract()).add("embeddedOnly=" + meta.isEmbeddedOnly());
        s.add("embeddable=" + meta.isEmbeddable()).add("cache=" + meta.getCacheEnabled());
        s.add("source=" + meta.getSourceType()).add("mode=" + meta.getSourceMode());
        s.add("index=" + meta.getListingIndex());
        s.add("pos=" + meta.getLineNumber() + ":" + meta.getColNumber());
        for (int evento : LifecycleEvent.ALL_EVENTS) {
            int callback = meta.getLifecycleMetaData().getDeclaredCallbacks(evento).length;
            if (callback > 0)
                s.add("callback" + evento + "=" + callback);
        }
        for (FieldMetaData campo : meta.getDeclaredFields())
            s.add(stato(campo));
        return s.toString();
    }

    private static String stato(FieldMetaData campo) {
        StringJoiner s = new StringJoiner(" ", campo.getName() + "{", "}");
        s.add("index=" + campo.getListingIndex()).add("access=" + campo.getAccessType());
        s.add("explicit=" + campo.isExplicit()).add("type=" + campo.getDeclaredTypeCode());
        s.add("member=" + (campo.getBackingMember() == null ? null
            : campo.getBackingMember().getClass().getSimpleName()));
        s.add("cascade=" + cascade(campo) + "," + cascade(campo.getKey()) + ","
            + cascade(campo.getElement()));
        return s.toString();
    }

    private static String cascade(ValueMetaData valore) {
        return "" + valore.getCascadePersist() + valore.getCascadeDelete() + valore.getCascadeAttach()
            + valore.getCascadeDetach() + valore.getCascadeRefresh();
    }

    private static String stato(SequenceMetaData sequenza) {
        StringJoiner s = new StringJoiner(" ", sequenza.getName() + "{", "}");
        s.add("sequence=" + sequenza.getSequence()).add("plugin=" + sequenza.getSequencePlugin());
        s.add("initial=" + sequenza.getInitialValue()).add("allocate=" + sequenza.getAllocate());
        s.add("schema=" + sequenza.getSchema()).add("catalog=" + sequenza.getCatalog());
        s.add("source=" + sequenza.getSourceType());
        s.add("scope=" + (sequenza.getSourceScope() == null ? null
            : ((Class<?>) sequenza.getSourceScope()).getSimpleName()));
        s.add("pos=" + sequenza.getLineNumber() + ":" + sequenza.getColNumber());
        return s.toString();
    }

    /** Log che dichiara attivi tutti i livelli, o nessuno, e scarta i messaggi. */
    private static final class LogMuto extends AbstractLog {

        private final boolean attivo;

        LogMuto(boolean attivo) {
            this.attivo = attivo;
        }

        @Override
        protected boolean isEnabled(short livello) {
            return attivo;
        }

        @Override
        protected void log(short livello, String messaggio, Throwable errore) {
        }
    }
}
