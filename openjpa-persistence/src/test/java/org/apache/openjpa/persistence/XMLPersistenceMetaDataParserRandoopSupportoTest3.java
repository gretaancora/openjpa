package org.apache.openjpa.persistence;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class XMLPersistenceMetaDataParserRandoopSupportoTest3 {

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
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1501");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1502");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1503");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl10, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1504");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1505");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1506");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser3 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean6 = xMLPersistenceMetaDataParser3.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "descrizione");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("post-load");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser3);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser3), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1507");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1508");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1509");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl14, false);
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl14);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("entity-listener");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test1510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1510");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1511");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl11, false);
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.Attributes attributes15 = null;
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes15);
        org.xml.sax.Attributes attributes18 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean19 = xMLPersistenceMetaDataParser0.startClass("entity", attributes18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.xml.sax.Attributes.getValue(String)\" because \"attrs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test1512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1512");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1513");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl12, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
    }

    @Test
    public void test1514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1514");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.Attributes attributes12 = null;
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("", attributes12);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser15 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean18 = xMLPersistenceMetaDataParser15.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl17);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean21 = xMLPersistenceMetaDataParser15.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl20, "hi!");
        boolean boolean24 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl26, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl28, "");
        boolean boolean31 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl28);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=codice; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=GEN_ORD access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=0 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser15);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser15), "corrente=mappa; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000} mappa{index=0 access=2 explicit=true type=13 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(attributesImpl26);
        org.junit.Assert.assertNotNull(attributesImpl28);
        org.junit.Assert.assertNotNull(attributesImpl30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test1515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1515");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "hi!");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl14, "hi!");
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl16);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test1516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1516");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1517");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1518");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1519");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1520");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1521");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", attributes2);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("hi!");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1522");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1523");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode(10);
        org.xml.sax.Attributes attributes6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.xml.sax.Attributes.getValue(String)\" because \"attrs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1524");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, 10);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl11);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser14 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean17 = xMLPersistenceMetaDataParser14.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl16);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean20 = xMLPersistenceMetaDataParser14.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl19);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl19, "hi!");
        boolean boolean23 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl19);
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl25, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl27, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl31 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl27, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean32 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl27);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.openjpa.meta.FieldMetaData cannot be cast to class org.apache.openjpa.meta.ClassMetaData (org.apache.openjpa.meta.FieldMetaData and org.apache.openjpa.meta.ClassMetaData are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=mappa; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser14);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser14), "corrente=mappa; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000} mappa{index=0 access=2 explicit=true type=13 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertNotNull(attributesImpl27);
        org.junit.Assert.assertNotNull(attributesImpl29);
        org.junit.Assert.assertNotNull(attributesImpl31);
    }

    @Test
    public void test1525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1525");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1526");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1527");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.Attributes attributes3 = null;
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "codice");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl15, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl17, "conParametro");
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl19);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test1528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1528");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", attributes2);
        org.xml.sax.Attributes attributes5 = null;
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("", attributes5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "relazione");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test1529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1529");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1530");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "codice");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test1531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1531");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "primaDiSalvare");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1532");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1533");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1534");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=SupportoRandoop$Ordine access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test1535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1535");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", attributes2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "conParametro");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl11, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl11, "hi!");
        boolean boolean16 = xMLPersistenceMetaDataParser9.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl15);
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser9);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser9), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test1536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1536");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1537");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, true);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl7, (int) '4');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(attributesImpl14);
    }

    @Test
    public void test1538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1538");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.Attributes attributes3 = null;
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "mappa");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl12);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser14 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.Attributes attributes16 = null;
        boolean boolean17 = xMLPersistenceMetaDataParser14.startSystemElement("hi!", attributes16);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl19, "");
        boolean boolean22 = xMLPersistenceMetaDataParser14.startClassElement("", (org.xml.sax.Attributes) attributesImpl19);
        boolean boolean23 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl19);
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl24, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl24, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl28, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl32 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl28, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl34 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl28, "relazione");
        boolean boolean35 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl28);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Ordine{alias=SupportoRandoop$Ordine access=10 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=4 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser14);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser14), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertNotNull(attributesImpl26);
        org.junit.Assert.assertNotNull(attributesImpl28);
        org.junit.Assert.assertNotNull(attributesImpl30);
        org.junit.Assert.assertNotNull(attributesImpl32);
        org.junit.Assert.assertNotNull(attributesImpl34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test1539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1539");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "mappa");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=relazione access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test1540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1540");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.Attributes attributes12 = null;
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("", attributes12);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser15 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean18 = xMLPersistenceMetaDataParser15.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl17);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean21 = xMLPersistenceMetaDataParser15.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl20, "hi!");
        boolean boolean24 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl20, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=codice; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=GEN_ORD access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=0 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser15);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser15), "corrente=mappa; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000} mappa{index=0 access=2 explicit=true type=13 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(attributesImpl26);
    }

    @Test
    public void test1541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1541");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
    }

    @Test
    public void test1542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1542");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (short) 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1543");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", attributes2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl12, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl14, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl14, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl18, "conParametro");
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl18);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl23, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl25, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl27, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl31 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl27, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl33 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl31, "codice");
        boolean boolean34 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl33);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertNotNull(attributesImpl27);
        org.junit.Assert.assertNotNull(attributesImpl29);
        org.junit.Assert.assertNotNull(attributesImpl31);
        org.junit.Assert.assertNotNull(attributesImpl33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test1544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1544");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "hi!");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test1545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1545");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1546");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl11, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl11, false);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl15);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser18 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl19, "");
        boolean boolean22 = xMLPersistenceMetaDataParser18.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl19);
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl19, false);
        boolean boolean25 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl19);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser18);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser18), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
    }

    @Test
    public void test1547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1547");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) (byte) -1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1548");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "descrizione");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl14, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl16, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl16, true);
        boolean boolean21 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl16);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test1549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1549");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "hi!");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        xMLPersistenceMetaDataParser0.setMode((-1));
        xMLPersistenceMetaDataParser0.setMode(10);
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl14, "GEN_ORD");
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl14);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test1550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1550");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1551");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "hi!");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl13, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl13, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl17, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl17, (int) (short) 100);
        boolean boolean22 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl17);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test1552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1552");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1553");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1554");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) ' ');
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser11 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean14 = xMLPersistenceMetaDataParser11.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl13);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl16, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl18, (int) '4');
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl18);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl18, "codice");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=10 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=4 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser11);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser11), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(attributesImpl23);
    }

    @Test
    public void test1555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1555");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl11, false);
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl13);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl16, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl18, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl20, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl20, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl24, "GEN_ORD");
        boolean boolean27 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl26);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=relazione access=2 abstract=true embeddedOnly=true embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertNotNull(attributesImpl26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
    }

    @Test
    public void test1556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1556");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode(7);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1557");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("id");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1558");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1559");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl5, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "descrizione");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=mappa; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000} mappa{index=0 access=2 explicit=true type=13 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1560");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1561");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1562");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1563");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1564");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "primaDiSalvare");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("entity");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1565");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1566");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1567");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl7, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl11, "descrizione");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl11, (int) '4');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=codice access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(attributesImpl16);
    }

    @Test
    public void test1568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1568");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, true);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) (byte) 100);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test1569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1569");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1570");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1571");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl9, true);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test1572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1572");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1573");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl13, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl15, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl17, "");
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl17);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test1574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1574");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1575");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.endClass("entity");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1576");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl10, (int) (short) 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoTest3.test1577");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }
}

