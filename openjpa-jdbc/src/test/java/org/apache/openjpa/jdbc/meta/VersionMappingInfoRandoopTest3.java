package org.apache.openjpa.jdbc.meta;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class VersionMappingInfoRandoopTest3 {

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
    public void test1501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1501");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        versionMappingInfo0.setImplicitRelation(false);
        org.apache.openjpa.jdbc.schema.Index index9 = null;
        versionMappingInfo0.setIndex(index9);
        org.apache.openjpa.meta.MetaDataContext metaDataContext11 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext11, true);
        org.apache.openjpa.jdbc.schema.Index index14 = null;
        versionMappingInfo0.setIndex(index14);
        versionMappingInfo0.setJoinDirection((int) (byte) 10);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo18 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo18.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext21 = null;
        versionMappingInfo18.assertNoIndex(metaDataContext21, false);
        java.lang.String str24 = versionMappingInfo18.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext25 = null;
        versionMappingInfo18.assertNoIndex(metaDataContext25, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo28 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo28.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext31 = null;
        versionMappingInfo28.assertNoIndex(metaDataContext31, false);
        java.lang.String str34 = versionMappingInfo28.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext35 = null;
        versionMappingInfo28.assertNoJoin(metaDataContext35, true);
        versionMappingInfo28.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey39 = null;
        versionMappingInfo28.setForeignKey(foreignKey39);
        versionMappingInfo18.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo28);
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo28);
        boolean boolean43 = versionMappingInfo28.canForeignKey();
        versionMappingInfo28.setImplicitRelation(true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "hi!" + "'", str24, "hi!");
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "hi!" + "'", str34, "hi!");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
    }

    @Test
    public void test1502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1502");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier4 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList5 = versionMappingInfo0.getColumns(dBIdentifier4);
        boolean boolean6 = versionMappingInfo0.hasSchemaComponents();
        versionMappingInfo0.setCanUnique(true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.meta.MetaDataContext metaDataContext13 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext13, false);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey16 = versionMappingInfo0.getForeignKey();
        org.apache.openjpa.jdbc.meta.Version version17 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo18 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo18.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList21 = versionMappingInfo18.getColumns();
        versionMappingInfo18.setCanForeignKey(false);
        versionMappingInfo18.setCanUnique(false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo26 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean27 = versionMappingInfo26.canUnique();
        org.apache.openjpa.jdbc.schema.Index index28 = versionMappingInfo26.getIndex();
        org.apache.openjpa.jdbc.schema.Index index29 = null;
        versionMappingInfo26.setIndex(index29);
        org.apache.openjpa.jdbc.meta.Version version31 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo32 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo32.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList35 = versionMappingInfo32.getColumns();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey36 = null;
        versionMappingInfo32.setForeignKey(foreignKey36);
        org.apache.openjpa.jdbc.schema.Index index38 = null;
        versionMappingInfo32.setIndex(index38);
        boolean boolean40 = versionMappingInfo32.canIndex();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo41 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean42 = versionMappingInfo41.canUnique();
        org.apache.openjpa.jdbc.schema.Index index43 = versionMappingInfo41.getIndex();
        org.apache.openjpa.jdbc.schema.Index index44 = null;
        versionMappingInfo41.setIndex(index44);
        versionMappingInfo41.setStrategy("hi!");
        versionMappingInfo41.setCanForeignKey(true);
        org.apache.openjpa.jdbc.meta.Version version50 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo51 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean52 = versionMappingInfo51.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray53 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean54 = versionMappingInfo51.spansMultipleTables(columnArray53);
        org.apache.openjpa.jdbc.schema.Index index56 = versionMappingInfo41.getIndex(version50, columnArray53, false);
        boolean boolean57 = versionMappingInfo32.spansMultipleTables(columnArray53);
        org.apache.openjpa.jdbc.schema.Index index59 = versionMappingInfo26.getIndex(version31, columnArray53, true);
        boolean boolean60 = versionMappingInfo18.spansMultipleTables(columnArray53);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column[] columnArray62 = versionMappingInfo0.getColumns(version17, columnArray53, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.jdbc.meta.Version.getClassMapping()\" because \"version\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNotNull(columnList5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNull(foreignKey16);
        org.junit.Assert.assertNotNull(columnList21);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNull(index28);
        org.junit.Assert.assertNotNull(columnList35);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNull(index43);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(columnArray53);
        org.junit.Assert.assertArrayEquals(columnArray53, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertNull(index56);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNull(index59);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
    }

    @Test
    public void test1503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1503");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        versionMappingInfo0.setCanUnique(false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo8 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo8.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext11 = null;
        versionMappingInfo8.assertNoIndex(metaDataContext11, false);
        java.lang.String str14 = versionMappingInfo8.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext15 = null;
        versionMappingInfo8.assertNoJoin(metaDataContext15, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo18 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo18.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList21 = versionMappingInfo18.getColumns();
        versionMappingInfo8.setColumns(columnList21);
        versionMappingInfo0.setColumns(columnList21);
        org.apache.openjpa.jdbc.schema.Index index24 = versionMappingInfo0.getIndex();
        boolean boolean25 = versionMappingInfo0.canUnique();
        versionMappingInfo0.clear();
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(columnList21);
        org.junit.Assert.assertNull(index24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test1504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1504");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        versionMappingInfo0.setCanUnique(false);
        org.apache.openjpa.meta.MetaDataContext metaDataContext8 = null;
        versionMappingInfo0.assertNoForeignKey(metaDataContext8, true);
        org.apache.openjpa.meta.MetaDataContext metaDataContext11 = null;
        versionMappingInfo0.assertNoForeignKey(metaDataContext11, true);
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext16 = null;
        versionMappingInfo0.assertNoForeignKey(metaDataContext16, true);
        versionMappingInfo0.setImplicitRelation(false);
    }

    @Test
    public void test1505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1505");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        versionMappingInfo0.setImplicitRelation(false);
        versionMappingInfo0.setStrategy("");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList11 = versionMappingInfo0.getColumns();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo0.getColumns();
        versionMappingInfo0.setCanUnique(true);
        versionMappingInfo0.setJoinDirection(10);
        versionMappingInfo0.setJoinDirection((int) (byte) -1);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList11);
        org.junit.Assert.assertNotNull(columnList12);
    }

    @Test
    public void test1506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1506");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier4 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList5 = versionMappingInfo0.getColumns(dBIdentifier4);
        boolean boolean6 = versionMappingInfo0.hasSchemaComponents();
        boolean boolean7 = versionMappingInfo0.canForeignKey();
        org.apache.openjpa.meta.MetaDataContext metaDataContext8 = null;
        versionMappingInfo0.assertNoUnique(metaDataContext8, false);
        org.apache.openjpa.meta.MetaDataContext metaDataContext11 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext11, true);
        versionMappingInfo0.clear();
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNotNull(columnList5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1507");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        versionMappingInfo0.setImplicitRelation(false);
        org.apache.openjpa.jdbc.schema.Index index9 = null;
        versionMappingInfo0.setIndex(index9);
        org.apache.openjpa.meta.MetaDataContext metaDataContext11 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext11, true);
        org.apache.openjpa.jdbc.schema.Index index14 = null;
        versionMappingInfo0.setIndex(index14);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList17 = versionMappingInfo0.getColumns("hi!");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo18 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo18.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext21 = null;
        versionMappingInfo18.assertNoIndex(metaDataContext21, false);
        java.lang.String str24 = versionMappingInfo18.getStrategy();
        boolean boolean25 = versionMappingInfo18.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray26 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean27 = versionMappingInfo18.spansMultipleTables(columnArray26);
        boolean boolean28 = versionMappingInfo0.spansMultipleTables(columnArray26);
        versionMappingInfo0.setCanForeignKey(true);
        int int31 = versionMappingInfo0.getJoinDirection();
        versionMappingInfo0.setJoinDirection(0);
        boolean boolean34 = versionMappingInfo0.canForeignKey();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList17);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "hi!" + "'", str24, "hi!");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(columnArray26);
        org.junit.Assert.assertArrayEquals(columnArray26, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
    }

    @Test
    public void test1508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1508");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        versionMappingInfo0.setImplicitRelation(false);
        org.apache.openjpa.jdbc.schema.Index index9 = null;
        versionMappingInfo0.setIndex(index9);
        org.apache.openjpa.meta.MetaDataContext metaDataContext11 = null;
        versionMappingInfo0.assertNoForeignKey(metaDataContext11, false);
        org.apache.openjpa.jdbc.meta.Version version14 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo15 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo15.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext18 = null;
        versionMappingInfo15.assertNoIndex(metaDataContext18, false);
        java.lang.String str21 = versionMappingInfo15.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext22 = null;
        versionMappingInfo15.assertNoIndex(metaDataContext22, true);
        org.apache.openjpa.jdbc.schema.Column[] columnArray25 = new org.apache.openjpa.jdbc.schema.Column[] {};
        java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column> columnList26 = new java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column>();
        boolean boolean27 = java.util.Collections.addAll((java.util.Collection<org.apache.openjpa.jdbc.schema.Column>) columnList26, columnArray25);
        versionMappingInfo15.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList26);
        org.apache.openjpa.meta.MetaDataContext metaDataContext29 = null;
        versionMappingInfo15.assertNoUnique(metaDataContext29, true);
        org.apache.openjpa.jdbc.meta.Version version32 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo33 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo33.setStrategy("hi!");
        org.apache.openjpa.jdbc.schema.Column[] columnArray36 = new org.apache.openjpa.jdbc.schema.Column[] {};
        java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column> columnList37 = new java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column>();
        boolean boolean38 = java.util.Collections.addAll((java.util.Collection<org.apache.openjpa.jdbc.schema.Column>) columnList37, columnArray36);
        versionMappingInfo33.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList37);
        org.apache.openjpa.jdbc.meta.Version version40 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo41 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version42 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo43 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo43.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext46 = null;
        versionMappingInfo43.assertNoIndex(metaDataContext46, false);
        java.lang.String str49 = versionMappingInfo43.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext50 = null;
        versionMappingInfo43.assertNoJoin(metaDataContext50, true);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey53 = versionMappingInfo43.getForeignKey();
        org.apache.openjpa.jdbc.meta.Version version54 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo55 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo55.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext58 = null;
        versionMappingInfo55.assertNoIndex(metaDataContext58, false);
        java.lang.String str61 = versionMappingInfo55.getStrategy();
        boolean boolean62 = versionMappingInfo55.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray63 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean64 = versionMappingInfo55.spansMultipleTables(columnArray63);
        org.apache.openjpa.jdbc.schema.Index index66 = versionMappingInfo43.getIndex(version54, columnArray63, true);
        org.apache.openjpa.jdbc.schema.Index index68 = versionMappingInfo41.getIndex(version42, columnArray63, false);
        org.apache.openjpa.jdbc.schema.Index index70 = versionMappingInfo33.getIndex(version40, columnArray63, false);
        org.apache.openjpa.jdbc.schema.Index index72 = versionMappingInfo15.getIndex(version32, columnArray63, true);
        org.apache.openjpa.jdbc.schema.Index index74 = versionMappingInfo0.getIndex(version14, columnArray63, true);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList76 = versionMappingInfo0.getColumns("");
        org.apache.openjpa.jdbc.schema.Unique unique77 = null;
        versionMappingInfo0.setUnique(unique77);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "hi!" + "'", str21, "hi!");
        org.junit.Assert.assertNotNull(columnArray25);
        org.junit.Assert.assertArrayEquals(columnArray25, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(columnArray36);
        org.junit.Assert.assertArrayEquals(columnArray36, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "hi!" + "'", str49, "hi!");
        org.junit.Assert.assertNull(foreignKey53);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "hi!" + "'", str61, "hi!");
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
        org.junit.Assert.assertNotNull(columnArray63);
        org.junit.Assert.assertArrayEquals(columnArray63, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertNull(index66);
        org.junit.Assert.assertNull(index68);
        org.junit.Assert.assertNull(index70);
        org.junit.Assert.assertNull(index72);
        org.junit.Assert.assertNull(index74);
        org.junit.Assert.assertNotNull(columnList76);
    }

    @Test
    public void test1509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1509");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier12 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo0.getColumns(dBIdentifier12);
        org.apache.openjpa.jdbc.schema.Column[] columnArray14 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean15 = versionMappingInfo0.spansMultipleTables(columnArray14);
        boolean boolean16 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey17 = versionMappingInfo0.getForeignKey();
        boolean boolean18 = versionMappingInfo0.canIndex();
        boolean boolean19 = versionMappingInfo0.canUnique();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList13);
        org.junit.Assert.assertNotNull(columnArray14);
        org.junit.Assert.assertArrayEquals(columnArray14, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(foreignKey17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test1510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1510");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier4 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList5 = versionMappingInfo0.getColumns(dBIdentifier4);
        boolean boolean6 = versionMappingInfo0.hasSchemaComponents();
        versionMappingInfo0.setCanUnique(true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext11 = null;
        org.apache.openjpa.jdbc.meta.MappingInfo.TableDefaults tableDefaults12 = null;
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier13 = null;
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier14 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Table table16 = versionMappingInfo0.createTable(metaDataContext11, tableDefaults12, dBIdentifier13, dBIdentifier14, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.meta.MetaDataContext.getRepository()\" because \"context\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNotNull(columnList5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1511");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList10 = versionMappingInfo7.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier11 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo7.getColumns(dBIdentifier11);
        versionMappingInfo0.setColumns(columnList12);
        versionMappingInfo0.clear();
        org.apache.openjpa.jdbc.schema.Unique unique15 = null;
        versionMappingInfo0.setUnique(unique15);
        org.apache.openjpa.meta.MetaDataContext metaDataContext17 = null;
        versionMappingInfo0.assertNoUnique(metaDataContext17, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo20 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo20.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext23 = null;
        versionMappingInfo20.assertNoIndex(metaDataContext23, false);
        java.lang.String str26 = versionMappingInfo20.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo27 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo27.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList30 = versionMappingInfo27.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier31 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList32 = versionMappingInfo27.getColumns(dBIdentifier31);
        versionMappingInfo20.setColumns(columnList32);
        versionMappingInfo20.clear();
        org.apache.openjpa.jdbc.schema.Unique unique35 = null;
        versionMappingInfo20.setUnique(unique35);
        org.apache.openjpa.jdbc.meta.Version version37 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo38 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo38.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext41 = null;
        versionMappingInfo38.assertNoIndex(metaDataContext41, false);
        java.lang.String str44 = versionMappingInfo38.getStrategy();
        boolean boolean45 = versionMappingInfo38.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray46 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean47 = versionMappingInfo38.spansMultipleTables(columnArray46);
        org.apache.openjpa.jdbc.schema.Index index49 = versionMappingInfo20.getIndex(version37, columnArray46, true);
        boolean boolean50 = versionMappingInfo0.spansMultipleTables(columnArray46);
        boolean boolean51 = versionMappingInfo0.canUnique();
        org.apache.openjpa.meta.MetaDataContext metaDataContext52 = null;
        org.apache.openjpa.jdbc.meta.MappingInfo.TableDefaults tableDefaults53 = null;
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier54 = null;
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier55 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Table table57 = versionMappingInfo0.createTable(metaDataContext52, tableDefaults53, dBIdentifier54, dBIdentifier55, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.meta.MetaDataContext.getRepository()\" because \"context\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList10);
        org.junit.Assert.assertNotNull(columnList12);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
        org.junit.Assert.assertNotNull(columnList30);
        org.junit.Assert.assertNotNull(columnList32);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "hi!" + "'", str44, "hi!");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(columnArray46);
        org.junit.Assert.assertArrayEquals(columnArray46, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNull(index49);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
    }

    @Test
    public void test1512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1512");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo10 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo10.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo10.getColumns();
        versionMappingInfo0.setColumns(columnList13);
        org.apache.openjpa.meta.MetaDataContext metaDataContext15 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext15, false);
        java.lang.Class<?> wildcardClass18 = versionMappingInfo0.getClass();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList13);
        org.junit.Assert.assertNotNull(wildcardClass18);
    }

    @Test
    public void test1513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1513");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        boolean boolean7 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray8 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean9 = versionMappingInfo0.spansMultipleTables(columnArray8);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier10 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList11 = versionMappingInfo0.getColumns(dBIdentifier10);
        org.apache.openjpa.meta.MetaDataContext metaDataContext12 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext12, false);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier15 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList16 = versionMappingInfo0.getColumns(dBIdentifier15);
        boolean boolean17 = versionMappingInfo0.isImplicitRelation();
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO18 = null;
        versionMappingInfo0.setColumnIO(columnIO18);
        versionMappingInfo0.setCanIndex(false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(columnArray8);
        org.junit.Assert.assertArrayEquals(columnArray8, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(columnList11);
        org.junit.Assert.assertNotNull(columnList16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test1514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1514");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey11 = null;
        versionMappingInfo0.setForeignKey(foreignKey11);
        versionMappingInfo0.setJoinDirection(0);
        versionMappingInfo0.setCanForeignKey(true);
        boolean boolean17 = versionMappingInfo0.isImplicitRelation();
        int int18 = versionMappingInfo0.getJoinDirection();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test1515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1515");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList10 = versionMappingInfo7.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier11 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo7.getColumns(dBIdentifier11);
        versionMappingInfo0.setColumns(columnList12);
        versionMappingInfo0.clear();
        org.apache.openjpa.jdbc.schema.Unique unique15 = null;
        versionMappingInfo0.setUnique(unique15);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo17 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo17.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext20 = null;
        versionMappingInfo17.assertNoIndex(metaDataContext20, false);
        versionMappingInfo17.setCanUnique(false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo25 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo25.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext28 = null;
        versionMappingInfo25.assertNoIndex(metaDataContext28, false);
        java.lang.String str31 = versionMappingInfo25.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext32 = null;
        versionMappingInfo25.assertNoJoin(metaDataContext32, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo35 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo35.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList38 = versionMappingInfo35.getColumns();
        versionMappingInfo25.setColumns(columnList38);
        versionMappingInfo17.setColumns(columnList38);
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo17);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO42 = versionMappingInfo17.getColumnIO();
        org.apache.openjpa.meta.MetaDataContext metaDataContext43 = null;
        versionMappingInfo17.assertNoJoin(metaDataContext43, false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo46 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo46.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext49 = null;
        versionMappingInfo46.assertNoIndex(metaDataContext49, false);
        java.lang.String str52 = versionMappingInfo46.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext53 = null;
        versionMappingInfo46.assertNoJoin(metaDataContext53, true);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey56 = versionMappingInfo46.getForeignKey();
        versionMappingInfo17.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo46);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey58 = versionMappingInfo46.getForeignKey();
        org.apache.openjpa.jdbc.schema.Unique unique59 = versionMappingInfo46.getUnique();
        org.apache.openjpa.meta.MetaDataContext metaDataContext60 = null;
        org.apache.openjpa.jdbc.meta.MappingInfo.TableDefaults tableDefaults61 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Table table65 = versionMappingInfo46.createTable(metaDataContext60, tableDefaults61, "", "", true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.meta.MetaDataContext.getRepository()\" because \"context\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList10);
        org.junit.Assert.assertNotNull(columnList12);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
        org.junit.Assert.assertNotNull(columnList38);
        org.junit.Assert.assertNull(columnIO42);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "hi!" + "'", str52, "hi!");
        org.junit.Assert.assertNull(foreignKey56);
        org.junit.Assert.assertNull(foreignKey58);
        org.junit.Assert.assertNull(unique59);
    }

    @Test
    public void test1516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1516");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext7, false);
        org.apache.openjpa.meta.MetaDataContext metaDataContext10 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext10, true);
        versionMappingInfo0.setStrategy("hi!");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
    }

    @Test
    public void test1517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1517");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean1 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.schema.Index index2 = versionMappingInfo0.getIndex();
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO3 = versionMappingInfo0.getColumnIO();
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO4 = versionMappingInfo0.getColumnIO();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey5 = null;
        versionMappingInfo0.setForeignKey(foreignKey5);
        org.apache.openjpa.jdbc.schema.Unique unique7 = null;
        versionMappingInfo0.setUnique(unique7);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO9 = versionMappingInfo0.getColumnIO();
        versionMappingInfo0.setJoinDirection(10);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(index2);
        org.junit.Assert.assertNull(columnIO3);
        org.junit.Assert.assertNull(columnIO4);
        org.junit.Assert.assertNull(columnIO9);
    }

    @Test
    public void test1518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1518");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier4 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList5 = versionMappingInfo0.getColumns(dBIdentifier4);
        boolean boolean6 = versionMappingInfo0.hasSchemaComponents();
        versionMappingInfo0.setCanUnique(true);
        int int9 = versionMappingInfo0.getJoinDirection();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo10 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo10.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo10.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier14 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList15 = versionMappingInfo10.getColumns(dBIdentifier14);
        org.apache.openjpa.jdbc.schema.Index index16 = null;
        versionMappingInfo10.setIndex(index16);
        boolean boolean18 = versionMappingInfo10.canUnique();
        int int19 = versionMappingInfo10.getJoinDirection();
        boolean boolean20 = versionMappingInfo10.canForeignKey();
        org.apache.openjpa.jdbc.schema.Unique unique21 = null;
        versionMappingInfo10.setUnique(unique21);
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo10);
        boolean boolean24 = versionMappingInfo10.canIndex();
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNotNull(columnList5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(columnList13);
        org.junit.Assert.assertNotNull(columnList15);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test1519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1519");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList10 = versionMappingInfo7.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier11 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo7.getColumns(dBIdentifier11);
        versionMappingInfo0.setColumns(columnList12);
        org.apache.openjpa.jdbc.schema.Index index14 = null;
        versionMappingInfo0.setIndex(index14);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo16 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo16.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList19 = versionMappingInfo16.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier20 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList21 = versionMappingInfo16.getColumns(dBIdentifier20);
        boolean boolean22 = versionMappingInfo16.hasSchemaComponents();
        versionMappingInfo16.setCanUnique(true);
        versionMappingInfo16.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext27 = null;
        versionMappingInfo16.assertNoForeignKey(metaDataContext27, false);
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo16);
        versionMappingInfo0.setCanIndex(false);
        org.apache.openjpa.meta.MetaDataContext metaDataContext33 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext33, true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList10);
        org.junit.Assert.assertNotNull(columnList12);
        org.junit.Assert.assertNotNull(columnList19);
        org.junit.Assert.assertNotNull(columnList21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test1520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1520");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.clear();
        boolean boolean11 = versionMappingInfo0.hasSchemaComponents();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo0.getColumns("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext14 = null;
        org.apache.openjpa.jdbc.meta.MappingInfo.TableDefaults tableDefaults15 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Table table19 = versionMappingInfo0.createTable(metaDataContext14, tableDefaults15, "hi!", "hi!", false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.meta.MetaDataContext.getRepository()\" because \"context\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(columnList13);
    }

    @Test
    public void test1521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1521");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext12 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext12, true);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier15 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList16 = versionMappingInfo0.getColumns(dBIdentifier15);
        int int17 = versionMappingInfo0.getJoinDirection();
        versionMappingInfo0.setStrategy("hi!");
        versionMappingInfo0.setImplicitRelation(false);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList22 = versionMappingInfo0.getColumns();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList23 = versionMappingInfo0.getColumns();
        versionMappingInfo0.setCanIndex(true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(columnList22);
        org.junit.Assert.assertNotNull(columnList23);
    }

    @Test
    public void test1522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1522");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey3 = null;
        versionMappingInfo0.setForeignKey(foreignKey3);
        boolean boolean5 = versionMappingInfo0.canIndex();
        int int6 = versionMappingInfo0.getJoinDirection();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey7 = versionMappingInfo0.getForeignKey();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNull(foreignKey7);
    }

    @Test
    public void test1523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1523");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo10 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo10.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo10.getColumns();
        versionMappingInfo0.setColumns(columnList13);
        org.apache.openjpa.meta.MetaDataContext metaDataContext15 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext15, false);
        boolean boolean18 = versionMappingInfo0.isImplicitRelation();
        org.apache.openjpa.jdbc.schema.Unique unique19 = versionMappingInfo0.getUnique();
        versionMappingInfo0.setStrategy("");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList13);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNull(unique19);
    }

    @Test
    public void test1524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1524");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier12 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo0.getColumns(dBIdentifier12);
        org.apache.openjpa.jdbc.schema.Column[] columnArray14 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean15 = versionMappingInfo0.spansMultipleTables(columnArray14);
        org.apache.openjpa.meta.MetaDataContext metaDataContext16 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext16, true);
        org.apache.openjpa.meta.MetaDataContext metaDataContext19 = null;
        versionMappingInfo0.assertNoUnique(metaDataContext19, true);
        boolean boolean22 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier23 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList24 = versionMappingInfo0.getColumns(dBIdentifier23);
        org.apache.openjpa.jdbc.schema.Index index25 = versionMappingInfo0.getIndex();
        versionMappingInfo0.setImplicitRelation(true);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier28 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList29 = versionMappingInfo0.getColumns(dBIdentifier28);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList13);
        org.junit.Assert.assertNotNull(columnArray14);
        org.junit.Assert.assertArrayEquals(columnArray14, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(columnList24);
        org.junit.Assert.assertNull(index25);
        org.junit.Assert.assertNotNull(columnList29);
    }

    @Test
    public void test1525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1525");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo10 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo10.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext13 = null;
        versionMappingInfo10.assertNoIndex(metaDataContext13, false);
        java.lang.String str16 = versionMappingInfo10.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo17 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo17.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList20 = versionMappingInfo17.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier21 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList22 = versionMappingInfo17.getColumns(dBIdentifier21);
        versionMappingInfo10.setColumns(columnList22);
        versionMappingInfo10.clear();
        org.apache.openjpa.jdbc.schema.Unique unique25 = null;
        versionMappingInfo10.setUnique(unique25);
        org.apache.openjpa.jdbc.meta.Version version27 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo28 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo28.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext31 = null;
        versionMappingInfo28.assertNoIndex(metaDataContext31, false);
        java.lang.String str34 = versionMappingInfo28.getStrategy();
        boolean boolean35 = versionMappingInfo28.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray36 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean37 = versionMappingInfo28.spansMultipleTables(columnArray36);
        org.apache.openjpa.jdbc.schema.Index index39 = versionMappingInfo10.getIndex(version27, columnArray36, true);
        org.apache.openjpa.jdbc.schema.Index index40 = versionMappingInfo10.getIndex();
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo10);
        org.apache.openjpa.meta.MetaDataContext metaDataContext42 = null;
        versionMappingInfo0.assertNoForeignKey(metaDataContext42, false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertNotNull(columnList20);
        org.junit.Assert.assertNotNull(columnList22);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "hi!" + "'", str34, "hi!");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(columnArray36);
        org.junit.Assert.assertArrayEquals(columnArray36, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNull(index39);
        org.junit.Assert.assertNull(index40);
    }

    @Test
    public void test1526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1526");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList10 = versionMappingInfo7.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier11 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo7.getColumns(dBIdentifier11);
        versionMappingInfo0.setColumns(columnList12);
        versionMappingInfo0.setImplicitRelation(false);
        versionMappingInfo0.setJoinDirection((int) ' ');
        org.apache.openjpa.jdbc.schema.Unique unique18 = null;
        versionMappingInfo0.setUnique(unique18);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo20 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo20.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList23 = versionMappingInfo20.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier24 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList25 = versionMappingInfo20.getColumns(dBIdentifier24);
        boolean boolean26 = versionMappingInfo20.hasSchemaComponents();
        versionMappingInfo20.clear();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier28 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList29 = versionMappingInfo20.getColumns(dBIdentifier28);
        versionMappingInfo0.setColumns(columnList29);
        versionMappingInfo0.setCanForeignKey(false);
        org.apache.openjpa.meta.MetaDataContext metaDataContext33 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext33, false);
        boolean boolean36 = versionMappingInfo0.hasSchemaComponents();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList10);
        org.junit.Assert.assertNotNull(columnList12);
        org.junit.Assert.assertNotNull(columnList23);
        org.junit.Assert.assertNotNull(columnList25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(columnList29);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
    }

    @Test
    public void test1527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1527");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext7, true);
        org.apache.openjpa.jdbc.schema.Column[] columnArray10 = new org.apache.openjpa.jdbc.schema.Column[] {};
        java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column> columnList11 = new java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<org.apache.openjpa.jdbc.schema.Column>) columnList11, columnArray10);
        versionMappingInfo0.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList11);
        org.apache.openjpa.meta.MetaDataContext metaDataContext14 = null;
        versionMappingInfo0.assertNoUnique(metaDataContext14, true);
        org.apache.openjpa.jdbc.meta.Version version17 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo18 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo18.setStrategy("hi!");
        org.apache.openjpa.jdbc.schema.Column[] columnArray21 = new org.apache.openjpa.jdbc.schema.Column[] {};
        java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column> columnList22 = new java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column>();
        boolean boolean23 = java.util.Collections.addAll((java.util.Collection<org.apache.openjpa.jdbc.schema.Column>) columnList22, columnArray21);
        versionMappingInfo18.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList22);
        org.apache.openjpa.jdbc.meta.Version version25 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo26 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version27 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo28 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo28.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext31 = null;
        versionMappingInfo28.assertNoIndex(metaDataContext31, false);
        java.lang.String str34 = versionMappingInfo28.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext35 = null;
        versionMappingInfo28.assertNoJoin(metaDataContext35, true);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey38 = versionMappingInfo28.getForeignKey();
        org.apache.openjpa.jdbc.meta.Version version39 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo40 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo40.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext43 = null;
        versionMappingInfo40.assertNoIndex(metaDataContext43, false);
        java.lang.String str46 = versionMappingInfo40.getStrategy();
        boolean boolean47 = versionMappingInfo40.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray48 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean49 = versionMappingInfo40.spansMultipleTables(columnArray48);
        org.apache.openjpa.jdbc.schema.Index index51 = versionMappingInfo28.getIndex(version39, columnArray48, true);
        org.apache.openjpa.jdbc.schema.Index index53 = versionMappingInfo26.getIndex(version27, columnArray48, false);
        org.apache.openjpa.jdbc.schema.Index index55 = versionMappingInfo18.getIndex(version25, columnArray48, false);
        org.apache.openjpa.jdbc.schema.Index index57 = versionMappingInfo0.getIndex(version17, columnArray48, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo58 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo58.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext61 = null;
        versionMappingInfo58.assertNoIndex(metaDataContext61, false);
        versionMappingInfo58.setCanUnique(false);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO66 = null;
        versionMappingInfo58.setColumnIO(columnIO66);
        versionMappingInfo58.setCanUnique(false);
        versionMappingInfo58.setCanIndex(true);
        versionMappingInfo58.setCanUnique(false);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier74 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList75 = versionMappingInfo58.getColumns(dBIdentifier74);
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo58);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnArray10);
        org.junit.Assert.assertArrayEquals(columnArray10, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(columnArray21);
        org.junit.Assert.assertArrayEquals(columnArray21, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "hi!" + "'", str34, "hi!");
        org.junit.Assert.assertNull(foreignKey38);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "hi!" + "'", str46, "hi!");
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertNotNull(columnArray48);
        org.junit.Assert.assertArrayEquals(columnArray48, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNull(index51);
        org.junit.Assert.assertNull(index53);
        org.junit.Assert.assertNull(index55);
        org.junit.Assert.assertNull(index57);
        org.junit.Assert.assertNotNull(columnList75);
    }

    @Test
    public void test1528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1528");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo3 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo3.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext6 = null;
        versionMappingInfo3.assertNoIndex(metaDataContext6, false);
        versionMappingInfo3.setCanUnique(false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo11 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo11.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext14 = null;
        versionMappingInfo11.assertNoIndex(metaDataContext14, false);
        java.lang.String str17 = versionMappingInfo11.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext18 = null;
        versionMappingInfo11.assertNoJoin(metaDataContext18, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo21 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo21.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList24 = versionMappingInfo21.getColumns();
        versionMappingInfo11.setColumns(columnList24);
        versionMappingInfo3.setColumns(columnList24);
        org.apache.openjpa.jdbc.schema.Index index27 = versionMappingInfo3.getIndex();
        int int28 = versionMappingInfo3.getJoinDirection();
        org.apache.openjpa.meta.MetaDataContext metaDataContext29 = null;
        versionMappingInfo3.assertNoUnique(metaDataContext29, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo32 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo32.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList35 = versionMappingInfo32.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier36 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList37 = versionMappingInfo32.getColumns(dBIdentifier36);
        boolean boolean38 = versionMappingInfo32.hasSchemaComponents();
        versionMappingInfo32.clear();
        versionMappingInfo32.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey41 = null;
        versionMappingInfo32.setForeignKey(foreignKey41);
        versionMappingInfo3.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo32);
        org.apache.openjpa.jdbc.meta.Version version44 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo45 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo45.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList48 = versionMappingInfo45.getColumns();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey49 = null;
        versionMappingInfo45.setForeignKey(foreignKey49);
        org.apache.openjpa.jdbc.schema.Index index51 = null;
        versionMappingInfo45.setIndex(index51);
        boolean boolean53 = versionMappingInfo45.canIndex();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo54 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean55 = versionMappingInfo54.canUnique();
        org.apache.openjpa.jdbc.schema.Index index56 = versionMappingInfo54.getIndex();
        org.apache.openjpa.jdbc.schema.Index index57 = null;
        versionMappingInfo54.setIndex(index57);
        versionMappingInfo54.setStrategy("hi!");
        versionMappingInfo54.setCanForeignKey(true);
        org.apache.openjpa.jdbc.meta.Version version63 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo64 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean65 = versionMappingInfo64.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray66 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean67 = versionMappingInfo64.spansMultipleTables(columnArray66);
        org.apache.openjpa.jdbc.schema.Index index69 = versionMappingInfo54.getIndex(version63, columnArray66, false);
        boolean boolean70 = versionMappingInfo45.spansMultipleTables(columnArray66);
        org.apache.openjpa.jdbc.schema.Index index72 = versionMappingInfo32.getIndex(version44, columnArray66, false);
        boolean boolean73 = versionMappingInfo0.spansMultipleTables(columnArray66);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList75 = versionMappingInfo0.getColumns("");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo76 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo76.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList79 = versionMappingInfo76.getColumns();
        versionMappingInfo76.setCanForeignKey(true);
        org.apache.openjpa.jdbc.schema.Unique unique82 = null;
        versionMappingInfo76.setUnique(unique82);
        org.apache.openjpa.jdbc.schema.Index index84 = versionMappingInfo76.getIndex();
        boolean boolean85 = versionMappingInfo76.canForeignKey();
        org.apache.openjpa.jdbc.schema.Unique unique86 = null;
        versionMappingInfo76.setUnique(unique86);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO88 = versionMappingInfo76.getColumnIO();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey89 = versionMappingInfo76.getForeignKey();
        boolean boolean90 = versionMappingInfo76.canForeignKey();
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo76);
        org.apache.openjpa.meta.MetaDataContext metaDataContext92 = null;
        org.apache.openjpa.jdbc.meta.MappingInfo.TableDefaults tableDefaults93 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Table table97 = versionMappingInfo0.createTable(metaDataContext92, tableDefaults93, "", "hi!", true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.meta.MetaDataContext.getRepository()\" because \"context\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertNotNull(columnList24);
        org.junit.Assert.assertNull(index27);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertNotNull(columnList35);
        org.junit.Assert.assertNotNull(columnList37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(columnList48);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertNull(index56);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertNotNull(columnArray66);
        org.junit.Assert.assertArrayEquals(columnArray66, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertNull(index69);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertNull(index72);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertNotNull(columnList75);
        org.junit.Assert.assertNotNull(columnList79);
        org.junit.Assert.assertNull(index84);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + true + "'", boolean85 == true);
        org.junit.Assert.assertNull(columnIO88);
        org.junit.Assert.assertNull(foreignKey89);
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + true + "'", boolean90 == true);
    }

    @Test
    public void test1529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1529");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier4 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList5 = versionMappingInfo0.getColumns(dBIdentifier4);
        boolean boolean6 = versionMappingInfo0.hasSchemaComponents();
        boolean boolean7 = versionMappingInfo0.canForeignKey();
        org.apache.openjpa.meta.MetaDataContext metaDataContext8 = null;
        versionMappingInfo0.assertNoUnique(metaDataContext8, false);
        org.apache.openjpa.meta.MetaDataContext metaDataContext11 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext11, true);
        java.lang.String str14 = versionMappingInfo0.getStrategy();
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNotNull(columnList5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
    }

    @Test
    public void test1530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1530");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        boolean boolean7 = versionMappingInfo0.canUnique();
        org.apache.openjpa.meta.MetaDataContext metaDataContext8 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext8, false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo11 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo11.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext14 = null;
        versionMappingInfo11.assertNoIndex(metaDataContext14, false);
        java.lang.String str17 = versionMappingInfo11.getStrategy();
        boolean boolean18 = versionMappingInfo11.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray19 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean20 = versionMappingInfo11.spansMultipleTables(columnArray19);
        boolean boolean21 = versionMappingInfo0.spansMultipleTables(columnArray19);
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.schema.Index index24 = null;
        versionMappingInfo0.setIndex(index24);
        boolean boolean26 = versionMappingInfo0.canUnique();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList28 = versionMappingInfo0.getColumns("hi!");
        versionMappingInfo0.setStrategy("hi!");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(columnArray19);
        org.junit.Assert.assertArrayEquals(columnArray19, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(columnList28);
    }

    @Test
    public void test1531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1531");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext7, true);
        org.apache.openjpa.jdbc.schema.Column[] columnArray10 = new org.apache.openjpa.jdbc.schema.Column[] {};
        java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column> columnList11 = new java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<org.apache.openjpa.jdbc.schema.Column>) columnList11, columnArray10);
        versionMappingInfo0.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList11);
        org.apache.openjpa.jdbc.schema.Unique unique14 = versionMappingInfo0.getUnique();
        java.lang.String str15 = versionMappingInfo0.getStrategy();
        versionMappingInfo0.clear();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnArray10);
        org.junit.Assert.assertArrayEquals(columnArray10, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNull(unique14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
    }

    @Test
    public void test1532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1532");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext12 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext12, true);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier15 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList16 = versionMappingInfo0.getColumns(dBIdentifier15);
        int int17 = versionMappingInfo0.getJoinDirection();
        versionMappingInfo0.setStrategy("hi!");
        versionMappingInfo0.setImplicitRelation(false);
        org.apache.openjpa.jdbc.schema.Index index22 = versionMappingInfo0.getIndex();
        org.apache.openjpa.meta.MetaDataContext metaDataContext23 = null;
        versionMappingInfo0.assertNoUnique(metaDataContext23, false);
        versionMappingInfo0.setCanIndex(true);
        org.apache.openjpa.jdbc.schema.Unique unique28 = null;
        versionMappingInfo0.setUnique(unique28);
        versionMappingInfo0.setJoinDirection(1);
        boolean boolean32 = versionMappingInfo0.hasSchemaComponents();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNull(index22);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test1533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1533");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO3 = null;
        versionMappingInfo0.setColumnIO(columnIO3);
        org.apache.openjpa.jdbc.schema.Unique unique5 = versionMappingInfo0.getUnique();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey6 = versionMappingInfo0.getForeignKey();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass7 = foreignKey6.getClass();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(unique5);
        org.junit.Assert.assertNull(foreignKey6);
    }

    @Test
    public void test1534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1534");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext7, true);
        org.apache.openjpa.jdbc.schema.Column[] columnArray10 = new org.apache.openjpa.jdbc.schema.Column[] {};
        java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column> columnList11 = new java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<org.apache.openjpa.jdbc.schema.Column>) columnList11, columnArray10);
        versionMappingInfo0.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList11);
        org.apache.openjpa.jdbc.schema.Unique unique14 = versionMappingInfo0.getUnique();
        versionMappingInfo0.setCanForeignKey(false);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO17 = versionMappingInfo0.getColumnIO();
        org.apache.openjpa.meta.MetaDataContext metaDataContext18 = null;
        versionMappingInfo0.assertNoForeignKey(metaDataContext18, false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnArray10);
        org.junit.Assert.assertArrayEquals(columnArray10, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNull(unique14);
        org.junit.Assert.assertNull(columnIO17);
    }

    @Test
    public void test1535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1535");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo10 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo10.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo10.getColumns();
        versionMappingInfo0.setColumns(columnList13);
        org.apache.openjpa.meta.MetaDataContext metaDataContext15 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext15, false);
        versionMappingInfo0.setCanIndex(true);
        boolean boolean20 = versionMappingInfo0.hasSchemaComponents();
        org.apache.openjpa.jdbc.schema.Index index21 = versionMappingInfo0.getIndex();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList23 = versionMappingInfo0.getColumns("hi!");
        boolean boolean24 = versionMappingInfo0.canUnique();
        versionMappingInfo0.setCanUnique(true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList13);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNull(index21);
        org.junit.Assert.assertNotNull(columnList23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test1536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1536");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext12 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext12, true);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier15 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList16 = versionMappingInfo0.getColumns(dBIdentifier15);
        int int17 = versionMappingInfo0.getJoinDirection();
        boolean boolean18 = versionMappingInfo0.isImplicitRelation();
        org.apache.openjpa.jdbc.schema.Unique unique19 = versionMappingInfo0.getUnique();
        org.apache.openjpa.meta.MetaDataContext metaDataContext20 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo21 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo21.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext24 = null;
        versionMappingInfo21.assertNoIndex(metaDataContext24, false);
        java.lang.String str27 = versionMappingInfo21.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext28 = null;
        versionMappingInfo21.assertNoIndex(metaDataContext28, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo31 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo31.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext34 = null;
        versionMappingInfo31.assertNoIndex(metaDataContext34, false);
        java.lang.String str37 = versionMappingInfo31.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext38 = null;
        versionMappingInfo31.assertNoJoin(metaDataContext38, true);
        versionMappingInfo31.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey42 = null;
        versionMappingInfo31.setForeignKey(foreignKey42);
        versionMappingInfo21.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo31);
        org.apache.openjpa.jdbc.schema.Unique unique45 = null;
        versionMappingInfo31.setUnique(unique45);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey47 = versionMappingInfo31.getForeignKey();
        java.lang.Object obj48 = null;
        versionMappingInfo0.assertStrategy(metaDataContext20, (java.lang.Object) foreignKey47, obj48, true);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey51 = versionMappingInfo0.getForeignKey();
        boolean boolean52 = versionMappingInfo0.canIndex();
        org.apache.openjpa.meta.MetaDataContext metaDataContext53 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo54 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo54.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList57 = versionMappingInfo54.getColumns();
        org.apache.openjpa.meta.MetaDataContext metaDataContext58 = null;
        versionMappingInfo54.assertNoIndex(metaDataContext58, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo61 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo61.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext64 = null;
        versionMappingInfo61.assertNoIndex(metaDataContext64, false);
        java.lang.String str67 = versionMappingInfo61.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext68 = null;
        versionMappingInfo61.assertNoJoin(metaDataContext68, true);
        versionMappingInfo61.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier73 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList74 = versionMappingInfo61.getColumns(dBIdentifier73);
        org.apache.openjpa.jdbc.schema.Column[] columnArray75 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean76 = versionMappingInfo61.spansMultipleTables(columnArray75);
        boolean boolean77 = versionMappingInfo54.spansMultipleTables(columnArray75);
        versionMappingInfo54.setCanIndex(true);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier80 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList81 = versionMappingInfo54.getColumns(dBIdentifier80);
        java.lang.String str82 = versionMappingInfo54.getStrategy();
        org.apache.openjpa.jdbc.schema.Index index83 = null;
        versionMappingInfo54.setIndex(index83);
        java.lang.Object obj85 = null;
        versionMappingInfo0.assertStrategy(metaDataContext53, (java.lang.Object) index83, obj85, false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNull(unique19);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "hi!" + "'", str27, "hi!");
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "hi!" + "'", str37, "hi!");
        org.junit.Assert.assertNull(foreignKey47);
        org.junit.Assert.assertNull(foreignKey51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(columnList57);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "hi!" + "'", str67, "hi!");
        org.junit.Assert.assertNotNull(columnList74);
        org.junit.Assert.assertNotNull(columnArray75);
        org.junit.Assert.assertArrayEquals(columnArray75, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertNotNull(columnList81);
        org.junit.Assert.assertEquals("'" + str82 + "' != '" + "hi!" + "'", str82, "hi!");
    }

    @Test
    public void test1537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1537");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        versionMappingInfo0.setCanForeignKey(true);
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo16 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo16.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext19 = null;
        versionMappingInfo16.assertNoIndex(metaDataContext19, false);
        java.lang.String str22 = versionMappingInfo16.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext23 = null;
        versionMappingInfo16.assertNoJoin(metaDataContext23, true);
        versionMappingInfo16.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext28 = null;
        versionMappingInfo16.assertNoIndex(metaDataContext28, true);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier31 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList32 = versionMappingInfo16.getColumns(dBIdentifier31);
        int int33 = versionMappingInfo16.getJoinDirection();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo34 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo34.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext37 = null;
        versionMappingInfo34.assertNoIndex(metaDataContext37, false);
        versionMappingInfo34.setCanUnique(false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo42 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo42.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext45 = null;
        versionMappingInfo42.assertNoIndex(metaDataContext45, false);
        java.lang.String str48 = versionMappingInfo42.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext49 = null;
        versionMappingInfo42.assertNoJoin(metaDataContext49, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo52 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo52.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList55 = versionMappingInfo52.getColumns();
        versionMappingInfo42.setColumns(columnList55);
        versionMappingInfo34.setColumns(columnList55);
        versionMappingInfo16.setColumns(columnList55);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList60 = versionMappingInfo16.getColumns("hi!");
        versionMappingInfo0.setColumns(columnList60);
        org.apache.openjpa.jdbc.schema.Index index62 = versionMappingInfo0.getIndex();
        org.apache.openjpa.meta.MetaDataContext metaDataContext63 = null;
        versionMappingInfo0.assertNoForeignKey(metaDataContext63, false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
        org.junit.Assert.assertNotNull(columnList32);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "hi!" + "'", str48, "hi!");
        org.junit.Assert.assertNotNull(columnList55);
        org.junit.Assert.assertNotNull(columnList60);
        org.junit.Assert.assertNull(index62);
    }

    @Test
    public void test1538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1538");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier4 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList5 = versionMappingInfo0.getColumns(dBIdentifier4);
        boolean boolean6 = versionMappingInfo0.hasSchemaComponents();
        versionMappingInfo0.setCanUnique(true);
        org.apache.openjpa.jdbc.schema.Unique unique9 = null;
        versionMappingInfo0.setUnique(unique9);
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNotNull(columnList5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1539");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList10 = versionMappingInfo7.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier11 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo7.getColumns(dBIdentifier11);
        versionMappingInfo0.setColumns(columnList12);
        org.apache.openjpa.jdbc.schema.Unique unique14 = versionMappingInfo0.getUnique();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey15 = null;
        versionMappingInfo0.setForeignKey(foreignKey15);
        versionMappingInfo0.setJoinDirection(2);
        java.lang.String str19 = versionMappingInfo0.getStrategy();
        int int20 = versionMappingInfo0.getJoinDirection();
        versionMappingInfo0.setCanIndex(true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList10);
        org.junit.Assert.assertNotNull(columnList12);
        org.junit.Assert.assertNull(unique14);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 2 + "'", int20 == 2);
    }

    @Test
    public void test1540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1540");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        versionMappingInfo0.setImplicitRelation(false);
        boolean boolean9 = versionMappingInfo0.hasSchemaComponents();
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO10 = versionMappingInfo0.getColumnIO();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNull(columnIO10);
    }

    @Test
    public void test1541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1541");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        versionMappingInfo0.setCanIndex(true);
        org.apache.openjpa.jdbc.meta.Version version8 = null;
        // The following exception was thrown during execution in test generation
        try {
            versionMappingInfo0.syncWith(version8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.jdbc.meta.Version.getClassMapping()\" because \"version\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1542");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        boolean boolean7 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray8 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean9 = versionMappingInfo0.spansMultipleTables(columnArray8);
        versionMappingInfo0.setCanIndex(true);
        org.apache.openjpa.jdbc.meta.Version version12 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo13 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo13.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext16 = null;
        versionMappingInfo13.assertNoIndex(metaDataContext16, false);
        java.lang.String str19 = versionMappingInfo13.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo20 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo20.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList23 = versionMappingInfo20.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier24 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList25 = versionMappingInfo20.getColumns(dBIdentifier24);
        versionMappingInfo13.setColumns(columnList25);
        versionMappingInfo13.clear();
        org.apache.openjpa.jdbc.schema.Unique unique28 = null;
        versionMappingInfo13.setUnique(unique28);
        org.apache.openjpa.jdbc.meta.Version version30 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo31 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo31.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext34 = null;
        versionMappingInfo31.assertNoIndex(metaDataContext34, false);
        java.lang.String str37 = versionMappingInfo31.getStrategy();
        boolean boolean38 = versionMappingInfo31.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray39 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean40 = versionMappingInfo31.spansMultipleTables(columnArray39);
        org.apache.openjpa.jdbc.schema.Index index42 = versionMappingInfo13.getIndex(version30, columnArray39, true);
        org.apache.openjpa.jdbc.schema.Index index44 = versionMappingInfo0.getIndex(version12, columnArray39, true);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey45 = null;
        versionMappingInfo0.setForeignKey(foreignKey45);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo47 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo47.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext50 = null;
        versionMappingInfo47.assertNoIndex(metaDataContext50, false);
        java.lang.String str53 = versionMappingInfo47.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext54 = null;
        versionMappingInfo47.assertNoJoin(metaDataContext54, true);
        versionMappingInfo47.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey58 = null;
        versionMappingInfo47.setForeignKey(foreignKey58);
        versionMappingInfo47.setJoinDirection(0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext62 = null;
        versionMappingInfo47.assertNoIndex(metaDataContext62, true);
        versionMappingInfo47.clear();
        boolean boolean66 = versionMappingInfo47.canForeignKey();
        boolean boolean67 = versionMappingInfo47.hasSchemaComponents();
        org.apache.openjpa.meta.MetaDataContext metaDataContext68 = null;
        versionMappingInfo47.assertNoJoin(metaDataContext68, true);
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo47);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(columnArray8);
        org.junit.Assert.assertArrayEquals(columnArray8, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertNotNull(columnList23);
        org.junit.Assert.assertNotNull(columnList25);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "hi!" + "'", str37, "hi!");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(columnArray39);
        org.junit.Assert.assertArrayEquals(columnArray39, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNull(index42);
        org.junit.Assert.assertNull(index44);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "hi!" + "'", str53, "hi!");
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
    }

    @Test
    public void test1543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1543");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        versionMappingInfo0.setImplicitRelation(false);
        org.apache.openjpa.jdbc.schema.Index index9 = null;
        versionMappingInfo0.setIndex(index9);
        org.apache.openjpa.meta.MetaDataContext metaDataContext11 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext11, true);
        org.apache.openjpa.jdbc.schema.Index index14 = null;
        versionMappingInfo0.setIndex(index14);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList17 = versionMappingInfo0.getColumns("hi!");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo18 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo18.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext21 = null;
        versionMappingInfo18.assertNoIndex(metaDataContext21, false);
        java.lang.String str24 = versionMappingInfo18.getStrategy();
        boolean boolean25 = versionMappingInfo18.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray26 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean27 = versionMappingInfo18.spansMultipleTables(columnArray26);
        boolean boolean28 = versionMappingInfo0.spansMultipleTables(columnArray26);
        versionMappingInfo0.setCanForeignKey(true);
        int int31 = versionMappingInfo0.getJoinDirection();
        boolean boolean32 = versionMappingInfo0.canUnique();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList17);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "hi!" + "'", str24, "hi!");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(columnArray26);
        org.junit.Assert.assertArrayEquals(columnArray26, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test1544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1544");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext7, true);
        org.apache.openjpa.jdbc.schema.Column[] columnArray10 = new org.apache.openjpa.jdbc.schema.Column[] {};
        java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column> columnList11 = new java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<org.apache.openjpa.jdbc.schema.Column>) columnList11, columnArray10);
        versionMappingInfo0.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList11);
        org.apache.openjpa.meta.MetaDataContext metaDataContext14 = null;
        versionMappingInfo0.assertNoUnique(metaDataContext14, true);
        boolean boolean17 = versionMappingInfo0.hasSchemaComponents();
        org.apache.openjpa.meta.MetaDataContext metaDataContext18 = null;
        versionMappingInfo0.assertNoForeignKey(metaDataContext18, true);
        boolean boolean21 = versionMappingInfo0.canIndex();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList23 = versionMappingInfo0.getColumns("");
        org.apache.openjpa.jdbc.meta.Version version24 = null;
        // The following exception was thrown during execution in test generation
        try {
            versionMappingInfo0.syncWith(version24);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.jdbc.meta.Version.getClassMapping()\" because \"version\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnArray10);
        org.junit.Assert.assertArrayEquals(columnArray10, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(columnList23);
    }

    @Test
    public void test1545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1545");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        versionMappingInfo0.setImplicitRelation(false);
        versionMappingInfo0.setStrategy("");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList11 = versionMappingInfo0.getColumns();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo0.getColumns();
        versionMappingInfo0.setCanUnique(true);
        versionMappingInfo0.setJoinDirection((int) 'a');
        versionMappingInfo0.setCanIndex(true);
        org.apache.openjpa.meta.MetaDataContext metaDataContext19 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext19, true);
        org.apache.openjpa.meta.MetaDataContext metaDataContext22 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext22, false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList11);
        org.junit.Assert.assertNotNull(columnList12);
    }

    @Test
    public void test1546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1546");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        versionMappingInfo0.setCanUnique(false);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO8 = versionMappingInfo0.getColumnIO();
        versionMappingInfo0.setImplicitRelation(false);
        versionMappingInfo0.setCanIndex(false);
        org.junit.Assert.assertNull(columnIO8);
    }

    @Test
    public void test1547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1547");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier4 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList5 = versionMappingInfo0.getColumns(dBIdentifier4);
        boolean boolean6 = versionMappingInfo0.hasSchemaComponents();
        versionMappingInfo0.clear();
        versionMappingInfo0.setCanUnique(true);
        org.apache.openjpa.meta.MetaDataContext metaDataContext10 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext10, false);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO13 = null;
        versionMappingInfo0.setColumnIO(columnIO13);
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNotNull(columnList5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1548");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        versionMappingInfo0.setCanUnique(false);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO8 = null;
        versionMappingInfo0.setColumnIO(columnIO8);
        versionMappingInfo0.setCanUnique(false);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO12 = null;
        versionMappingInfo0.setColumnIO(columnIO12);
        boolean boolean14 = versionMappingInfo0.canIndex();
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO15 = versionMappingInfo0.getColumnIO();
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(columnIO15);
    }

    @Test
    public void test1549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1549");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier4 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList5 = versionMappingInfo0.getColumns(dBIdentifier4);
        boolean boolean6 = versionMappingInfo0.hasSchemaComponents();
        versionMappingInfo0.clear();
        boolean boolean8 = versionMappingInfo0.canUnique();
        versionMappingInfo0.setCanForeignKey(true);
        org.apache.openjpa.jdbc.schema.Unique unique11 = versionMappingInfo0.getUnique();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo0.getColumns("hi!");
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNotNull(columnList5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(unique11);
        org.junit.Assert.assertNotNull(columnList13);
    }

    @Test
    public void test1550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1550");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        versionMappingInfo0.setCanIndex(true);
        org.apache.openjpa.jdbc.meta.Version version8 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo9 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean10 = versionMappingInfo9.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray11 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean12 = versionMappingInfo9.spansMultipleTables(columnArray11);
        org.apache.openjpa.jdbc.schema.Index index14 = versionMappingInfo0.getIndex(version8, columnArray11, false);
        boolean boolean15 = versionMappingInfo0.hasSchemaComponents();
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(columnArray11);
        org.junit.Assert.assertArrayEquals(columnArray11, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNull(index14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test1551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1551");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.clear();
        boolean boolean11 = versionMappingInfo0.hasSchemaComponents();
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO12 = versionMappingInfo0.getColumnIO();
        versionMappingInfo0.setStrategy("hi!");
        boolean boolean15 = versionMappingInfo0.hasSchemaComponents();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(columnIO12);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test1552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1552");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        versionMappingInfo0.setImplicitRelation(false);
        org.apache.openjpa.jdbc.schema.Index index6 = versionMappingInfo0.getIndex();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList8 = versionMappingInfo0.getColumns("");
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey9 = null;
        versionMappingInfo0.setForeignKey(foreignKey9);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO11 = versionMappingInfo0.getColumnIO();
        boolean boolean12 = versionMappingInfo0.hasSchemaComponents();
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNull(index6);
        org.junit.Assert.assertNotNull(columnList8);
        org.junit.Assert.assertNull(columnIO11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test1553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1553");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        org.apache.openjpa.meta.MetaDataContext metaDataContext4 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext4, true);
        org.apache.openjpa.jdbc.schema.Unique unique7 = versionMappingInfo0.getUnique();
        java.lang.String str8 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo9 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo9.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext12 = null;
        versionMappingInfo9.assertNoIndex(metaDataContext12, false);
        java.lang.String str15 = versionMappingInfo9.getStrategy();
        versionMappingInfo9.setImplicitRelation(false);
        org.apache.openjpa.jdbc.schema.Index index18 = null;
        versionMappingInfo9.setIndex(index18);
        org.apache.openjpa.meta.MetaDataContext metaDataContext20 = null;
        versionMappingInfo9.assertNoJoin(metaDataContext20, true);
        org.apache.openjpa.jdbc.schema.Index index23 = null;
        versionMappingInfo9.setIndex(index23);
        int int25 = versionMappingInfo9.getJoinDirection();
        org.apache.openjpa.jdbc.meta.Version version26 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo27 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version28 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo29 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo29.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext32 = null;
        versionMappingInfo29.assertNoIndex(metaDataContext32, false);
        java.lang.String str35 = versionMappingInfo29.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext36 = null;
        versionMappingInfo29.assertNoJoin(metaDataContext36, true);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey39 = versionMappingInfo29.getForeignKey();
        org.apache.openjpa.jdbc.meta.Version version40 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo41 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo41.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext44 = null;
        versionMappingInfo41.assertNoIndex(metaDataContext44, false);
        java.lang.String str47 = versionMappingInfo41.getStrategy();
        boolean boolean48 = versionMappingInfo41.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray49 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean50 = versionMappingInfo41.spansMultipleTables(columnArray49);
        org.apache.openjpa.jdbc.schema.Index index52 = versionMappingInfo29.getIndex(version40, columnArray49, true);
        org.apache.openjpa.jdbc.schema.Index index54 = versionMappingInfo27.getIndex(version28, columnArray49, false);
        org.apache.openjpa.jdbc.schema.Index index56 = versionMappingInfo9.getIndex(version26, columnArray49, false);
        org.apache.openjpa.meta.MetaDataContext metaDataContext57 = null;
        versionMappingInfo9.assertNoForeignKey(metaDataContext57, false);
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo9);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList61 = versionMappingInfo0.getColumns();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList65 = versionMappingInfo0.getColumns("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext66 = null;
        org.apache.openjpa.jdbc.meta.MappingInfo.TableDefaults tableDefaults67 = null;
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier68 = null;
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier69 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Table table71 = versionMappingInfo0.createTable(metaDataContext66, tableDefaults67, dBIdentifier68, dBIdentifier69, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.meta.MetaDataContext.getRepository()\" because \"context\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNull(unique7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "hi!" + "'", str35, "hi!");
        org.junit.Assert.assertNull(foreignKey39);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "hi!" + "'", str47, "hi!");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertNotNull(columnArray49);
        org.junit.Assert.assertArrayEquals(columnArray49, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertNull(index52);
        org.junit.Assert.assertNull(index54);
        org.junit.Assert.assertNull(index56);
        org.junit.Assert.assertNotNull(columnList61);
        org.junit.Assert.assertNotNull(columnList65);
    }

    @Test
    public void test1554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1554");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList10 = versionMappingInfo7.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier11 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo7.getColumns(dBIdentifier11);
        versionMappingInfo0.setColumns(columnList12);
        versionMappingInfo0.clear();
        boolean boolean15 = versionMappingInfo0.canUnique();
        versionMappingInfo0.setJoinDirection(10);
        boolean boolean18 = versionMappingInfo0.canForeignKey();
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO19 = versionMappingInfo0.getColumnIO();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList10);
        org.junit.Assert.assertNotNull(columnList12);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNull(columnIO19);
    }

    @Test
    public void test1555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1555");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        versionMappingInfo0.setCanUnique(false);
        boolean boolean8 = versionMappingInfo0.canIndex();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo9 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo9.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo9.getColumns();
        versionMappingInfo9.setCanForeignKey(true);
        org.apache.openjpa.jdbc.schema.Unique unique15 = null;
        versionMappingInfo9.setUnique(unique15);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList18 = versionMappingInfo9.getColumns("");
        versionMappingInfo9.setCanForeignKey(false);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey21 = null;
        versionMappingInfo9.setForeignKey(foreignKey21);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList23 = versionMappingInfo9.getColumns();
        versionMappingInfo0.setColumns(columnList23);
        versionMappingInfo0.setImplicitRelation(false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(columnList12);
        org.junit.Assert.assertNotNull(columnList18);
        org.junit.Assert.assertNotNull(columnList23);
    }

    @Test
    public void test1556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1556");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        versionMappingInfo0.setImplicitRelation(false);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList15 = versionMappingInfo0.getColumns("");
        versionMappingInfo0.setCanIndex(false);
        versionMappingInfo0.clear();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList15);
    }

    @Test
    public void test1557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1557");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        boolean boolean7 = versionMappingInfo0.isImplicitRelation();
        org.apache.openjpa.meta.MetaDataContext metaDataContext8 = null;
        versionMappingInfo0.assertNoForeignKey(metaDataContext8, false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1558");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey11 = null;
        versionMappingInfo0.setForeignKey(foreignKey11);
        versionMappingInfo0.setJoinDirection(0);
        versionMappingInfo0.setCanForeignKey(true);
        boolean boolean17 = versionMappingInfo0.isImplicitRelation();
        org.apache.openjpa.jdbc.schema.Unique unique18 = null;
        versionMappingInfo0.setUnique(unique18);
        versionMappingInfo0.setCanIndex(false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo22 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo22.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext25 = null;
        versionMappingInfo22.assertNoIndex(metaDataContext25, false);
        java.lang.String str28 = versionMappingInfo22.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo29 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo29.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList32 = versionMappingInfo29.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier33 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList34 = versionMappingInfo29.getColumns(dBIdentifier33);
        versionMappingInfo22.setColumns(columnList34);
        versionMappingInfo22.clear();
        boolean boolean37 = versionMappingInfo22.canUnique();
        versionMappingInfo22.setJoinDirection(10);
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo22);
        versionMappingInfo0.setCanIndex(false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "hi!" + "'", str28, "hi!");
        org.junit.Assert.assertNotNull(columnList32);
        org.junit.Assert.assertNotNull(columnList34);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
    }

    @Test
    public void test1559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1559");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        versionMappingInfo0.setCanForeignKey(true);
        org.apache.openjpa.jdbc.schema.Unique unique6 = null;
        versionMappingInfo0.setUnique(unique6);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList9 = versionMappingInfo0.getColumns("");
        versionMappingInfo0.setCanForeignKey(false);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey12 = null;
        versionMappingInfo0.setForeignKey(foreignKey12);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList14 = versionMappingInfo0.getColumns();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo15 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo15.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext18 = null;
        versionMappingInfo15.assertNoIndex(metaDataContext18, false);
        java.lang.String str21 = versionMappingInfo15.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext22 = null;
        versionMappingInfo15.assertNoJoin(metaDataContext22, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo25 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo25.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList28 = versionMappingInfo25.getColumns();
        versionMappingInfo15.setColumns(columnList28);
        java.lang.String str30 = versionMappingInfo15.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext31 = null;
        versionMappingInfo15.assertNoIndex(metaDataContext31, false);
        boolean boolean34 = versionMappingInfo15.hasSchemaComponents();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo35 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo35.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList38 = versionMappingInfo35.getColumns();
        versionMappingInfo35.setImplicitRelation(false);
        org.apache.openjpa.jdbc.schema.Index index41 = versionMappingInfo35.getIndex();
        boolean boolean42 = versionMappingInfo35.isImplicitRelation();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo43 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo43.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext46 = null;
        versionMappingInfo43.assertNoIndex(metaDataContext46, false);
        java.lang.String str49 = versionMappingInfo43.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext50 = null;
        versionMappingInfo43.assertNoJoin(metaDataContext50, true);
        versionMappingInfo43.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext55 = null;
        versionMappingInfo43.assertNoIndex(metaDataContext55, true);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier58 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList59 = versionMappingInfo43.getColumns(dBIdentifier58);
        int int60 = versionMappingInfo43.getJoinDirection();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo61 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo61.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext64 = null;
        versionMappingInfo61.assertNoIndex(metaDataContext64, false);
        versionMappingInfo61.setCanUnique(false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo69 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo69.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext72 = null;
        versionMappingInfo69.assertNoIndex(metaDataContext72, false);
        java.lang.String str75 = versionMappingInfo69.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext76 = null;
        versionMappingInfo69.assertNoJoin(metaDataContext76, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo79 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo79.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList82 = versionMappingInfo79.getColumns();
        versionMappingInfo69.setColumns(columnList82);
        versionMappingInfo61.setColumns(columnList82);
        versionMappingInfo43.setColumns(columnList82);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList87 = versionMappingInfo43.getColumns("hi!");
        versionMappingInfo35.setColumns(columnList87);
        versionMappingInfo15.setColumns(columnList87);
        versionMappingInfo0.setColumns(columnList87);
        org.apache.openjpa.meta.MetaDataContext metaDataContext91 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext91, true);
        org.apache.openjpa.meta.MetaDataContext metaDataContext94 = null;
        versionMappingInfo0.assertNoForeignKey(metaDataContext94, true);
        org.apache.openjpa.jdbc.schema.Index index97 = versionMappingInfo0.getIndex();
        versionMappingInfo0.clear();
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNotNull(columnList9);
        org.junit.Assert.assertNotNull(columnList14);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "hi!" + "'", str21, "hi!");
        org.junit.Assert.assertNotNull(columnList28);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "hi!" + "'", str30, "hi!");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(columnList38);
        org.junit.Assert.assertNull(index41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "hi!" + "'", str49, "hi!");
        org.junit.Assert.assertNotNull(columnList59);
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + 0 + "'", int60 == 0);
        org.junit.Assert.assertEquals("'" + str75 + "' != '" + "hi!" + "'", str75, "hi!");
        org.junit.Assert.assertNotNull(columnList82);
        org.junit.Assert.assertNotNull(columnList87);
        org.junit.Assert.assertNull(index97);
    }

    @Test
    public void test1560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1560");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        versionMappingInfo0.setCanForeignKey(true);
        boolean boolean6 = versionMappingInfo0.hasSchemaComponents();
        versionMappingInfo0.setJoinDirection((int) '4');
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1561");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        org.apache.openjpa.jdbc.schema.Index index10 = versionMappingInfo0.getIndex();
        org.apache.openjpa.jdbc.schema.Index index11 = null;
        versionMappingInfo0.setIndex(index11);
        versionMappingInfo0.clear();
        org.apache.openjpa.meta.MetaDataContext metaDataContext14 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext14, false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNull(index10);
    }

    @Test
    public void test1562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1562");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey11 = null;
        versionMappingInfo0.setForeignKey(foreignKey11);
        versionMappingInfo0.setJoinDirection(0);
        java.lang.String str15 = versionMappingInfo0.getStrategy();
        int int16 = versionMappingInfo0.getJoinDirection();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier17 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList18 = versionMappingInfo0.getColumns(dBIdentifier17);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier19 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList20 = versionMappingInfo0.getColumns(dBIdentifier19);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo21 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo21.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext24 = null;
        versionMappingInfo21.assertNoIndex(metaDataContext24, false);
        java.lang.String str27 = versionMappingInfo21.getStrategy();
        boolean boolean28 = versionMappingInfo21.canUnique();
        org.apache.openjpa.meta.MetaDataContext metaDataContext29 = null;
        versionMappingInfo21.assertNoIndex(metaDataContext29, false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo32 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo32.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext35 = null;
        versionMappingInfo32.assertNoIndex(metaDataContext35, false);
        java.lang.String str38 = versionMappingInfo32.getStrategy();
        boolean boolean39 = versionMappingInfo32.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray40 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean41 = versionMappingInfo32.spansMultipleTables(columnArray40);
        boolean boolean42 = versionMappingInfo21.spansMultipleTables(columnArray40);
        boolean boolean43 = versionMappingInfo0.spansMultipleTables(columnArray40);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(columnList18);
        org.junit.Assert.assertNotNull(columnList20);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "hi!" + "'", str27, "hi!");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "hi!" + "'", str38, "hi!");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(columnArray40);
        org.junit.Assert.assertArrayEquals(columnArray40, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
    }

    @Test
    public void test1563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1563");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        versionMappingInfo0.setCanUnique(false);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO8 = versionMappingInfo0.getColumnIO();
        org.apache.openjpa.jdbc.schema.Index index9 = null;
        versionMappingInfo0.setIndex(index9);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList11 = versionMappingInfo0.getColumns();
        org.junit.Assert.assertNull(columnIO8);
        org.junit.Assert.assertNotNull(columnList11);
    }

    @Test
    public void test1564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1564");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo3 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo3.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext6 = null;
        versionMappingInfo3.assertNoIndex(metaDataContext6, false);
        versionMappingInfo3.setCanUnique(false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo11 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo11.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext14 = null;
        versionMappingInfo11.assertNoIndex(metaDataContext14, false);
        java.lang.String str17 = versionMappingInfo11.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext18 = null;
        versionMappingInfo11.assertNoJoin(metaDataContext18, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo21 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo21.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList24 = versionMappingInfo21.getColumns();
        versionMappingInfo11.setColumns(columnList24);
        versionMappingInfo3.setColumns(columnList24);
        versionMappingInfo0.setColumns(columnList24);
        java.lang.Class<?> wildcardClass28 = columnList24.getClass();
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertNotNull(columnList24);
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test1565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1565");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext12 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext12, true);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier15 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList16 = versionMappingInfo0.getColumns(dBIdentifier15);
        int int17 = versionMappingInfo0.getJoinDirection();
        boolean boolean18 = versionMappingInfo0.isImplicitRelation();
        versionMappingInfo0.clear();
        org.apache.openjpa.meta.MetaDataContext metaDataContext20 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext20, true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test1566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1566");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey11 = null;
        versionMappingInfo0.setForeignKey(foreignKey11);
        versionMappingInfo0.setJoinDirection(0);
        java.lang.String str15 = versionMappingInfo0.getStrategy();
        int int16 = versionMappingInfo0.getJoinDirection();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier17 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList18 = versionMappingInfo0.getColumns(dBIdentifier17);
        versionMappingInfo0.setStrategy("");
        versionMappingInfo0.setImplicitRelation(false);
        versionMappingInfo0.setImplicitRelation(true);
        org.apache.openjpa.jdbc.schema.Index index25 = null;
        versionMappingInfo0.setIndex(index25);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(columnList18);
    }

    @Test
    public void test1567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1567");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        versionMappingInfo0.setImplicitRelation(false);
        org.apache.openjpa.jdbc.schema.Index index6 = versionMappingInfo0.getIndex();
        boolean boolean7 = versionMappingInfo0.isImplicitRelation();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList9 = versionMappingInfo0.getColumns("hi!");
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo12 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo12.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext15 = null;
        versionMappingInfo12.assertNoIndex(metaDataContext15, false);
        java.lang.String str18 = versionMappingInfo12.getStrategy();
        versionMappingInfo12.setImplicitRelation(false);
        versionMappingInfo12.setStrategy("");
        boolean boolean23 = versionMappingInfo12.hasSchemaComponents();
        int int24 = versionMappingInfo12.getJoinDirection();
        org.apache.openjpa.jdbc.schema.Index index25 = versionMappingInfo12.getIndex();
        org.apache.openjpa.jdbc.meta.Version version26 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo27 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo27.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext30 = null;
        versionMappingInfo27.assertNoIndex(metaDataContext30, false);
        java.lang.String str33 = versionMappingInfo27.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext34 = null;
        versionMappingInfo27.assertNoJoin(metaDataContext34, true);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey37 = versionMappingInfo27.getForeignKey();
        org.apache.openjpa.jdbc.meta.Version version38 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo39 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo39.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext42 = null;
        versionMappingInfo39.assertNoIndex(metaDataContext42, false);
        java.lang.String str45 = versionMappingInfo39.getStrategy();
        boolean boolean46 = versionMappingInfo39.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray47 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean48 = versionMappingInfo39.spansMultipleTables(columnArray47);
        org.apache.openjpa.jdbc.schema.Index index50 = versionMappingInfo27.getIndex(version38, columnArray47, true);
        org.apache.openjpa.jdbc.schema.Index index52 = versionMappingInfo12.getIndex(version26, columnArray47, true);
        boolean boolean53 = versionMappingInfo0.spansMultipleTables(columnArray47);
        org.apache.openjpa.jdbc.schema.Index index54 = null;
        versionMappingInfo0.setIndex(index54);
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNull(index6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(columnList9);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertNull(index25);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "hi!" + "'", str33, "hi!");
        org.junit.Assert.assertNull(foreignKey37);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "hi!" + "'", str45, "hi!");
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(columnArray47);
        org.junit.Assert.assertArrayEquals(columnArray47, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNull(index50);
        org.junit.Assert.assertNull(index52);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
    }

    @Test
    public void test1568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1568");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.jdbc.schema.Column[] columnArray3 = new org.apache.openjpa.jdbc.schema.Column[] {};
        java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column> columnList4 = new java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<org.apache.openjpa.jdbc.schema.Column>) columnList4, columnArray3);
        versionMappingInfo0.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList4);
        org.apache.openjpa.jdbc.meta.Version version7 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo8 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version9 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo10 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo10.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext13 = null;
        versionMappingInfo10.assertNoIndex(metaDataContext13, false);
        java.lang.String str16 = versionMappingInfo10.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext17 = null;
        versionMappingInfo10.assertNoJoin(metaDataContext17, true);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey20 = versionMappingInfo10.getForeignKey();
        org.apache.openjpa.jdbc.meta.Version version21 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo22 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo22.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext25 = null;
        versionMappingInfo22.assertNoIndex(metaDataContext25, false);
        java.lang.String str28 = versionMappingInfo22.getStrategy();
        boolean boolean29 = versionMappingInfo22.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray30 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean31 = versionMappingInfo22.spansMultipleTables(columnArray30);
        org.apache.openjpa.jdbc.schema.Index index33 = versionMappingInfo10.getIndex(version21, columnArray30, true);
        org.apache.openjpa.jdbc.schema.Index index35 = versionMappingInfo8.getIndex(version9, columnArray30, false);
        org.apache.openjpa.jdbc.schema.Index index37 = versionMappingInfo0.getIndex(version7, columnArray30, false);
        org.apache.openjpa.jdbc.schema.Unique unique38 = versionMappingInfo0.getUnique();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey39 = versionMappingInfo0.getForeignKey();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList41 = versionMappingInfo0.getColumns("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext42 = null;
        versionMappingInfo0.assertNoForeignKey(metaDataContext42, true);
        org.junit.Assert.assertNotNull(columnArray3);
        org.junit.Assert.assertArrayEquals(columnArray3, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertNull(foreignKey20);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "hi!" + "'", str28, "hi!");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(columnArray30);
        org.junit.Assert.assertArrayEquals(columnArray30, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNull(index33);
        org.junit.Assert.assertNull(index35);
        org.junit.Assert.assertNull(index37);
        org.junit.Assert.assertNull(unique38);
        org.junit.Assert.assertNull(foreignKey39);
        org.junit.Assert.assertNotNull(columnList41);
    }

    @Test
    public void test1569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1569");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext7, true);
        org.apache.openjpa.jdbc.schema.Column[] columnArray10 = new org.apache.openjpa.jdbc.schema.Column[] {};
        java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column> columnList11 = new java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<org.apache.openjpa.jdbc.schema.Column>) columnList11, columnArray10);
        versionMappingInfo0.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList11);
        org.apache.openjpa.meta.MetaDataContext metaDataContext14 = null;
        versionMappingInfo0.assertNoUnique(metaDataContext14, true);
        org.apache.openjpa.jdbc.meta.Version version17 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo18 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo18.setStrategy("hi!");
        org.apache.openjpa.jdbc.schema.Column[] columnArray21 = new org.apache.openjpa.jdbc.schema.Column[] {};
        java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column> columnList22 = new java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column>();
        boolean boolean23 = java.util.Collections.addAll((java.util.Collection<org.apache.openjpa.jdbc.schema.Column>) columnList22, columnArray21);
        versionMappingInfo18.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList22);
        org.apache.openjpa.jdbc.meta.Version version25 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo26 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version27 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo28 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo28.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext31 = null;
        versionMappingInfo28.assertNoIndex(metaDataContext31, false);
        java.lang.String str34 = versionMappingInfo28.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext35 = null;
        versionMappingInfo28.assertNoJoin(metaDataContext35, true);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey38 = versionMappingInfo28.getForeignKey();
        org.apache.openjpa.jdbc.meta.Version version39 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo40 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo40.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext43 = null;
        versionMappingInfo40.assertNoIndex(metaDataContext43, false);
        java.lang.String str46 = versionMappingInfo40.getStrategy();
        boolean boolean47 = versionMappingInfo40.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray48 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean49 = versionMappingInfo40.spansMultipleTables(columnArray48);
        org.apache.openjpa.jdbc.schema.Index index51 = versionMappingInfo28.getIndex(version39, columnArray48, true);
        org.apache.openjpa.jdbc.schema.Index index53 = versionMappingInfo26.getIndex(version27, columnArray48, false);
        org.apache.openjpa.jdbc.schema.Index index55 = versionMappingInfo18.getIndex(version25, columnArray48, false);
        org.apache.openjpa.jdbc.schema.Index index57 = versionMappingInfo0.getIndex(version17, columnArray48, true);
        versionMappingInfo0.setStrategy("");
        boolean boolean60 = versionMappingInfo0.canIndex();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo61 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo61.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext64 = null;
        versionMappingInfo61.assertNoIndex(metaDataContext64, false);
        java.lang.String str67 = versionMappingInfo61.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext68 = null;
        versionMappingInfo61.assertNoJoin(metaDataContext68, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo71 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo71.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList74 = versionMappingInfo71.getColumns();
        versionMappingInfo61.setColumns(columnList74);
        org.apache.openjpa.meta.MetaDataContext metaDataContext76 = null;
        versionMappingInfo61.assertNoSchemaComponents(metaDataContext76, false);
        versionMappingInfo61.setCanIndex(true);
        boolean boolean81 = versionMappingInfo61.hasSchemaComponents();
        int int82 = versionMappingInfo61.getJoinDirection();
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo61);
        versionMappingInfo61.clear();
        org.apache.openjpa.meta.MetaDataContext metaDataContext85 = null;
        versionMappingInfo61.assertNoForeignKey(metaDataContext85, true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnArray10);
        org.junit.Assert.assertArrayEquals(columnArray10, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(columnArray21);
        org.junit.Assert.assertArrayEquals(columnArray21, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "hi!" + "'", str34, "hi!");
        org.junit.Assert.assertNull(foreignKey38);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "hi!" + "'", str46, "hi!");
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertNotNull(columnArray48);
        org.junit.Assert.assertArrayEquals(columnArray48, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNull(index51);
        org.junit.Assert.assertNull(index53);
        org.junit.Assert.assertNull(index55);
        org.junit.Assert.assertNull(index57);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "hi!" + "'", str67, "hi!");
        org.junit.Assert.assertNotNull(columnList74);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertTrue("'" + int82 + "' != '" + 0 + "'", int82 == 0);
    }

    @Test
    public void test1570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1570");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext12 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext12, true);
        org.apache.openjpa.meta.MetaDataContext metaDataContext15 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext15, true);
        org.apache.openjpa.jdbc.schema.Unique unique18 = versionMappingInfo0.getUnique();
        boolean boolean19 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO20 = null;
        versionMappingInfo0.setColumnIO(columnIO20);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNull(unique18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test1571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1571");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        versionMappingInfo0.setCanForeignKey(true);
        boolean boolean14 = versionMappingInfo0.canForeignKey();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList15 = versionMappingInfo0.getColumns();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(columnList15);
    }

    @Test
    public void test1572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1572");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean1 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.schema.Index index2 = versionMappingInfo0.getIndex();
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        java.lang.Object obj4 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo5 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo5.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList8 = versionMappingInfo5.getColumns();
        versionMappingInfo5.setCanForeignKey(true);
        org.apache.openjpa.jdbc.schema.Unique unique11 = null;
        versionMappingInfo5.setUnique(unique11);
        versionMappingInfo0.assertStrategy(metaDataContext3, obj4, (java.lang.Object) versionMappingInfo5, false);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO15 = null;
        versionMappingInfo5.setColumnIO(columnIO15);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(index2);
        org.junit.Assert.assertNotNull(columnList8);
    }

    @Test
    public void test1573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1573");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo10 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo10.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo10.getColumns();
        versionMappingInfo0.setColumns(columnList13);
        org.apache.openjpa.meta.MetaDataContext metaDataContext15 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext15, false);
        versionMappingInfo0.setCanIndex(true);
        boolean boolean20 = versionMappingInfo0.hasSchemaComponents();
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO21 = null;
        versionMappingInfo0.setColumnIO(columnIO21);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey23 = versionMappingInfo0.getForeignKey();
        versionMappingInfo0.setJoinDirection((int) (byte) 100);
        org.apache.openjpa.jdbc.schema.Unique unique26 = null;
        versionMappingInfo0.setUnique(unique26);
        org.apache.openjpa.jdbc.schema.Index index28 = versionMappingInfo0.getIndex();
        java.lang.String str29 = versionMappingInfo0.getStrategy();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList31 = versionMappingInfo0.getColumns("");
        int int32 = versionMappingInfo0.getJoinDirection();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList13);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNull(foreignKey23);
        org.junit.Assert.assertNull(index28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "hi!" + "'", str29, "hi!");
        org.junit.Assert.assertNotNull(columnList31);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 100 + "'", int32 == 100);
    }

    @Test
    public void test1574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1574");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo10 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo10.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo10.getColumns();
        versionMappingInfo0.setColumns(columnList13);
        org.apache.openjpa.meta.MetaDataContext metaDataContext15 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext15, false);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList18 = versionMappingInfo0.getColumns();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList19 = null;
        versionMappingInfo0.setColumns(columnList19);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList13);
        org.junit.Assert.assertNotNull(columnList18);
    }

    @Test
    public void test1575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1575");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey10 = versionMappingInfo0.getForeignKey();
        org.apache.openjpa.jdbc.meta.Version version11 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo12 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo12.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext15 = null;
        versionMappingInfo12.assertNoIndex(metaDataContext15, false);
        java.lang.String str18 = versionMappingInfo12.getStrategy();
        boolean boolean19 = versionMappingInfo12.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean21 = versionMappingInfo12.spansMultipleTables(columnArray20);
        org.apache.openjpa.jdbc.schema.Index index23 = versionMappingInfo0.getIndex(version11, columnArray20, true);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList24 = versionMappingInfo0.getColumns();
        org.apache.openjpa.meta.MetaDataContext metaDataContext25 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext25, false);
        int int28 = versionMappingInfo0.getJoinDirection();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNull(foreignKey10);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(columnArray20);
        org.junit.Assert.assertArrayEquals(columnArray20, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNull(index23);
        org.junit.Assert.assertNotNull(columnList24);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
    }

    @Test
    public void test1576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1576");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo10 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo10.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo10.getColumns();
        versionMappingInfo0.setColumns(columnList13);
        org.apache.openjpa.meta.MetaDataContext metaDataContext15 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext15, false);
        versionMappingInfo0.setCanIndex(true);
        boolean boolean20 = versionMappingInfo0.hasSchemaComponents();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey21 = versionMappingInfo0.getForeignKey();
        boolean boolean22 = versionMappingInfo0.isImplicitRelation();
        boolean boolean23 = versionMappingInfo0.canIndex();
        org.apache.openjpa.jdbc.schema.Index index24 = versionMappingInfo0.getIndex();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList13);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNull(foreignKey21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(index24);
    }

    @Test
    public void test1577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1577");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        versionMappingInfo0.setCanForeignKey(true);
        org.apache.openjpa.jdbc.schema.Unique unique6 = null;
        versionMappingInfo0.setUnique(unique6);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList9 = versionMappingInfo0.getColumns("");
        versionMappingInfo0.setCanForeignKey(false);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey12 = null;
        versionMappingInfo0.setForeignKey(foreignKey12);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier14 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList15 = versionMappingInfo0.getColumns(dBIdentifier14);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO16 = versionMappingInfo0.getColumnIO();
        versionMappingInfo0.setStrategy("hi!");
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNotNull(columnList9);
        org.junit.Assert.assertNotNull(columnList15);
        org.junit.Assert.assertNull(columnIO16);
    }

    @Test
    public void test1578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1578");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext7, true);
        org.apache.openjpa.jdbc.schema.Column[] columnArray10 = new org.apache.openjpa.jdbc.schema.Column[] {};
        java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column> columnList11 = new java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<org.apache.openjpa.jdbc.schema.Column>) columnList11, columnArray10);
        versionMappingInfo0.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList11);
        org.apache.openjpa.meta.MetaDataContext metaDataContext14 = null;
        versionMappingInfo0.assertNoUnique(metaDataContext14, true);
        boolean boolean17 = versionMappingInfo0.hasSchemaComponents();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo18 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean19 = versionMappingInfo18.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean21 = versionMappingInfo18.spansMultipleTables(columnArray20);
        boolean boolean22 = versionMappingInfo0.spansMultipleTables(columnArray20);
        org.apache.openjpa.jdbc.schema.Unique unique23 = versionMappingInfo0.getUnique();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnArray10);
        org.junit.Assert.assertArrayEquals(columnArray10, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(columnArray20);
        org.junit.Assert.assertArrayEquals(columnArray20, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNull(unique23);
    }

    @Test
    public void test1579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1579");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        versionMappingInfo0.setImplicitRelation(false);
        org.apache.openjpa.jdbc.schema.Index index9 = null;
        versionMappingInfo0.setIndex(index9);
        org.apache.openjpa.meta.MetaDataContext metaDataContext11 = null;
        versionMappingInfo0.assertNoForeignKey(metaDataContext11, false);
        org.apache.openjpa.meta.MetaDataContext metaDataContext14 = null;
        versionMappingInfo0.assertNoUnique(metaDataContext14, true);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey17 = null;
        versionMappingInfo0.setForeignKey(foreignKey17);
        versionMappingInfo0.setImplicitRelation(false);
        org.apache.openjpa.meta.MetaDataContext metaDataContext21 = null;
        org.apache.openjpa.jdbc.meta.MappingInfo.TableDefaults tableDefaults22 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Table table26 = versionMappingInfo0.createTable(metaDataContext21, tableDefaults22, "", "", true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.meta.MetaDataContext.getRepository()\" because \"context\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
    }

    @Test
    public void test1580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1580");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        org.apache.openjpa.meta.MetaDataContext metaDataContext4 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext4, true);
        org.apache.openjpa.jdbc.schema.Unique unique7 = versionMappingInfo0.getUnique();
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO8 = null;
        versionMappingInfo0.setColumnIO(columnIO8);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo10 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo10.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo10.getColumns();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey14 = null;
        versionMappingInfo10.setForeignKey(foreignKey14);
        org.apache.openjpa.jdbc.schema.Index index16 = null;
        versionMappingInfo10.setIndex(index16);
        boolean boolean18 = versionMappingInfo10.canIndex();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo19 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean20 = versionMappingInfo19.canUnique();
        org.apache.openjpa.jdbc.schema.Index index21 = versionMappingInfo19.getIndex();
        org.apache.openjpa.jdbc.schema.Index index22 = null;
        versionMappingInfo19.setIndex(index22);
        versionMappingInfo19.setStrategy("hi!");
        versionMappingInfo19.setCanForeignKey(true);
        org.apache.openjpa.jdbc.meta.Version version28 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo29 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean30 = versionMappingInfo29.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray31 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean32 = versionMappingInfo29.spansMultipleTables(columnArray31);
        org.apache.openjpa.jdbc.schema.Index index34 = versionMappingInfo19.getIndex(version28, columnArray31, false);
        boolean boolean35 = versionMappingInfo10.spansMultipleTables(columnArray31);
        boolean boolean36 = versionMappingInfo0.spansMultipleTables(columnArray31);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO37 = versionMappingInfo0.getColumnIO();
        versionMappingInfo0.setJoinDirection((int) (byte) -1);
        versionMappingInfo0.setCanIndex(true);
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNull(unique7);
        org.junit.Assert.assertNotNull(columnList13);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNull(index21);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(columnArray31);
        org.junit.Assert.assertArrayEquals(columnArray31, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNull(index34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNull(columnIO37);
    }

    @Test
    public void test1581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1581");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey4 = null;
        versionMappingInfo0.setForeignKey(foreignKey4);
        org.apache.openjpa.jdbc.meta.Version version6 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext10 = null;
        versionMappingInfo7.assertNoIndex(metaDataContext10, false);
        java.lang.String str13 = versionMappingInfo7.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext14 = null;
        versionMappingInfo7.assertNoIndex(metaDataContext14, true);
        int int17 = versionMappingInfo7.getJoinDirection();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey18 = versionMappingInfo7.getForeignKey();
        versionMappingInfo7.setJoinDirection((int) (short) 10);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo21 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo21.setStrategy("");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo24 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo24.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext27 = null;
        versionMappingInfo24.assertNoIndex(metaDataContext27, false);
        versionMappingInfo24.setCanUnique(false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo32 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo32.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext35 = null;
        versionMappingInfo32.assertNoIndex(metaDataContext35, false);
        java.lang.String str38 = versionMappingInfo32.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext39 = null;
        versionMappingInfo32.assertNoJoin(metaDataContext39, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo42 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo42.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList45 = versionMappingInfo42.getColumns();
        versionMappingInfo32.setColumns(columnList45);
        versionMappingInfo24.setColumns(columnList45);
        org.apache.openjpa.jdbc.schema.Index index48 = versionMappingInfo24.getIndex();
        int int49 = versionMappingInfo24.getJoinDirection();
        org.apache.openjpa.meta.MetaDataContext metaDataContext50 = null;
        versionMappingInfo24.assertNoUnique(metaDataContext50, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo53 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo53.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList56 = versionMappingInfo53.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier57 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList58 = versionMappingInfo53.getColumns(dBIdentifier57);
        boolean boolean59 = versionMappingInfo53.hasSchemaComponents();
        versionMappingInfo53.clear();
        versionMappingInfo53.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey62 = null;
        versionMappingInfo53.setForeignKey(foreignKey62);
        versionMappingInfo24.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo53);
        org.apache.openjpa.jdbc.meta.Version version65 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo66 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo66.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList69 = versionMappingInfo66.getColumns();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey70 = null;
        versionMappingInfo66.setForeignKey(foreignKey70);
        org.apache.openjpa.jdbc.schema.Index index72 = null;
        versionMappingInfo66.setIndex(index72);
        boolean boolean74 = versionMappingInfo66.canIndex();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo75 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean76 = versionMappingInfo75.canUnique();
        org.apache.openjpa.jdbc.schema.Index index77 = versionMappingInfo75.getIndex();
        org.apache.openjpa.jdbc.schema.Index index78 = null;
        versionMappingInfo75.setIndex(index78);
        versionMappingInfo75.setStrategy("hi!");
        versionMappingInfo75.setCanForeignKey(true);
        org.apache.openjpa.jdbc.meta.Version version84 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo85 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean86 = versionMappingInfo85.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray87 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean88 = versionMappingInfo85.spansMultipleTables(columnArray87);
        org.apache.openjpa.jdbc.schema.Index index90 = versionMappingInfo75.getIndex(version84, columnArray87, false);
        boolean boolean91 = versionMappingInfo66.spansMultipleTables(columnArray87);
        org.apache.openjpa.jdbc.schema.Index index93 = versionMappingInfo53.getIndex(version65, columnArray87, false);
        boolean boolean94 = versionMappingInfo21.spansMultipleTables(columnArray87);
        boolean boolean95 = versionMappingInfo7.spansMultipleTables(columnArray87);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column[] columnArray97 = versionMappingInfo0.getColumns(version6, columnArray87, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.jdbc.meta.Version.getClassMapping()\" because \"version\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNull(foreignKey18);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "hi!" + "'", str38, "hi!");
        org.junit.Assert.assertNotNull(columnList45);
        org.junit.Assert.assertNull(index48);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 0 + "'", int49 == 0);
        org.junit.Assert.assertNotNull(columnList56);
        org.junit.Assert.assertNotNull(columnList58);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertNotNull(columnList69);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + true + "'", boolean74 == true);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + true + "'", boolean76 == true);
        org.junit.Assert.assertNull(index77);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + true + "'", boolean86 == true);
        org.junit.Assert.assertNotNull(columnArray87);
        org.junit.Assert.assertArrayEquals(columnArray87, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
        org.junit.Assert.assertNull(index90);
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + false + "'", boolean91 == false);
        org.junit.Assert.assertNull(index93);
        org.junit.Assert.assertTrue("'" + boolean94 + "' != '" + false + "'", boolean94 == false);
        org.junit.Assert.assertTrue("'" + boolean95 + "' != '" + false + "'", boolean95 == false);
    }

    @Test
    public void test1582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1582");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean1 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.schema.Index index2 = versionMappingInfo0.getIndex();
        org.apache.openjpa.jdbc.schema.Index index3 = null;
        versionMappingInfo0.setIndex(index3);
        versionMappingInfo0.setStrategy("hi!");
        versionMappingInfo0.setCanForeignKey(true);
        org.apache.openjpa.jdbc.meta.Version version9 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo10 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean11 = versionMappingInfo10.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray12 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean13 = versionMappingInfo10.spansMultipleTables(columnArray12);
        org.apache.openjpa.jdbc.schema.Index index15 = versionMappingInfo0.getIndex(version9, columnArray12, false);
        org.apache.openjpa.meta.MetaDataContext metaDataContext16 = null;
        org.apache.openjpa.jdbc.meta.MappingInfo.TableDefaults tableDefaults17 = null;
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier18 = null;
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier19 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Table table21 = versionMappingInfo0.createTable(metaDataContext16, tableDefaults17, dBIdentifier18, dBIdentifier19, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.meta.MetaDataContext.getRepository()\" because \"context\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(index2);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(columnArray12);
        org.junit.Assert.assertArrayEquals(columnArray12, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNull(index15);
    }

    @Test
    public void test1583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1583");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier12 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo0.getColumns(dBIdentifier12);
        org.apache.openjpa.jdbc.schema.Column[] columnArray14 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean15 = versionMappingInfo0.spansMultipleTables(columnArray14);
        boolean boolean16 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey17 = versionMappingInfo0.getForeignKey();
        versionMappingInfo0.setCanIndex(false);
        boolean boolean20 = versionMappingInfo0.canUnique();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList13);
        org.junit.Assert.assertNotNull(columnArray14);
        org.junit.Assert.assertArrayEquals(columnArray14, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(foreignKey17);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test1584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1584");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.clear();
        boolean boolean11 = versionMappingInfo0.hasSchemaComponents();
        org.apache.openjpa.meta.MetaDataContext metaDataContext12 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext12, false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test1585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1585");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean1 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.schema.Index index2 = versionMappingInfo0.getIndex();
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        java.lang.Object obj4 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo5 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo5.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList8 = versionMappingInfo5.getColumns();
        versionMappingInfo5.setCanForeignKey(true);
        org.apache.openjpa.jdbc.schema.Unique unique11 = null;
        versionMappingInfo5.setUnique(unique11);
        versionMappingInfo0.assertStrategy(metaDataContext3, obj4, (java.lang.Object) versionMappingInfo5, false);
        versionMappingInfo5.setCanForeignKey(false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo17 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean18 = versionMappingInfo17.canUnique();
        org.apache.openjpa.jdbc.schema.Index index19 = versionMappingInfo17.getIndex();
        org.apache.openjpa.meta.MetaDataContext metaDataContext20 = null;
        java.lang.Object obj21 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo22 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo22.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList25 = versionMappingInfo22.getColumns();
        versionMappingInfo22.setCanForeignKey(true);
        org.apache.openjpa.jdbc.schema.Unique unique28 = null;
        versionMappingInfo22.setUnique(unique28);
        versionMappingInfo17.assertStrategy(metaDataContext20, obj21, (java.lang.Object) versionMappingInfo22, false);
        org.apache.openjpa.meta.MetaDataContext metaDataContext32 = null;
        versionMappingInfo17.assertNoForeignKey(metaDataContext32, false);
        versionMappingInfo5.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo17);
        org.apache.openjpa.jdbc.schema.Unique unique36 = null;
        versionMappingInfo5.setUnique(unique36);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(index2);
        org.junit.Assert.assertNotNull(columnList8);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNull(index19);
        org.junit.Assert.assertNotNull(columnList25);
    }

    @Test
    public void test1586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1586");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey11 = null;
        versionMappingInfo0.setForeignKey(foreignKey11);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo13 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo13.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList16 = versionMappingInfo13.getColumns();
        versionMappingInfo13.setCanForeignKey(true);
        org.apache.openjpa.jdbc.schema.Unique unique19 = null;
        versionMappingInfo13.setUnique(unique19);
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo13);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier22 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList23 = versionMappingInfo13.getColumns(dBIdentifier22);
        int int24 = versionMappingInfo13.getJoinDirection();
        org.apache.openjpa.jdbc.meta.Version version25 = null;
        // The following exception was thrown during execution in test generation
        try {
            versionMappingInfo13.syncWith(version25);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.jdbc.meta.Version.getClassMapping()\" because \"version\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList16);
        org.junit.Assert.assertNotNull(columnList23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
    }

    @Test
    public void test1587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1587");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList10 = versionMappingInfo7.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier11 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo7.getColumns(dBIdentifier11);
        versionMappingInfo0.setColumns(columnList12);
        org.apache.openjpa.jdbc.schema.Unique unique14 = versionMappingInfo0.getUnique();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey15 = null;
        versionMappingInfo0.setForeignKey(foreignKey15);
        versionMappingInfo0.setJoinDirection(2);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo19 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo19.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList22 = versionMappingInfo19.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier23 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList24 = versionMappingInfo19.getColumns(dBIdentifier23);
        boolean boolean25 = versionMappingInfo19.hasSchemaComponents();
        versionMappingInfo19.setCanUnique(true);
        versionMappingInfo19.setJoinDirection((int) (byte) 0);
        versionMappingInfo19.setStrategy("");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList32 = versionMappingInfo19.getColumns();
        versionMappingInfo0.setColumns(columnList32);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo34 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo34.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext37 = null;
        versionMappingInfo34.assertNoIndex(metaDataContext37, false);
        java.lang.String str40 = versionMappingInfo34.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext41 = null;
        versionMappingInfo34.assertNoJoin(metaDataContext41, true);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey44 = versionMappingInfo34.getForeignKey();
        org.apache.openjpa.jdbc.meta.Version version45 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo46 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo46.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext49 = null;
        versionMappingInfo46.assertNoIndex(metaDataContext49, false);
        java.lang.String str52 = versionMappingInfo46.getStrategy();
        boolean boolean53 = versionMappingInfo46.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray54 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean55 = versionMappingInfo46.spansMultipleTables(columnArray54);
        org.apache.openjpa.jdbc.schema.Index index57 = versionMappingInfo34.getIndex(version45, columnArray54, true);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList58 = versionMappingInfo34.getColumns();
        versionMappingInfo0.setColumns(columnList58);
        org.apache.openjpa.jdbc.schema.Index index60 = null;
        versionMappingInfo0.setIndex(index60);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList10);
        org.junit.Assert.assertNotNull(columnList12);
        org.junit.Assert.assertNull(unique14);
        org.junit.Assert.assertNotNull(columnList22);
        org.junit.Assert.assertNotNull(columnList24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(columnList32);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "hi!" + "'", str40, "hi!");
        org.junit.Assert.assertNull(foreignKey44);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "hi!" + "'", str52, "hi!");
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertNotNull(columnArray54);
        org.junit.Assert.assertArrayEquals(columnArray54, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNull(index57);
        org.junit.Assert.assertNotNull(columnList58);
    }

    @Test
    public void test1588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1588");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey11 = null;
        versionMappingInfo0.setForeignKey(foreignKey11);
        versionMappingInfo0.setJoinDirection(0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext15 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext15, true);
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey20 = null;
        versionMappingInfo0.setForeignKey(foreignKey20);
        versionMappingInfo0.setCanForeignKey(false);
        versionMappingInfo0.setJoinDirection((int) (short) 1);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
    }

    @Test
    public void test1589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1589");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList10 = versionMappingInfo7.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier11 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo7.getColumns(dBIdentifier11);
        versionMappingInfo0.setColumns(columnList12);
        org.apache.openjpa.jdbc.schema.Index index14 = null;
        versionMappingInfo0.setIndex(index14);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo16 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo16.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList19 = versionMappingInfo16.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier20 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList21 = versionMappingInfo16.getColumns(dBIdentifier20);
        boolean boolean22 = versionMappingInfo16.hasSchemaComponents();
        versionMappingInfo16.setCanUnique(true);
        versionMappingInfo16.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext27 = null;
        versionMappingInfo16.assertNoForeignKey(metaDataContext27, false);
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo16);
        versionMappingInfo0.setCanIndex(false);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList33 = versionMappingInfo0.getColumns();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList10);
        org.junit.Assert.assertNotNull(columnList12);
        org.junit.Assert.assertNotNull(columnList19);
        org.junit.Assert.assertNotNull(columnList21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(columnList33);
    }

    @Test
    public void test1590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1590");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext7, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo10 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo10.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext13 = null;
        versionMappingInfo10.assertNoIndex(metaDataContext13, false);
        java.lang.String str16 = versionMappingInfo10.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext17 = null;
        versionMappingInfo10.assertNoJoin(metaDataContext17, true);
        versionMappingInfo10.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey21 = null;
        versionMappingInfo10.setForeignKey(foreignKey21);
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo10);
        org.apache.openjpa.meta.MetaDataContext metaDataContext24 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext24, false);
        boolean boolean27 = versionMappingInfo0.hasSchemaComponents();
        org.apache.openjpa.meta.MetaDataContext metaDataContext28 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext28, false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo31 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo31.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext34 = null;
        versionMappingInfo31.assertNoIndex(metaDataContext34, false);
        java.lang.String str37 = versionMappingInfo31.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext38 = null;
        versionMappingInfo31.assertNoIndex(metaDataContext38, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo41 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo41.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext44 = null;
        versionMappingInfo41.assertNoIndex(metaDataContext44, false);
        java.lang.String str47 = versionMappingInfo41.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext48 = null;
        versionMappingInfo41.assertNoJoin(metaDataContext48, true);
        versionMappingInfo41.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey52 = null;
        versionMappingInfo41.setForeignKey(foreignKey52);
        versionMappingInfo31.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo41);
        boolean boolean55 = versionMappingInfo31.isImplicitRelation();
        org.apache.openjpa.meta.MetaDataContext metaDataContext56 = null;
        versionMappingInfo31.assertNoSchemaComponents(metaDataContext56, true);
        org.apache.openjpa.jdbc.schema.Index index59 = null;
        versionMappingInfo31.setIndex(index59);
        versionMappingInfo0.copy((org.apache.openjpa.jdbc.meta.MappingInfo) versionMappingInfo31);
        org.apache.openjpa.meta.MetaDataContext metaDataContext62 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext62, false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "hi!" + "'", str37, "hi!");
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "hi!" + "'", str47, "hi!");
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
    }

    @Test
    public void test1591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1591");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext12 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext12, true);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier15 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList16 = versionMappingInfo0.getColumns(dBIdentifier15);
        int int17 = versionMappingInfo0.getJoinDirection();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo18 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo18.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext21 = null;
        versionMappingInfo18.assertNoIndex(metaDataContext21, false);
        versionMappingInfo18.setCanUnique(false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo26 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo26.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext29 = null;
        versionMappingInfo26.assertNoIndex(metaDataContext29, false);
        java.lang.String str32 = versionMappingInfo26.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext33 = null;
        versionMappingInfo26.assertNoJoin(metaDataContext33, true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo36 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo36.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList39 = versionMappingInfo36.getColumns();
        versionMappingInfo26.setColumns(columnList39);
        versionMappingInfo18.setColumns(columnList39);
        versionMappingInfo0.setColumns(columnList39);
        org.apache.openjpa.meta.MetaDataContext metaDataContext43 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext43, true);
        versionMappingInfo0.setCanUnique(true);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier48 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList49 = versionMappingInfo0.getColumns(dBIdentifier48);
        org.apache.openjpa.jdbc.schema.Index index50 = versionMappingInfo0.getIndex();
        org.apache.openjpa.meta.MetaDataContext metaDataContext51 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext51, false);
        versionMappingInfo0.setCanForeignKey(false);
        versionMappingInfo0.setCanUnique(true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "hi!" + "'", str32, "hi!");
        org.junit.Assert.assertNotNull(columnList39);
        org.junit.Assert.assertNotNull(columnList49);
        org.junit.Assert.assertNull(index50);
    }

    @Test
    public void test1592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1592");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier4 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList5 = versionMappingInfo0.getColumns(dBIdentifier4);
        boolean boolean6 = versionMappingInfo0.hasSchemaComponents();
        versionMappingInfo0.clear();
        boolean boolean8 = versionMappingInfo0.canUnique();
        boolean boolean9 = versionMappingInfo0.canForeignKey();
        versionMappingInfo0.clear();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo11 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo11.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext14 = null;
        versionMappingInfo11.assertNoIndex(metaDataContext14, false);
        java.lang.String str17 = versionMappingInfo11.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext18 = null;
        versionMappingInfo11.assertNoJoin(metaDataContext18, true);
        versionMappingInfo11.clear();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey22 = null;
        versionMappingInfo11.setForeignKey(foreignKey22);
        versionMappingInfo11.setJoinDirection(0);
        java.lang.String str26 = versionMappingInfo11.getStrategy();
        versionMappingInfo11.setImplicitRelation(false);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo29 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo29.setStrategy("hi!");
        org.apache.openjpa.jdbc.schema.Column[] columnArray32 = new org.apache.openjpa.jdbc.schema.Column[] {};
        java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column> columnList33 = new java.util.ArrayList<org.apache.openjpa.jdbc.schema.Column>();
        boolean boolean34 = java.util.Collections.addAll((java.util.Collection<org.apache.openjpa.jdbc.schema.Column>) columnList33, columnArray32);
        versionMappingInfo29.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList33);
        versionMappingInfo11.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList33);
        versionMappingInfo0.setColumns((java.util.List<org.apache.openjpa.jdbc.schema.Column>) columnList33);
        versionMappingInfo0.setCanUnique(true);
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNotNull(columnList5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertNotNull(columnArray32);
        org.junit.Assert.assertArrayEquals(columnArray32, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test1593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1593");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.clear();
        org.apache.openjpa.jdbc.schema.Index index11 = null;
        versionMappingInfo0.setIndex(index11);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey13 = null;
        versionMappingInfo0.setForeignKey(foreignKey13);
        org.apache.openjpa.meta.MetaDataContext metaDataContext15 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext15, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.meta.MetaDataContext metaDataContext20 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext20, true);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey23 = versionMappingInfo0.getForeignKey();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNull(foreignKey23);
    }

    @Test
    public void test1594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1594");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        versionMappingInfo0.setCanForeignKey(true);
        org.apache.openjpa.jdbc.schema.Unique unique6 = null;
        versionMappingInfo0.setUnique(unique6);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList9 = versionMappingInfo0.getColumns("");
        versionMappingInfo0.setCanForeignKey(false);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey12 = null;
        versionMappingInfo0.setForeignKey(foreignKey12);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO14 = null;
        versionMappingInfo0.setColumnIO(columnIO14);
        versionMappingInfo0.setJoinDirection((int) ' ');
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier18 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList19 = versionMappingInfo0.getColumns(dBIdentifier18);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey20 = null;
        versionMappingInfo0.setForeignKey(foreignKey20);
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNotNull(columnList9);
        org.junit.Assert.assertNotNull(columnList19);
    }

    @Test
    public void test1595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1595");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO6 = versionMappingInfo0.getColumnIO();
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        versionMappingInfo0.setCanForeignKey(false);
        org.apache.openjpa.jdbc.meta.Version version11 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo12 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean13 = versionMappingInfo12.canUnique();
        org.apache.openjpa.jdbc.schema.Index index14 = versionMappingInfo12.getIndex();
        org.apache.openjpa.jdbc.schema.Index index15 = null;
        versionMappingInfo12.setIndex(index15);
        versionMappingInfo12.setStrategy("hi!");
        versionMappingInfo12.setCanForeignKey(true);
        org.apache.openjpa.jdbc.meta.Version version21 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo22 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean23 = versionMappingInfo22.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray24 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean25 = versionMappingInfo22.spansMultipleTables(columnArray24);
        org.apache.openjpa.jdbc.schema.Index index27 = versionMappingInfo12.getIndex(version21, columnArray24, false);
        org.apache.openjpa.jdbc.schema.Index index29 = versionMappingInfo0.getIndex(version11, columnArray24, false);
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO30 = versionMappingInfo0.getColumnIO();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo31 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo31.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList34 = versionMappingInfo31.getColumns();
        versionMappingInfo31.setCanForeignKey(false);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey37 = versionMappingInfo31.getForeignKey();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo38 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo38.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext41 = null;
        versionMappingInfo38.assertNoIndex(metaDataContext41, false);
        java.lang.String str44 = versionMappingInfo38.getStrategy();
        versionMappingInfo38.setImplicitRelation(false);
        versionMappingInfo38.setStrategy("");
        boolean boolean49 = versionMappingInfo38.hasSchemaComponents();
        versionMappingInfo38.setCanIndex(true);
        org.apache.openjpa.jdbc.schema.Index index52 = null;
        versionMappingInfo38.setIndex(index52);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList55 = versionMappingInfo38.getColumns("hi!");
        versionMappingInfo31.setColumns(columnList55);
        versionMappingInfo0.setColumns(columnList55);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList58 = versionMappingInfo0.getColumns();
        org.junit.Assert.assertNull(columnIO6);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(index14);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(columnArray24);
        org.junit.Assert.assertArrayEquals(columnArray24, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNull(index27);
        org.junit.Assert.assertNull(index29);
        org.junit.Assert.assertNull(columnIO30);
        org.junit.Assert.assertNotNull(columnList34);
        org.junit.Assert.assertNull(foreignKey37);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "hi!" + "'", str44, "hi!");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(columnList55);
        org.junit.Assert.assertNotNull(columnList58);
    }

    @Test
    public void test1596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1596");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList10 = versionMappingInfo7.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier11 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo7.getColumns(dBIdentifier11);
        versionMappingInfo0.setColumns(columnList12);
        org.apache.openjpa.jdbc.schema.Index index14 = null;
        versionMappingInfo0.setIndex(index14);
        versionMappingInfo0.setCanIndex(true);
        org.apache.openjpa.jdbc.schema.Index index18 = null;
        versionMappingInfo0.setIndex(index18);
        int int20 = versionMappingInfo0.getJoinDirection();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList10);
        org.junit.Assert.assertNotNull(columnList12);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test1597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1597");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean1 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray2 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean3 = versionMappingInfo0.spansMultipleTables(columnArray2);
        versionMappingInfo0.setCanUnique(false);
        int int6 = versionMappingInfo0.getJoinDirection();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(columnArray2);
        org.junit.Assert.assertArrayEquals(columnArray2, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1598");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean1 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray2 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean3 = versionMappingInfo0.spansMultipleTables(columnArray2);
        org.apache.openjpa.meta.MetaDataContext metaDataContext4 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext4, true);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList8 = versionMappingInfo0.getColumns("hi!");
        versionMappingInfo0.setJoinDirection((-1));
        org.apache.openjpa.jdbc.schema.Index index11 = versionMappingInfo0.getIndex();
        int int12 = versionMappingInfo0.getJoinDirection();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(columnArray2);
        org.junit.Assert.assertArrayEquals(columnArray2, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(columnList8);
        org.junit.Assert.assertNull(index11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
    }

    @Test
    public void test1599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1599");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.clear();
        org.apache.openjpa.meta.MetaDataContext metaDataContext11 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext11, false);
        versionMappingInfo0.setCanUnique(false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
    }

    @Test
    public void test1600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1600");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        versionMappingInfo0.setCanForeignKey(false);
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey6 = versionMappingInfo0.getForeignKey();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext10 = null;
        versionMappingInfo7.assertNoIndex(metaDataContext10, false);
        java.lang.String str13 = versionMappingInfo7.getStrategy();
        versionMappingInfo7.setImplicitRelation(false);
        versionMappingInfo7.setStrategy("");
        boolean boolean18 = versionMappingInfo7.hasSchemaComponents();
        versionMappingInfo7.setCanIndex(true);
        org.apache.openjpa.jdbc.schema.Index index21 = null;
        versionMappingInfo7.setIndex(index21);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList24 = versionMappingInfo7.getColumns("hi!");
        versionMappingInfo0.setColumns(columnList24);
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList26 = versionMappingInfo0.getColumns();
        org.apache.openjpa.jdbc.schema.Index index27 = versionMappingInfo0.getIndex();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList28 = versionMappingInfo0.getColumns();
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertNull(foreignKey6);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(columnList24);
        org.junit.Assert.assertNotNull(columnList26);
        org.junit.Assert.assertNull(index27);
        org.junit.Assert.assertNotNull(columnList28);
    }

    @Test
    public void test1601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1601");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList10 = versionMappingInfo7.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier11 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo7.getColumns(dBIdentifier11);
        versionMappingInfo0.setColumns(columnList12);
        org.apache.openjpa.jdbc.schema.Unique unique14 = versionMappingInfo0.getUnique();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey15 = null;
        versionMappingInfo0.setForeignKey(foreignKey15);
        boolean boolean17 = versionMappingInfo0.canUnique();
        org.apache.openjpa.meta.MetaDataContext metaDataContext18 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext18, true);
        versionMappingInfo0.setStrategy("hi!");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList10);
        org.junit.Assert.assertNotNull(columnList12);
        org.junit.Assert.assertNull(unique14);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test1602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1602");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList3 = versionMappingInfo0.getColumns();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey4 = null;
        versionMappingInfo0.setForeignKey(foreignKey4);
        boolean boolean6 = versionMappingInfo0.canForeignKey();
        org.junit.Assert.assertNotNull(columnList3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1603");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        boolean boolean1 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.schema.Index index2 = versionMappingInfo0.getIndex();
        org.apache.openjpa.jdbc.schema.ColumnIO columnIO3 = versionMappingInfo0.getColumnIO();
        versionMappingInfo0.setCanForeignKey(false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList10 = versionMappingInfo7.getColumns();
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList12 = versionMappingInfo7.getColumns("hi!");
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey13 = null;
        versionMappingInfo7.setForeignKey(foreignKey13);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier15 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList16 = versionMappingInfo7.getColumns(dBIdentifier15);
        versionMappingInfo0.setColumns(columnList16);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(index2);
        org.junit.Assert.assertNull(columnIO3);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(columnList10);
        org.junit.Assert.assertNotNull(columnList12);
        org.junit.Assert.assertNotNull(columnList16);
    }

    @Test
    public void test1604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1604");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        org.apache.openjpa.meta.MetaDataContext metaDataContext7 = null;
        versionMappingInfo0.assertNoJoin(metaDataContext7, true);
        versionMappingInfo0.setJoinDirection((int) (byte) 0);
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier12 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList13 = versionMappingInfo0.getColumns(dBIdentifier12);
        org.apache.openjpa.jdbc.schema.Column[] columnArray14 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean15 = versionMappingInfo0.spansMultipleTables(columnArray14);
        org.apache.openjpa.meta.MetaDataContext metaDataContext16 = null;
        versionMappingInfo0.assertNoSchemaComponents(metaDataContext16, true);
        org.apache.openjpa.meta.MetaDataContext metaDataContext19 = null;
        versionMappingInfo0.assertNoUnique(metaDataContext19, true);
        boolean boolean22 = versionMappingInfo0.canUnique();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier23 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList24 = versionMappingInfo0.getColumns(dBIdentifier23);
        org.apache.openjpa.jdbc.schema.Index index25 = versionMappingInfo0.getIndex();
        versionMappingInfo0.setImplicitRelation(true);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo28 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo28.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext31 = null;
        versionMappingInfo28.assertNoIndex(metaDataContext31, false);
        java.lang.String str34 = versionMappingInfo28.getStrategy();
        boolean boolean35 = versionMappingInfo28.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray36 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean37 = versionMappingInfo28.spansMultipleTables(columnArray36);
        versionMappingInfo28.setCanIndex(true);
        org.apache.openjpa.jdbc.meta.Version version40 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo41 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo41.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext44 = null;
        versionMappingInfo41.assertNoIndex(metaDataContext44, false);
        java.lang.String str47 = versionMappingInfo41.getStrategy();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo48 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo48.setStrategy("hi!");
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList51 = versionMappingInfo48.getColumns();
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier52 = null;
        java.util.List<org.apache.openjpa.jdbc.schema.Column> columnList53 = versionMappingInfo48.getColumns(dBIdentifier52);
        versionMappingInfo41.setColumns(columnList53);
        versionMappingInfo41.clear();
        org.apache.openjpa.jdbc.schema.Unique unique56 = null;
        versionMappingInfo41.setUnique(unique56);
        org.apache.openjpa.jdbc.meta.Version version58 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo59 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo59.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext62 = null;
        versionMappingInfo59.assertNoIndex(metaDataContext62, false);
        java.lang.String str65 = versionMappingInfo59.getStrategy();
        boolean boolean66 = versionMappingInfo59.canUnique();
        org.apache.openjpa.jdbc.schema.Column[] columnArray67 = new org.apache.openjpa.jdbc.schema.Column[] {};
        boolean boolean68 = versionMappingInfo59.spansMultipleTables(columnArray67);
        org.apache.openjpa.jdbc.schema.Index index70 = versionMappingInfo41.getIndex(version58, columnArray67, true);
        org.apache.openjpa.jdbc.schema.Index index72 = versionMappingInfo28.getIndex(version40, columnArray67, true);
        boolean boolean73 = versionMappingInfo0.spansMultipleTables(columnArray67);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNotNull(columnList13);
        org.junit.Assert.assertNotNull(columnArray14);
        org.junit.Assert.assertArrayEquals(columnArray14, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(columnList24);
        org.junit.Assert.assertNull(index25);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "hi!" + "'", str34, "hi!");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(columnArray36);
        org.junit.Assert.assertArrayEquals(columnArray36, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "hi!" + "'", str47, "hi!");
        org.junit.Assert.assertNotNull(columnList51);
        org.junit.Assert.assertNotNull(columnList53);
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "hi!" + "'", str65, "hi!");
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertNotNull(columnArray67);
        org.junit.Assert.assertArrayEquals(columnArray67, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertNull(index70);
        org.junit.Assert.assertNull(index72);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
    }

    @Test
    public void test1605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoRandoopTest3.test1605");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.meta.MetaDataContext metaDataContext3 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext3, false);
        java.lang.String str6 = versionMappingInfo0.getStrategy();
        versionMappingInfo0.setImplicitRelation(false);
        boolean boolean9 = versionMappingInfo0.hasSchemaComponents();
        org.apache.openjpa.jdbc.schema.ForeignKey foreignKey10 = versionMappingInfo0.getForeignKey();
        org.apache.openjpa.meta.MetaDataContext metaDataContext11 = null;
        versionMappingInfo0.assertNoIndex(metaDataContext11, true);
        org.apache.openjpa.meta.MetaDataContext metaDataContext14 = null;
        org.apache.openjpa.jdbc.meta.MappingInfo.TableDefaults tableDefaults15 = null;
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier16 = null;
        org.apache.openjpa.jdbc.identifier.DBIdentifier dBIdentifier17 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Table table19 = versionMappingInfo0.createTable(metaDataContext14, tableDefaults15, dBIdentifier16, dBIdentifier17, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.meta.MetaDataContext.getRepository()\" because \"context\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNull(foreignKey10);
    }
}

