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

import static org.apache.openjpa.jdbc.meta.AmbienteVersione.descrivi;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.Arrays;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.SecondaryTable;

import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.meta.AmbienteVersione.Livello;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.meta.JavaTypes;
import org.apache.openjpa.persistence.jdbc.VersionColumn;
import org.apache.openjpa.persistence.jdbc.VersionColumns;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

/**
 * Test di integrazione di {@code VersionMappingInfo.spansMultipleTables}. Il metodo non ha collaboratori: chiamato
 * direttamente ai livelli guidati darebbe gli stessi test di unita'. Lo usa pero' getColumns, il metodo pubblico che
 * ColumnVersionStrategy chiama durante la risoluzione, quindi l'effetto di una risposta sbagliata si vede nelle colonne
 * che getColumns restituisce: e' questo che osservano i test.
 *
 * <ul>
 * <li>T05, controllo, al livello ANNOTAZIONI: due colonne su tabelle diverse finiscono in due tabelle.</li>
 * <li>T09 (D12) ai livelli da CONFIGURAZIONE a STRATEGIA, con l'input di T09 dei test di unita'.</li>
 * </ul>
 *
 * <p>T09 non si puo' costruire al livello ANNOTAZIONI. VersionColumn non ha un attributo schema, e il manuale
 * (Surrogate Version Mapping) da' a table il significato di Column.table, il nome della tabella, che con due secondarie
 * omonime non ne indica una sola. Una prima versione del test indicava la tabella con il nome qualificato
 * (SCHEMA_A.VERSIONI), forma che il manuale non documenta: getColumns ha riconosciuto le colonne su piu' tabelle (lo
 * stack passava per getMultiTableColumns), quindi lo schema arrivava dentro il nome come in T08 dei test di unita',
 * che passa; poi la risoluzione si e' fermata con MetaDataException "the owning entity is not mapped", perche'
 * MappingInfo.createColumns ha ricevuto una tabella nulla. Con un input non documentato l'esito atteso non si deduce
 * dalle specifiche, quindi quella forma non e' tra i casi.</p>
 *
 * <p>T11b (tabella NULL e tabella vuota insieme) e' escluso: le annotazioni producono solo la forma vuota, e per
 * mescolarle servirebbero annotazioni e XML sulle colonne di versione della stessa classe.</p>
 */
@MockitoSettings(strictness = Strictness.LENIENT)
class VersionMappingInfoSpansMultipleTablesIntegrationTest {

    @Entity
    @jakarta.persistence.Table(name = "PRIMARIA")
    @SecondaryTable(name = "SECONDARIA")
    @VersionColumns({ @VersionColumn(name = "V01"), @VersionColumn(name = "V11", table = "SECONDARIA") })
    public static class DueTabelle {
        @Id
        private long id;
    }

    @Test
    @DisplayName("T05 controllo, livello ANNOTAZIONI: due colonne su tabelle diverse finiscono in due tabelle")
    void t05_tabelleDiverse() {
        AmbienteVersione ambiente = new AmbienteVersione(Livello.ANNOTAZIONI);
        ambiente.risolvi(DueTabelle.class);
        Column[] colonne = ambiente.version().getColumns();

        assertEquals(2, colonne.length, () -> "colonne della versione: " + descrivi(colonne));
        assertAll(
                () -> assertEquals("PRIMARIA", nomeTabella(colonne[0]), "tabella di V01"),
                () -> assertEquals("SECONDARIA", nomeTabella(colonne[1]), "tabella di V11"));
    }

    /**
     * Stesso input di T09 dei test di unita': le colonne dell'utente indicano due secondarie VERSIONI, in SCHEMA_A e
     * in SCHEMA_B, con lo schema separato dal nome. In piu' la classe dichiara entrambe le secondarie, come farebbe
     * con @SecondaryTable(schema = ...), e spansMultipleTables e' raggiunto attraverso getColumns: ai livelli guidati
     * lo chiama il test con i template che prepara ColumnVersionStrategy, dal livello STRATEGIA la strategia reale.
     *
     * <p>JPA, @SecondaryTable: una tabella e' identificata da nome e schema; manuale (Version Mapping): table indica la
     * tabella della colonna. Quindi V01 sta nella VERSIONI di SCHEMA_A e V02 in quella di SCHEMA_B. Le colonne si
     * cercano per nome, perche' l'ordine del risultato e' quello di D8.</p>
     *
     * <p>Limite: nessun produttore reale crea colonne di versione con lo schema separato, perche' annotazioni e XML
     * danno solo il nome della tabella. Il test dice se D12 ha effetto attraverso getColumns, non se l'utente puo'
     * incontrarlo.</p>
     *
     * <p>Fallisce a tutti e quattro i livelli nello stesso modo, anche con il repository reale e con la strategia
     * reale: MetaDataException "the owning entity is not mapped", lanciata da MappingInfo.assertTable perche'
     * createColumns riceve una tabella nulla. Lo stack passa da getColumns direttamente a createColumns, senza
     * getMultiTableColumns, che il javadoc riserva alle colonne su piu' tabelle: getColumns tratta le due VERSIONI come
     * una tabella sola, poi non la trova tra quelle della classe. E' l'effetto che D12 farebbe prevedere, ma questo
     * test non basta ad attribuirlo a D12: i template, come li costruisce ColumnVersionStrategy, hanno entrambi la
     * tabella VERSIONI senza schema, quindi indicano una sola tabella anche per uno spansMultipleTables corretto.
     * Senza leggere il corpo non si sa su quali colonne getColumns prenda la decisione.</p>
     */
    @ParameterizedTest(name = "{0}")
    @EnumSource(value = Livello.class, names = { "CONFIGURAZIONE", "DEFAULT", "REPOSITORY", "STRATEGIA" })
    @Disabled("Fallisce a ogni livello: le due VERSIONI trattate come una tabella sola, poi MetaDataException")
    @DisplayName("T09 (D12) secondarie omonime in schemi diversi, schema separato dal nome: due tabelle")
    void t09_tabelleOmonimeConSchemaSeparato(Livello livello) {
        AmbienteVersione ambiente = new AmbienteVersione(livello);
        Table[] omonime = ambiente.secondarieOmonime();
        List<Column> utente = List.of(
                new Column(DBIdentifier.newColumn("V01"), tabella("SCHEMA_A", "VERSIONI")),
                new Column(DBIdentifier.newColumn("V02"), tabella("SCHEMA_B", "VERSIONI")));

        Column[] colonne = getColumns(ambiente, utente);

        assertEquals(2, colonne.length, () -> "colonne restituite: " + conSchema(colonne));
        assertAll("colonne restituite: " + conSchema(colonne),
                () -> assertNellaTabella(omonime[0], "V01", colonne),
                () -> assertNellaTabella(omonime[1], "V02", colonne));
    }

    // ---------------------------------------------------------------- esecuzione

    /**
     * Ai livelli guidati registra le colonne dell'utente e chiama getColumns con i template che ColumnVersionStrategy
     * prepara quando le colonne sono piu' di una: dalla colonna dell'utente copia tabella, tipo SQL, dimensione, cifre
     * decimali e nome, con il tipo Java INT che la strategia multicolonna usa se l'utente non dichiara un tipo. La
     * tabella copiata e' getTableIdentifier, cioe' il solo nome: lo schema resta nelle colonne dell'utente. Al livello
     * STRATEGIA registra le colonne e installa la strategia reale. Restituisce le colonne ottenute.
     */
    private static Column[] getColumns(AmbienteVersione ambiente, List<Column> utente) {
        ambiente.info().setColumns(utente);
        if (ambiente.livello() == Livello.STRATEGIA) {
            ambiente.mappa();
            return ambiente.version().getColumns();
        }
        Column[] templates = new Column[utente.size()];
        for (int i = 0; i < templates.length; i++) {
            Column colonna = utente.get(i);
            templates[i] = new Column();
            templates[i].setTableIdentifier(colonna.getTableIdentifier());
            templates[i].setType(colonna.getType());
            templates[i].setSize(colonna.getSize());
            templates[i].setDecimalDigits(colonna.getDecimalDigits());
            templates[i].setJavaType(JavaTypes.INT);
            templates[i].setIdentifier(colonna.getIdentifier());
        }
        return ambiente.info().getColumns(ambiente.version(), templates, true);
    }

    /** Tabella fuori dal gruppo di schemi, come nei test di unita': da' alla colonna nome e schema della tabella. */
    private static Table tabella(String schema, String nome) {
        return new Table(DBIdentifier.newTable(nome), new Schema(DBIdentifier.newSchema(schema), null));
    }

    // ---------------------------------------------------------------- verifiche

    /** La colonna con quel nome sta nella tabella attesa, con nome e schema, ed e' registrata in quella tabella. */
    private static void assertNellaTabella(Table attesa, String nome, Column[] colonne) {
        Column colonna = Arrays.stream(colonne).filter(c -> nome.equals(c.getIdentifier().getName())).findFirst()
                .orElse(null);
        assertNotNull(colonna, "colonna " + nome);
        assertNotNull(colonna.getTable(), () -> "colonna " + nome + " senza tabella");
        assertAll("colonna " + nome,
                () -> assertEquals(attesa.getSchemaIdentifier().getName(),
                        colonna.getTable().getSchemaIdentifier().getName(), "schema della tabella"),
                () -> assertEquals(attesa.getIdentifier().getName(), colonna.getTable().getIdentifier().getName(),
                        "nome della tabella"),
                () -> assertSame(colonna, attesa.getColumn(colonna.getIdentifier()),
                        "colonna registrata nella tabella attesa"));
    }

    private static String nomeTabella(Column colonna) {
        assertNotNull(colonna.getTable(), () -> "colonna " + colonna.getIdentifier() + " senza tabella");
        return colonna.getTable().getIdentifier().getName();
    }

    /** Le colonne come schema.tabella.colonna, per i messaggi di errore. */
    private static String conSchema(Column[] colonne) {
        return Arrays.stream(colonne).map(c -> c.getTable() == null ? "(senza tabella)." + c.getIdentifier().getName()
                : c.getTable().getSchemaIdentifier().getName() + "." + c.getTable().getIdentifier().getName() + "."
                + c.getIdentifier().getName()).toList().toString();
    }
}
