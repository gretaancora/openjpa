package org.apache.openjpa.persistence;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class XMLPersistenceMetaDataParserC4RandoopSupportoTest1 {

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
    public void test0501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0501");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode(0);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test0502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0502");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl5, (int) ' ');
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        xMLPersistenceMetaDataParser0.setMode(0);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; GEN_ORD{sequence=SEQ_ORD plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test0503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0503");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("id");
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("id");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test0504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0504");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("mapped-superclass");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test0505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0505");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser12 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser14 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl16, "");
        boolean boolean19 = xMLPersistenceMetaDataParser14.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl16);
        boolean boolean20 = xMLPersistenceMetaDataParser12.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl16);
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl16);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl16, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser12);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser12), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser14);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser14), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(attributesImpl23);
    }

    @Test
    public void test0506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0506");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl12, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl12, false);
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl12);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("id");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test0507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0507");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0508");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0509");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("pre-persist");
        xMLPersistenceMetaDataParser0.setMode(4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0510");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0511");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0512");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("");
        xMLPersistenceMetaDataParser0.endClass("pre-update");
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0513");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0514");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startClass("post-load", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser4.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl11, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl13, (int) (byte) 10);
        boolean boolean16 = xMLPersistenceMetaDataParser4.startClass("transient", (org.xml.sax.Attributes) attributesImpl13);
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl13);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl13, (int) (short) 100);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=true source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=true source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(attributesImpl19);
    }

    @Test
    public void test0515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0515");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0516");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl3, "");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "primaDiSalvare");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl8);
        xMLPersistenceMetaDataParser0.endClass("post-load");
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("embeddable");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test0517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0517");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "GEN_ORD");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "mappa");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test0518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0518");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.xml.sax.Attributes attributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", attributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.xml.sax.Attributes.getValue(String)\" because \"attrs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0519");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) '4');
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, (int) (short) 100);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test0520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0520");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("id");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl9, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl11, "descrizione");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test0521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0521");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "codice");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test0522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0522");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0523");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", attributes2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl7, 100);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test0524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0524");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0525");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl1, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "conParametro");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "descrizione");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test0526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0526");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "codice");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("pre-persist");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; codice{sequence=null plugin=native initial=1 allocate=50 schema=codice catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0527");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl4);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser7 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean10 = xMLPersistenceMetaDataParser7.startClassElement("", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, (int) (short) 0);
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=0 index=-1 pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser7);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser7), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test0528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0528");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl13, (int) ' ');
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test0529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0529");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
    }

    @Test
    public void test0530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0530");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0531");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0532");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "hi!");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean15 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl14);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0533");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0534");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser1 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser1.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl2);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser6.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean11 = xMLPersistenceMetaDataParser6.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl10);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser1);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser1), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser6);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser6), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test0535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0535");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl5, "descrizione");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test0536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0536");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0537");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, 100);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test0538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0538");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        xMLPersistenceMetaDataParser0.setMode((-1));
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("id");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0539");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0540");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((-1));
        xMLPersistenceMetaDataParser0.setMode(100);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0541");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0542");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0543");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.Attributes attributes5 = null;
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes5);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("basic");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0544");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.Attributes attributes6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", attributes6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.xml.sax.Attributes.getValue(String)\" because \"attrs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0545");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, (int) (short) 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0546");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0547");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, true);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        xMLPersistenceMetaDataParser0.setMode(10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0548");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl12, "annotato");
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
    public void test0549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0549");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0550");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0551");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0552");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (byte) 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0553");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0554");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) (byte) 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0555");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0556");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) (short) 100);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("embeddable");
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
    public void test0557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0557");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "hi!");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl13);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl16, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl16, "codice");
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl16);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=0 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test0558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0558");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) 'a');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0559");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0560");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl11, "mappa");
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=relazione access=2 abstract=false embeddedOnly=false embeddable=false cache=true source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test0561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0561");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("id");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test0562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0562");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test0563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0563");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl4);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("pre-update");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0564");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0565");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("basic");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test0566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0566");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (short) -1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0567");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "mappa");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0568");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("id");
        xMLPersistenceMetaDataParser0.endClassElement("pre-persist");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl11, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl11, false);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test0569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0569");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0570");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0571");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        xMLPersistenceMetaDataParser0.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean8 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl7);
        xMLPersistenceMetaDataParser0.setMode(1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("hi!");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0572");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode(10);
        xMLPersistenceMetaDataParser0.endClassElement("entity-listener");
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test0573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0573");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser15 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl16, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl16, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl20, "codice");
        boolean boolean23 = xMLPersistenceMetaDataParser15.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl22);
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl22, "codice");
        boolean boolean26 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl25);
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl28, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl32 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl28, "primaDiSalvare");
        boolean boolean33 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl28);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser15);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser15), "corrente=null; codice{sequence=null plugin=native initial=1 allocate=50 schema=codice catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(attributesImpl28);
        org.junit.Assert.assertNotNull(attributesImpl30);
        org.junit.Assert.assertNotNull(attributesImpl32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test0574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0574");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "conParametro");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0575");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0576");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) -1);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "GEN_ORD");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl11);
        xMLPersistenceMetaDataParser0.setMode((int) 'a');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test0577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0577");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("pre-persist");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0578");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0579");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "hi!");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl11);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("mapped-superclass");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test0580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0580");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0581");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("entity", attributes2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, (int) (byte) 1);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test0582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0582");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl10, false);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl12, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl12, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
    }

    @Test
    public void test0583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0583");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0584");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser2.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl4);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl10, (int) ' ');
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl10, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl15, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
    }

    @Test
    public void test0585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0585");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("pre-persist");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0586");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("basic");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0587");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) (short) 100);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "");
        boolean boolean15 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl12);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0588");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) '4');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0589");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0590");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0591");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0592");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0593");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0594");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0595");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (short) -1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Ordine{alias=SupportoRandoop$Ordine access=12 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=0 index=-1 pos=0:0 codice{index=-1 access=4 explicit=true type=6 member=Method cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test0596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0596");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("entity", attributes2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser5 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser5.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "");
        boolean boolean11 = xMLPersistenceMetaDataParser5.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl10, "mappa");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser5);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser5), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0597");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("pre-persist");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0598");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0599");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl4);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("transient");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0600");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0601");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl6);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"GEN_ORD\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0602");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0603");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.endClass("");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean12 = xMLPersistenceMetaDataParser9.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl11, false);
        boolean boolean15 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl11);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser17 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl19, (int) (short) -1);
        boolean boolean22 = xMLPersistenceMetaDataParser17.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl19);
        xMLPersistenceMetaDataParser17.setMode(1);
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl26, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl28, (int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl32 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl30, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl34 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl32, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl36 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl32, true);
        boolean boolean37 = xMLPersistenceMetaDataParser17.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl32);
        boolean boolean38 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl32);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=relazione access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=1 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser9);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser9), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser17);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser17), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(attributesImpl26);
        org.junit.Assert.assertNotNull(attributesImpl28);
        org.junit.Assert.assertNotNull(attributesImpl30);
        org.junit.Assert.assertNotNull(attributesImpl32);
        org.junit.Assert.assertNotNull(attributesImpl34);
        org.junit.Assert.assertNotNull(attributesImpl36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
    }

    @Test
    public void test0604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0604");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("basic");
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("transient");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0605");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        xMLPersistenceMetaDataParser0.setMode(0);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("entity-listener");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0606");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl1, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl1, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0607");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("id");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl13, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl13, "");
        boolean boolean18 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl17);
        xMLPersistenceMetaDataParser0.endClass("id");
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl22, "descrizione");
        boolean boolean25 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl24);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test0608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0608");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0609");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes1 = null;
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl12);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test0610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0610");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl1, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "conParametro");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl3, "hi!");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0611");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "annotato");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl8);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("entity-listener");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test0612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0612");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0613");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.Attributes attributes5 = null;
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("entity", attributes5);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("pre-update");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0614");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser4.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean8 = xMLPersistenceMetaDataParser4.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "codice");
        boolean boolean13 = xMLPersistenceMetaDataParser4.startSystemElement("", (org.xml.sax.Attributes) attributesImpl12);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl12);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"null\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test0615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0615");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (byte) -1);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "descrizione");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test0616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0616");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean6 = xMLPersistenceMetaDataParser4.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "GEN_ORD");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl5);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0617");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "primaDiSalvare");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl4);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("id");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0618");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("pre-persist");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test0619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0619");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("");
        xMLPersistenceMetaDataParser0.endClass("mapped-superclass");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl10, "");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl10);
        xMLPersistenceMetaDataParser0.endClass("id");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test0620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0620");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, true);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl15, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl17, false);
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl17);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test0621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0621");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("");
        xMLPersistenceMetaDataParser0.endClass("mapped-superclass");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl10, "");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl19, "codice");
        boolean boolean22 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl19);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test0622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0622");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("post-load");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0623");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "codice");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl10);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"null\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0624");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) (short) 1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0625");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser7 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean10 = xMLPersistenceMetaDataParser7.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl12, "descrizione");
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl12);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser7);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser7), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test0626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0626");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0627");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "GEN_ORD");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Ordine pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0628");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0629");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 100);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "descrizione");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test0630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0630");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0631");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) '#');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0632");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "conParametro");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl7);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser13 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean16 = xMLPersistenceMetaDataParser13.startClassElement("", (org.xml.sax.Attributes) attributesImpl15);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean19 = xMLPersistenceMetaDataParser13.startClassElement("", (org.xml.sax.Attributes) attributesImpl18);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl18, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl21, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl23, (int) '4');
        boolean boolean26 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl25);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ORD plugin=native initial=52 allocate=50 schema= catalog=null source=2 scope=Ordine pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser13);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser13), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
    }

    @Test
    public void test0633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0633");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, true);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "hi!");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0634");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, true);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl12, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl14, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl14, "GEN_ORD");
        boolean boolean19 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl14);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test0635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0635");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0636");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0637");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("entity-listener");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0638");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) -1);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl10, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl12, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl14, "");
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl19, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl19, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl19, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl19, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl19, 0);
        boolean boolean30 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl19);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertNotNull(attributesImpl27);
        org.junit.Assert.assertNotNull(attributesImpl29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test0639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0639");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) -1);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser7 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean10 = xMLPersistenceMetaDataParser7.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl14, "");
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl16);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl19, "");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean22 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl21);
            org.junit.Assert.fail("Expected exception of type org.apache.openjpa.util.UserException; message: Method \"primaDiSalvare\" with arguments of type: [class org.apache.openjpa.persistence.SupportoRandoop$Ascoltatore] not found in class \"org.apache.openjpa.persistence.SupportoRandoop$Ordine\".");
        } catch (org.apache.openjpa.util.UserException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser7);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser7), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
    }

    @Test
    public void test0640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0640");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("post-load");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test0641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0641");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "hi!");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl14, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl16, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl18, 0);
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl23, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl25, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl25, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl31 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl25, (int) (short) 1);
        boolean boolean32 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl25);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertNotNull(attributesImpl27);
        org.junit.Assert.assertNotNull(attributesImpl29);
        org.junit.Assert.assertNotNull(attributesImpl31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test0642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0642");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
    }

    @Test
    public void test0643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0643");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, (int) (short) 10);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl9);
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
    public void test0644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0644");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0645");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "descrizione");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl9);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=codice access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test0646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0646");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        xMLPersistenceMetaDataParser0.endClass("");
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean12 = xMLPersistenceMetaDataParser9.startClassElement("", (org.xml.sax.Attributes) attributesImpl11);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser9);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser9), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test0647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0647");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) 'a');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0648");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (byte) -1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0649");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser1 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean4 = xMLPersistenceMetaDataParser1.startClass("post-load", (org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl3, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl3, true);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; descrizione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser1);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser1), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0650");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0651");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("id");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "descrizione");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl11);
        xMLPersistenceMetaDataParser0.endClass("embeddable");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0652");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0653");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl5);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("basic");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0654");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test0655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0655");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0656");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser5 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean7 = xMLPersistenceMetaDataParser5.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
        boolean boolean8 = xMLPersistenceMetaDataParser4.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "hi!");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser5);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser5), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test0657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0657");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "conParametro");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0658");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0659");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "primaDiSalvare");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0660");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("pre-persist");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0661");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0662");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
    }

    @Test
    public void test0663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0663");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0664");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0665");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0666");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0667");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0668");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test0669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0669");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) '#');
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test0670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0670");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.Attributes attributes11 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("basic", attributes11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.xml.sax.Attributes.getValue(String)\" because \"attrs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0671");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0672");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", attributes2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl5, false);
        boolean boolean8 = xMLPersistenceMetaDataParser4.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, false);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl13, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl13, (int) 'a');
        boolean boolean18 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl17);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl20, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl22, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl24, "annotato");
        boolean boolean27 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl24);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertNotNull(attributesImpl26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test0673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0673");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("pre-persist");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0674");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "codice");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.Attributes attributes13 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", attributes13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.xml.sax.Attributes.getValue(String)\" because \"attrs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test0675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0675");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0676");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes1 = null;
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "hi!");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl6);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean12 = xMLPersistenceMetaDataParser9.startClassElement("", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl11, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl11, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl11, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl18, (int) (byte) 1);
        boolean boolean21 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl20);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser9);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser9), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test0677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0677");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0678");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0679");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl8);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("pre-update");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test0680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0680");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl3, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, 1);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0681");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, (int) (byte) -1);
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl9);
        xMLPersistenceMetaDataParser0.endClass("");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test0682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0682");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl1, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl8);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("entity-listener");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test0683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0683");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        xMLPersistenceMetaDataParser0.setMode(1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) '#');
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl12);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test0684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0684");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
    }

    @Test
    public void test0685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0685");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl10, (int) (byte) 0);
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
    public void test0686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0686");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0687");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.endClass("entity");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Cliente{alias=relazione access=2 abstract=false embeddedOnly=false embeddable=false cache=true source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test0688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0688");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) '#');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0689");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "conParametro");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0690");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0691");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, false);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl7);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test0692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0692");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (byte) -1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0693");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl9, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl11, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl11, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
    }

    @Test
    public void test0694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0694");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        xMLPersistenceMetaDataParser0.endClass("id");
        xMLPersistenceMetaDataParser0.endClass("transient");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test0695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0695");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) -1);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode(1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean12 = xMLPersistenceMetaDataParser9.startClassElement("", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean15 = xMLPersistenceMetaDataParser9.startClassElement("", (org.xml.sax.Attributes) attributesImpl14);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl14, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl17, "annotato");
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl19);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser9);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser9), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test0696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0696");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (short) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
    }

    @Test
    public void test0697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0697");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "codice");
        boolean boolean13 = xMLPersistenceMetaDataParser6.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl12);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser15 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean18 = xMLPersistenceMetaDataParser15.startSystemElement("", (org.xml.sax.Attributes) attributesImpl17);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl17, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl20, "hi!");
        boolean boolean23 = xMLPersistenceMetaDataParser6.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl24, "");
        boolean boolean27 = xMLPersistenceMetaDataParser6.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl26);
        boolean boolean28 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl26);
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl31 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl29, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl33 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl29, (int) (short) -1);
        boolean boolean34 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl29);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=codice access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Cliente pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser6);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser6), "corrente=null; null{sequence= plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser15);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser15), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertNotNull(attributesImpl26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(attributesImpl29);
        org.junit.Assert.assertNotNull(attributesImpl31);
        org.junit.Assert.assertNotNull(attributesImpl33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
    }

    @Test
    public void test0698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0698");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0699");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) ' ');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test0700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0700");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test0701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0701");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0702");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0703");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl13, 0);
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl13);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=4 index=-1 pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test0704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0704");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0705");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0706");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0707");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 0);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test0708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0708");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 0);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl8);
        xMLPersistenceMetaDataParser0.endClass("mapped-superclass");
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("pre-persist");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0709");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, false);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl7);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"null\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Ordine pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test0710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0710");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, 1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0711");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(7);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl3, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "hi!");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "codice");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; hi!{sequence=null plugin=native initial=1 allocate=50 schema= catalog=GEN_ORD source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0712");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test0713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0713");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl3, true);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0714");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, 10);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test0715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0715");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (-1));
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0716");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0717");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("entity", attributes2);
        xMLPersistenceMetaDataParser0.setMode((int) ' ');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0718");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl13, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl17, "hi!");
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl19);
        xMLPersistenceMetaDataParser0.setMode(4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test0719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0719");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "codice");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test0720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0720");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "hi!");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl12, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl14, "relazione");
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl14);
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test0721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0721");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0722");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "annotato");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl11, "");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl13);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0723");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test0724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0724");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "hi!");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl14, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl16, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl16, "relazione");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean21 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl20);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"null\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
    }

    @Test
    public void test0725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0725");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0726");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "GEN_ORD");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl13, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl15, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl15, "descrizione");
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl19);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=relazione access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=2 mode=1 index=1 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test0727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0727");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (byte) 100);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl12, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl12, 0);
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl12);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser19 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean21 = xMLPersistenceMetaDataParser19.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl23, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl23, true);
        boolean boolean28 = xMLPersistenceMetaDataParser19.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl23);
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl23, "mappa");
        boolean boolean31 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl30);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("hi!");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser19);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser19), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertNotNull(attributesImpl27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(attributesImpl30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test0728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0728");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("transient");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0729");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl10, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0730");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0731");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0732");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("id");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0733");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.Attributes attributes3 = null;
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes3);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl5, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "GEN_ORD");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl11, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl13, "GEN_ORD");
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test0734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0734");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl7, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "hi!");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test0735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0735");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0736");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) -1);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode(1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser11 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser13 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean15 = xMLPersistenceMetaDataParser13.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
        boolean boolean16 = xMLPersistenceMetaDataParser11.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl14);
        boolean boolean17 = xMLPersistenceMetaDataParser9.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl14);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl19, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl21, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl21, false);
        boolean boolean26 = xMLPersistenceMetaDataParser9.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl25);
        boolean boolean27 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl25);
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl31 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl29, "hi!");
        boolean boolean32 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl31);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=1 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Cliente{alias=relazione access=2 abstract=false embeddedOnly=true embeddable=true cache=null source=2 mode=7 index=2 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser9);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser9), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser11);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser11), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser13);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser13), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(attributesImpl29);
        org.junit.Assert.assertNotNull(attributesImpl31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test0737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0737");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "annotato");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test0738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0738");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 0);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test0739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0739");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0740");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.endClass("pre-persist");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "GEN_ORD");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test0741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0741");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0742");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0743");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 0);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl9, 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "");
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test0744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0744");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "relazione");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test0745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0745");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser1 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser1.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl2);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser1);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser1), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0746");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser1 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser1.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl2);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl2);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("entity-listener");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser1);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser1), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0747");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
    }

    @Test
    public void test0748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0748");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 0);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0749");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, 10);
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl13);
        xMLPersistenceMetaDataParser0.endClass("pre-update");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0750");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0751");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0752");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("embeddable");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0753");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl3, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl3, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "codice");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl16, (int) (byte) 1);
        boolean boolean19 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl16);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test0754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0754");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl1, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl3, "descrizione");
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
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0755");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("embeddable");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "codice");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl14, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl14, "mappa");
        boolean boolean19 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl18);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=codice source=2 scope=null pos=12:5}; mappa{sequence=null plugin=native initial=1 allocate=50 schema= catalog=GEN_ORD source=2 scope=null pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test0756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0756");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0757");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.Attributes attributes2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("embeddable", attributes2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.xml.sax.Attributes.getValue(String)\" because \"attrs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0758");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0759");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Ordine pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
    }

    @Test
    public void test0760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0760");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        boolean boolean7 = xMLPersistenceMetaDataParser2.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl9, false);
        boolean boolean14 = xMLPersistenceMetaDataParser2.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl13);
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl13);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
    }

    @Test
    public void test0761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0761");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl10, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0762");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("basic");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0763");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0764");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("transient");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0765");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "codice");
        boolean boolean11 = xMLPersistenceMetaDataParser2.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl8);
        xMLPersistenceMetaDataParser2.setMode((int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl15, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl19, "hi!");
        boolean boolean22 = xMLPersistenceMetaDataParser2.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl21);
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl24, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl24, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl28, true);
        boolean boolean31 = xMLPersistenceMetaDataParser2.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl28);
        boolean boolean32 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl28);
        xMLPersistenceMetaDataParser0.endClass("pre-update");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=2 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertNotNull(attributesImpl26);
        org.junit.Assert.assertNotNull(attributesImpl28);
        org.junit.Assert.assertNotNull(attributesImpl30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test0766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0766");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, false);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        xMLPersistenceMetaDataParser0.setMode(2);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0767");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0768");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl3, "");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "primaDiSalvare");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl8);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test0769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0769");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0770");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0771");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; null{sequence=mappa plugin=native initial=1 allocate=100 schema= catalog=null source=2 scope=Ordine pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test0772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0772");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(2);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("embeddable");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0773");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, 10);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.Attributes attributes14 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean15 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", attributes14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.xml.sax.Attributes.getValue(String)\" because \"attrs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test0774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0774");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl11, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl11);
            org.junit.Assert.fail("Expected exception of type org.apache.openjpa.util.UserException; message: Method \"primaDiSalvare\" with arguments of type: null not found in class \"org.apache.openjpa.persistence.SupportoRandoop$Ascoltatore\".");
        } catch (org.apache.openjpa.util.UserException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test0775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0775");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode((int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0776");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean8 = xMLPersistenceMetaDataParser6.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        boolean boolean9 = xMLPersistenceMetaDataParser4.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl7);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl12, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl14, "descrizione");
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl16);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser6);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser6), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test0777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0777");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl3, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl10, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0778");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.endClass("pre-persist");
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("transient");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0779");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl12, true);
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
    public void test0780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0780");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode(7);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test0781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0781");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.setMode(7);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("pre-update");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0782");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", attributes2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "mappa");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Ordine{alias=SupportoRandoop$Ordine access=12 abstract=false embeddedOnly=false embeddable=false cache=true source=0 mode=2 index=-1 pos=0:0 codice{index=-1 access=4 explicit=true type=6 member=Method cascade=00000,00000,00000}}");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(attributesImpl14);
    }

    @Test
    public void test0783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0783");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode(100);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test0784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0784");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0785");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl14, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl16, (int) ' ');
        boolean boolean19 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl16);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=GEN_ORD access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=1 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Cliente{alias=codice access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; null{sequence=null plugin=native initial=1 allocate=35 schema= catalog=null source=2 scope=Ordine pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test0786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0786");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "descrizione");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0787");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0788");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
    }

    @Test
    public void test0789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0789");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0790");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(7);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, false);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0791");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("pre-update");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0792");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 0);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl11, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl11, false);
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl17);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test0793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0793");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "codice");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl15, "descrizione");
        boolean boolean18 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl15);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl15, "relazione");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(attributesImpl20);
    }

    @Test
    public void test0794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0794");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0795");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (byte) 100);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0796");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0797");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser2.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl4);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.endClass("pre-persist");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl14, "");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl16);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"null\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
    }

    @Test
    public void test0798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0798");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0799");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0800");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", attributes2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "hi!");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl7);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("entity");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0801");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0802");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser3 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean6 = xMLPersistenceMetaDataParser3.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "GEN_ORD");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser3);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser3), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test0803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0803");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl3, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl12, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl14, "descrizione");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
    }

    @Test
    public void test0804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0804");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser1 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser1.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl2);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl13, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl15, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl17, "mappa");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl17);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"null\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser1);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser1), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
    }

    @Test
    public void test0805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0805");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl3, "hi!");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("post-load");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; descrizione{sequence=null plugin=native initial=1 allocate=50 schema=hi! catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0806");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0807");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0808");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0809");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0810");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "GEN_ORD");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0811");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl10, "relazione");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
    }

    @Test
    public void test0812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0812");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0813");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl1, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0814");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl6);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser8 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean11 = xMLPersistenceMetaDataParser8.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl10);
        xMLPersistenceMetaDataParser8.endClass("embeddable");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl14, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl14, "codice");
        boolean boolean19 = xMLPersistenceMetaDataParser8.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl18);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl18, true);
        boolean boolean22 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl21);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=relazione access=2 abstract=false embeddedOnly=false embeddable=false cache=true source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=codice source=2 scope=Cliente pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser8);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser8), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=codice source=2 scope=null pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test0815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0815");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "GEN_ORD");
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
    public void test0816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0816");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, 100);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0817");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.Attributes attributes6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.xml.sax.Attributes.getValue(String)\" because \"attrs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0818");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0819");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, false);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        xMLPersistenceMetaDataParser0.setMode(2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser10 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean13 = xMLPersistenceMetaDataParser10.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean15 = xMLPersistenceMetaDataParser10.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl17, true);
        boolean boolean20 = xMLPersistenceMetaDataParser10.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl19);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl19, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean23 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl22);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"GEN_ORD\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser10);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser10), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Ordine pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(attributesImpl22);
    }

    @Test
    public void test0820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0820");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("");
        xMLPersistenceMetaDataParser0.endClass("mapped-superclass");
        xMLPersistenceMetaDataParser0.endClass("id");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser8 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser8.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "");
        boolean boolean14 = xMLPersistenceMetaDataParser8.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl13);
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl13);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser17 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean20 = xMLPersistenceMetaDataParser17.startClassElement("", (org.xml.sax.Attributes) attributesImpl19);
        org.xml.sax.Attributes attributes22 = null;
        boolean boolean23 = xMLPersistenceMetaDataParser17.startClassElement("entity", attributes22);
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl25, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl25, "");
        boolean boolean30 = xMLPersistenceMetaDataParser17.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl25);
        boolean boolean31 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl25);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser8);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser8), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser17);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser17), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertNotNull(attributesImpl27);
        org.junit.Assert.assertNotNull(attributesImpl29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
    }

    @Test
    public void test0821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0821");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0822");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", attributes2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, 100);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test0823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0823");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0824");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "mappa");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl7, (-1));
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0825");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0826");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser1 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean4 = xMLPersistenceMetaDataParser1.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl3, "descrizione");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "hi!");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}; descrizione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser1);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser1), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test0827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0827");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        xMLPersistenceMetaDataParser0.endClass("id");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl14, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl16, "mappa");
        boolean boolean19 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl18);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test0828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0828");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("transient");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0829");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, false);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test0830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0830");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0831");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.Attributes attributes3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.xml.sax.Attributes.getValue(String)\" because \"attrs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0832");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0833");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0834");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0835");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "descrizione");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test0836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0836");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0837");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (-1));
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0838");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl9);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("id");
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.openjpa.meta.ClassMetaData cannot be cast to class org.apache.openjpa.meta.FieldMetaData (org.apache.openjpa.meta.ClassMetaData and org.apache.openjpa.meta.FieldMetaData are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Ordine pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test0839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0839");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser6.setMode((int) (short) 100);
        org.xml.sax.Attributes attributes9 = null;
        boolean boolean10 = xMLPersistenceMetaDataParser6.startSequenceGenerator(attributes9);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser12 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser12.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean16 = xMLPersistenceMetaDataParser12.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl15);
        boolean boolean17 = xMLPersistenceMetaDataParser6.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl15);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl19, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl21, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl23, (int) '4');
        boolean boolean26 = xMLPersistenceMetaDataParser6.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl25);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean27 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl25);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Class.getDeclaredMethods()\" because \"currentClass\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser6);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser6), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser12);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser12), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test0840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0840");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) -1);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test0841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0841");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0842");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test0843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0843");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "hi!");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl7);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test0844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0844");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(0);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0845");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0846");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes6 = null;
        boolean boolean7 = xMLPersistenceMetaDataParser4.startClassElement("pre-persist", attributes6);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean12 = xMLPersistenceMetaDataParser9.startClass("post-load", (org.xml.sax.Attributes) attributesImpl11);
        boolean boolean13 = xMLPersistenceMetaDataParser4.startClass("hi!", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl17, true);
        boolean boolean20 = xMLPersistenceMetaDataParser4.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl17);
        boolean boolean21 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl17);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser9);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser9), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test0847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0847");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", attributes2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl14, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl14, 100);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean19 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl14);
            org.junit.Assert.fail("Expected exception of type org.apache.openjpa.util.UserException; message: No field or getter method for attribute \"GEN_ORD\" can be found in \"class org.apache.openjpa.persistence.SupportoRandoop$Ordine\".");
        } catch (org.apache.openjpa.util.UserException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Ordine{alias=SupportoRandoop$Ordine access=12 abstract=false embeddedOnly=false embeddable=false cache=true source=0 mode=2 index=-1 pos=0:0 codice{index=-1 access=4 explicit=true type=6 member=Method cascade=00000,00000,00000}}");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
    }

    @Test
    public void test0848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0848");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0849");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (short) 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0850");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode(4);
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("pre-update");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0851");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl3, "");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("pre-update");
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
    public void test0852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0852");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0853");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, true);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl7);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ordine{alias=SupportoRandoop$Ordine access=12 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=4 explicit=true type=6 member=Method cascade=00000,00000,00000}}; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=1 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test0854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0854");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, 0);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "hi!");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=relazione; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test0855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0855");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 0);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "conParametro");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test0856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0856");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("transient");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0857");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "hi!");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl8);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0858");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0859");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0860");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0861");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "primaDiSalvare");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0862");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        xMLPersistenceMetaDataParser0.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean8 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl7);
        xMLPersistenceMetaDataParser0.setMode(1);
        org.xml.sax.Attributes attributes12 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("transient", attributes12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.xml.sax.Attributes.getValue(String)\" because \"attrs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0863");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0864");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0865");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl10, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0866");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl5);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0867");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0868");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0869");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0870");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0871");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
    }

    @Test
    public void test0872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0872");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl3, "");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser8 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser8.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl12, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "");
        boolean boolean19 = xMLPersistenceMetaDataParser8.startSystemElement("", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl12, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl12, (int) 'a');
        boolean boolean24 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl23);
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl25, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl27, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl31 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl27, (int) (short) 1);
        boolean boolean32 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl27);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser8);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser8), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertNotNull(attributesImpl27);
        org.junit.Assert.assertNotNull(attributesImpl29);
        org.junit.Assert.assertNotNull(attributesImpl31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test0873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0873");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0874");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0875");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0876");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", attributes2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (byte) 100);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl12, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl14, "codice");
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl16);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl18, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl18, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl18, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl24, false);
        boolean boolean27 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl24);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertNotNull(attributesImpl26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test0877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0877");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0878");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0879");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl15, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl15, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl19, false);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean22 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl19);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"null\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=GEN_ORD access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=1 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Cliente{alias=codice access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
    }

    @Test
    public void test0880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0880");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test0881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0881");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0882");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.Attributes attributes5 = null;
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("entity", attributes5);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl10, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl12, "GEN_ORD");
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl12);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0883");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser8 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean11 = xMLPersistenceMetaDataParser8.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl13, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl15, (int) ' ');
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser8);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser8), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test0884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0884");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.endClass("id");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Ordine pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test0885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0885");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "relazione");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl8);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0886");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0887");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0888");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0889");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0890");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl8);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("transient");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0891");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) (short) 100);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0892");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        boolean boolean7 = xMLPersistenceMetaDataParser2.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl9, false);
        boolean boolean14 = xMLPersistenceMetaDataParser2.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl13);
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl13);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl17, (int) (byte) 100);
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl19);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl19, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(attributesImpl22);
    }

    @Test
    public void test0893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0893");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test0894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0894");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0895");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl3, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) ' ');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0896");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "GEN_ORD");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl7);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0897");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "GEN_ORD");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl11, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(attributesImpl16);
    }

    @Test
    public void test0898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0898");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl5, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test0899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0899");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0900");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 100);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0901");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0902");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0903");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0904");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0905");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0906");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, 0);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=descrizione access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Ordine pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0907");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl14, "annotato");
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl14);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser19 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl20, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl20, false);
        boolean boolean25 = xMLPersistenceMetaDataParser19.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl27, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl31 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl27, "hi!");
        boolean boolean32 = xMLPersistenceMetaDataParser19.startSystemElement("", (org.xml.sax.Attributes) attributesImpl31);
        org.xml.sax.helpers.AttributesImpl attributesImpl34 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl31, "mappa");
        boolean boolean35 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl34);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser19);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser19), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(attributesImpl27);
        org.junit.Assert.assertNotNull(attributesImpl29);
        org.junit.Assert.assertNotNull(attributesImpl31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(attributesImpl34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test0908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0908");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (byte) 100);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl12, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl12, 0);
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl12);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser19 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean21 = xMLPersistenceMetaDataParser19.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl23, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl23, true);
        boolean boolean28 = xMLPersistenceMetaDataParser19.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl23);
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl23, "mappa");
        boolean boolean31 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl30);
        org.xml.sax.helpers.AttributesImpl attributesImpl32 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl34 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl32, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl36 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl34, "relazione");
        boolean boolean37 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl34);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser19);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser19), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertNotNull(attributesImpl27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(attributesImpl30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(attributesImpl32);
        org.junit.Assert.assertNotNull(attributesImpl34);
        org.junit.Assert.assertNotNull(attributesImpl36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
    }

    @Test
    public void test0909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0909");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) -1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0910");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl2);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("hi!");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test0911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0911");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0912");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) 100);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0913");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        xMLPersistenceMetaDataParser0.endClass("id");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "hi!");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test0914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0914");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, true);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl12, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl14, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl16, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl18, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl18, "annotato");
        boolean boolean23 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl22);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test0915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0915");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0916");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "descrizione");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test0917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0917");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("basic");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0918");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test0919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0919");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0920");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0921");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl5, false);
        boolean boolean10 = xMLPersistenceMetaDataParser4.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl5, (int) (byte) -1);
        boolean boolean15 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl14);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0922");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.Attributes attributes5 = null;
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("entity", attributes5);
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl10, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl14, 10);
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl16);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test0923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0923");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, true);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl8);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test0924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0924");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
    }

    @Test
    public void test0925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0925");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", attributes2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "hi!");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "descrizione");
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl14);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl17, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl17, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl21, "codice");
        boolean boolean24 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl21);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=true embeddable=false cache=null source=0 mode=7 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test0926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0926");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "conParametro");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0927");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0928");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl1, "hi!");
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0929");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0930");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.endClass("");
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0931");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl3, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0932");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl11, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl11, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl11, (int) (byte) -1);
        boolean boolean18 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test0933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0933");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "descrizione");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0934");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser4.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean9 = xMLPersistenceMetaDataParser4.startSystemElement("", (org.xml.sax.Attributes) attributesImpl8);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl12, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl14, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl14, false);
        boolean boolean19 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl18);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test0935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0935");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl3, "descrizione");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        xMLPersistenceMetaDataParser0.endClass("transient");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0936");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode(10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0937");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("id");
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl13, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl13, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl13, (int) '#');
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl19);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test0938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0938");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "hi!");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema=mappa catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test0939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0939");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0940");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) (short) -1);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl8);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test0941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0941");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0942");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        org.xml.sax.Attributes attributes4 = null;
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("transient", attributes4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl9, false);
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl13);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0943");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, 0);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl15);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("pre-persist");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test0944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0944");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0945");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0946");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0947");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("embeddable");
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test0948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0948");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes1 = null;
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "hi!");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0949");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startClassElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean10 = xMLPersistenceMetaDataParser4.startClassElement("", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl12, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl12, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl12, false);
        boolean boolean19 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl18);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test0950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0950");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0951");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0952");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0953");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (byte) 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0954");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0955");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(4);
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test0956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0956");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl5, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "descrizione");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test0957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0957");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "relazione");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl11, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl11, false);
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl11);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser19 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser21 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean24 = xMLPersistenceMetaDataParser21.startClassElement("", (org.xml.sax.Attributes) attributesImpl23);
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean27 = xMLPersistenceMetaDataParser21.startClassElement("", (org.xml.sax.Attributes) attributesImpl26);
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl26, "");
        boolean boolean30 = xMLPersistenceMetaDataParser19.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl29);
        boolean boolean31 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl29);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=0 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser19);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser19), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser21);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser21), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(attributesImpl26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(attributesImpl29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test0958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0958");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0959");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "relazione");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
    }

    @Test
    public void test0960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0960");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0961");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0962");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0963");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0964");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0965");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("transient");
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.openjpa.meta.ClassMetaData cannot be cast to class org.apache.openjpa.meta.FieldMetaData (org.apache.openjpa.meta.ClassMetaData and org.apache.openjpa.meta.FieldMetaData are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test0966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0966");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("");
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("entity");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test0967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0967");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0968");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) ' ');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0969");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "mappa");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl15, "mappa");
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl17);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=1 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Ascoltatore{alias=mappa access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test0970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0970");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "conParametro");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0971");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, 0);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.Attributes attributes9 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("embeddable", attributes9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.xml.sax.Attributes.getValue(String)\" because \"attrs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test0972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0972");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl1, "hi!");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        xMLPersistenceMetaDataParser0.setMode(0);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0973");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.endClass("mapped-superclass");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0974");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0975");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 0);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "GEN_ORD");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test0976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0976");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test0977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0977");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) '4');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0978");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "codice");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test0979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0979");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0980");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startClassElement("", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean8 = xMLPersistenceMetaDataParser2.startClassElement("", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl12, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl12, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl16, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl18, (int) 'a');
        boolean boolean21 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl18);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test0981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0981");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean6 = xMLPersistenceMetaDataParser4.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        boolean boolean7 = xMLPersistenceMetaDataParser2.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl5);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl12, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl12, false);
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl16);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl19, false);
        boolean boolean22 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl19);
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl24, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl24, "relazione");
        boolean boolean29 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl28);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertNotNull(attributesImpl26);
        org.junit.Assert.assertNotNull(attributesImpl28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test0982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0982");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, (int) 'a');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0983");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", attributes2);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("basic");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0984");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) (byte) 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0985");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test0986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0986");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "conParametro");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0987");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test0988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0988");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 100);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0989");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl1, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, 0);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test0990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0990");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "GEN_ORD");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl11);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("id");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test0991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0991");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0992");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        xMLPersistenceMetaDataParser0.endClass("");
        xMLPersistenceMetaDataParser0.setMode(4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0993");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean4 = xMLPersistenceMetaDataParser2.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "codice");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl11);
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl16, "conParametro");
        boolean boolean19 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl18);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test0994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0994");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode(100);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        xMLPersistenceMetaDataParser0.endClass("pre-persist");
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("transient");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test0995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0995");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("id");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean11 = xMLPersistenceMetaDataParser9.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl13, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl13, (int) (byte) 100);
        boolean boolean18 = xMLPersistenceMetaDataParser9.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl13);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, false);
        boolean boolean23 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl13);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser9);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser9), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test0996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0996");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("pre-persist");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "GEN_ORD");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "hi!");
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "relazione");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(attributesImpl22);
    }

    @Test
    public void test0997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0997");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test0998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0998");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, true);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl7);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser11 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser11.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl14, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl14, 1);
        boolean boolean19 = xMLPersistenceMetaDataParser11.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl14, "GEN_ORD");
        boolean boolean22 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ORD plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Ordine pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser11);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser11), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test0999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test0999");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl11, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl11, (int) ' ');
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test1000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest1.test1000");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }
}

