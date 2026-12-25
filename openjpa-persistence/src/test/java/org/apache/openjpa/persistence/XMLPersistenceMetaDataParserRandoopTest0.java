package org.apache.openjpa.persistence;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class XMLPersistenceMetaDataParserRandoopTest0 {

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
    public void test001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test001");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_CASCADE_REF;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "cascade-refresh" + "'", str0, "cascade-refresh");
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test002");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test003");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_CASCADE_MER;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "cascade-merge" + "'", str0, "cascade-merge");
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test004");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_PKG;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "package" + "'", str0, "package");
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test005");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_ACCESS;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "access" + "'", str0, "access");
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test006");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_LISTENER;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "entity-listener" + "'", str0, "entity-listener");
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test007");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_DELIM_IDS;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "delimited-identifiers" + "'", str0, "delimited-identifiers");
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test008");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_CASCADE_DET;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "cascade-detach" + "'", str0, "cascade-detach");
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test009");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_XML_MAP_META_COMPLETE;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "xml-mapping-metadata-complete" + "'", str0, "xml-mapping-metadata-complete");
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test010");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_PU_DEF;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "persistence-unit-defaults" + "'", str0, "persistence-unit-defaults");
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test011");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_CASCADE_ALL;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "cascade-all" + "'", str0, "cascade-all");
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test012");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test013");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_PU_META;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "persistence-unit-metadata" + "'", str0, "persistence-unit-metadata");
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test014");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.localDBIdentifiers localDBIdentifiers0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.localDBIdentifiers.SEQUENCE_GEN_SCHEMA;
        java.lang.Class<?> wildcardClass1 = localDBIdentifiers0.getClass();
        org.junit.Assert.assertTrue("'" + localDBIdentifiers0 + "' != '" + org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.localDBIdentifiers.SEQUENCE_GEN_SCHEMA + "'", localDBIdentifiers0.equals(org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.localDBIdentifiers.SEQUENCE_GEN_SCHEMA));
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test015");
        org.apache.openjpa.conf.OpenJPAConfiguration openJPAConfiguration0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser1 = new org.apache.openjpa.persistence.XMLPersistenceMetaDataParser(openJPAConfiguration0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.conf.OpenJPAConfiguration.getLog(String)\" because \"conf\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test016");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test017");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_CASCADE_PER;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "cascade-persist" + "'", str0, "cascade-persist");
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test018");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_CASCADE_REM;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "cascade-remove" + "'", str0, "cascade-remove");
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test019");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_ATTRS;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "attributes" + "'", str0, "attributes");
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test020");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test021");
        java.lang.String str0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.ELEM_CASCADE;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "cascade" + "'", str0, "cascade");
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test022");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test023");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test024");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test025");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test026");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test027");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test028");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test029");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.localDBIdentifiers localDBIdentifiers0 = org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.localDBIdentifiers.SEQUENCE_GEN_SEQ_NAME;
        java.lang.Class<?> wildcardClass1 = localDBIdentifiers0.getClass();
        org.junit.Assert.assertTrue("'" + localDBIdentifiers0 + "' != '" + org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.localDBIdentifiers.SEQUENCE_GEN_SEQ_NAME + "'", localDBIdentifiers0.equals(org.apache.openjpa.persistence.XMLPersistenceMetaDataParser.localDBIdentifiers.SEQUENCE_GEN_SEQ_NAME));
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test030");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test031");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test032");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test033");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test034");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test035");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test036");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test037");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test038");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test039");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test040");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test041");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test042");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test043");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test044");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test045");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test046");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test047");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test048");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test049");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test050");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test051");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test052");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test053");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test054");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test055");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test056");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test057");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test058");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test059");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test060");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test061");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test062");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test063");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test064");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test065");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test066");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test067");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test068");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test069");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test070");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test071");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test072");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test073");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test074");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test075");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test076");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test077");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test078");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test079");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test080");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test081");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test082");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test083");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test084");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test085");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test086");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test087");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test088");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test089");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test090");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test091");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test092");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test093");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test094");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test095");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test096");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test097");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test098");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test099");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test100");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test101");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test102");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test103");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test104");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test105");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test106");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test107");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test108");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test109");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test110");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test111");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test112");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test113");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test114");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test115");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test116");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test117");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test118");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test119");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test120");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test121");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test122");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test123");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test124");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test125");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test126");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test127");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test128");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test129");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test130");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test131");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test132");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test133");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test134");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test135");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test136");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test137");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test138");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test139");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test140");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test141");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test142");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test143");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test144");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test145");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test146");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test147");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test148");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test149");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test150");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test151");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test152");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test153");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test154");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test155");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test156");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test157");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test158");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test159");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test160");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test161");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test162");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test163");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test164");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test165");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test166");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test167");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test168");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test169");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test170");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test171");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test172");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test173");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test174");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test175");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test176");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test177");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test178");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test179");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test180");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test181");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test182");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test183");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test184");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test185");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test186");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test187");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test188");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test189");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test190");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test191");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test192");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test193");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test194");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test195");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test196");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test197");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test198");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test199");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test200");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test201");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test202");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test203");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test204");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test205");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test206");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test207");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test208");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test209");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test210");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test211");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test212");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test213");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test214");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test215");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test216");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test217");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test218");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test219");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test220");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test221");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test222");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test223");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test224");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test225");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test226");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test227");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test228");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test229");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test230");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test231");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test232");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test233");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test234");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test235");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test236");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test237");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test238");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test239");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test240");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test241");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test242");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test243");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test244");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test245");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test246");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test247");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test248");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test249");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test250");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test251");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test252");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test253");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test254");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test255");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test256");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test257");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test258");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test259");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test260");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test261");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test262");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test263");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test264");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test265");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test266");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test267");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test268");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test269");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test270");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test271");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test272");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test273");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test274");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test275");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test276");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test277");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test278");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test279");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test280");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test281");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test282");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test283");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test284");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test285");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test286");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test287");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test288");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test289");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test290");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test291");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test292");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test293");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test294");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test295");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test296");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test297");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test298");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test299");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test300");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test301");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test302");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test303");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test304");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test305");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test306");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test307");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test308");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test309");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test310");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test311");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test312");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test313");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test314");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test315");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test316");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test317");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test318");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test319");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test320");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test321");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test322");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test323");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test324");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test325");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test326");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test327");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test328");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test329");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test330");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test331");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test332");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test333");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test334");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test335");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test336");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test337");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test338");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test339");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test340");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test341");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test342");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test343");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test344");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test345");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test346");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test347");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test348");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test349");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test350");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test351");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test352");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test353");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test354");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test355");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test356");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test357");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test358");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test359");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test360");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test361");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test362");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test363");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test364");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test365");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test366");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "persistence-unit-defaults", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test367");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test368");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test369");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test370");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test371");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test372");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test373");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test374");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test375");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test376");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test377");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test378");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test379");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test380");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test381");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test382");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test383");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test384");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test385");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test386");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test387");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test388");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test389");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test390");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test391");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test392");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test393");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test394");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade-merge", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test395");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test396");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "persistence-unit-defaults", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test397");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test398");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test399");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test400");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test401");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test402");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test403");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test404");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test405");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test406");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test407");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test408");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test409");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test410");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test411");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test412");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test413");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test414");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test415");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test416");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test417");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test418");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test419");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test420");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test421");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test422");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "delimited-identifiers", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test423");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test424");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test425");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test426");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test427");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test428");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test429");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test430");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test431");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test432");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test433");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test434");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test435");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test436");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test437");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test438");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test439");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test440");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test441");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test442");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test443");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade-persist", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test444");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test445");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test446");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test447");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade-refresh", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test448");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test449");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test450");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade-detach", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test451");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test452");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test453");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test454");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test455");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test456");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test457");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test458");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test459");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "cascade-remove", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test460");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test461");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test462");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test463");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-refresh", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test464");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test465");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "cascade-all", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test466");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "entity-listener", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test467");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test468");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "entity-listener", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test469");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test470");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test471");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade-remove", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test472");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "xml-mapping-metadata-complete", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test473");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-persist", "cascade-persist", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test474");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("xml-mapping-metadata-complete", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test475");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("entity-listener", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test476");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-detach", "", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test477");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade-detach", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test478");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "package", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test479");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "hi!", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test480");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("hi!", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test481");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test482");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade", "xml-mapping-metadata-complete", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test483");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test484");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "attributes", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test485");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-all", "hi!", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test486");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "persistence-unit-metadata", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test487");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade-all", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test488");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "persistence-unit-metadata", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test489");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test490");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "package", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test491");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-defaults", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test492");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "delimited-identifiers", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test493");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("delimited-identifiers", "access", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test494");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test495");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("package", "cascade-merge", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test496");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("persistence-unit-metadata", "cascade", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test497");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-remove", "attributes", false, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test498");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("cascade-merge", "access", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test499");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("access", "cascade-refresh", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }

    @Test
    public void test500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopTest0.test500");
        java.lang.ClassLoader classLoader3 = null;
        java.lang.Class<?> wildcardClass4 = org.apache.openjpa.lib.meta.CFMetaDataParser.classForName("attributes", "cascade", true, classLoader3);
        org.junit.Assert.assertNull(wildcardClass4);
    }
}

