package org.apache.openjpa.persistence;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class XMLPersistenceMetaDataParserC4RandoopSupportoTest2 {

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
    public void test1001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1001");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1002");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl11, "GEN_ORD");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl13);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser16 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean19 = xMLPersistenceMetaDataParser16.startClassElement("", (org.xml.sax.Attributes) attributesImpl18);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean22 = xMLPersistenceMetaDataParser16.startClassElement("", (org.xml.sax.Attributes) attributesImpl21);
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl21, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl24, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl26, "hi!");
        boolean boolean29 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl28);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=GEN_ORD plugin=native initial=1 allocate=52 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser16);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser16), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertNotNull(attributesImpl26);
        org.junit.Assert.assertNotNull(attributesImpl28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test1003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1003");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "hi!");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test1004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1004");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1005");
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
            xMLPersistenceMetaDataParser0.endClassElement("entity");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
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
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test1006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1006");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test1007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1007");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1008");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1009");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl7, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "mappa");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test1010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1010");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("");
        xMLPersistenceMetaDataParser0.endClass("mapped-superclass");
        xMLPersistenceMetaDataParser0.endClass("id");
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1011");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1012");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (byte) 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1013");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1014");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1015");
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
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl16, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl18, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl18, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl22, (int) (short) -1);
        boolean boolean25 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl24);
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
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test1016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1016");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1017");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean4 = xMLPersistenceMetaDataParser2.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl3);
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
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1018");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1019");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1020");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("pre-persist");
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl10, true);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=10 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test1021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1021");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "mappa");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl14, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl14, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl18, true);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean21 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl18);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"null\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
    }

    @Test
    public void test1022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1022");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (byte) 100);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test1023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1023");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) 1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
    }

    @Test
    public void test1024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1024");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1025");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("pre-persist");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, true);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl9);
        xMLPersistenceMetaDataParser0.endClassElement("hi!");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser15 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes17 = null;
        boolean boolean18 = xMLPersistenceMetaDataParser15.startSystemElement("pre-update", attributes17);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean21 = xMLPersistenceMetaDataParser15.startClassElement("", (org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl23, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl23, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl27, true);
        boolean boolean30 = xMLPersistenceMetaDataParser15.startClass("basic", (org.xml.sax.Attributes) attributesImpl29);
        boolean boolean31 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl29);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser15);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser15), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertNotNull(attributesImpl27);
        org.junit.Assert.assertNotNull(attributesImpl29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test1026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1026");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl10);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"null\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1027");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "codice");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl7, (int) (short) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; codice{sequence=null plugin=native initial=1 allocate=50 schema=codice catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1028");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
    }

    @Test
    public void test1029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1029");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1030");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        xMLPersistenceMetaDataParser0.setMode(1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "descrizione");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test1031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1031");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1032");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "GEN_ORD");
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
    public void test1033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1033");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl14, "hi!");
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl16);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl16, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(attributesImpl19);
    }

    @Test
    public void test1034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1034");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1035");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl11, false);
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=hi! access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=1 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Cliente{alias=relazione access=2 abstract=false embeddedOnly=false embeddable=false cache=true source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test1036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1036");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl10, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1037");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1038");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl12, true);
        boolean boolean15 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl12);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("embeddable");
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
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test1039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1039");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("id");
        xMLPersistenceMetaDataParser0.endClassElement("pre-persist");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl11, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl13, "hi!");
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl17);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl17, "primaDiSalvare");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(attributesImpl20);
    }

    @Test
    public void test1040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1040");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("entity");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1041");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode(7);
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser5 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser5.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "hi!");
        boolean boolean13 = xMLPersistenceMetaDataParser5.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl12, true);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl15);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl15, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "GEN_ORD");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; descrizione{sequence=null plugin=native initial=1 allocate=50 schema=hi! catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser5);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser5), "corrente=null; descrizione{sequence=null plugin=native initial=1 allocate=50 schema=hi! catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
    }

    @Test
    public void test1042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1042");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl11, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl13, "GEN_ORD");
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Ordine pos=12:5}; null{sequence=null plugin=native initial=100 allocate=50 schema= catalog=GEN_ORD source=2 scope=Ordine pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test1043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1043");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "hi!");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl13);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=0 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test1044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1044");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes1 = null;
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser3 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean6 = xMLPersistenceMetaDataParser3.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl5, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "mappa");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        xMLPersistenceMetaDataParser0.endClass("entity-listener");
        xMLPersistenceMetaDataParser0.endClass("id");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser3);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser3), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test1045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1045");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes1 = null;
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser3 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean6 = xMLPersistenceMetaDataParser3.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl5, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "mappa");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl15, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl15, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl19, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl21, "codice");
        boolean boolean24 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl21);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser3);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser3), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test1046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1046");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("pre-persist");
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
    public void test1047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1047");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1048");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (short) 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1049");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes1 = null;
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, true);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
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
    public void test1050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1050");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1051");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1052");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1053");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(7);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startClass("post-load", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "GEN_ORD");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl13);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test1054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1054");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) '4');
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, false);
        boolean boolean18 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl17);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test1055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1055");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser5 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean8 = xMLPersistenceMetaDataParser5.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl7, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl7);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser5);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser5), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test1056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1056");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        xMLPersistenceMetaDataParser0.endClass("");
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("pre-update");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1057");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl3, false);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl17, "relazione");
        boolean boolean20 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl19);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl22, "hi!");
        boolean boolean25 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl22);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=relazione source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test1058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1058");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1059");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "mappa");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "descrizione");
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
    public void test1060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1060");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1061");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.Attributes attributes4 = null;
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", attributes4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1062");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1063");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl13, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl15, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl15, (int) (short) 10);
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl19);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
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
    }

    @Test
    public void test1064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1064");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.setMode(7);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) ' ');
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl8);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test1065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1065");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1066");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) 'a');
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl6);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1067");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1068");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1069");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl10, true);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=GEN_ORD access=2 abstract=false embeddedOnly=false embeddable=false cache=true source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test1070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1070");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "codice");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "codice");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl13);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test1071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1071");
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
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl23, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl25, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl27, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl31 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl29, true);
        boolean boolean32 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl31);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=relazione; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000} relazione{index=0 access=2 explicit=true type=8 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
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
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test1072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1072");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean4 = xMLPersistenceMetaDataParser2.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, true);
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl7);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("post-load");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test1073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1073");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "primaDiSalvare");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1074");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "GEN_ORD");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test1075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1075");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
    }

    @Test
    public void test1076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1076");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "primaDiSalvare");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1077");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        xMLPersistenceMetaDataParser0.setMode((-1));
        xMLPersistenceMetaDataParser0.setMode(100);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1078");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1079");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "relazione");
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
    public void test1080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1080");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (short) -1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1081");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl3, true);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("transient");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1082");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(7);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) '#');
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, false);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test1083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1083");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) '#');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1084");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1085");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1086");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("embeddable");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "codice");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl13, "GEN_ORD");
        boolean boolean22 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl21);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Ascoltatore{alias=GEN_ORD access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=1 pos=12:5 callback0=1}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=codice source=2 scope=null pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test1087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1087");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl10, "annotato");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1088");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        xMLPersistenceMetaDataParser0.setMode(0);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("hi!");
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
    public void test1089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1089");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1090");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1091");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("id");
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
    public void test1092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1092");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1093");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("id");
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("transient");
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
    public void test1094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1094");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
    }

    @Test
    public void test1095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1095");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, 1);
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
    public void test1096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1096");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl9, 0);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=GEN_ORD access=2 abstract=false embeddedOnly=false embeddable=false cache=true source=2 mode=7 index=1 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1097");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        xMLPersistenceMetaDataParser0.setMode((int) 'a');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1098");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl11, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl11, true);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test1099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1099");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "conParametro");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl7, (int) (short) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
    }

    @Test
    public void test1100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1100");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1101");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1102");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1103");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1104");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, 0);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl15, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl15, 100);
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=2 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test1105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1105");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl3, false);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl17, "relazione");
        boolean boolean20 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl19);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=relazione source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test1106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1106");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 0);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl8);
        xMLPersistenceMetaDataParser0.endClass("mapped-superclass");
        xMLPersistenceMetaDataParser0.setMode(10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test1107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1107");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (short) 100);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1108");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "relazione");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
    }

    @Test
    public void test1109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1109");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 0);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, false);
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test1110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1110");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1111");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "hi!");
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
    public void test1112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1112");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1113");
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
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl17, "");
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
    public void test1114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1114");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("embeddable");
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl11, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl11, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "");
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl17);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=52 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test1115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1115");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1116");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1117");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl10, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1118");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1119");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "conParametro");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
    }

    @Test
    public void test1120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1120");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl8);
        xMLPersistenceMetaDataParser0.endClass("mapped-superclass");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test1121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1121");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1122");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1123");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1124");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1125");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "codice");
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
    public void test1126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1126");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1127");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl3, "");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        xMLPersistenceMetaDataParser0.setMode(10);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "GEN_ORD");
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; mappa{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test1128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1128");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.endClass("entity");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test1129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1129");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "hi!");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test1130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1130");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (byte) 1);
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
    public void test1131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1131");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl1, "mappa");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl14, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl14, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl18, "");
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean23 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl22);
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl22, (int) (byte) -1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Ordine{alias=GEN_ORD access=12 abstract=false embeddedOnly=false embeddable=false cache=true source=2 mode=1 index=0 pos=12:5 codice{index=-1 access=4 explicit=true type=6 member=Method cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(attributesImpl25);
    }

    @Test
    public void test1132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1132");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl1, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "");
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl14);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=relazione access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test1133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1133");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1134");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "relazione");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1135");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1136");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("id");
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        xMLPersistenceMetaDataParser0.setMode(2);
        xMLPersistenceMetaDataParser0.setMode((int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl14, "hi!");
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl16);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test1137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1137");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.Attributes attributes6 = null;
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", attributes6);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("pre-update");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1138");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1139");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl1, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "codice");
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
    public void test1140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1140");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1141");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1142");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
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
    public void test1143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1143");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("post-load");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1144");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "hi!");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test1145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1145");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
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
    public void test1146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1146");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1147");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1148");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (-1));
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl15);
    }

    @Test
    public void test1149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1149");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser3 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean6 = xMLPersistenceMetaDataParser3.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, true);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser3);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser3), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test1150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1150");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1151");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) 'a');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1152");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1153");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl13);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"GEN_ORD\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test1154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1154");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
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
    public void test1155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1155");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1156");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "relazione");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl9, (int) (byte) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(attributesImpl16);
    }

    @Test
    public void test1157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1157");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl13, true);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Ordine{alias=SupportoRandoop$Ordine access=12 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=0 index=-1 pos=0:0 codice{index=-1 access=4 explicit=true type=6 member=Method cascade=00000,00000,00000}}");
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
    public void test1158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1158");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, true);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, (int) '#');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(attributesImpl15);
    }

    @Test
    public void test1159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1159");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1160");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1161");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1162");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl5, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl11, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test1163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1163");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1164");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl5, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
    }

    @Test
    public void test1165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1165");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1166");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "conParametro");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1167");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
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
    public void test1168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1168");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean4 = xMLPersistenceMetaDataParser2.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "codice");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl13, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl13, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl17, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl19, true);
        boolean boolean22 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl21);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=10 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test1169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1169");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
    }

    @Test
    public void test1170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1170");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (short) 1);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test1171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1171");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode(4);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1172");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) '#');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1173");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1174");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("id");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test1175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1175");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1176");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1177");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test1178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1178");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) 'a');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1179");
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
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl26, "relazione");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=codice access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; null{sequence= plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Cliente pos=12:5}");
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
        org.junit.Assert.assertNotNull(attributesImpl30);
    }

    @Test
    public void test1180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1180");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        xMLPersistenceMetaDataParser0.endClass("");
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl13, true);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl13);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(attributesImpl18);
    }

    @Test
    public void test1181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1181");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", attributes2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "hi!");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl7);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("embeddable");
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
    public void test1182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1182");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl9);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("pre-update");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test1183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1183");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "relazione");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1184");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1185");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser4.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "");
        boolean boolean10 = xMLPersistenceMetaDataParser4.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "mappa");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl14, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl14, (int) (byte) 1);
        boolean boolean19 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl18);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl18, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl21, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertNotNull(attributesImpl23);
    }

    @Test
    public void test1186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1186");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.Attributes attributes5 = null;
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("entity", attributes5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
    }

    @Test
    public void test1187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1187");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1188");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1189");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("basic");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1190");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "conParametro");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl7);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("entity-listener");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=codice access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test1191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1191");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (short) 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1192");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1193");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
    }

    @Test
    public void test1194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1194");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test1195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1195");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, false);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl10, 10);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl10);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser15 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser15.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl18, (int) (short) 100);
        boolean boolean21 = xMLPersistenceMetaDataParser15.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl20, false);
        boolean boolean24 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl23);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser15);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser15), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test1196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1196");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.endClass("pre-persist");
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("basic");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1197");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        xMLPersistenceMetaDataParser0.endClass("");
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
    }

    @Test
    public void test1198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1198");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("post-load");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1199");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl4);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("basic");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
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
    public void test1200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1200");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1201");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1202");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1203");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl1, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl3, "GEN_ORD");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; GEN_ORD{sequence=null plugin=native initial=1 allocate=100 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1204");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, false);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        xMLPersistenceMetaDataParser0.endClass("transient");
        xMLPersistenceMetaDataParser0.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl12, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl12, false);
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl12);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test1205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1205");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("entity-listener");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Ordine pos=12:5}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1206");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1207");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1208");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("mapped-superclass");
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
    public void test1209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1209");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1210");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1211");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "conParametro");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl14, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl16, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl18, "mappa");
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl18);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test1212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1212");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1213");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) (short) 100);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "mappa");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl13);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test1214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1214");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) 'a');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1215");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1216");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1217");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl12, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean15 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl14);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"null\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
    }

    @Test
    public void test1218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1218");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1219");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes1 = null;
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl4);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean12 = xMLPersistenceMetaDataParser9.startClassElement("", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean15 = xMLPersistenceMetaDataParser9.startClassElement("", (org.xml.sax.Attributes) attributesImpl14);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl14, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl17, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl17, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl17, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl23, "mappa");
        boolean boolean26 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl25);
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl25, "descrizione");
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(attributesImpl28);
    }

    @Test
    public void test1220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1220");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1221");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl13, true);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl13);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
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
    public void test1222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1222");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl8);
        xMLPersistenceMetaDataParser0.endClass("entity");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl17, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl19, "relazione");
        boolean boolean22 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl21);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test1223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1223");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl9, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "conParametro");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl15);
            org.junit.Assert.fail("Expected exception of type org.apache.openjpa.util.UserException; message: Method \"conParametro\" with arguments of type: null not found in class \"org.apache.openjpa.persistence.SupportoRandoop$Cliente\".");
        } catch (org.apache.openjpa.util.UserException e) {
            // Expected exception.
        }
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
    }

    @Test
    public void test1224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1224");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl8);
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test1225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1225");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1226");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(1);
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
    public void test1227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1227");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "primaDiSalvare");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1228");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "hi!");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test1229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1229");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) -1);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode(1);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test1230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1230");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl8);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("post-load");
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
    public void test1231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1231");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) ' ');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1232");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (short) 1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1233");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode(10);
        xMLPersistenceMetaDataParser0.endClassElement("pre-update");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1234");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1235");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "GEN_ORD");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1236");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.endClass("hi!");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1237");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl1, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl3, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, true);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "hi!");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=mappa plugin=native initial=1 allocate=50 schema= catalog=GEN_ORD source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1238");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) ' ');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1239");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "annotato");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test1240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1240");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1241");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1242");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean4 = xMLPersistenceMetaDataParser2.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "codice");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl13, "");
        boolean boolean18 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl13);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl20, "relazione");
        boolean boolean23 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl20);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=10 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test1243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1243");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("");
        xMLPersistenceMetaDataParser0.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "");
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl14);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test1244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1244");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
    }

    @Test
    public void test1245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1245");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test1246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1246");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.endClass("pre-persist");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean9 = xMLPersistenceMetaDataParser6.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (-1));
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl16, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl18, "GEN_ORD");
        boolean boolean21 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl18);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser6);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser6), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test1247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1247");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser1 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean4 = xMLPersistenceMetaDataParser1.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl3, "descrizione");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("entity");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser1);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser1), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1248");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl6);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=2 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1249");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser7 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        boolean boolean11 = xMLPersistenceMetaDataParser7.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, true);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl8);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser7);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser7), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test1250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1250");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1251");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl3, false);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test1252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1252");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1253");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1254");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1255");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("basic");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl8);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1256");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 0);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl8);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser11 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser11.endClass("hi!");
        xMLPersistenceMetaDataParser11.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl17, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl17, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl21, "codice");
        boolean boolean24 = xMLPersistenceMetaDataParser11.startClass("id", (org.xml.sax.Attributes) attributesImpl21);
        boolean boolean25 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl21);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=descrizione access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser11);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser11), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test1257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1257");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1258");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "relazione");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("pre-persist");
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
    public void test1259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1259");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "GEN_ORD");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl10, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "GEN_ORD");
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl16);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=GEN_ORD source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test1260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1260");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl5, (int) ' ');
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl12, "descrizione");
        boolean boolean15 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl12);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("id");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; GEN_ORD{sequence=SEQ_ORD plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test1261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1261");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1262");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) ' ');
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl13, "descrizione");
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl13);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=relazione access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=2 mode=3 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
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
    public void test1263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1263");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1264");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1265");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1266");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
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
    public void test1267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1267");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1268");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl3, "hi!");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("mapped-superclass");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; relazione{sequence=hi! plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1269");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "codice");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (byte) 100);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test1270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1270");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1271");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1272");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1273");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1274");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(7);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl3, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "hi!");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, 100);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; hi!{sequence=null plugin=native initial=1 allocate=50 schema= catalog=GEN_ORD source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1275");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1276");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1277");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test1278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1278");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "annotato");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1279");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1280");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("entity");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1281");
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
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser9);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser9), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test1282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1282");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1283");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser7 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean10 = xMLPersistenceMetaDataParser7.startSystemElement("", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl9, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl12, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl16, "mappa");
        boolean boolean19 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl16);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl16, "conParametro");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser7);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser7), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(attributesImpl21);
    }

    @Test
    public void test1284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1284");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1285");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1286");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("entity", attributes2);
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
    public void test1287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1287");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1288");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1289");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (short) -1);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test1290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1290");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "hi!");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl11, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(attributesImpl14);
    }

    @Test
    public void test1291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1291");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1292");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1293");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1294");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "hi!");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl9);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=1 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test1295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1295");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (byte) 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1296");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1297");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1298");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes1 = null;
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "hi!");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl13, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl13, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl17, false);
        boolean boolean20 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl19);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test1299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1299");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1300");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1301");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl5, (int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl11, true);
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl13);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema=codice catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test1302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1302");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("pre-persist");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "GEN_ORD");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl13, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl13, true);
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl19);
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test1303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1303");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1304");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("id");
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        xMLPersistenceMetaDataParser0.setMode(2);
        xMLPersistenceMetaDataParser0.setMode(0);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1305");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.Attributes attributes5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", attributes5);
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
    public void test1306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1306");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) 'a');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1307");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, true);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "hi!");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=hi! source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test1308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1308");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1309");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        xMLPersistenceMetaDataParser0.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl11, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "GEN_ORD");
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test1310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1310");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1311");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "descrizione");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1312");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1313");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1314");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("basic");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1315");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl7, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "GEN_ORD");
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
    public void test1316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1316");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1317");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1318");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1319");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl7);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test1320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1320");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1321");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl3, true);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser8 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean11 = xMLPersistenceMetaDataParser8.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl13, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl15, true);
        boolean boolean18 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser8);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser8), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test1322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1322");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1323");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1324");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser6.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl9, (int) (short) 100);
        boolean boolean12 = xMLPersistenceMetaDataParser6.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl11);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl11, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl11, (int) 'a');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser6);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser6), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
    }

    @Test
    public void test1325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1325");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl12, false);
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl14);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser17 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser17.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl20, "");
        boolean boolean23 = xMLPersistenceMetaDataParser17.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl22);
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl22, "mappa");
        boolean boolean26 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl25);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Cliente{alias=SupportoRandoop$Cliente access=10 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=0 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=0 index=-1 pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser17);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser17), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
    }

    @Test
    public void test1326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1326");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl2);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("pre-persist");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1327");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1328");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", attributes2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl9, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "codice");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl11);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"null\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test1329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1329");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "descrizione");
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
    public void test1330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1330");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl12);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test1331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1331");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "codice");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "mappa");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test1332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1332");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 0);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.Attributes attributes11 = null;
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", attributes11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=descrizione access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test1333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1333");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(7);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl3, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "GEN_ORD");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("pre-persist");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; GEN_ORD{sequence=SEQ_ORD plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test1334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1334");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.Attributes attributes6 = null;
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl13, false);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl13);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test1335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1335");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl5, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
    }

    @Test
    public void test1336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1336");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test1337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1337");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1338");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1339");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1340");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl10, "hi!");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl12);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test1341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1341");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1342");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1343");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        xMLPersistenceMetaDataParser0.endClass("");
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
    public void test1344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1344");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "mappa");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Ordine{alias=SupportoRandoop$Ordine access=12 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=4 explicit=true type=6 member=Method cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test1345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1345");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1346");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.Attributes attributes6 = null;
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("", attributes6);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1347");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1348");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1349");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl9, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test1350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1350");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1351");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1352");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "conParametro");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl15, true);
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl15);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl15, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=1 pos=12:5 callback0=1}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(attributesImpl20);
    }

    @Test
    public void test1353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1353");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1354");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("entity");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl11, (int) 'a');
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test1355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1355");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        boolean boolean7 = xMLPersistenceMetaDataParser2.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl4);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("embeddable");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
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
    }

    @Test
    public void test1356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1356");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser2.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "GEN_ORD");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl13);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"GEN_ORD\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
        } catch (org.xml.sax.SAXException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
    }

    @Test
    public void test1357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1357");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1358");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "GEN_ORD");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "mappa");
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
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
    public void test1359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1359");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl1, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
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
    public void test1360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1360");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
    }

    @Test
    public void test1361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1361");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "relazione");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "codice");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl15, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl15, true);
        boolean boolean20 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test1362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1362");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1363");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.setMode(7);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "codice");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl12);
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test1364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1364");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("embeddable");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
    }

    @Test
    public void test1365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1365");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode(1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Ordine{alias=SupportoRandoop$Ordine access=12 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=4 explicit=true type=6 member=Method cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1366");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1367");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.Attributes attributes6 = null;
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", attributes6);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("embeddable");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1368");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "annotato");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1369");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1370");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        xMLPersistenceMetaDataParser0.setMode(7);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1371");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1372");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl10, "descrizione");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl10);
        xMLPersistenceMetaDataParser0.setMode(2);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test1373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1373");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1374");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1375");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1376");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser6.setMode((int) (byte) 0);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser10 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean13 = xMLPersistenceMetaDataParser10.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl12, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "hi!");
        boolean boolean18 = xMLPersistenceMetaDataParser6.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl17);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl17, "");
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl20);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser6);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser6), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser10);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser10), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test1377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1377");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "annotato");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl8);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test1378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1378");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startClassElement("", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean8 = xMLPersistenceMetaDataParser2.startClassElement("", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl10);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("entity-listener");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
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
    }

    @Test
    public void test1379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1379");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "codice");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl17, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl19, "hi!");
        boolean boolean22 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl19);
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl24, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl26, "");
        boolean boolean29 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl26);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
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
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertNotNull(attributesImpl26);
        org.junit.Assert.assertNotNull(attributesImpl28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test1380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1380");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, 1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1381");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "primaDiSalvare");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1382");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl3, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, true);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.Attributes attributes10 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("pre-persist", attributes10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.xml.sax.Attributes.getValue(String)\" because \"attrs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test1383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1383");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1384");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1385");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1386");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1387");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1388");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) -1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1389");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, true);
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
    public void test1390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1390");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 100);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test1391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1391");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1392");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "primaDiSalvare");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl8);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser15 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean18 = xMLPersistenceMetaDataParser15.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl17);
        boolean boolean19 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl17);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser15);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser15), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test1393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1393");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1394");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "GEN_ORD");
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
    public void test1395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1395");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test1396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1396");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.Attributes attributes3 = null;
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes3);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser6.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean10 = xMLPersistenceMetaDataParser6.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl13, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl15, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl17, (int) '4');
        boolean boolean20 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl19);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl19, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser6);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser6), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(attributesImpl22);
    }

    @Test
    public void test1397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1397");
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
    public void test1398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1398");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "primaDiSalvare");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1399");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl3, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, true);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test1400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1400");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, false);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl10);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test1401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1401");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "relazione");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test1402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1402");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1403");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser7 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean12 = xMLPersistenceMetaDataParser9.startClass("post-load", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "primaDiSalvare");
        boolean boolean15 = xMLPersistenceMetaDataParser7.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl11);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl11, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl18, (int) (short) -1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=codice access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser7);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser7), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser9);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser9), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
    }

    @Test
    public void test1404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1404");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes1 = null;
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl4);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean12 = xMLPersistenceMetaDataParser9.startClassElement("", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean15 = xMLPersistenceMetaDataParser9.startClassElement("", (org.xml.sax.Attributes) attributesImpl14);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl14, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl17, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl17, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl17, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl23, "mappa");
        boolean boolean26 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl25);
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl28, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl32 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl28, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl34 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl28, false);
        boolean boolean35 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl28);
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(attributesImpl28);
        org.junit.Assert.assertNotNull(attributesImpl30);
        org.junit.Assert.assertNotNull(attributesImpl32);
        org.junit.Assert.assertNotNull(attributesImpl34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test1405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1405");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1406");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1407");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1408");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1409");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1410");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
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
    public void test1411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1411");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl5, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl5, "GEN_ORD");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test1412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1412");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1413");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "codice");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl15, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl17, (int) '4');
        boolean boolean20 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl19);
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test1414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1414");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=relazione access=2 abstract=false embeddedOnly=false embeddable=false cache=true source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test1415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1415");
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
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl16, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl16, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl16, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl22, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl24, (int) (byte) -1);
        boolean boolean27 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl24);
        xMLPersistenceMetaDataParser0.endClass("mapped-superclass");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=0 mode=0 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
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
        org.junit.Assert.assertNotNull(attributesImpl22);
        org.junit.Assert.assertNotNull(attributesImpl24);
        org.junit.Assert.assertNotNull(attributesImpl26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test1416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1416");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test1417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1417");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClass("hi!");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test1418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1418");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1419");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "codice");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "hi!");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
    }

    @Test
    public void test1420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1420");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl12, "");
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
    public void test1421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1421");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1422");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl6);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, false);
        boolean boolean13 = xMLPersistenceMetaDataParser9.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, true);
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl17);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl17, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser9);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser9), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(attributesImpl20);
    }

    @Test
    public void test1423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1423");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "annotato");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl4);
            org.junit.Assert.fail("Expected exception of type org.xml.sax.SAXException; message: null [Location:Line: 12, C: 5]: The type of field \"null\" isn't supported by declared persistence strategy \"field\".  Please choose a different strategy.");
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
    public void test1424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1424");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) 100);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1425");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser11 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean13 = xMLPersistenceMetaDataParser11.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        boolean boolean14 = xMLPersistenceMetaDataParser9.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl12, (int) (short) 1);
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl12);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=1 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; Cliente{alias=codice access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ORD plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Cliente pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser9);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser9), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser11);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser11), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test1426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1426");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) '4');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1427");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl10, false);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl14, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl14, (int) (short) 0);
        boolean boolean19 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test1428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1428");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1429");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl9, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=codice access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
    }

    @Test
    public void test1430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1430");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser5 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser7 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean10 = xMLPersistenceMetaDataParser7.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl9, 10);
        boolean boolean17 = xMLPersistenceMetaDataParser5.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl16);
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl16);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        xMLPersistenceMetaDataParser0.endClass("pre-update");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=mappa access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser5);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser5), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser7);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser7), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test1431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1431");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes1 = null;
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator(attributes1);
        xMLPersistenceMetaDataParser0.endClass("");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1432");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1433");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test1434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1434");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl3, "");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1435");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1436");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.Attributes attributes2 = null;
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", attributes2);
        xMLPersistenceMetaDataParser0.endClass("");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser7 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser7.setMode((int) (short) 100);
        xMLPersistenceMetaDataParser7.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl13, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl17, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl17, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl21, "");
        boolean boolean24 = xMLPersistenceMetaDataParser7.startClass("post-load", (org.xml.sax.Attributes) attributesImpl23);
        boolean boolean25 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl23);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser7);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser7), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test1437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1437");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl3, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl3, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "codice");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl12, "hi!");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
    }

    @Test
    public void test1438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1438");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, true);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "");
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl12);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=4 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test1439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1439");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1440");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1441");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "GEN_ORD");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1442");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "relazione");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (short) -1);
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
    public void test1443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1443");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "codice");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl10);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser12 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl13, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl17, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl17, (int) ' ');
        boolean boolean22 = xMLPersistenceMetaDataParser12.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl17);
        boolean boolean23 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl17);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5}; GEN_ORD{sequence=SEQ_ORD plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Ascoltatore pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser12);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser12), "corrente=null; GEN_ORD{sequence=SEQ_ORD plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertNotNull(attributesImpl17);
        org.junit.Assert.assertNotNull(attributesImpl19);
        org.junit.Assert.assertNotNull(attributesImpl21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test1444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1444");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
    }

    @Test
    public void test1445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1445");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "descrizione");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=GEN_ORD access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1446");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.Attributes attributes6 = null;
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("", attributes6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl11, 1);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test1447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1447");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1448");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "GEN_ORD");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; relazione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}; GEN_ORD{sequence=SEQ_ORD plugin=native initial=1 allocate=50 schema= catalog=GEN_ORD source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test1449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1449");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
    }

    @Test
    public void test1450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1450");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1451");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl5);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, (int) (short) -1);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl11);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=-1 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test1452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1452");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl14, "relazione");
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl16);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl19, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl19, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl19, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl19, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl27, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl31 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl27, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl33 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl27, "descrizione");
        boolean boolean34 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl27);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=codice access=2 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ORD plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=Cliente pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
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
        org.junit.Assert.assertNotNull(attributesImpl31);
        org.junit.Assert.assertNotNull(attributesImpl33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test1453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1453");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1454");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1455");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) (short) -1);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
    }

    @Test
    public void test1456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1456");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (int) '4');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
    }

    @Test
    public void test1457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1457");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "");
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
    public void test1458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1458");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1459");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (byte) -1);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test1460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1460");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1461");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1462");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "GEN_ORD");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "hi!");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl13);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test1463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1463");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1464");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1465");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1466");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "hi!");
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
        org.junit.Assert.assertNotNull(attributesImpl16);
    }

    @Test
    public void test1467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1467");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1468");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1469");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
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
    public void test1470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1470");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) -1);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        // The following exception was thrown during execution in test generation
        try {
            xMLPersistenceMetaDataParser0.endClassElement("pre-update");
            org.junit.Assert.fail("Expected exception of type java.util.EmptyStackException; message: null");
        } catch (java.util.EmptyStackException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=1 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1471");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl12, "GEN_ORD");
        boolean boolean15 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test1472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1472");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "GEN_ORD");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl8);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1473");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, 0);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1474");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "conParametro");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl4);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser2);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser2), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=true embeddable=true cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test1475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1475");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1476");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1477");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl0, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "hi!");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1478");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "GEN_ORD");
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
    public void test1479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1479");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl10, "annotato");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1480");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode(4);
        xMLPersistenceMetaDataParser0.endClass("pre-persist");
        xMLPersistenceMetaDataParser0.endClass("id");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser7 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        boolean boolean11 = xMLPersistenceMetaDataParser7.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, true);
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl13);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser7);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser7), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test1481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1481");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1482");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl0, (int) (short) 100);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1483");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.Attributes attributes4 = null;
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", attributes4);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean9 = xMLPersistenceMetaDataParser6.startClass("post-load", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, true);
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl13);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}; descrizione{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser6);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser6), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=1 mode=7 index=-1 pos=0:0 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test1484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1484");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl1, "hi!");
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        xMLPersistenceMetaDataParser0.setMode((int) 'a');
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertNotNull(attributesImpl3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1485");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl5);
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
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1486");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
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
    public void test1487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1487");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
    }

    @Test
    public void test1488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1488");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1489");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "hi!");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl14, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl14, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl14, "GEN_ORD");
        boolean boolean21 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl23, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl25, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl29 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl25, "hi!");
        boolean boolean30 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl25);
        org.xml.sax.helpers.AttributesImpl attributesImpl32 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl34 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl32, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl36 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl34, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl38 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl36, false);
        boolean boolean39 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl38);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Cliente; Cliente{alias=SupportoRandoop$Cliente access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=0 mode=0 index=-1 pos=0:0 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser4);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser4), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(attributesImpl14);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertNotNull(attributesImpl20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(attributesImpl23);
        org.junit.Assert.assertNotNull(attributesImpl25);
        org.junit.Assert.assertNotNull(attributesImpl27);
        org.junit.Assert.assertNotNull(attributesImpl29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(attributesImpl32);
        org.junit.Assert.assertNotNull(attributesImpl34);
        org.junit.Assert.assertNotNull(attributesImpl36);
        org.junit.Assert.assertNotNull(attributesImpl38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
    }

    @Test
    public void test1490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1490");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl0, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1491");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
        org.junit.Assert.assertNotNull(attributesImpl10);
    }

    @Test
    public void test1492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1492");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl0, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 10);
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
    }

    @Test
    public void test1493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1493");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.Attributes attributes4 = null;
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", attributes4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl11, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "codice");
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl15);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; null{sequence=null plugin=native initial=1 allocate=50 schema= catalog=null source=2 scope=null pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertNotNull(attributesImpl11);
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertNotNull(attributesImpl15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test1494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1494");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "descrizione");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "");
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null");
        org.junit.Assert.assertNotNull(attributesImpl5);
        org.junit.Assert.assertNotNull(attributesImpl7);
        org.junit.Assert.assertNotNull(attributesImpl9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(attributesImpl12);
    }

    @Test
    public void test1495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1495");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl0, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "relazione");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1496");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(7);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) '#');
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=Ascoltatore; Ascoltatore{alias=SupportoRandoop$Ascoltatore access=1 abstract=false embeddedOnly=false embeddable=false cache=null source=2 mode=7 index=0 pos=12:5}");
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1497");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("embeddable");
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser11 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean14 = xMLPersistenceMetaDataParser11.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl13);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl13, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl16, "descrizione");
        boolean boolean19 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl18);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser0);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser0), "corrente=null; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(xMLPersistenceMetaDataParser11);
        org.junit.Assert.assertEquals(org.apache.openjpa.persistence.SupportoRandoop.stato(xMLPersistenceMetaDataParser11), "corrente=Ordine; Documento{alias=SupportoRandoop$Documento access=2 abstract=true embeddedOnly=true embeddable=false cache=null source=1 mode=7 index=-1 pos=0:0 callback0=1 numero{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000}}; Ordine{alias=OrdineAnn access=2 abstract=false embeddedOnly=false embeddable=false cache=false source=2 mode=7 index=0 pos=12:5 callback2=1 codice{index=-1 access=2 explicit=true type=6 member=Field cascade=00000,00000,00000} descrizione{index=-1 access=2 explicit=true type=9 member=Field cascade=00000,00000,00000}}; GEN_ORD{sequence=SEQ_ANN plugin=native initial=1 allocate=50 schema= catalog= source=1 scope=Ordine pos=0:0}");
        org.junit.Assert.assertNotNull(attributesImpl13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(attributesImpl16);
        org.junit.Assert.assertNotNull(attributesImpl18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test1498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1498");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "codice");
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
    }

    @Test
    public void test1499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1499");
        org.xml.sax.helpers.AttributesImpl attributesImpl0 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl0, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) 'a');
        org.junit.Assert.assertNotNull(attributesImpl0);
        org.junit.Assert.assertNotNull(attributesImpl2);
        org.junit.Assert.assertNotNull(attributesImpl4);
        org.junit.Assert.assertNotNull(attributesImpl6);
        org.junit.Assert.assertNotNull(attributesImpl8);
    }

    @Test
    public void test1500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC4RandoopSupportoTest2.test1500");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((-1));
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
}

