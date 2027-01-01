package org.apache.openjpa.jdbc.meta;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class VersionMappingInfoC1RandoopSupportoTest3 {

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
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1501");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("");
        versionMappingInfo0.setStrategy("");
        versionMappingInfo0.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version7);
        org.apache.openjpa.jdbc.schema.Column[] columnArray9 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray9, column12);
        org.apache.openjpa.jdbc.schema.Column column14 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray9, column14);
        org.apache.openjpa.jdbc.schema.Column[] columnArray17 = versionMappingInfo0.getMultiTableColumns(version7, columnArray9, false);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=timestamp; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version7);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version7), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray9);
        org.junit.Assert.assertArrayEquals(columnArray9, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column12);
        org.junit.Assert.assertNotNull(columnArray13);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray13), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(columnArray15);
        org.junit.Assert.assertArrayEquals(columnArray15, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertNotNull(columnArray17);
        org.junit.Assert.assertArrayEquals(columnArray17, new org.apache.openjpa.jdbc.schema.Column[] {});
    }

    @Test
    public void test1502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1502");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "hi!", (int) (byte) 0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, true, false);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":0:8]");
        org.junit.Assert.assertNotNull(column3);
    }

    @Test
    public void test1503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1503");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, true);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, false);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1504");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "VERSN", (int) (short) 0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, true, false);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.VERSN:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column3);
    }

    @Test
    public void test1505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1505");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version1, "");
        versionMappingInfo0.syncWith(version1);
        org.apache.openjpa.jdbc.meta.Version version6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version6);
        versionMappingInfo0.syncWith(version6);
        org.apache.openjpa.jdbc.meta.Version version9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version9);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version9);
        org.apache.openjpa.jdbc.schema.Column column14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version9, "hi!", (int) '#');
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version9);
        versionMappingInfo0.syncWith(version9);
        org.apache.openjpa.jdbc.schema.Column column19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version9, "VERSN", 1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version6), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version9), "ALTRA=[]; ORDINE=[ORDINE.\"hi!\":35:8, ORDINE.VERSN:1:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column14);
        org.junit.Assert.assertNotNull(column19);
    }

    @Test
    public void test1506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1506");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "V2", 0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.V2:0:8]");
        org.junit.Assert.assertNotNull(column3);
    }

    @Test
    public void test1507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1507");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "VERSN");
        org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "hi!", 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray6 = null;
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray6);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":0:8]");
        org.junit.Assert.assertNotNull(column5);
    }

    @Test
    public void test1508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1508");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "VERSN", 93);
        org.apache.openjpa.jdbc.schema.Column column6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "hi!", (int) (byte) -1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:93:8, ORDINE_DETTAGLIO.\"hi!\":-1:8]");
        org.junit.Assert.assertNotNull(column3);
        org.junit.Assert.assertNotNull(column6);
    }

    @Test
    public void test1509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1509");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version1);
        versionMappingInfo0.syncWith(version1);
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version7);
        versionMappingInfo0.syncWith(version7);
        org.apache.openjpa.jdbc.meta.Version version10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version10);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version10, false, true);
        org.apache.openjpa.jdbc.meta.Version version15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version15, true, false);
        org.apache.openjpa.jdbc.schema.Column[] columnArray19 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column22 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray23 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray19, column22);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version15, columnArray19);
        org.apache.openjpa.jdbc.schema.Column column27 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("hi!", 100);
        org.apache.openjpa.jdbc.schema.Column[] columnArray28 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray19, column27);
        org.apache.openjpa.jdbc.schema.Column column31 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", 93);
        org.apache.openjpa.jdbc.schema.Column[] columnArray32 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray19, column31);
        org.apache.openjpa.jdbc.schema.Column[] columnArray34 = versionMappingInfo0.getColumns(version10, columnArray19, false);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=version-number; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version7);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version7), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version10);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version10), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version15);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version15), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray19);
        org.junit.Assert.assertArrayEquals(columnArray19, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column22);
        org.junit.Assert.assertNotNull(columnArray23);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray23), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column27);
        org.junit.Assert.assertNotNull(columnArray28);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray28), "[ALTRA.\"hi!\":100:8]");
        org.junit.Assert.assertNotNull(column31);
        org.junit.Assert.assertNotNull(columnArray32);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray32), "[ALTRA.:93:8]");
        org.junit.Assert.assertNotNull(columnArray34);
        org.junit.Assert.assertArrayEquals(columnArray34, new org.apache.openjpa.jdbc.schema.Column[] {});
    }

    @Test
    public void test1510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1510");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "V2", 0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.V2:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column5);
    }

    @Test
    public void test1511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1511");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray4 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray4, column7);
        org.apache.openjpa.jdbc.meta.Version version9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.schema.Column column12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version9, "VERSN", 93);
        org.apache.openjpa.jdbc.schema.Column[] columnArray13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray8, column12);
        org.apache.openjpa.jdbc.schema.Column column16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", 93);
        org.apache.openjpa.jdbc.schema.Column[] columnArray17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray13, column16);
        org.apache.openjpa.jdbc.schema.Column column20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonna("VERSN", (int) (byte) 10);
        org.apache.openjpa.jdbc.schema.Column[] columnArray21 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray17, column20);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray17);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray4);
        org.junit.Assert.assertArrayEquals(columnArray4, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column7);
        org.junit.Assert.assertNotNull(columnArray8);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray8), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(version9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version9), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:93:8]");
        org.junit.Assert.assertNotNull(column12);
        org.junit.Assert.assertNotNull(columnArray13);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray13), "[ORDINE_DETTAGLIO.V2:-1:8, ORDINE_DETTAGLIO.VERSN:93:8]");
        org.junit.Assert.assertNotNull(column16);
        org.junit.Assert.assertNotNull(columnArray17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray17), "[ORDINE_DETTAGLIO.V2:-1:8, ORDINE_DETTAGLIO.VERSN:93:8, ORDINE_DETTAGLIO.V2:93:8]");
        org.junit.Assert.assertNotNull(column20);
        org.junit.Assert.assertNotNull(columnArray21);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray21), "[ORDINE_DETTAGLIO.V2:-1:8, ORDINE_DETTAGLIO.VERSN:93:8, ORDINE_DETTAGLIO.V2:93:8, .VERSN:10:8]");
    }

    @Test
    public void test1512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1512");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version1, "VERSN");
        versionMappingInfo0.syncWith(version1);
        org.apache.openjpa.jdbc.meta.Version version6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version6);
        org.apache.openjpa.jdbc.schema.Column column11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version6, "V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version6);
        versionMappingInfo0.syncWith(version6);
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version16 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray17 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column[] columnArray19 = versionMappingInfo0.getMultiTableColumns(version16, columnArray17, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.jdbc.meta.Version.getClassMapping()\" because \"vers\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version6), "ALTRA=[]; ORDINE=[ORDINE.V2:-1:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column11);
    }

    @Test
    public void test1513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1513");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "V2");
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1514");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "V2");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, false);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, false);
        org.apache.openjpa.jdbc.schema.Column[] columnArray11 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray11, column14);
        org.apache.openjpa.jdbc.meta.Version version16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version16, "VERSN", (int) (short) 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray15, column19);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray15);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray11);
        org.junit.Assert.assertArrayEquals(columnArray11, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column14);
        org.junit.Assert.assertNotNull(columnArray15);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray15), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(version16);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version16), "ALTRA=[]; ORDINE=[ORDINE.VERSN:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column19);
        org.junit.Assert.assertNotNull(columnArray20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray20), "[ORDINE_DETTAGLIO.V2:-1:8, ORDINE.VERSN:0:8]");
    }

    @Test
    public void test1515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1515");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, true);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1516");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.schema.Column[] columnArray1 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column2 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray1, column2);
        boolean boolean4 = versionMappingInfo0.spansMultipleTables(columnArray1);
        org.apache.openjpa.jdbc.schema.Column column7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("", (-1));
        org.apache.openjpa.jdbc.schema.Column[] columnArray8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray1, column7);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(columnArray1);
        org.junit.Assert.assertArrayEquals(columnArray1, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray3);
        org.junit.Assert.assertArrayEquals(columnArray3, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(column7);
        org.junit.Assert.assertNotNull(columnArray8);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray8), "[ORDINE_DETTAGLIO.:-1:8]");
    }

    @Test
    public void test1517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1517");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("timestamp");
        versionMappingInfo0.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version5);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version5);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version5);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version5);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version5);
        versionMappingInfo0.syncWith(version5);
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version14);
        org.apache.openjpa.jdbc.schema.Column[] columnArray16 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray16, column19);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version14, columnArray16);
        org.apache.openjpa.jdbc.schema.Column column24 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("", (int) (byte) 1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray16, column24);
        boolean boolean26 = versionMappingInfo0.spansMultipleTables(columnArray16);
        org.apache.openjpa.jdbc.schema.Column[] columnArray27 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column30 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray31 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray27, column30);
        org.apache.openjpa.jdbc.schema.Column column34 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("VERSN", (int) (short) 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray35 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray27, column34);
        boolean boolean36 = versionMappingInfo0.spansMultipleTables(columnArray35);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version5);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version5), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version14);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version14), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray16);
        org.junit.Assert.assertArrayEquals(columnArray16, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column19);
        org.junit.Assert.assertNotNull(columnArray20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray20), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column24);
        org.junit.Assert.assertNotNull(columnArray25);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray25), "[ORDINE_DETTAGLIO.:1:8]");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(columnArray27);
        org.junit.Assert.assertArrayEquals(columnArray27, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column30);
        org.junit.Assert.assertNotNull(columnArray31);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray31), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column34);
        org.junit.Assert.assertNotNull(columnArray35);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray35), "[ORDINE_DETTAGLIO.VERSN:0:8]");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
    }

    @Test
    public void test1518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1518");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "V2", 0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "VERSN");
        org.apache.openjpa.jdbc.schema.Column column8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "VERSN", (int) (short) 0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, true, false);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.V2:0:8, ORDINE.VERSN:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column3);
        org.junit.Assert.assertNotNull(column8);
    }

    @Test
    public void test1519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1519");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "V2");
        org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "V2", (int) (short) -1);
        org.apache.openjpa.jdbc.schema.Column column8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "hi!", (int) (byte) -1);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.V2:-1:8, ORDINE_DETTAGLIO.\"hi!\":-1:8]");
        org.junit.Assert.assertNotNull(column5);
        org.junit.Assert.assertNotNull(column8);
    }

    @Test
    public void test1520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1520");
        org.apache.openjpa.jdbc.schema.Column[] columnArray0 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column1 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray2 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray0, column1);
        org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonna("V2", (int) (short) 100);
        org.apache.openjpa.jdbc.schema.Column[] columnArray6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray2, column5);
        org.apache.openjpa.jdbc.schema.Column column9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("", (int) (short) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray2, column9);
        org.junit.Assert.assertNotNull(columnArray0);
        org.junit.Assert.assertArrayEquals(columnArray0, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray2);
        org.junit.Assert.assertArrayEquals(columnArray2, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertNotNull(column5);
        org.junit.Assert.assertNotNull(columnArray6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray6), "[null, .V2:100:8]");
        org.junit.Assert.assertNotNull(column9);
        org.junit.Assert.assertNotNull(columnArray10);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray10), "[null, ORDINE_DETTAGLIO.:-1:8]");
    }

    @Test
    public void test1521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1521");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, true, false);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, true, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column column9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "", (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: You must supply a valid name for this schema component.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1522");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version1, "VERSN");
        versionMappingInfo0.syncWith(version1);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo6 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo6.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version9);
        versionMappingInfo6.syncWith(version9);
        org.apache.openjpa.jdbc.meta.Version version12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version12);
        org.apache.openjpa.jdbc.schema.Column[] columnArray14 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray18 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray14, column17);
        org.apache.openjpa.jdbc.schema.Column column21 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", 1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray22 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray14, column21);
        org.apache.openjpa.jdbc.schema.Column[] columnArray24 = versionMappingInfo6.getColumns(version12, columnArray22, true);
        boolean boolean25 = versionMappingInfo0.spansMultipleTables(columnArray22);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=VERSN; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo6), "strategia=null; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version9), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version12);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version12), "ALTRA=[ALTRA.\"1\":1:8]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray14);
        org.junit.Assert.assertArrayEquals(columnArray14, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column17);
        org.junit.Assert.assertNotNull(columnArray18);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray18), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column21);
        org.junit.Assert.assertNotNull(columnArray22);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray22), "[ALTRA.\"1\":1:8]");
        org.junit.Assert.assertNotNull(columnArray24);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray24), "[ALTRA.\"1\":1:8]");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test1523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1523");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("");
        versionMappingInfo0.setStrategy("");
        versionMappingInfo0.setStrategy("");
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.schema.Column column12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version9, "VERSN", 93);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version9);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version9, true, false);
        org.apache.openjpa.jdbc.schema.Column column19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version9, "hi!", (int) (short) 1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version9);
        org.apache.openjpa.jdbc.meta.Version version21 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.schema.Column[] columnArray22 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray26 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray22, column25);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version21, columnArray26);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column[] columnArray29 = versionMappingInfo0.getMultiTableColumns(version9, columnArray26, false);
            org.junit.Assert.fail("Expected exception of type org.apache.openjpa.util.MetaDataException; message: For \"org.apache.openjpa.jdbc.meta.SupportoRandoop$Ordine<version>\", expected 1 column(s), but found 0.");
        } catch (org.apache.openjpa.util.MetaDataException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version9), "ALTRA=[]; ORDINE=[ORDINE.\"hi!\":1:8]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:93:8]");
        org.junit.Assert.assertNotNull(column12);
        org.junit.Assert.assertNotNull(column19);
        org.junit.Assert.assertNotNull(version21);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version21), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray22);
        org.junit.Assert.assertArrayEquals(columnArray22, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column25);
        org.junit.Assert.assertNotNull(columnArray26);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray26), "[ORDINE_DETTAGLIO.V2:-1:8]");
    }

    @Test
    public void test1524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1524");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.schema.Column[] columnArray1 = null;
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "hi!");
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1525");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version1);
        versionMappingInfo0.syncWith(version1);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo6 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo6.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version9);
        versionMappingInfo6.syncWith(version9);
        versionMappingInfo0.syncWith(version9);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version9);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo6), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version9), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1526");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.schema.Column column4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "hi!", (int) (short) 100);
        org.apache.openjpa.jdbc.schema.Column column7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "V2", (int) (short) 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray8 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray8, column11);
        org.apache.openjpa.jdbc.schema.Column column15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", 1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray8, column15);
        org.apache.openjpa.jdbc.schema.Column column19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("hi!", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray16, column19);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray20);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.V2:0:8]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":100:8]");
        org.junit.Assert.assertNotNull(column4);
        org.junit.Assert.assertNotNull(column7);
        org.junit.Assert.assertNotNull(columnArray8);
        org.junit.Assert.assertArrayEquals(columnArray8, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column11);
        org.junit.Assert.assertNotNull(columnArray12);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray12), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column15);
        org.junit.Assert.assertNotNull(columnArray16);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray16), "[ALTRA.:1:8]");
        org.junit.Assert.assertNotNull(column19);
        org.junit.Assert.assertNotNull(columnArray20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray20), "[ALTRA.:1:8, ALTRA.\"hi!\":-1:8]");
    }

    @Test
    public void test1527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1527");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "hi!", (int) '4');
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.\"hi!\":52:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column3);
    }

    @Test
    public void test1528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1528");
        org.apache.openjpa.jdbc.meta.Version version0 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo1 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.schema.Column[] columnArray2 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray2, column5);
        boolean boolean7 = versionMappingInfo1.spansMultipleTables(columnArray2);
        org.apache.openjpa.jdbc.schema.Column[] columnArray8 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray8, column11);
        boolean boolean13 = versionMappingInfo1.spansMultipleTables(columnArray12);
        org.apache.openjpa.jdbc.meta.Version version14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version14);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo16 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version17);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version17, "");
        versionMappingInfo16.syncWith(version17);
        org.apache.openjpa.jdbc.schema.Column[] columnArray22 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray26 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray22, column25);
        org.apache.openjpa.jdbc.schema.Column column27 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray28 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray22, column27);
        boolean boolean29 = versionMappingInfo16.spansMultipleTables(columnArray22);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version14, columnArray22);
        boolean boolean31 = versionMappingInfo1.spansMultipleTables(columnArray22);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.jdbc.meta.Version.setColumns(org.apache.openjpa.jdbc.schema.Column[])\" because \"versione\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo1), "strategia=null; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(columnArray2);
        org.junit.Assert.assertArrayEquals(columnArray2, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column5);
        org.junit.Assert.assertNotNull(columnArray6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray6), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(columnArray8);
        org.junit.Assert.assertArrayEquals(columnArray8, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column11);
        org.junit.Assert.assertNotNull(columnArray12);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray12), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(version14);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version14), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo16), "strategia=null; colonne=[]; indice=; scrittura=true/true");
        org.junit.Assert.assertNotNull(version17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version17), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray22);
        org.junit.Assert.assertArrayEquals(columnArray22, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column25);
        org.junit.Assert.assertNotNull(columnArray26);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray26), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(columnArray28);
        org.junit.Assert.assertArrayEquals(columnArray28, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test1529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1529");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo1 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version2 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version2, "VERSN", 93);
        versionMappingInfo1.syncWith(version2);
        org.apache.openjpa.jdbc.schema.Column[] columnArray7 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column8 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray7, column8);
        org.apache.openjpa.jdbc.schema.Column[] columnArray11 = versionMappingInfo0.getColumns(version2, columnArray7, true);
        org.apache.openjpa.jdbc.meta.Version version12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.Version version13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version13);
        org.apache.openjpa.jdbc.schema.Column[] columnArray15 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version13, columnArray15);
        org.apache.openjpa.jdbc.schema.Column column19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("V2", (int) '4');
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray15, column19);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column[] columnArray22 = versionMappingInfo0.getMultiTableColumns(version12, columnArray20, true);
            org.junit.Assert.fail("Expected exception of type org.apache.openjpa.util.UserException; message: One of the version column \"V2\" has been associated with table \"ALTRA\", but no primary or secondary table of such name exists.");
        } catch (org.apache.openjpa.util.UserException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo1), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version2);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version2), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:93:8]");
        org.junit.Assert.assertNotNull(column5);
        org.junit.Assert.assertNotNull(columnArray7);
        org.junit.Assert.assertArrayEquals(columnArray7, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray9);
        org.junit.Assert.assertArrayEquals(columnArray9, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertNotNull(columnArray11);
        org.junit.Assert.assertArrayEquals(columnArray11, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(version12);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version12), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version13);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version13), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray15);
        org.junit.Assert.assertArrayEquals(columnArray15, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column19);
        org.junit.Assert.assertNotNull(columnArray20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray20), "[ALTRA.V2:52:8]");
    }

    @Test
    public void test1530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1530");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray3 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version1, columnArray3);
        boolean boolean5 = versionMappingInfo0.spansMultipleTables(columnArray3);
        org.apache.openjpa.jdbc.meta.Version version6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version6, true, true);
        versionMappingInfo0.syncWith(version6);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo13 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo14 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo14.setStrategy("hi!");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo17 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo17.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        versionMappingInfo17.syncWith(version20);
        org.apache.openjpa.jdbc.meta.Version version22 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.schema.Column column25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version22, "V2", 0);
        versionMappingInfo17.syncWith(version22);
        org.apache.openjpa.jdbc.schema.Column[] columnArray27 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column28 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray29 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray27, column28);
        boolean boolean30 = versionMappingInfo17.spansMultipleTables(columnArray27);
        boolean boolean31 = versionMappingInfo14.spansMultipleTables(columnArray27);
        boolean boolean32 = versionMappingInfo13.spansMultipleTables(columnArray27);
        boolean boolean33 = versionMappingInfo0.spansMultipleTables(columnArray27);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray3);
        org.junit.Assert.assertArrayEquals(columnArray3, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(version6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version6), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo13), "strategia=null; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo14), "strategia=hi!; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo17), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version20), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version22);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version22), "ALTRA=[]; ORDINE=[ORDINE.V2:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column25);
        org.junit.Assert.assertNotNull(columnArray27);
        org.junit.Assert.assertArrayEquals(columnArray27, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray29);
        org.junit.Assert.assertArrayEquals(columnArray29, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test1531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1531");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version3);
        org.apache.openjpa.jdbc.schema.Column[] columnArray5 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray5, column8);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version3, columnArray5);
        org.apache.openjpa.jdbc.meta.Version version11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version11);
        org.apache.openjpa.jdbc.schema.Column[] columnArray13 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray13, column16);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version11, columnArray13);
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = versionMappingInfo0.getColumns(version3, columnArray13, true);
        org.apache.openjpa.jdbc.meta.Version version21 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version21);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version21);
        org.apache.openjpa.jdbc.meta.Version version24 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version24);
        org.apache.openjpa.jdbc.schema.Column[] columnArray26 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column29 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray30 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray26, column29);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version24, columnArray26);
        org.apache.openjpa.jdbc.schema.Column column34 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("", (int) (byte) 1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray35 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray26, column34);
        org.apache.openjpa.jdbc.schema.Column[] columnArray37 = versionMappingInfo0.getColumns(version21, columnArray26, false);
        versionMappingInfo0.setStrategy("");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version3);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version3), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray5);
        org.junit.Assert.assertArrayEquals(columnArray5, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column8);
        org.junit.Assert.assertNotNull(columnArray9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray9), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(version11);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version11), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray13);
        org.junit.Assert.assertArrayEquals(columnArray13, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column16);
        org.junit.Assert.assertNotNull(columnArray17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray17), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(columnArray20);
        org.junit.Assert.assertArrayEquals(columnArray20, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(version21);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version21), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version24);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version24), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray26);
        org.junit.Assert.assertArrayEquals(columnArray26, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column29);
        org.junit.Assert.assertNotNull(columnArray30);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray30), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column34);
        org.junit.Assert.assertNotNull(columnArray35);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray35), "[ORDINE_DETTAGLIO.:1:8]");
        org.junit.Assert.assertNotNull(columnArray37);
        org.junit.Assert.assertArrayEquals(columnArray37, new org.apache.openjpa.jdbc.schema.Column[] {});
    }

    @Test
    public void test1532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1532");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version1, "VERSN", (int) (short) 0);
        versionMappingInfo0.syncWith(version1);
        org.apache.openjpa.jdbc.meta.Version version6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        versionMappingInfo0.syncWith(version6);
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version10 = null;
        org.apache.openjpa.jdbc.meta.Version version11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.schema.Column[] columnArray12 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray12, column15);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version11, columnArray12);
        org.apache.openjpa.jdbc.schema.Column column20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("V2", (int) '4');
        org.apache.openjpa.jdbc.schema.Column[] columnArray21 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray12, column20);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column[] columnArray23 = versionMappingInfo0.getMultiTableColumns(version10, columnArray21, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.jdbc.meta.Version.getClassMapping()\" because \"vers\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[ORDINE.VERSN:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column4);
        org.junit.Assert.assertNotNull(version6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version6), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version11);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version11), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray12);
        org.junit.Assert.assertArrayEquals(columnArray12, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column15);
        org.junit.Assert.assertNotNull(columnArray16);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray16), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column20);
        org.junit.Assert.assertNotNull(columnArray21);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray21), "[ALTRA.V2:52:8]");
    }

    @Test
    public void test1533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1533");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "hi!");
        org.apache.openjpa.jdbc.schema.Column column7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "V2", 10);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.V2:10:8]");
        org.junit.Assert.assertNotNull(column7);
    }

    @Test
    public void test1534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1534");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "V2");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "hi!");
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1535");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("");
        versionMappingInfo0.setStrategy("");
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.Version version8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version8);
        org.apache.openjpa.jdbc.schema.Column column12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version8, "V2", (int) (byte) 1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version8);
        org.apache.openjpa.jdbc.schema.Column[] columnArray14 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version8, columnArray14);
        org.apache.openjpa.jdbc.schema.Column[] columnArray17 = versionMappingInfo0.getColumns(version7, columnArray14, true);
        org.apache.openjpa.jdbc.meta.Version version18 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version18);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version18, "");
        org.apache.openjpa.jdbc.schema.Column[] columnArray22 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray26 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray22, column25);
        org.apache.openjpa.jdbc.schema.Column column29 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", (int) 'a');
        org.apache.openjpa.jdbc.schema.Column[] columnArray30 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray22, column29);
        org.apache.openjpa.jdbc.schema.Column[] columnArray32 = versionMappingInfo0.getMultiTableColumns(version18, columnArray22, false);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version18, "hi!");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version18, "hi!");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version7);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version7), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version8);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version8), "ALTRA=[]; ORDINE=[ORDINE.V2:1:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column12);
        org.junit.Assert.assertNotNull(columnArray14);
        org.junit.Assert.assertArrayEquals(columnArray14, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray17);
        org.junit.Assert.assertArrayEquals(columnArray17, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(version18);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version18), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray22);
        org.junit.Assert.assertArrayEquals(columnArray22, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column25);
        org.junit.Assert.assertNotNull(columnArray26);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray26), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column29);
        org.junit.Assert.assertNotNull(columnArray30);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray30), "[ALTRA.:97:8]");
        org.junit.Assert.assertNotNull(columnArray32);
        org.junit.Assert.assertArrayEquals(columnArray32, new org.apache.openjpa.jdbc.schema.Column[] {});
    }

    @Test
    public void test1536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1536");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "V2");
        org.apache.openjpa.jdbc.schema.Column[] columnArray5 = null;
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray5);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1537");
        org.apache.openjpa.jdbc.schema.Column column2 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", (int) (short) -1);
        org.junit.Assert.assertNotNull(column2);
    }

    @Test
    public void test1538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1538");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: You must supply a valid name for this schema component.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1539");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1540");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version1);
        versionMappingInfo0.syncWith(version1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray4 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray4, column7);
        boolean boolean9 = versionMappingInfo0.spansMultipleTables(columnArray8);
        org.apache.openjpa.jdbc.meta.Version version10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version10);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version10);
        org.apache.openjpa.jdbc.schema.Column[] columnArray13 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray13, column16);
        org.apache.openjpa.jdbc.schema.Column column18 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray13, column18);
        org.apache.openjpa.jdbc.schema.Column column22 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonna("", (int) (short) 100);
        org.apache.openjpa.jdbc.schema.Column[] columnArray23 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray13, column22);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo24 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version25);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version25);
        versionMappingInfo24.syncWith(version25);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version25);
        org.apache.openjpa.jdbc.schema.Column column32 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version25, "V2", (int) '4');
        org.apache.openjpa.jdbc.schema.Column[] columnArray33 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray23, column32);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column[] columnArray35 = versionMappingInfo0.getMultiTableColumns(version10, columnArray33, false);
            org.junit.Assert.fail("Expected exception of type org.apache.openjpa.util.MetaDataException; message: For \"org.apache.openjpa.jdbc.meta.SupportoRandoop$Ordine<version>\", expected 1 column(s), but found 0.");
        } catch (org.apache.openjpa.util.MetaDataException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray4);
        org.junit.Assert.assertArrayEquals(columnArray4, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column7);
        org.junit.Assert.assertNotNull(columnArray8);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray8), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(version10);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version10), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray13);
        org.junit.Assert.assertArrayEquals(columnArray13, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column16);
        org.junit.Assert.assertNotNull(columnArray17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray17), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(columnArray19);
        org.junit.Assert.assertArrayEquals(columnArray19, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertNotNull(column22);
        org.junit.Assert.assertNotNull(columnArray23);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray23), "[.\"1\":100:8]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo24), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version25);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version25), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.V2:52:8]");
        org.junit.Assert.assertNotNull(column32);
        org.junit.Assert.assertNotNull(columnArray33);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray33), "[.\"1\":100:8, ORDINE_DETTAGLIO.V2:52:8]");
    }

    @Test
    public void test1541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1541");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.schema.Column[] columnArray1 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray1, column4);
        org.apache.openjpa.jdbc.schema.Column column8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", (int) 'a');
        org.apache.openjpa.jdbc.schema.Column[] columnArray9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray1, column8);
        org.apache.openjpa.jdbc.schema.Column column12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (short) 100);
        org.apache.openjpa.jdbc.schema.Column[] columnArray13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray9, column12);
        org.apache.openjpa.jdbc.meta.Version version14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version14);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version14);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version14);
        org.apache.openjpa.jdbc.schema.Column column20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version14, "hi!", (int) (short) 1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray21 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray9, column20);
        boolean boolean22 = versionMappingInfo0.spansMultipleTables(columnArray21);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(columnArray1);
        org.junit.Assert.assertArrayEquals(columnArray1, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column4);
        org.junit.Assert.assertNotNull(columnArray5);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray5), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column8);
        org.junit.Assert.assertNotNull(columnArray9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray9), "[ALTRA.:97:8]");
        org.junit.Assert.assertNotNull(column12);
        org.junit.Assert.assertNotNull(columnArray13);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray13), "[ALTRA.:97:8, ORDINE_DETTAGLIO.V2:100:8]");
        org.junit.Assert.assertNotNull(version14);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version14), "ALTRA=[]; ORDINE=[ORDINE.\"hi!\":1:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column20);
        org.junit.Assert.assertNotNull(columnArray21);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray21), "[ALTRA.:97:8, ORDINE.\"hi!\":1:8]");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test1542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1542");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1543");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.Version version2 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version2, "VERSN", (int) (short) 0);
        org.apache.openjpa.jdbc.schema.Column column8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version2, "V2", 100);
        org.apache.openjpa.jdbc.schema.Column[] columnArray9 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray9, column12);
        org.apache.openjpa.jdbc.schema.Column column16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", (int) 'a');
        org.apache.openjpa.jdbc.schema.Column[] columnArray17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray9, column16);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version2, columnArray9);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray9);
        org.apache.openjpa.jdbc.meta.Version version20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version20);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version20);
        org.apache.openjpa.jdbc.schema.Column column25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version20, "VERSN", (int) 'a');
        org.apache.openjpa.jdbc.schema.Column[] columnArray26 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray9, column25);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version2);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version2), "ALTRA=[]; ORDINE=[ORDINE.VERSN:0:8, ORDINE.V2:100:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column5);
        org.junit.Assert.assertNotNull(column8);
        org.junit.Assert.assertNotNull(columnArray9);
        org.junit.Assert.assertArrayEquals(columnArray9, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column12);
        org.junit.Assert.assertNotNull(columnArray13);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray13), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column16);
        org.junit.Assert.assertNotNull(columnArray17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray17), "[ALTRA.:97:8]");
        org.junit.Assert.assertNotNull(version20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version20), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:97:8]");
        org.junit.Assert.assertNotNull(column25);
        org.junit.Assert.assertNotNull(columnArray26);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray26), "[ORDINE_DETTAGLIO.VERSN:97:8]");
    }

    @Test
    public void test1544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1544");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "VERSN");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1545");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version3);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version3);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version3);
        versionMappingInfo0.syncWith(version3);
        versionMappingInfo0.setStrategy("");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version3);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version3), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1546");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.schema.Column column4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "hi!", (int) (short) 100);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, false);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":100:8]");
        org.junit.Assert.assertNotNull(column4);
    }

    @Test
    public void test1547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1547");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("", (int) (short) 0);
        org.apache.openjpa.jdbc.schema.Column column6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("hi!", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column column9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("hi!", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column column12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("", (int) (short) 0);
        org.apache.openjpa.jdbc.meta.Version version13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version13, "VERSN", (int) (short) 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray17 = new org.apache.openjpa.jdbc.schema.Column[] { column3, column6, column9, column12, column16 };
        boolean boolean18 = versionMappingInfo0.spansMultipleTables(columnArray17);
        org.apache.openjpa.jdbc.meta.Version version19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version19);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version19);
        versionMappingInfo0.syncWith(version19);
        versionMappingInfo0.setStrategy("hi!");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=hi!; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(column3);
        org.junit.Assert.assertNotNull(column6);
        org.junit.Assert.assertNotNull(column9);
        org.junit.Assert.assertNotNull(column12);
        org.junit.Assert.assertNotNull(version13);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version13), "ALTRA=[]; ORDINE=[ORDINE.VERSN:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column16);
        org.junit.Assert.assertNotNull(columnArray17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray17), "[ORDINE_DETTAGLIO.:0:8, ALTRA.\"hi!\":-1:8, ALTRA.\"hi!\":-1:8, ORDINE_DETTAGLIO.:0:8, ORDINE.VERSN:0:8]");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(version19);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version19), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1548");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray3 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray3, column6);
        org.apache.openjpa.jdbc.schema.Column column10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", (int) 'a');
        org.apache.openjpa.jdbc.schema.Column[] columnArray11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray3, column10);
        org.apache.openjpa.jdbc.schema.Column column14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", (int) (short) 10);
        org.apache.openjpa.jdbc.schema.Column[] columnArray15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray11, column14);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray11);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray3);
        org.junit.Assert.assertArrayEquals(columnArray3, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column6);
        org.junit.Assert.assertNotNull(columnArray7);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray7), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column10);
        org.junit.Assert.assertNotNull(columnArray11);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray11), "[ALTRA.:97:8]");
        org.junit.Assert.assertNotNull(column14);
        org.junit.Assert.assertNotNull(columnArray15);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray15), "[ALTRA.:97:8, ALTRA.:10:8]");
    }

    @Test
    public void test1549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1549");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "");
        org.apache.openjpa.jdbc.schema.Column[] columnArray7 = null;
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray7);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo9 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.schema.Column[] columnArray10 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column11 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray10, column11);
        boolean boolean13 = versionMappingInfo9.spansMultipleTables(columnArray10);
        org.apache.openjpa.jdbc.schema.Column column14 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray10, column14);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray15);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo9), "strategia=null; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(columnArray10);
        org.junit.Assert.assertArrayEquals(columnArray10, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray12);
        org.junit.Assert.assertArrayEquals(columnArray12, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(columnArray15);
        org.junit.Assert.assertArrayEquals(columnArray15, new org.apache.openjpa.jdbc.schema.Column[] { null });
    }

    @Test
    public void test1550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1550");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, true, false);
        org.apache.openjpa.jdbc.schema.Column column6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "V2", (int) (short) -1);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column6);
    }

    @Test
    public void test1551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1551");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version1);
        versionMappingInfo0.syncWith(version1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version1, false, false);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1552");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("timestamp");
        versionMappingInfo0.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        versionMappingInfo0.syncWith(version5);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version5, "hi!");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version5);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version5);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version5), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1553");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version1);
        versionMappingInfo0.syncWith(version1);
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        versionMappingInfo0.syncWith(version7);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version7);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version7, "VERSN");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version7);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version7), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1554");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.schema.Column column4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version1, "VERSN", 93);
        versionMappingInfo0.syncWith(version1);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo6 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo6.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version9);
        versionMappingInfo6.syncWith(version9);
        versionMappingInfo6.setStrategy("");
        versionMappingInfo6.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        versionMappingInfo6.syncWith(version16);
        versionMappingInfo0.syncWith(version16);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version16);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:93:8]");
        org.junit.Assert.assertNotNull(column4);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo6), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version9), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version16);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version16), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1555");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        versionMappingInfo0.syncWith(version1);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo3 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo3.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version6);
        org.apache.openjpa.jdbc.schema.Column column11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version6, "hi!", (int) (byte) -1);
        org.apache.openjpa.jdbc.meta.Version version12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version12);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version12);
        org.apache.openjpa.jdbc.meta.Version version15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version15);
        org.apache.openjpa.jdbc.schema.Column column19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version15, "V2", (int) (byte) 1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version15);
        org.apache.openjpa.jdbc.schema.Column[] columnArray21 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column24 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray21, column24);
        org.apache.openjpa.jdbc.schema.Column column26 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray27 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray21, column26);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version15, columnArray21);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version12, columnArray21);
        org.apache.openjpa.jdbc.schema.Column[] columnArray31 = versionMappingInfo3.getColumns(version6, columnArray21, false);
        boolean boolean32 = versionMappingInfo0.spansMultipleTables(columnArray31);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo3), "strategia=; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version6), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":-1:8]");
        org.junit.Assert.assertNotNull(column11);
        org.junit.Assert.assertNotNull(version12);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version12), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version15);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version15), "ALTRA=[]; ORDINE=[ORDINE.V2:1:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column19);
        org.junit.Assert.assertNotNull(columnArray21);
        org.junit.Assert.assertArrayEquals(columnArray21, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column24);
        org.junit.Assert.assertNotNull(columnArray25);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray25), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(columnArray27);
        org.junit.Assert.assertArrayEquals(columnArray27, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertNotNull(columnArray31);
        org.junit.Assert.assertArrayEquals(columnArray31, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test1556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1556");
        org.apache.openjpa.jdbc.meta.Version version0 = null;
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo1 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version2 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version2);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version2, "");
        versionMappingInfo1.syncWith(version2);
        org.apache.openjpa.jdbc.schema.Column[] columnArray7 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray7, column10);
        org.apache.openjpa.jdbc.schema.Column column12 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray7, column12);
        boolean boolean14 = versionMappingInfo1.spansMultipleTables(columnArray7);
        org.apache.openjpa.jdbc.schema.Column column17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray18 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray7, column17);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.jdbc.meta.Version.setColumns(org.apache.openjpa.jdbc.schema.Column[])\" because \"versione\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo1), "strategia=null; colonne=[]; indice=; scrittura=true/true");
        org.junit.Assert.assertNotNull(version2);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version2), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray7);
        org.junit.Assert.assertArrayEquals(columnArray7, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column10);
        org.junit.Assert.assertNotNull(columnArray11);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray11), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(columnArray13);
        org.junit.Assert.assertArrayEquals(columnArray13, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(column17);
        org.junit.Assert.assertNotNull(columnArray18);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray18), "[ORDINE_DETTAGLIO.V2:0:8]");
    }

    @Test
    public void test1557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1557");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray3 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version1, columnArray3);
        boolean boolean5 = versionMappingInfo0.spansMultipleTables(columnArray3);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo6 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version7, "VERSN", (int) (short) 0);
        versionMappingInfo6.syncWith(version7);
        org.apache.openjpa.jdbc.meta.Version version12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version12);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version12);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version12);
        org.apache.openjpa.jdbc.schema.Column[] columnArray16 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray16, column19);
        org.apache.openjpa.jdbc.schema.Column[] columnArray22 = versionMappingInfo6.getMultiTableColumns(version12, columnArray16, false);
        boolean boolean23 = versionMappingInfo0.spansMultipleTables(columnArray22);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray3);
        org.junit.Assert.assertArrayEquals(columnArray3, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo6), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version7);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version7), "ALTRA=[]; ORDINE=[ORDINE.VERSN:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column10);
        org.junit.Assert.assertNotNull(version12);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version12), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray16);
        org.junit.Assert.assertArrayEquals(columnArray16, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column19);
        org.junit.Assert.assertNotNull(columnArray20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray20), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(columnArray22);
        org.junit.Assert.assertArrayEquals(columnArray22, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test1558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1558");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version3);
        versionMappingInfo0.syncWith(version3);
        org.apache.openjpa.jdbc.meta.Version version6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version6);
        versionMappingInfo0.syncWith(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version6);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo13 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo13.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        versionMappingInfo13.syncWith(version16);
        org.apache.openjpa.jdbc.schema.Column[] columnArray18 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column21 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray22 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray18, column21);
        org.apache.openjpa.jdbc.schema.Column column25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", (int) 'a');
        org.apache.openjpa.jdbc.schema.Column[] columnArray26 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray18, column25);
        org.apache.openjpa.jdbc.schema.Column column29 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonna("hi!", (int) (short) 100);
        org.apache.openjpa.jdbc.schema.Column[] columnArray30 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray18, column29);
        boolean boolean31 = versionMappingInfo13.spansMultipleTables(columnArray18);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version6, columnArray18);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version3);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version3), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version6), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo13), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version16);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version16), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray18);
        org.junit.Assert.assertArrayEquals(columnArray18, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column21);
        org.junit.Assert.assertNotNull(columnArray22);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray22), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column25);
        org.junit.Assert.assertNotNull(columnArray26);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray26), "[ALTRA.:97:8]");
        org.junit.Assert.assertNotNull(column29);
        org.junit.Assert.assertNotNull(columnArray30);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray30), "[.\"hi!\":100:8]");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test1559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1559");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "hi!", (int) '4');
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "V2");
        org.apache.openjpa.jdbc.schema.Column column8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "hi!", (int) (short) 10);
        org.apache.openjpa.jdbc.schema.Column column11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "V2", (int) (short) 0);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo12 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version13);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version13);
        versionMappingInfo12.syncWith(version13);
        org.apache.openjpa.jdbc.meta.Version version17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version17);
        versionMappingInfo12.syncWith(version17);
        org.apache.openjpa.jdbc.meta.Version version20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version20);
        org.apache.openjpa.jdbc.schema.Column[] columnArray22 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray26 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray22, column25);
        org.apache.openjpa.jdbc.schema.Column[] columnArray28 = versionMappingInfo12.getColumns(version20, columnArray26, true);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray26);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.\"hi!\":10:8]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.V2:0:8]");
        org.junit.Assert.assertNotNull(column3);
        org.junit.Assert.assertNotNull(column8);
        org.junit.Assert.assertNotNull(column11);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo12), "strategia=null; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version13);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version13), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version17), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version20), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.OPTLOCK:-1:8]");
        org.junit.Assert.assertNotNull(columnArray22);
        org.junit.Assert.assertArrayEquals(columnArray22, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column25);
        org.junit.Assert.assertNotNull(columnArray26);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray26), "[ORDINE_DETTAGLIO.OPTLOCK:-1:8]");
        org.junit.Assert.assertNotNull(columnArray28);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray28), "[ORDINE_DETTAGLIO.OPTLOCK:-1:8]");
    }

    @Test
    public void test1560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1560");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "hi!");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "V2");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, false);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1561");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "V2");
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1562");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo4 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo4.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version7);
        org.apache.openjpa.jdbc.schema.Column[] columnArray9 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray9, column12);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version7, columnArray9);
        org.apache.openjpa.jdbc.meta.Version version15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version15);
        org.apache.openjpa.jdbc.schema.Column[] columnArray17 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray21 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray17, column20);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version15, columnArray17);
        org.apache.openjpa.jdbc.schema.Column[] columnArray24 = versionMappingInfo4.getColumns(version7, columnArray17, true);
        org.apache.openjpa.jdbc.meta.Version version25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.schema.Column column28 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version25, "V2", 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray29 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray17, column28);
        org.apache.openjpa.jdbc.schema.Column column32 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", 1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray33 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray17, column32);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray33);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo4), "strategia=timestamp; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version7);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version7), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray9);
        org.junit.Assert.assertArrayEquals(columnArray9, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column12);
        org.junit.Assert.assertNotNull(columnArray13);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray13), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(version15);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version15), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray17);
        org.junit.Assert.assertArrayEquals(columnArray17, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column20);
        org.junit.Assert.assertNotNull(columnArray21);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray21), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(columnArray24);
        org.junit.Assert.assertArrayEquals(columnArray24, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(version25);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version25), "ALTRA=[]; ORDINE=[ORDINE.V2:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column28);
        org.junit.Assert.assertNotNull(columnArray29);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray29), "[ORDINE.V2:0:8]");
        org.junit.Assert.assertNotNull(column32);
        org.junit.Assert.assertNotNull(columnArray33);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray33), "[ALTRA.:1:8]");
    }

    @Test
    public void test1563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1563");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version1, "VERSN", (int) (short) 0);
        versionMappingInfo0.syncWith(version1);
        org.apache.openjpa.jdbc.meta.Version version6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version6);
        org.apache.openjpa.jdbc.schema.Column[] columnArray10 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray10, column13);
        org.apache.openjpa.jdbc.schema.Column[] columnArray16 = versionMappingInfo0.getMultiTableColumns(version6, columnArray10, false);
        org.apache.openjpa.jdbc.schema.Column column19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonna("V2", 93);
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray10, column19);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[ORDINE.VERSN:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column4);
        org.junit.Assert.assertNotNull(version6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version6), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray10);
        org.junit.Assert.assertArrayEquals(columnArray10, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column13);
        org.junit.Assert.assertNotNull(columnArray14);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray14), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(columnArray16);
        org.junit.Assert.assertArrayEquals(columnArray16, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column19);
        org.junit.Assert.assertNotNull(columnArray20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray20), "[.V2:93:8]");
    }

    @Test
    public void test1564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1564");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "hi!", 93);
        org.apache.openjpa.jdbc.schema.Column column6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "VERSN", 4);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray8 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column9 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray8, column9);
        org.apache.openjpa.jdbc.schema.Column column13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonna("V2", (int) (short) 100);
        org.apache.openjpa.jdbc.schema.Column[] columnArray14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray10, column13);
        org.apache.openjpa.jdbc.schema.Column column17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("hi!", 100);
        org.apache.openjpa.jdbc.schema.Column[] columnArray18 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray10, column17);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray10);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.VERSN:4:8]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":93:8]");
        org.junit.Assert.assertNotNull(column3);
        org.junit.Assert.assertNotNull(column6);
        org.junit.Assert.assertNotNull(columnArray8);
        org.junit.Assert.assertArrayEquals(columnArray8, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray10);
        org.junit.Assert.assertArrayEquals(columnArray10, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertNotNull(column13);
        org.junit.Assert.assertNotNull(columnArray14);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray14), "[null, .V2:100:8]");
        org.junit.Assert.assertNotNull(column17);
        org.junit.Assert.assertNotNull(columnArray18);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray18), "[null, ORDINE_DETTAGLIO.\"hi!\":100:8]");
    }

    @Test
    public void test1565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1565");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "VERSN");
        org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "hi!", 0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, false);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, true, false);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":0:8]");
        org.junit.Assert.assertNotNull(column5);
    }

    @Test
    public void test1566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1566");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version1, true, true);
        versionMappingInfo0.syncWith(version1);
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.jdbc.schema.Column[] columnArray8 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column[] columnArray9 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray9, column12);
        org.apache.openjpa.jdbc.meta.Version version14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.schema.Column column17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version14, "VERSN", 93);
        org.apache.openjpa.jdbc.schema.Column[] columnArray18 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray13, column17);
        org.apache.openjpa.jdbc.schema.Column[] columnArray19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray8, column17);
        org.apache.openjpa.jdbc.schema.Column column22 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("hi!", (int) (byte) 1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray23 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray8, column22);
        boolean boolean24 = versionMappingInfo0.spansMultipleTables(columnArray8);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=hi!; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray8);
        org.junit.Assert.assertArrayEquals(columnArray8, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray9);
        org.junit.Assert.assertArrayEquals(columnArray9, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column12);
        org.junit.Assert.assertNotNull(columnArray13);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray13), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(version14);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version14), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:93:8]");
        org.junit.Assert.assertNotNull(column17);
        org.junit.Assert.assertNotNull(columnArray18);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray18), "[ORDINE_DETTAGLIO.V2:-1:8, ORDINE_DETTAGLIO.VERSN:93:8]");
        org.junit.Assert.assertNotNull(columnArray19);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray19), "[ORDINE_DETTAGLIO.VERSN:93:8]");
        org.junit.Assert.assertNotNull(column22);
        org.junit.Assert.assertNotNull(columnArray23);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray23), "[ALTRA.\"hi!\":1:8]");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test1567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1567");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1568");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "VERSN");
        org.apache.openjpa.jdbc.schema.Column column6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "hi!", (int) '#');
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":35:8]");
        org.junit.Assert.assertNotNull(column6);
    }

    @Test
    public void test1569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1569");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.schema.Column column4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "VERSN", (int) (short) 1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.VERSN:1:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column4);
    }

    @Test
    public void test1570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1570");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.schema.Column column4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "hi!", (int) (byte) 1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.\"hi!\":1:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column4);
    }

    @Test
    public void test1571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1571");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "V2", (int) '4');
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.V2:52:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column3);
    }

    @Test
    public void test1572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1572");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.schema.Column column4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "VERSN", (int) 'a');
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, true);
        org.apache.openjpa.jdbc.schema.Column column11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "hi!", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column column14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "V2", (int) (short) 0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.\"hi!\":-1:8, ORDINE.V2:0:8]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:97:8]");
        org.junit.Assert.assertNotNull(column4);
        org.junit.Assert.assertNotNull(column11);
        org.junit.Assert.assertNotNull(column14);
    }

    @Test
    public void test1573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1573");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.schema.Column column4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "VERSN", (int) ' ');
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.VERSN:32:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column4);
    }

    @Test
    public void test1574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1574");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        versionMappingInfo0.syncWith(version3);
        org.apache.openjpa.jdbc.meta.Version version5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version5);
        org.apache.openjpa.jdbc.schema.Column[] columnArray7 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray7, column10);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version5, columnArray7);
        boolean boolean13 = versionMappingInfo0.spansMultipleTables(columnArray7);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo14 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version15);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version15, "VERSN");
        versionMappingInfo14.syncWith(version15);
        org.apache.openjpa.jdbc.meta.Version version20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version20, "VERSN");
        versionMappingInfo14.syncWith(version20);
        versionMappingInfo0.syncWith(version20);
        org.apache.openjpa.jdbc.meta.Version version25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version25);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version25);
        org.apache.openjpa.jdbc.meta.Version version28 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version28);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version28);
        org.apache.openjpa.jdbc.schema.Column column33 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version28, "hi!", (int) (byte) 10);
        org.apache.openjpa.jdbc.schema.Column[] columnArray34 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column35 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray36 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray34, column35);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version28, columnArray36);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column[] columnArray39 = versionMappingInfo0.getMultiTableColumns(version25, columnArray36, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.jdbc.schema.Column.getTableIdentifier()\" because \"col\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=VERSN; scrittura=true/true");
        org.junit.Assert.assertNotNull(version3);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version3), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version5);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version5), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray7);
        org.junit.Assert.assertArrayEquals(columnArray7, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column10);
        org.junit.Assert.assertNotNull(columnArray11);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray11), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo14), "strategia=null; colonne=[]; indice=VERSN; scrittura=true/true");
        org.junit.Assert.assertNotNull(version15);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version15), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version20), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version25);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version25), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version28);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version28), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":10:8]");
        org.junit.Assert.assertNotNull(column33);
        org.junit.Assert.assertNotNull(columnArray34);
        org.junit.Assert.assertArrayEquals(columnArray34, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray36);
        org.junit.Assert.assertArrayEquals(columnArray36, new org.apache.openjpa.jdbc.schema.Column[] { null });
    }

    @Test
    public void test1575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1575");
        org.apache.openjpa.jdbc.schema.Column column2 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonna("hi!", (int) (byte) 100);
        org.junit.Assert.assertNotNull(column2);
    }

    @Test
    public void test1576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1576");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "VERSN");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "hi!");
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1577");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "V2");
        org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "V2", (int) (short) -1);
        org.apache.openjpa.jdbc.schema.Column column8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "VERSN", 0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "VERSN");
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.VERSN:0:8]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column5);
        org.junit.Assert.assertNotNull(column8);
    }

    @Test
    public void test1578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1578");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        versionMappingInfo0.syncWith(version1);
        versionMappingInfo0.setStrategy("timestamp");
        versionMappingInfo0.setStrategy("");
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version9, "VERSN");
        versionMappingInfo0.syncWith(version9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=VERSN; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version9), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1579");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.schema.Column column4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "VERSN", (int) 'a');
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:97:8]");
        org.junit.Assert.assertNotNull(column4);
    }

    @Test
    public void test1580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1580");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.schema.Column[] columnArray1 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray1, column4);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo8 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo8.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version11);
        org.apache.openjpa.jdbc.schema.Column[] columnArray13 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray13, column16);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version11, columnArray13);
        boolean boolean19 = versionMappingInfo8.spansMultipleTables(columnArray13);
        org.apache.openjpa.jdbc.meta.Version version20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version20);
        org.apache.openjpa.jdbc.schema.Column column24 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version20, "V2", (int) (byte) 1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version20);
        org.apache.openjpa.jdbc.schema.Column[] columnArray26 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version20, columnArray26);
        boolean boolean28 = versionMappingInfo8.spansMultipleTables(columnArray26);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray26);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray1);
        org.junit.Assert.assertArrayEquals(columnArray1, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column4);
        org.junit.Assert.assertNotNull(columnArray5);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray5), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo8), "strategia=timestamp; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version11);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version11), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray13);
        org.junit.Assert.assertArrayEquals(columnArray13, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column16);
        org.junit.Assert.assertNotNull(columnArray17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray17), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(version20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version20), "ALTRA=[]; ORDINE=[ORDINE.V2:1:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column24);
        org.junit.Assert.assertNotNull(columnArray26);
        org.junit.Assert.assertArrayEquals(columnArray26, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test1581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1581");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "V2", 0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "VERSN");
        org.apache.openjpa.jdbc.schema.Column column8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "VERSN", (int) (short) 0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.schema.Column column12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "hi!", (int) (byte) 1);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.V2:0:8, ORDINE.VERSN:0:8, ORDINE.\"hi!\":1:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column3);
        org.junit.Assert.assertNotNull(column8);
        org.junit.Assert.assertNotNull(column12);
    }

    @Test
    public void test1582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1582");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version1);
        versionMappingInfo0.syncWith(version1);
        versionMappingInfo0.setStrategy("hi!");
        versionMappingInfo0.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.schema.Column column12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version9, "V2", 0);
        versionMappingInfo0.syncWith(version9);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version9), "ALTRA=[]; ORDINE=[ORDINE.V2:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column12);
    }

    @Test
    public void test1583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1583");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        versionMappingInfo0.syncWith(version1);
        org.apache.openjpa.jdbc.meta.Version version3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version3);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version3, "");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version3);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version3, true, true);
        versionMappingInfo0.syncWith(version3);
        org.apache.openjpa.jdbc.meta.Version version12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version12, "hi!", (int) '4');
        versionMappingInfo0.syncWith(version12);
        org.apache.openjpa.jdbc.meta.Version version17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version17, true, false);
        org.apache.openjpa.jdbc.schema.Column[] columnArray21 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column24 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray21, column24);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version17, columnArray21);
        org.apache.openjpa.jdbc.schema.Column column29 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("hi!", 100);
        org.apache.openjpa.jdbc.schema.Column[] columnArray30 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray21, column29);
        org.apache.openjpa.jdbc.schema.Column column33 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", 93);
        org.apache.openjpa.jdbc.schema.Column[] columnArray34 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray21, column33);
        boolean boolean35 = versionMappingInfo0.spansMultipleTables(columnArray34);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version3);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version3), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version12);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version12), "ALTRA=[]; ORDINE=[ORDINE.\"hi!\":52:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column15);
        org.junit.Assert.assertNotNull(version17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version17), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray21);
        org.junit.Assert.assertArrayEquals(columnArray21, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column24);
        org.junit.Assert.assertNotNull(columnArray25);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray25), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column29);
        org.junit.Assert.assertNotNull(columnArray30);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray30), "[ALTRA.\"hi!\":100:8]");
        org.junit.Assert.assertNotNull(column33);
        org.junit.Assert.assertNotNull(columnArray34);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray34), "[ALTRA.:93:8]");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test1584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1584");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version3);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version3);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version3);
        versionMappingInfo0.syncWith(version3);
        org.apache.openjpa.jdbc.meta.Version version8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version8, "V2");
        org.apache.openjpa.jdbc.schema.Column[] columnArray11 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray11, column14);
        org.apache.openjpa.jdbc.meta.Version version16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.schema.Column column19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version16, "VERSN", 93);
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray15, column19);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version8, columnArray20);
        org.apache.openjpa.jdbc.schema.Column column22 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray23 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray20, column22);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version3, columnArray20);
        org.apache.openjpa.jdbc.schema.Column column27 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonna("", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray28 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray20, column27);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version3);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version3), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version8);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version8), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray11);
        org.junit.Assert.assertArrayEquals(columnArray11, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column14);
        org.junit.Assert.assertNotNull(columnArray15);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray15), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(version16);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version16), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:93:8]");
        org.junit.Assert.assertNotNull(column19);
        org.junit.Assert.assertNotNull(columnArray20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray20), "[ORDINE_DETTAGLIO.V2:-1:8, ORDINE_DETTAGLIO.VERSN:93:8]");
        org.junit.Assert.assertNotNull(columnArray23);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray23), "[ORDINE_DETTAGLIO.V2:-1:8, ORDINE_DETTAGLIO.VERSN:93:8, null]");
        org.junit.Assert.assertNotNull(column27);
        org.junit.Assert.assertNotNull(columnArray28);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray28), "[ORDINE_DETTAGLIO.V2:-1:8, ORDINE_DETTAGLIO.VERSN:93:8, .:-1:8]");
    }

    @Test
    public void test1585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1585");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version3);
        versionMappingInfo0.syncWith(version3);
        org.apache.openjpa.jdbc.meta.Version version6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version6);
        versionMappingInfo0.syncWith(version6);
        org.apache.openjpa.jdbc.schema.Column column13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version6, "V2", 93);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version3);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version3), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version6), "ALTRA=[]; ORDINE=[ORDINE.V2:93:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column13);
    }

    @Test
    public void test1586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1586");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo1 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo1.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version4);
        versionMappingInfo1.syncWith(version4);
        versionMappingInfo0.syncWith(version4);
        org.apache.openjpa.jdbc.meta.Version version8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version8);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version8);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version8);
        org.apache.openjpa.jdbc.schema.Column column14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version8, "hi!", (int) (short) -1);
        org.apache.openjpa.jdbc.schema.Column column17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version8, "VERSN", (int) ' ');
        org.apache.openjpa.jdbc.meta.Version version18 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version18);
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version18, columnArray20);
        org.apache.openjpa.jdbc.schema.Column[] columnArray23 = versionMappingInfo0.getMultiTableColumns(version8, columnArray20, false);
        org.apache.openjpa.jdbc.meta.Version version24 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.schema.Column column27 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version24, "hi!", (int) (byte) 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray28 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray20, column27);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo1), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version4);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version4), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version8);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version8), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":-1:8, ORDINE_DETTAGLIO.VERSN:32:8]");
        org.junit.Assert.assertNotNull(column14);
        org.junit.Assert.assertNotNull(column17);
        org.junit.Assert.assertNotNull(version18);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version18), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray20);
        org.junit.Assert.assertArrayEquals(columnArray20, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray23);
        org.junit.Assert.assertArrayEquals(columnArray23, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(version24);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version24), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":0:8]");
        org.junit.Assert.assertNotNull(column27);
        org.junit.Assert.assertNotNull(columnArray28);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray28), "[ORDINE_DETTAGLIO.\"hi!\":0:8]");
    }

    @Test
    public void test1587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1587");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1588");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        versionMappingInfo0.syncWith(version1);
        org.apache.openjpa.jdbc.meta.Version version3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version3);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version3);
        versionMappingInfo0.syncWith(version3);
        org.apache.openjpa.jdbc.meta.Version version7 = null;
        // The following exception was thrown during execution in test generation
        try {
            versionMappingInfo0.syncWith(version7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.jdbc.meta.Version.getClassMapping()\" because \"version\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version3);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version3), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1589");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1590");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version3);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version3);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version3);
        versionMappingInfo0.syncWith(version3);
        org.apache.openjpa.jdbc.meta.Version version8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version8);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version8);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version8, true, true);
        versionMappingInfo0.syncWith(version8);
        org.apache.openjpa.jdbc.schema.Column[] columnArray15 = null;
        boolean boolean16 = versionMappingInfo0.spansMultipleTables(columnArray15);
        org.apache.openjpa.jdbc.meta.Version version17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version17, false, true);
        org.apache.openjpa.jdbc.schema.Column[] columnArray21 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column24 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", (int) (short) 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray21, column24);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version17, columnArray25);
        boolean boolean27 = versionMappingInfo0.spansMultipleTables(columnArray25);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version3);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version3), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version8);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version8), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(version17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version17), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray21);
        org.junit.Assert.assertArrayEquals(columnArray21, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column24);
        org.junit.Assert.assertNotNull(columnArray25);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray25), "[ALTRA.:0:8]");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test1591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1591");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, true);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, true);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.schema.Column column10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "hi!", 100);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.\"hi!\":100:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column10);
    }

    @Test
    public void test1592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1592");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version3, true, false);
        versionMappingInfo0.syncWith(version3);
        org.apache.openjpa.jdbc.meta.Version version8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version8);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version8);
        versionMappingInfo0.syncWith(version8);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo12 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version13, "VERSN", (int) (short) 0);
        versionMappingInfo12.syncWith(version13);
        versionMappingInfo12.setStrategy("");
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = null;
        boolean boolean21 = versionMappingInfo12.spansMultipleTables(columnArray20);
        org.apache.openjpa.jdbc.schema.Column[] columnArray22 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray26 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray22, column25);
        org.apache.openjpa.jdbc.schema.Column column29 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", (int) 'a');
        org.apache.openjpa.jdbc.schema.Column[] columnArray30 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray22, column29);
        boolean boolean31 = versionMappingInfo12.spansMultipleTables(columnArray30);
        boolean boolean32 = versionMappingInfo0.spansMultipleTables(columnArray30);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version3);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version3), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version8);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version8), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo12), "strategia=; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version13);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version13), "ALTRA=[]; ORDINE=[ORDINE.VERSN:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column16);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(columnArray22);
        org.junit.Assert.assertArrayEquals(columnArray22, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column25);
        org.junit.Assert.assertNotNull(columnArray26);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray26), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column29);
        org.junit.Assert.assertNotNull(columnArray30);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray30), "[ALTRA.:97:8]");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test1593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1593");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "V2");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1594");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "VERSN");
        org.apache.openjpa.jdbc.schema.Column column6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "V2", (int) (short) 100);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.V2:100:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column6);
    }

    @Test
    public void test1595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1595");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version3);
        versionMappingInfo0.syncWith(version3);
        org.apache.openjpa.jdbc.meta.Version version6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version6);
        org.apache.openjpa.jdbc.schema.Column[] columnArray8 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray8, column11);
        org.apache.openjpa.jdbc.schema.Column column15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", 1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray8, column15);
        org.apache.openjpa.jdbc.schema.Column[] columnArray18 = versionMappingInfo0.getColumns(version6, columnArray16, true);
        versionMappingInfo0.setStrategy("hi!");
        org.apache.openjpa.jdbc.meta.Version version21 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.schema.Column[] columnArray22 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray26 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray22, column25);
        org.apache.openjpa.jdbc.schema.Column column29 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", (int) 'a');
        org.apache.openjpa.jdbc.schema.Column[] columnArray30 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray22, column29);
        org.apache.openjpa.jdbc.schema.Column[] columnArray32 = versionMappingInfo0.getColumns(version21, columnArray22, true);
        versionMappingInfo0.setStrategy("timestamp");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=timestamp; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version3);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version3), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version6), "ALTRA=[ALTRA.\"1\":1:8]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray8);
        org.junit.Assert.assertArrayEquals(columnArray8, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column11);
        org.junit.Assert.assertNotNull(columnArray12);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray12), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column15);
        org.junit.Assert.assertNotNull(columnArray16);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray16), "[ALTRA.\"1\":1:8]");
        org.junit.Assert.assertNotNull(columnArray18);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray18), "[ALTRA.\"1\":1:8]");
        org.junit.Assert.assertNotNull(version21);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version21), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray22);
        org.junit.Assert.assertArrayEquals(columnArray22, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column25);
        org.junit.Assert.assertNotNull(columnArray26);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray26), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column29);
        org.junit.Assert.assertNotNull(columnArray30);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray30), "[ALTRA.:97:8]");
        org.junit.Assert.assertNotNull(columnArray32);
        org.junit.Assert.assertArrayEquals(columnArray32, new org.apache.openjpa.jdbc.schema.Column[] {});
    }

    @Test
    public void test1596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1596");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray4 = null;
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray4);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1597");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "V2");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "V2");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray7 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray7, column10);
        org.apache.openjpa.jdbc.schema.Column column12 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray7, column12);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray13);
        org.apache.openjpa.jdbc.schema.Column column17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("VERSN", (int) '#');
        org.apache.openjpa.jdbc.schema.Column[] columnArray18 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray13, column17);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray7);
        org.junit.Assert.assertArrayEquals(columnArray7, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column10);
        org.junit.Assert.assertNotNull(columnArray11);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray11), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(columnArray13);
        org.junit.Assert.assertArrayEquals(columnArray13, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertNotNull(column17);
        org.junit.Assert.assertNotNull(columnArray18);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray18), "[null, ALTRA.VERSN:35:8]");
    }

    @Test
    public void test1598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1598");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray3 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version1, columnArray3);
        boolean boolean5 = versionMappingInfo0.spansMultipleTables(columnArray3);
        org.apache.openjpa.jdbc.meta.Version version6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version6, "");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version6);
        org.apache.openjpa.jdbc.schema.Column[] columnArray12 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray12, column15);
        org.apache.openjpa.jdbc.schema.Column column19 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("VERSN", (int) (short) 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray12, column19);
        org.apache.openjpa.jdbc.schema.Column[] columnArray21 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column24 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray21, column24);
        org.apache.openjpa.jdbc.schema.Column column28 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", (int) 'a');
        org.apache.openjpa.jdbc.schema.Column[] columnArray29 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray21, column28);
        org.apache.openjpa.jdbc.schema.Column column32 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonna("V2", (int) ' ');
        org.apache.openjpa.jdbc.schema.Column[] columnArray33 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray29, column32);
        org.apache.openjpa.jdbc.schema.Column[] columnArray34 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray20, column32);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column[] columnArray36 = versionMappingInfo0.getColumns(version6, columnArray34, false);
            org.junit.Assert.fail("Expected exception of type org.apache.openjpa.util.UserException; message: One of the version column \"VERSN\" has been associated with table \"ORDINE_DETTAGLIO\", but no primary or secondary table of such name exists.");
        } catch (org.apache.openjpa.util.UserException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray3);
        org.junit.Assert.assertArrayEquals(columnArray3, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(version6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version6), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray12);
        org.junit.Assert.assertArrayEquals(columnArray12, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column15);
        org.junit.Assert.assertNotNull(columnArray16);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray16), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column19);
        org.junit.Assert.assertNotNull(columnArray20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray20), "[ORDINE_DETTAGLIO.VERSN:0:8]");
        org.junit.Assert.assertNotNull(columnArray21);
        org.junit.Assert.assertArrayEquals(columnArray21, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column24);
        org.junit.Assert.assertNotNull(columnArray25);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray25), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column28);
        org.junit.Assert.assertNotNull(columnArray29);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray29), "[ALTRA.:97:8]");
        org.junit.Assert.assertNotNull(column32);
        org.junit.Assert.assertNotNull(columnArray33);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray33), "[ALTRA.:97:8, .V2:32:8]");
        org.junit.Assert.assertNotNull(columnArray34);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray34), "[ORDINE_DETTAGLIO.VERSN:0:8, .V2:32:8]");
    }

    @Test
    public void test1599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1599");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "V2", (int) (byte) 0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, true, false);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.V2:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column5);
    }

    @Test
    public void test1600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1600");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version3);
        versionMappingInfo0.syncWith(version3);
        org.apache.openjpa.jdbc.meta.Version version6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version6, "VERSN");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version6, "hi!");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo11 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo11.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version14, "hi!", (int) '4');
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version14, "V2");
        org.apache.openjpa.jdbc.meta.Version version20 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version20, true, false);
        org.apache.openjpa.jdbc.schema.Column[] columnArray24 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column27 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray28 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray24, column27);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version20, columnArray24);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version14, columnArray24);
        boolean boolean31 = versionMappingInfo11.spansMultipleTables(columnArray24);
        org.apache.openjpa.jdbc.schema.Column[] columnArray33 = versionMappingInfo0.getColumns(version6, columnArray24, true);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version3);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version3), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version6), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo11), "strategia=; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version14);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version14), "ALTRA=[]; ORDINE=[ORDINE.\"hi!\":52:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column17);
        org.junit.Assert.assertNotNull(version20);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version20), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray24);
        org.junit.Assert.assertArrayEquals(columnArray24, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column27);
        org.junit.Assert.assertNotNull(columnArray28);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray28), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(columnArray33);
        org.junit.Assert.assertArrayEquals(columnArray33, new org.apache.openjpa.jdbc.schema.Column[] {});
    }

    @Test
    public void test1601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1601");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "VERSN", 93);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, true, false);
        org.apache.openjpa.jdbc.schema.Column column10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "hi!", (int) (short) 1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, true);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.\"hi!\":1:8]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:93:8]");
        org.junit.Assert.assertNotNull(column3);
        org.junit.Assert.assertNotNull(column10);
    }

    @Test
    public void test1602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1602");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "");
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, false);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1603");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "VERSN");
        org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "hi!", 0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, false);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":0:8]");
        org.junit.Assert.assertNotNull(column5);
    }

    @Test
    public void test1604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1604");
        org.apache.openjpa.jdbc.schema.Column[] columnArray0 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column1 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray2 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray0, column1);
        org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonna("V2", (int) (short) 100);
        org.apache.openjpa.jdbc.schema.Column[] columnArray6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray2, column5);
        org.apache.openjpa.jdbc.meta.Version version7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version7);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version7);
        org.apache.openjpa.jdbc.schema.Column column12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version7, "V2", 4);
        org.apache.openjpa.jdbc.schema.Column[] columnArray13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray2, column12);
        org.apache.openjpa.jdbc.schema.Column column16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonna("VERSN", (int) '4');
        org.apache.openjpa.jdbc.schema.Column[] columnArray17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray13, column16);
        org.junit.Assert.assertNotNull(columnArray0);
        org.junit.Assert.assertArrayEquals(columnArray0, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray2);
        org.junit.Assert.assertArrayEquals(columnArray2, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertNotNull(column5);
        org.junit.Assert.assertNotNull(columnArray6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray6), "[null, .V2:100:8]");
        org.junit.Assert.assertNotNull(version7);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version7), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.V2:4:8]");
        org.junit.Assert.assertNotNull(column12);
        org.junit.Assert.assertNotNull(columnArray13);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray13), "[null, ORDINE_DETTAGLIO.V2:4:8]");
        org.junit.Assert.assertNotNull(column16);
        org.junit.Assert.assertNotNull(columnArray17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray17), "[null, ORDINE_DETTAGLIO.V2:4:8, .VERSN:52:8]");
    }

    @Test
    public void test1605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1605");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("hi!");
        versionMappingInfo0.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.schema.Column column8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version5, "hi!", (int) (byte) 0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version5, "hi!");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo11 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version12, "VERSN", (int) (short) 0);
        versionMappingInfo11.syncWith(version12);
        org.apache.openjpa.jdbc.meta.Version version17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        versionMappingInfo11.syncWith(version17);
        org.apache.openjpa.jdbc.schema.Column[] columnArray19 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column22 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray23 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray19, column22);
        boolean boolean24 = versionMappingInfo11.spansMultipleTables(columnArray23);
        org.apache.openjpa.jdbc.schema.Column column27 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("", (int) (short) 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray28 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray23, column27);
        org.apache.openjpa.jdbc.schema.Column column31 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray32 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray23, column31);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column[] columnArray34 = versionMappingInfo0.getColumns(version5, columnArray32, false);
            org.junit.Assert.fail("Expected exception of type org.apache.openjpa.util.UserException; message: One of the version column \"\" has been associated with table \"ALTRA\", but no primary or secondary table of such name exists.");
        } catch (org.apache.openjpa.util.UserException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=timestamp; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version5);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version5), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":0:8]");
        org.junit.Assert.assertNotNull(column8);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo11), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version12);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version12), "ALTRA=[]; ORDINE=[ORDINE.VERSN:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column15);
        org.junit.Assert.assertNotNull(version17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version17), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray19);
        org.junit.Assert.assertArrayEquals(columnArray19, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column22);
        org.junit.Assert.assertNotNull(columnArray23);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray23), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(column27);
        org.junit.Assert.assertNotNull(columnArray28);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray28), "[ORDINE_DETTAGLIO.V2:-1:8, ORDINE_DETTAGLIO.:0:8]");
        org.junit.Assert.assertNotNull(column31);
        org.junit.Assert.assertNotNull(columnArray32);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray32), "[ORDINE_DETTAGLIO.V2:-1:8, ALTRA.:0:8]");
    }

    @Test
    public void test1606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1606");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("");
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version5 = null;
        org.apache.openjpa.jdbc.meta.Version version6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version6);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version6);
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo9 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo10 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version11, "VERSN", (int) (short) 0);
        versionMappingInfo10.syncWith(version11);
        versionMappingInfo9.syncWith(version11);
        org.apache.openjpa.jdbc.meta.Version version17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version17, "hi!");
        versionMappingInfo9.syncWith(version17);
        org.apache.openjpa.jdbc.meta.Version version21 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.schema.Column column24 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version21, "V2", (int) '4');
        org.apache.openjpa.jdbc.meta.Version version25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version25);
        org.apache.openjpa.jdbc.schema.Column[] columnArray27 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version25, columnArray27);
        org.apache.openjpa.jdbc.schema.Column[] columnArray30 = versionMappingInfo9.getColumns(version21, columnArray27, false);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version6, columnArray30);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column[] columnArray33 = versionMappingInfo0.getColumns(version5, columnArray30, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.openjpa.jdbc.meta.Version.getClassMapping()\" because \"version\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version6), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo9), "strategia=null; colonne=[]; indice=\"hi!\"; scrittura=null");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo10), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version11);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version11), "ALTRA=[]; ORDINE=[ORDINE.VERSN:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column14);
        org.junit.Assert.assertNotNull(version17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version17), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version21);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version21), "ALTRA=[]; ORDINE=[ORDINE.V2:52:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column24);
        org.junit.Assert.assertNotNull(version25);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version25), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray27);
        org.junit.Assert.assertArrayEquals(columnArray27, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray30);
        org.junit.Assert.assertArrayEquals(columnArray30, new org.apache.openjpa.jdbc.schema.Column[] {});
    }

    @Test
    public void test1607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1607");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "", 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: You must supply a valid name for this schema component.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1608");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray2 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray2, column5);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version0, columnArray2);
        org.apache.openjpa.jdbc.schema.Column column10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaAltra("", (int) (short) 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray2, column10);
        org.apache.openjpa.jdbc.schema.Column column14 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonna("", (int) (short) 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray11, column14);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray2);
        org.junit.Assert.assertArrayEquals(columnArray2, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column5);
        org.junit.Assert.assertNotNull(columnArray6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray6), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(column10);
        org.junit.Assert.assertNotNull(columnArray11);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray11), "[ALTRA.:0:8]");
        org.junit.Assert.assertNotNull(column14);
        org.junit.Assert.assertNotNull(columnArray15);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray15), "[ALTRA.:0:8, .:0:8]");
    }

    @Test
    public void test1609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1609");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        org.apache.openjpa.jdbc.meta.Version version1 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        versionMappingInfo0.syncWith(version1);
        versionMappingInfo0.setStrategy("timestamp");
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version7);
        versionMappingInfo0.syncWith(version7);
        versionMappingInfo0.setStrategy("");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version1);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version1), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version7);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version7), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }

    @Test
    public void test1610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1610");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "VERSN", (int) (short) 100);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.VERSN:100:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column3);
    }

    @Test
    public void test1611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1611");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("timestamp");
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.schema.Column column8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version5, "V2", (int) (short) 100);
        versionMappingInfo0.syncWith(version5);
        org.apache.openjpa.jdbc.meta.Version version10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version10);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version10);
        org.apache.openjpa.jdbc.schema.Column column15 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version10, "VERSN", (int) (short) 100);
        org.apache.openjpa.jdbc.meta.Version version16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version16);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version16);
        org.apache.openjpa.jdbc.schema.Column column21 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version16, "V2", 4);
        org.apache.openjpa.jdbc.schema.Column column24 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version16, "V2", (int) (short) 1);
        org.apache.openjpa.jdbc.meta.Version version25 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version25);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version25);
        org.apache.openjpa.jdbc.schema.Column[] columnArray28 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column29 = null;
        org.apache.openjpa.jdbc.schema.Column[] columnArray30 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray28, column29);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version25, columnArray28);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.colonne(version16, columnArray28);
        org.apache.openjpa.jdbc.schema.Column[] columnArray34 = versionMappingInfo0.getColumns(version10, columnArray28, true);
        versionMappingInfo0.setStrategy("hi!");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=hi!; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version5);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version5), "ALTRA=[]; ORDINE=[ORDINE.V2:100:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column8);
        org.junit.Assert.assertNotNull(version10);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version10), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:100:8]");
        org.junit.Assert.assertNotNull(column15);
        org.junit.Assert.assertNotNull(version16);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version16), "ALTRA=[]; ORDINE=[ORDINE.V2:1:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column21);
        org.junit.Assert.assertNotNull(column24);
        org.junit.Assert.assertNotNull(version25);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version25), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray28);
        org.junit.Assert.assertArrayEquals(columnArray28, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray30);
        org.junit.Assert.assertArrayEquals(columnArray30, new org.apache.openjpa.jdbc.schema.Column[] { null });
        org.junit.Assert.assertNotNull(columnArray34);
        org.junit.Assert.assertArrayEquals(columnArray34, new org.apache.openjpa.jdbc.schema.Column[] {});
    }

    @Test
    public void test1612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1612");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.schema.Column column7 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "V2", (int) (short) 0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.V2:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column7);
    }

    @Test
    public void test1613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1613");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConDefault();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "hi!", (int) (byte) 0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.\"hi!\":0:8]");
        org.junit.Assert.assertNotNull(column3);
    }

    @Test
    public void test1614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1614");
        org.apache.openjpa.jdbc.schema.Column[] columnArray0 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray4 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray0, column3);
        org.apache.openjpa.jdbc.meta.Version version5 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.schema.Column column8 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version5, "VERSN", 93);
        org.apache.openjpa.jdbc.schema.Column[] columnArray9 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray4, column8);
        org.apache.openjpa.jdbc.schema.Column column12 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", 93);
        org.apache.openjpa.jdbc.schema.Column[] columnArray13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray9, column12);
        org.apache.openjpa.jdbc.schema.Column column16 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonna("VERSN", 0);
        org.apache.openjpa.jdbc.schema.Column[] columnArray17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray13, column16);
        org.apache.openjpa.jdbc.schema.Column[] columnArray18 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column21 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray22 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray18, column21);
        org.apache.openjpa.jdbc.schema.Column[] columnArray23 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray17, column21);
        org.junit.Assert.assertNotNull(columnArray0);
        org.junit.Assert.assertArrayEquals(columnArray0, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column3);
        org.junit.Assert.assertNotNull(columnArray4);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray4), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(version5);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version5), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:93:8]");
        org.junit.Assert.assertNotNull(column8);
        org.junit.Assert.assertNotNull(columnArray9);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray9), "[ORDINE_DETTAGLIO.V2:-1:8, ORDINE_DETTAGLIO.VERSN:93:8]");
        org.junit.Assert.assertNotNull(column12);
        org.junit.Assert.assertNotNull(columnArray13);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray13), "[ORDINE_DETTAGLIO.V2:-1:8, ORDINE_DETTAGLIO.VERSN:93:8, ORDINE_DETTAGLIO.V2:93:8]");
        org.junit.Assert.assertNotNull(column16);
        org.junit.Assert.assertNotNull(columnArray17);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray17), "[ORDINE_DETTAGLIO.V2:-1:8, ORDINE_DETTAGLIO.VERSN:93:8, ORDINE_DETTAGLIO.V2:93:8, .VERSN:0:8]");
        org.junit.Assert.assertNotNull(columnArray18);
        org.junit.Assert.assertArrayEquals(columnArray18, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column21);
        org.junit.Assert.assertNotNull(columnArray22);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray22), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(columnArray23);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray23), "[ORDINE_DETTAGLIO.V2:-1:8, ORDINE_DETTAGLIO.VERSN:93:8, ORDINE_DETTAGLIO.V2:93:8, .VERSN:0:8, ORDINE_DETTAGLIO.V2:-1:8]");
    }

    @Test
    public void test1615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1615");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneNonMappata();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, false, false);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "VERSN");
        org.apache.openjpa.jdbc.schema.Column column11 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "VERSN", 0);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.VERSN:0:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column11);
    }

    @Test
    public void test1616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1616");
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo0 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo0.setStrategy("");
        org.apache.openjpa.jdbc.meta.Version version3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version3);
        versionMappingInfo0.syncWith(version3);
        org.apache.openjpa.jdbc.meta.Version version6 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versione();
        org.apache.openjpa.jdbc.meta.VersionMappingInfo versionMappingInfo7 = new org.apache.openjpa.jdbc.meta.VersionMappingInfo();
        versionMappingInfo7.setStrategy("timestamp");
        org.apache.openjpa.jdbc.meta.Version version10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version10);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version10);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version10);
        org.apache.openjpa.jdbc.schema.Column[] columnArray14 = new org.apache.openjpa.jdbc.schema.Column[] {};
        org.apache.openjpa.jdbc.schema.Column column17 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("V2", (int) (byte) -1);
        org.apache.openjpa.jdbc.schema.Column[] columnArray18 = org.apache.openjpa.jdbc.meta.SupportoRandoop.aggiungi(columnArray14, column17);
        org.apache.openjpa.jdbc.schema.Column[] columnArray20 = versionMappingInfo7.getMultiTableColumns(version10, columnArray14, false);
        org.apache.openjpa.jdbc.schema.Column[] columnArray22 = versionMappingInfo0.getColumns(version6, columnArray20, false);
        org.apache.openjpa.jdbc.meta.Version version23 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneDiSottoclasse();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version23);
        org.apache.openjpa.jdbc.schema.Column column27 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version23, "V2", (int) (byte) 1);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version23);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version23);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version23);
        versionMappingInfo0.syncWith(version23);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version23);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo0), "strategia=null; colonne=[]; indice=null; scrittura=true/true");
        org.junit.Assert.assertNotNull(version3);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version3), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(version6);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version6), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(versionMappingInfo7), "strategia=timestamp; colonne=[]; indice=null; scrittura=null");
        org.junit.Assert.assertNotNull(version10);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version10), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(columnArray14);
        org.junit.Assert.assertArrayEquals(columnArray14, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(column17);
        org.junit.Assert.assertNotNull(columnArray18);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(columnArray18), "[ORDINE_DETTAGLIO.V2:-1:8]");
        org.junit.Assert.assertNotNull(columnArray20);
        org.junit.Assert.assertArrayEquals(columnArray20, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(columnArray22);
        org.junit.Assert.assertArrayEquals(columnArray22, new org.apache.openjpa.jdbc.schema.Column[] {});
        org.junit.Assert.assertNotNull(version23);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version23), "ALTRA=[]; ORDINE=[ORDINE.V2:1:8]; ORDINE_DETTAGLIO=[]");
        org.junit.Assert.assertNotNull(column27);
    }

    @Test
    public void test1617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1617");
        org.apache.openjpa.jdbc.schema.Column column2 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaDettaglio("hi!", 10);
        org.junit.Assert.assertNotNull(column2);
    }

    @Test
    public void test1618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1618");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.schema.Column column3 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "VERSN", 93);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaSuperclasse(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.scrittura(version0, true, false);
        org.apache.openjpa.jdbc.schema.Column column10 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistente(version0, "hi!", (int) (short) 1);
        org.apache.openjpa.jdbc.schema.Column column13 = org.apache.openjpa.jdbc.meta.SupportoRandoop.colonnaEsistenteDettaglio(version0, "VERSN", 1);
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[ORDINE.\"hi!\":1:8]; ORDINE_DETTAGLIO=[ORDINE_DETTAGLIO.VERSN:1:8]");
        org.junit.Assert.assertNotNull(column3);
        org.junit.Assert.assertNotNull(column10);
        org.junit.Assert.assertNotNull(column13);
    }

    @Test
    public void test1619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VersionMappingInfoC1RandoopSupportoTest3.test1619");
        org.apache.openjpa.jdbc.meta.Version version0 = org.apache.openjpa.jdbc.meta.SupportoRandoop.versioneConSecondaria();
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNumerica(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.strategiaNone(version0);
        org.apache.openjpa.jdbc.meta.SupportoRandoop.indice(version0, "VERSN");
        org.junit.Assert.assertNotNull(version0);
        org.junit.Assert.assertEquals(org.apache.openjpa.jdbc.meta.SupportoRandoop.stato(version0), "ALTRA=[]; ORDINE=[]; ORDINE_DETTAGLIO=[]");
    }
}

