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
package org.apache.openjpa.jdbc.meta;

import java.util.Arrays;
import java.util.StringJoiner;

import org.apache.openjpa.jdbc.conf.JDBCConfigurationImpl;
import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.meta.strats.NoneVersionStrategy;
import org.apache.openjpa.jdbc.meta.strats.NumberVersionStrategy;
import org.apache.openjpa.jdbc.meta.strats.SuperclassVersionStrategy;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.ColumnIO;
import org.apache.openjpa.jdbc.schema.Index;
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.SchemaGroup;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.jdbc.sql.DBDictionary;
import org.apache.openjpa.meta.NoneMetaDataFactory;

/**
 * Classe di supporto per i test che Randoop genera su VersionMappingInfo.
 *
 * <p>Fornisce a Randoop quello che da solo non sa costruire: una Version, che esiste solo dentro una
 * classe mappata, con il suo schema e le sue tabelle, e le colonne. Sono oggetti reali di OpenJPA,
 * senza connessione al database. Randoop sceglie quali di questi metodi chiamare, li combina con i
 * metodi sotto test e scrive le asserzioni.
 *
 * <p>Ogni situazione importante ha un suo metodo senza parametri (versione(),
 * versioneConSecondaria()...), perche' Randoop sceglie i metodi con la stessa probabilita': cosi'
 * prova situazioni diverse invece di riusare quasi sempre la prima.
 *
 * <p>Non contiene valori attesi e non chiama i metodi sotto test. I metodi stato riassumono in una
 * stringa cio' che il codice ha registrato: Randoop li usa per le asserzioni, perche' ignora gli
 * osservatori che restituiscono int o boolean.
 */
public final class SupportoRandoop {

    /** Condivisa fra tutte le versioni: crearla ogni volta rallenterebbe la generazione. */
    private static final JDBCConfigurationImpl CONFIGURAZIONE = configurazione();

    private SupportoRandoop() {
    }

    // ---------------------------------------- classi di prova

    /** Superclasse di Ordine. */
    static class Documento {
    }

    /** Classe a cui appartiene la versione. */
    static class Ordine extends Documento {
    }

    // ---------------------------------------- input: versioni

    /** Versione di Ordine, mappata sulla tabella ORDINE. */
    public static Version versione() {
        return new Version(ordine());
    }

    /** Come versione(), con ORDINE_DETTAGLIO dichiarata come tabella secondaria. */
    public static Version versioneConSecondaria() {
        ClassMapping ordine = ordine();
        ordine.getMappingInfo().addSecondaryTable(DBIdentifier.newTable("ORDINE_DETTAGLIO"));
        return new Version(ordine);
    }

    /** Come versione(), con la classe non mappata (strategia none). */
    public static Version versioneNonMappata() {
        ClassMapping ordine = ordine();
        ordine.getMappingInfo().setStrategy("none");
        return new Version(ordine);
    }

    /** Come versione(), con una superclasse mappata sulla stessa tabella. */
    public static Version versioneDiSottoclasse() {
        ClassMapping ordine = ordine();
        ClassMapping documento = new ClassMapping(Documento.class, ordine.getMappingRepository());
        documento.setTable(ordine.getTable());
        ordine.setPCSuperclass(Documento.class);
        ordine.setPCSuperclassMetaData(documento);
        return new Version(ordine);
    }

    /** Come versioneConSecondaria(), con i default di mapping VersionColumnName e DefaultMissingInfo. */
    public static Version versioneConDefault() {
        Version versione = versioneConSecondaria();
        MappingDefaultsImpl defaults =
            (MappingDefaultsImpl) versione.getMappingRepository().getMappingDefaults();
        defaults.setVersionColumnName("OPTLOCK");
        defaults.setDefaultMissingInfo(true);
        return versione;
    }

    // ---------------------------------------- input: colonne

    /** Colonna senza tabella, che quindi va sulla primaria. */
    public static Column colonna(String nome, int tipo) {
        return colonna(nome, "", tipo);
    }

    /** Colonna sulla tabella ORDINE_DETTAGLIO. */
    public static Column colonnaDettaglio(String nome, int tipo) {
        return colonna(nome, "ORDINE_DETTAGLIO", tipo);
    }

    /** Colonna su una tabella che la classe non dichiara. */
    public static Column colonnaAltra(String nome, int tipo) {
        return colonna(nome, "ALTRA", tipo);
    }

    /** Array con una colonna in piu': da solo Randoop crea quasi sempre array di un elemento. */
    public static Column[] aggiungi(Column[] colonne, Column colonna) {
        Column[] lunghe = Arrays.copyOf(colonne, colonne.length + 1);
        lunghe[colonne.length] = colonna;
        return lunghe;
    }

    /** Colonna gia' presente nella tabella ORDINE dello schema. */
    public static Column colonnaEsistente(Version versione, String nome, int tipo) {
        return aggiungi(versione.getClassMapping().getTable(), nome, tipo);
    }

    /** Colonna gia' presente nella tabella ORDINE_DETTAGLIO dello schema. */
    public static Column colonnaEsistenteDettaglio(Version versione, String nome, int tipo) {
        Schema schema = versione.getClassMapping().getTable().getSchema();
        return aggiungi(schema.getTable(DBIdentifier.newTable("ORDINE_DETTAGLIO")), nome, tipo);
    }

    // ---------------------------------------- input: mapping gia' risolto della versione

    /** Assegna le colonne risolte. */
    public static void colonne(Version versione, Column[] colonne) {
        versione.setColumns(colonne);
    }

    /** Assegna una strategia numerica. */
    public static void strategiaNumerica(Version versione) {
        versione.setStrategy(new NumberVersionStrategy(), null);
    }

    /** Assegna la strategia none. */
    public static void strategiaNone(Version versione) {
        versione.setStrategy(NoneVersionStrategy.getInstance(), null);
    }

    /** Assegna la strategia che delega alla superclasse. */
    public static void strategiaSuperclasse(Version versione) {
        versione.setStrategy(new SuperclassVersionStrategy(), null);
    }

    /** Assegna un indice con un nome. */
    public static void indice(Version versione, String nome) {
        Index indice = new Index();
        indice.setIdentifier(DBIdentifier.newIndex(nome));
        versione.setIndex(indice);
    }

    /** Dice se la prima colonna si scrive in inserimento e in aggiornamento. */
    public static void scrittura(Version versione, boolean inserimento, boolean aggiornamento) {
        ColumnIO io = new ColumnIO();
        io.setInsertable(0, inserimento);
        io.setUpdatable(0, aggiornamento);
        versione.setColumnIO(io);
    }

    // ---------------------------------------- osservatori

    /** Colonne di un risultato, nell'ordine. */
    public static String stato(Column[] colonne) {
        StringJoiner s = new StringJoiner(", ", "[", "]");
        for (Column colonna : colonne)
            s.add(stato(colonna));
        return s.toString();
    }

    /** Colonne presenti nelle tre tabelle dello schema. */
    public static String stato(Version versione) {
        StringJoiner s = new StringJoiner("; ");
        for (Table tabella : versione.getClassMapping().getTable().getSchema().getTables())
            s.add(tabella.getIdentifier().getName() + "=" + stato(tabella.getColumns()));
        return s.toString();
    }

    /** Strategia, colonne, indice e scrittura registrati nelle informazioni di mapping. */
    public static String stato(VersionMappingInfo info) {
        StringJoiner s = new StringJoiner("; ");
        s.add("strategia=" + info.getStrategy());
        s.add("colonne=" + stato(info.getColumns().toArray(new Column[0])));
        s.add("indice=" + (info.getIndex() == null ? null : info.getIndex().getIdentifier().getName()));
        s.add("scrittura=" + (info.getColumnIO() == null ? null : info.getColumnIO().isInsertable(0, false)
            + "/" + info.getColumnIO().isUpdatable(0, false)));
        return s.toString();
    }

    private static String stato(Column colonna) {
        if (colonna == null)
            return "null";
        return colonna.getTableIdentifier().getName() + "." + colonna.getIdentifier().getName() + ":"
            + colonna.getType() + ":" + colonna.getJavaType() + (colonna.isNotNull() ? ":notNull" : "");
    }

    // ---------------------------------------- interni

    /** Ordine sulla tabella ORDINE; nello schema ci sono anche ORDINE_DETTAGLIO e ALTRA. */
    private static ClassMapping ordine() {
        Schema schema = new SchemaGroup().addSchema(DBIdentifier.NULL);
        Table tabella = schema.addTable(DBIdentifier.newTable("ORDINE"));
        schema.addTable(DBIdentifier.newTable("ORDINE_DETTAGLIO"));
        schema.addTable(DBIdentifier.newTable("ALTRA"));
        ClassMapping ordine = new ClassMapping(Ordine.class, repository());
        ordine.setTable(tabella);
        return ordine;
    }

    private static Column colonna(String nome, String tabella, int tipo) {
        Column colonna = new Column();
        colonna.setIdentifier(DBIdentifier.newColumn(nome));
        colonna.setTableIdentifier(DBIdentifier.newTable(tabella));
        colonna.setType(tipo);
        return colonna;
    }

    private static Column aggiungi(Table tabella, String nome, int tipo) {
        Column colonna = tabella.addColumn(DBIdentifier.newColumn(nome));
        colonna.setType(tipo);
        return colonna;
    }

    /** Repository nuovo per ogni versione, con default di mapping propri. */
    private static MappingRepository repository() {
        MappingRepository repository = CONFIGURAZIONE.newMappingRepositoryInstance();
        MappingDefaultsImpl defaults = new MappingDefaultsImpl();
        defaults.setConfiguration(CONFIGURAZIONE);
        repository.setMappingDefaults(defaults);
        return repository;
    }

    /** Configurazione reale con il dizionario generico, che non apre connessioni al database. */
    private static JDBCConfigurationImpl configurazione() {
        JDBCConfigurationImpl conf = new JDBCConfigurationImpl();
        conf.setLog("none");
        conf.setDBDictionary(DBDictionary.class.getName());
        conf.setMetaDataFactory(NoneMetaDataFactory.class.getName());
        return conf;
    }
}
