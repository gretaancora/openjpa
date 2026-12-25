package org.apache.openjpa.persistence;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class XMLPersistenceMetaDataParserRandoopTest1 {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test501");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test502");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test503");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test504");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test505");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test506");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test507");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test508");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test509");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test510");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test511");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test512");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test513");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test514");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test515");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test516");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test517");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test518");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test519");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test520");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test521");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test522");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test523");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test524");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test525");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test526");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test527");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test528");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test529");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test530");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test531");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test532");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test533");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test534");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test535");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test536");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test537");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test538");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test539");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test540");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test541");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test542");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test543");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test544");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test545");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test546");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test547");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test548");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test549");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test550");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test551");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test552");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test553");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test554");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test555");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test556");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test557");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test558");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test559");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test560");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test561");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test562");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test563");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test564");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test565");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test566");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test567");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test568");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test569");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test570");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test571");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test572");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test573");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test574");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test575");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test576");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test577");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test578");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test579");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test580");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test581");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test582");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test583");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test584");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test585");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test586");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test587");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test588");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test589");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test590");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test591");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test592");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test593");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test594");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test595");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test596");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest1.test597");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }
}

