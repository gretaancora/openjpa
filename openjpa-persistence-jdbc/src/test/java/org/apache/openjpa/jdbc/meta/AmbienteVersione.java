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

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.Mockito.RETURNS_SMART_NULLS;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockingDetails;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.openjpa.jdbc.conf.JDBCConfiguration;
import org.apache.openjpa.jdbc.conf.JDBCConfigurationImpl;
import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.identifier.QualifiedDBIdentifier;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.ColumnIO;
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.SchemaGroup;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.jdbc.sql.DerbyDictionary;
import org.apache.openjpa.persistence.PersistenceProductDerivation;
import org.apache.openjpa.persistence.jdbc.PersistenceMappingDefaults;
import org.junit.jupiter.api.function.Executable;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.stubbing.Answer;

/**
 * Ambiente dei test di integrazione bottom-up di {@link VersionMappingInfo}.
 *
 * <p>I livelli sono cumulativi: ognuno sostituisce con il modulo reale uno degli stub dei test di unita'. Ai primi
 * quattro livelli la classe ha la tabella primaria PRIMARIA e dichiara le secondarie SECONDARIA e SECONDARIA_2, tutte
 * nello schema SCH, con in piu' la tabella ESTRANEA non dichiarata. Su richiesta del test la classe dichiara anche
 * due secondarie omonime in schemi diversi ({@link #secondarieOmonime()}). Al livello ANNOTAZIONI tabelle e colonne
 * vengono dalle annotazioni dell'entita' risolta.</p>
 */
final class AmbienteVersione {

    /** Livelli di integrazione, dal piu' interno al piu' esterno. */
    enum Livello {
        /**
         * Configurazione reale ({@link JDBCConfigurationImpl} con la specifica JPA e il dizionario Derby, senza
         * connessione), che fornisce anche il dizionario. Classe, repository e default di mapping restano gli stub
         * dei test di unita'.
         */
        CONFIGURAZIONE,
        /** In piu': default di mapping reali ({@link PersistenceMappingDefaults}). */
        DEFAULT,
        /**
         * In piu': {@link MappingRepository}, {@link ClassMapping}, {@link Version} e {@link VersionMappingInfo}
         * creati dal repository reale. Il test chiama ancora il metodo come nei test di unita'.
         */
        REPOSITORY,
        /**
         * In piu': la strategia di versione scelta dai default reali prepara i template e chiama getColumns, come
         * durante la risoluzione del mapping. Le colonne dell'utente le imposta ancora il test.
         */
        STRATEGIA,
        /**
         * In piu': le colonne dell'utente vengono da @VersionColumns, lette dal parser reale; il repository risolve il
         * mapping con {@link MappingStrategyInstaller}, che adatta lo schema come lo strumento di mapping.
         */
        ANNOTAZIONI
    }

    /** Classe descritta dai primi quattro livelli: senza annotazioni e senza campo di versione. */
    static class Author {
    }

    private final Livello livello;
    private final ClassLoader loader = AmbienteVersione.class.getClassLoader();
    private final JDBCConfigurationImpl conf;
    private final MappingRepository repos;

    private ClassMapping classe;
    private Version version;
    private VersionMappingInfo info;
    private Table primaria;
    private Table secondaria;
    private Table secondaria2;
    private SchemaGroup gruppo;

    AmbienteVersione(Livello livello) {
        this.livello = livello;

        // come un'applicazione JPA su Derby: derivazioni di prodotto attive, nessuna proprieta' globale
        conf = new JDBCConfigurationImpl(true, false);
        conf.setSpecification(PersistenceProductDerivation.SPEC_JPA);
        conf.setDBDictionary("derby");

        if (livello == Livello.ANNOTAZIONI) {
            repos = conf.newMappingRepositoryInstance();
            repos.setStrategyInstaller(new MappingStrategyInstaller(repos));
            ambienteImpostato();
            return;
        }
        if (livello.compareTo(Livello.REPOSITORY) < 0) {
            gruppo = new SchemaGroup();
            tabelle();
            repos = repositoryFinto();
            classe = classeFinta();
            version = new Version(classe);
            when(classe.getVersion()).thenReturn(version);
            info = version.getMappingInfo();
        } else {
            repos = conf.newMappingRepositoryInstance();
            gruppo = repos.getSchemaGroup();
            tabelle();
            classe = (ClassMapping) repos.addMetaData(Author.class);
            classe.setTable(primaria);
            dichiaraSecondarie(classe.getMappingInfo());
            version = classe.getVersion();
            info = version.getMappingInfo();
        }
        ambienteImpostato();
    }

    Livello livello() {
        return livello;
    }

    /** Vero ai livelli in cui il test chiama direttamente il metodo, come nei test di unita'. */
    boolean guidato() {
        return livello.compareTo(Livello.STRATEGIA) < 0;
    }

    JDBCConfiguration configurazione() {
        return conf;
    }

    MappingRepository repository() {
        return repos;
    }

    ClassMapping classe() {
        return classe;
    }

    Version version() {
        return version;
    }

    VersionMappingInfo info() {
        return info;
    }

    /** Tabella primaria della classe; al livello ANNOTAZIONI quella dell'entita' risolta. */
    Table primaria() {
        return primaria;
    }

    Table secondaria() {
        return secondaria;
    }

    Table secondaria2() {
        return secondaria2;
    }

    /**
     * Il ColumnIO che conta: ai livelli guidati quello delle informazioni, dal livello STRATEGIA quello che la
     * strategia ha copiato nella versione e che il runtime consulta in inserimento e aggiornamento.
     */
    ColumnIO columnIO() {
        return guidato() ? info.getColumnIO() : version.getColumnIO();
    }

    /** Solo al livello STRATEGIA: installa sulla versione la strategia scelta dai default, adattando lo schema. */
    void mappa() {
        assertEquals(Livello.STRATEGIA, livello, "solo il livello STRATEGIA installa la strategia");
        Object strategia = repos.getMappingDefaults().getStrategy(version, true);
        assertTrue(strategia instanceof VersionStrategy, () -> "strategia scelta dai default: " + strategia);
        version.setStrategy((VersionStrategy) strategia, true);
    }

    /** Solo al livello ANNOTAZIONI: risolve il mapping dell'entita' come lo strumento di mapping. */
    ClassMapping risolvi(Class<?> entita) {
        assertEquals(Livello.ANNOTAZIONI, livello, "solo il livello ANNOTAZIONI risolve le entita'");
        classe = repos.getMapping(entita, loader, true);
        version = classe.getVersion();
        info = version.getMappingInfo();
        primaria = classe.getTable();
        assertNotNull(version.getStrategy(), "strategia di versione installata dalla risoluzione");
        return classe;
    }

    /**
     * Non al livello ANNOTAZIONI: aggiunge gli schemi SCHEMA_A e SCHEMA_B, ognuno con una tabella VERSIONI, e la classe
     * le dichiara come secondarie con l'identificatore qualificato schema.tabella, come fa il parser delle annotazioni
     * per @SecondaryTable(name = "VERSIONI", schema = ...). Restituisce le due tabelle, nell'ordine degli schemi.
     */
    Table[] secondarieOmonime() {
        assertTrue(livello != Livello.ANNOTAZIONI, "con le annotazioni le tabelle vengono dall'entita'");
        String[] schemi = { "SCHEMA_A", "SCHEMA_B" };
        Table[] omonime = new Table[schemi.length];
        QualifiedDBIdentifier[] percorsi = new QualifiedDBIdentifier[schemi.length];
        for (int i = 0; i < schemi.length; i++) {
            DBIdentifier schema = DBIdentifier.newSchema(schemi[i]);
            DBIdentifier nome = DBIdentifier.newTable("VERSIONI");
            omonime[i] = gruppo.addSchema(schema).addTable(nome);
            percorsi[i] = QualifiedDBIdentifier.newPath(schema, nome);
            classe.getMappingInfo().addSecondaryTable(percorsi[i]);
        }
        DBIdentifier[] dichiarate = version.getClassMapping().getMappingInfo().getSecondaryTableIdentifiers();
        assertAll("secondarie omonime",
                () -> assertNotSame(omonime[0], omonime[1], "due tabelle distinte"),
                () -> assertSame(omonime[0], gruppo.findTable(percorsi[0]), "SCHEMA_A.VERSIONI trovata nel gruppo"),
                () -> assertSame(omonime[1], gruppo.findTable(percorsi[1]), "SCHEMA_B.VERSIONI trovata nel gruppo"),
                () -> assertEquals(4, dichiarate.length, "secondarie dichiarate: le due di SCH e le due omonime"),
                () -> assertSame(percorsi[0], dichiarate[2], "SCHEMA_A.VERSIONI dichiarata"),
                () -> assertSame(percorsi[1], dichiarate[3], "SCHEMA_B.VERSIONI dichiarata"));
        return omonime;
    }

    /** Solo ai livelli guidati: la classe non ha una tabella primaria. */
    void senzaTabellaPrimaria() {
        assertTrue(guidato(), "solo ai livelli guidati");
        if (mockingDetails(classe).isMock()) {
            when(classe.getTable()).thenReturn(null);
        } else {
            classe.setTable(null);
        }
        assertNull(version.getClassMapping().getTable(), "classe senza tabella primaria");
    }

    // ---------------------------------------------------------------- rifiuto di un input non valido

    /**
     * L'azione fallisce con un'eccezione del tipo indicato, anche avvolta da altre come accade durante la
     * risoluzione, e la causa prima non e' un errore di programmazione ne' del setup.
     */
    static void assertRifiutato(Class<? extends Throwable> tipo, Executable azione) {
        Throwable e = assertThrows(Exception.class, azione);
        List<Throwable> catena = new ArrayList<>();
        for (Throwable t = e; t != null && !catena.contains(t); t = t.getCause()) {
            catena.add(t);
        }
        Throwable radice = catena.get(catena.size() - 1);
        assertAll("eccezione " + e,
                () -> assertFalse(radice instanceof NullPointerException || radice instanceof ClassCastException
                        || radice instanceof MockitoException, () -> "causa prima che non dipende dal valore: " + radice),
                () -> assertTrue(catena.stream().anyMatch(tipo::isInstance),
                        () -> "nessuna eccezione della catena e' " + tipo.getSimpleName()));
    }

    // ---------------------------------------------------------------- costruzione

    private void tabelle() {
        Schema schema = gruppo.addSchema(DBIdentifier.newSchema("SCH"));
        primaria = schema.addTable(DBIdentifier.newTable("PRIMARIA"));
        secondaria = schema.addTable(DBIdentifier.newTable("SECONDARIA"));
        secondaria2 = schema.addTable(DBIdentifier.newTable("SECONDARIA_2"));
        schema.addTable(DBIdentifier.newTable("ESTRANEA"));
    }

    private static void dichiaraSecondarie(ClassMappingInfo infoClasse) {
        infoClasse.addSecondaryTable(DBIdentifier.newTable("SECONDARIA"));
        infoClasse.addSecondaryTable(DBIdentifier.newTable("SECONDARIA_2"));
    }

    /**
     * Il repository dei test di unita', con la configurazione reale e il dizionario che questa fornisce. I metodi new*
     * creano soltanto oggetti e restano quelli veri: cosi' la versione riceve le sue informazioni di mapping da
     * newMappingInfo, che e' protected e quindi non si puo' stubbare da un altro package.
     */
    private MappingRepository repositoryFinto() {
        MappingDefaults defaults;
        if (livello == Livello.CONFIGURAZIONE) {
            // nessuna strategia di default: ogni strategia della versione e' una scelta esplicita
            defaults = mock(MappingDefaults.class);
            when(defaults.getStrategy(any(Version.class), anyBoolean())).thenReturn(null);
        } else {
            defaults = conf.getMappingDefaultsInstance();
        }
        Answer<Object> risposta = i -> i.getMethod().getName().startsWith("new") ? i.callRealMethod()
                : RETURNS_SMART_NULLS.answer(i);
        MappingRepository finto = mock(MappingRepository.class, risposta);
        when(finto.getConfiguration()).thenReturn(conf);
        when(finto.getDBDictionary()).thenReturn(conf.getDBDictionaryInstance());
        when(finto.getMappingDefaults()).thenReturn(defaults);
        when(finto.getSchemaGroup()).thenReturn(gruppo);
        when(finto.getLog()).thenReturn(conf.getLog(JDBCConfiguration.LOG_METADATA));
        return finto;
    }

    /** La classe dei test di unita': mappata, senza superclassi, senza campo di versione e non incorporata. */
    private ClassMapping classeFinta() {
        ClassMappingInfo infoClasse = new ClassMappingInfo();
        dichiaraSecondarie(infoClasse);
        ClassMapping finta = mock(ClassMapping.class, RETURNS_SMART_NULLS);
        doReturn(Author.class).when(finta).getDescribedType();
        when(finta.getTypeAlias()).thenReturn("Author");
        when(finta.getMappingRepository()).thenReturn(repos);
        when(finta.getRepository()).thenReturn(repos);
        when(finta.getMappingInfo()).thenReturn(infoClasse);
        when(finta.getTable()).thenReturn(primaria);
        when(finta.isMapped()).thenReturn(true);
        when(finta.getPCSuperclassMapping()).thenReturn(null);
        when(finta.getMappedPCSuperclassMapping()).thenReturn(null);
        when(finta.getJoinablePCSuperclassMapping()).thenReturn(null);
        when(finta.getEmbeddingMetaData()).thenReturn(null);
        when(finta.getVersionFieldMapping()).thenReturn(null);
        return finta;
    }

    /** Controlla l'ambiente del livello: cosi' un errore del setup non viene scambiato per un difetto. */
    private void ambienteImpostato() {
        boolean repositoryReale = livello.compareTo(Livello.REPOSITORY) >= 0;
        boolean defaultReali = livello.compareTo(Livello.DEFAULT) >= 0;
        List<Executable> controlli = new ArrayList<>(List.of(
                () -> assertSame(conf, repos.getConfiguration(), "configurazione del repository"),
                () -> assertTrue(repos.getDBDictionary() instanceof DerbyDictionary, "dizionario Derby"),
                () -> assertEquals(repositoryReale, !mockingDetails(repos).isMock(), "repository reale"),
                () -> assertEquals(defaultReali, repos.getMappingDefaults() instanceof PersistenceMappingDefaults,
                        "default di mapping JPA reali")));
        if (livello == Livello.ANNOTAZIONI) {
            controlli.add(() -> assertTrue(repos.getStrategyInstaller().isAdapting(), "installatore che adatta"));
        } else {
            controlli.add(() -> assertSame(version, version.getClassMapping().getVersion(), "versione della classe"));
            controlli.add(() -> assertSame(info, version.getMappingInfo(), "informazioni della versione"));
            controlli.add(() -> assertSame(primaria, version.getClassMapping().getTable(), "tabella primaria"));
            controlli.add(() -> assertEquals(List.of("SECONDARIA", "SECONDARIA_2"),
                    Arrays.stream(version.getClassMapping().getMappingInfo().getSecondaryTableIdentifiers())
                            .map(DBIdentifier::getName).toList(), "tabelle secondarie dichiarate"));
            controlli.add(() -> assertNull(version.getStrategy(), "versione ancora senza strategia"));
            controlli.add(() -> assertEquals(0, version.getColumns().length, "versione ancora senza colonne"));
            controlli.add(() -> assertEquals(0, info.getColumns().size(), "informazioni ancora vuote"));
        }
        assertAll("ambiente " + livello, controlli.stream());
    }

    /** Le colonne come tabella.colonna, per i messaggi di errore. */
    static String descrivi(Column[] colonne) {
        return Arrays.stream(colonne).map(c -> (c.getTable() == null ? c.getTableIdentifier()
                : c.getTable().getIdentifier()).getName() + "." + c.getIdentifier().getName()).toList().toString();
    }
}
 