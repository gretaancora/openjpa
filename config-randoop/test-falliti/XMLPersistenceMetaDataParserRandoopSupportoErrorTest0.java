package org.apache.openjpa.persistence;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class XMLPersistenceMetaDataParserRandoopSupportoErrorTest0 {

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
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test001");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl2);
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test002");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test003");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test004");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startSystemElement("", (org.xml.sax.Attributes) attributesImpl4);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test005");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test006");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser2.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl7, (int) (short) 100);
        boolean boolean10 = xMLPersistenceMetaDataParser2.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean13 = xMLPersistenceMetaDataParser2.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl12);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test007");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test008");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test009");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test010");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl1, (int) (short) 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test011");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test012");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test013");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl10, (int) '4');
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test014");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test015");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl2);
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test016");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test017");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl10, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test018");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl2);
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test019");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test020");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test021");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test022");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test023");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl1, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) (short) 10);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test024");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test025");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test026");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test027");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test028");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        boolean boolean9 = xMLPersistenceMetaDataParser4.startClass("post-load", (org.xml.sax.Attributes) attributesImpl8);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test029");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl3, (int) (byte) 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test030");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test031");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test032");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test033");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startClassElement("", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "codice");
        boolean boolean12 = xMLPersistenceMetaDataParser2.startClassElement("", (org.xml.sax.Attributes) attributesImpl7);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test034");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl5, "");
        boolean boolean8 = xMLPersistenceMetaDataParser4.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test035");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl14, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl16, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl18, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl20, "annotato");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean23 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl20);
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test036");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "codice");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl12, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test037");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test038");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl1, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test039");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl1, "conParametro");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test040");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test041");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl1, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl1, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test042");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test043");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl11, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test044");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test045");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "GEN_ORD");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl5);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean12 = xMLPersistenceMetaDataParser9.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl14, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test046");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test047");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "GEN_ORD");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl5);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser9.setMode((int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl13, (int) (short) -1);
        boolean boolean16 = xMLPersistenceMetaDataParser9.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl13);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test048");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test049");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser1 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        boolean boolean5 = xMLPersistenceMetaDataParser1.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl2);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl2);
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test050");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(100);
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test051");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test052");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean8 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test053");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl3, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) (short) 10);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test054");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test055");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "codice");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl12, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test056");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl2);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test057");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test058");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "hi!");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl6);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser9.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl13, false);
        boolean boolean16 = xMLPersistenceMetaDataParser9.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl15);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser17 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean20 = xMLPersistenceMetaDataParser17.startClass("post-load", (org.xml.sax.Attributes) attributesImpl19);
        boolean boolean21 = xMLPersistenceMetaDataParser9.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl19);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean22 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl19);
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test059");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test060");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test061");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test062");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl3, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl3, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl3, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test063");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) '4');
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test064");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl5, 1);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean18 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl17);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test065");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, (int) '4');
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl15, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl19);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test066");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser5 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean8 = xMLPersistenceMetaDataParser5.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl7);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test067");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startClass("post-load", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test068");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl1, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl1, 1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test069");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (short) 0);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl9, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test070");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl11, (int) (byte) 1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test071");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test072");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) 'a');
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test073");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        xMLPersistenceMetaDataParser0.endClass("entity");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl12, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl12, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test074");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl5, 1);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl13, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl15, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl17, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl17);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test075");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test076");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl10, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl14, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl16);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test077");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) 'a');
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test078");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "GEN_ORD");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test079");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, 10);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl10);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser15 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean18 = xMLPersistenceMetaDataParser15.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl17);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean21 = xMLPersistenceMetaDataParser15.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl20, "hi!");
        boolean boolean24 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl26, "codice");
        boolean boolean29 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl28);
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl32 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl30, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl34 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl30, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl36 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl34, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean37 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl36);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test080");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test081");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser3 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean6 = xMLPersistenceMetaDataParser3.startClassElement("", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "annotato");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test082");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(100);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser6.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean10 = xMLPersistenceMetaDataParser6.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test083");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test084");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl5, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test085");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test086");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, true);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test087");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test088");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test089");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test090");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test091");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl17, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl17, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl21, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean24 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl21);
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test092");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser5 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean8 = xMLPersistenceMetaDataParser5.startClassElement("", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test093");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test094");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl3, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test095");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test096");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, false);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, (int) (byte) 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test097");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, 0);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test098");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test099");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        xMLPersistenceMetaDataParser0.setMode((int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test100");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "annotato");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test101");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        xMLPersistenceMetaDataParser0.setMode((int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl7, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl7, (int) 'a');
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test102");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl14, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl14, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean19 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl18);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test103");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test104");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl3, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test105");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser1 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean4 = xMLPersistenceMetaDataParser1.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl3, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl3, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl10, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test106");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test107");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("embeddable");
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl11, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl11, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test108");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, true);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl11, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl11, (int) (short) 10);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean18 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test109");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, 10);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl10);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser15 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean18 = xMLPersistenceMetaDataParser15.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl17);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean21 = xMLPersistenceMetaDataParser15.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl20, "hi!");
        boolean boolean24 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl20);
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean27 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl26);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser28 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser28.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl32 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl34 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl32, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl36 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl32, "hi!");
        boolean boolean37 = xMLPersistenceMetaDataParser28.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl36);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean38 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl36);
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test110");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (short) 0);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode(7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl12, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl12, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl16);
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test111");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl7, (int) (short) -1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test112");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        xMLPersistenceMetaDataParser0.endClass("entity");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser11 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl12, false);
        boolean boolean15 = xMLPersistenceMetaDataParser11.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
        xMLPersistenceMetaDataParser11.setMode((int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl18, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl20, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl22, "");
        boolean boolean25 = xMLPersistenceMetaDataParser11.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl22);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean26 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl22);
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test113");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "GEN_ORD");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl6);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean12 = xMLPersistenceMetaDataParser9.startClassElement("", (org.xml.sax.Attributes) attributesImpl11);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test114");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        xMLPersistenceMetaDataParser0.setMode(10);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser5 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        boolean boolean9 = xMLPersistenceMetaDataParser5.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "relazione");
        boolean boolean13 = xMLPersistenceMetaDataParser5.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl15, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "GEN_ORD");
        boolean boolean20 = xMLPersistenceMetaDataParser5.startClassElement("", (org.xml.sax.Attributes) attributesImpl19);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean21 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl19);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test115");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode(7);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test116");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, false);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl13, 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean18 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl17);
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test117");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test118");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "hi!");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "annotato");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl11);
        xMLPersistenceMetaDataParser0.endClass("mapped-superclass");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl18, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl20, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl22, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl24, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl26, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean29 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl28);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test119");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test120");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test121");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test122");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(100);
        xMLPersistenceMetaDataParser0.setMode((int) ' ');
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserRandoopSupportoErrorTest0.test123");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl11, (int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl11, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl15);
    }
}

