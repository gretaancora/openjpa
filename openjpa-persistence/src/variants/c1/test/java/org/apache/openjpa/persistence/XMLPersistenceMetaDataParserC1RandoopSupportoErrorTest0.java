package org.apache.openjpa.persistence;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0 {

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
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test001");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test002");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test003");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, false);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test004");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl2);
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test005");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test006");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, false);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl10, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl12, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test007");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean8 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test008");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test009");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl6);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl10, (int) (short) 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test010");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test011");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl12, (int) (byte) 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test012");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "GEN_ORD");
        boolean boolean13 = xMLPersistenceMetaDataParser2.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl10);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test013");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test014");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "hi!");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl11, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test015");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test016");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl3, false);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl10, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl16);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test017");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test018");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean8 = xMLPersistenceMetaDataParser6.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test019");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean4 = xMLPersistenceMetaDataParser2.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        boolean boolean9 = xMLPersistenceMetaDataParser2.startSystemElement("", (org.xml.sax.Attributes) attributesImpl8);
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl8);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser12 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean14 = xMLPersistenceMetaDataParser12.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl13);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean17 = xMLPersistenceMetaDataParser12.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl16);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl16);
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test020");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean4 = xMLPersistenceMetaDataParser2.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl3);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test021");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test022");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test023");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test024");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test025");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test026");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser5 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean7 = xMLPersistenceMetaDataParser5.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean10 = xMLPersistenceMetaDataParser5.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test027");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, 10);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test028");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl1, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test029");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test030");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean11 = xMLPersistenceMetaDataParser9.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, (int) (byte) 10);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test031");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test032");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test033");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startClassElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, false);
        boolean boolean12 = xMLPersistenceMetaDataParser4.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl13, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl13, "annotato");
        boolean boolean18 = xMLPersistenceMetaDataParser4.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl13);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean19 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test034");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test035");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, true);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (-1));
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test036");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test037");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test038");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test039");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "codice");
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test040");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl11, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl13, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl13, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl17, 10);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl17);
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test041");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test042");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test043");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test044");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test045");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, true);
        boolean boolean10 = xMLPersistenceMetaDataParser6.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test046");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test047");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "mappa");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test048");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, false);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "annotato");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl16, (int) (short) 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean19 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl18);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test049");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean6 = xMLPersistenceMetaDataParser4.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        xMLPersistenceMetaDataParser4.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl10, "hi!");
        boolean boolean13 = xMLPersistenceMetaDataParser4.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl10);
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl16, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl18, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl18, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl22, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl24, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl24, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl28, (int) ' ');
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean31 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl30);
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test050");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test051");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test052");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test053");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl7, (int) (short) 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test054");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl8);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl13, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl13, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl13, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl19);
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test055");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "GEN_ORD");
        boolean boolean8 = xMLPersistenceMetaDataParser4.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test056");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl11, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl11, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl11, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl17);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test057");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "GEN_ORD");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl13, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test058");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, (int) (short) 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test059");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl1, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser8 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean10 = xMLPersistenceMetaDataParser8.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean12 = xMLPersistenceMetaDataParser8.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl11);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl15, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl15, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl19);
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test060");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl5, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test061");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test062");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "conParametro");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test063");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "mappa");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test064");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test065");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) ' ');
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl2);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test066");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test067");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl3, "codice");
        boolean boolean6 = xMLPersistenceMetaDataParser2.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl3, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test068");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        xMLPersistenceMetaDataParser0.setMode((int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test069");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl3, (-1));
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl16);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test070");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl5, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test071");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean6 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test072");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl2);
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test073");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        xMLPersistenceMetaDataParser0.setMode(7);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test074");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl11, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test075");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        xMLPersistenceMetaDataParser0.setMode(1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test076");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "hi!");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl11, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl15, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl19);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test077");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) (byte) 100);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl15, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl15, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl19);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test078");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test079");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl3, "GEN_ORD");
        boolean boolean6 = xMLPersistenceMetaDataParser2.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test080");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, false);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl5);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl12, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl14, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test081");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test082");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test083");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test084");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) '#');
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test085");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test086");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser1 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser1.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl2);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, 1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test087");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test088");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl8);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "GEN_ORD");
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl13);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl18, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl18, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl18, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean25 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl24);
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test089");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "relazione");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl11, "mappa");
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl18, "annotato");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl20);
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test090");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "codice");
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl11, (-1));
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test091");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl7, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl7, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl11, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl13, (int) ' ');
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl15);
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test092");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "conParametro");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser8 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "codice");
        boolean boolean12 = xMLPersistenceMetaDataParser8.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, (-1));
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test093");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "hi!");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode(0);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser11 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean14 = xMLPersistenceMetaDataParser11.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl13);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("mapped-superclass", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test094");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test095");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (byte) 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test096");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (short) 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test097");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test098");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(2);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl3, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl3, "GEN_ORD");
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl10, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl10, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test099");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "codice");
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test100");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl3, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl3, (int) '#');
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "");
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl11);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser16 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean18 = xMLPersistenceMetaDataParser16.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl17);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl17, (int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl20, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl22, "primaDiSalvare");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean25 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl24);
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test101");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "codice");
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test102");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl1, "GEN_ORD");
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl13, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl13, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test103");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "conParametro");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (short) -1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test104");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test105");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (byte) 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test106");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test107");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test108");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "mappa");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl13, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl15, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl17, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl17, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean22 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl21);
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test109");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean8 = xMLPersistenceMetaDataParser6.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean11 = xMLPersistenceMetaDataParser6.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl10);
        xMLPersistenceMetaDataParser6.setMode((int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl14, true);
        boolean boolean17 = xMLPersistenceMetaDataParser6.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test110");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test111");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl3, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) (byte) 100);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl10, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl12, "annotato");
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl17, (int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl19, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl19, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl23, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean26 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl23);
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test112");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (short) 1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test113");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        xMLPersistenceMetaDataParser0.setMode(10);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl5, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser11 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl12, false);
        boolean boolean15 = xMLPersistenceMetaDataParser11.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl12, "mappa");
        boolean boolean18 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl20, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl22, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl22, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl22, (int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl22, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean31 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl22);
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test114");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (short) 10);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test115");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl1, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, false);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl12, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl14, (int) '4');
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean17 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl16);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test116");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "");
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl15, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl15);
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test117");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test118");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean6 = xMLPersistenceMetaDataParser4.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test119");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startClassElement("", (org.xml.sax.Attributes) attributesImpl6);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser9.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl12, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl12, false);
        boolean boolean17 = xMLPersistenceMetaDataParser9.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl12, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl12, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl21, "hi!");
        boolean boolean24 = xMLPersistenceMetaDataParser4.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl23);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean25 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl23);
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test120");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test121");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "annotato");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test122");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl3, "conParametro");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser8 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "conParametro");
        boolean boolean14 = xMLPersistenceMetaDataParser8.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl11);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test123");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "GEN_ORD");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl11, false);
        boolean boolean14 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl16, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl16, 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl20);
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test124");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test125");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "annotato");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test126");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser4.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean9 = xMLPersistenceMetaDataParser4.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test127");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "");
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl12, 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test128");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test129");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl11, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl11, 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl11, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl17, (int) (short) 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl17);
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test130");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl8, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test131");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test132");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test133");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl7, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test134");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser4.setMode((int) (short) 10);
        xMLPersistenceMetaDataParser4.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl12, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl12, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl12, "");
        boolean boolean19 = xMLPersistenceMetaDataParser4.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl12);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test135");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) ' ');
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser7 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean9 = xMLPersistenceMetaDataParser7.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl11, true);
        boolean boolean14 = xMLPersistenceMetaDataParser7.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl13);
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl16, false);
        boolean boolean19 = xMLPersistenceMetaDataParser7.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl18);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl18);
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test136");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test137");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode(0);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser7 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean10 = xMLPersistenceMetaDataParser7.startClassElement("", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl12, false);
        boolean boolean15 = xMLPersistenceMetaDataParser7.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl12, (int) (short) 1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl17);
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test138");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "annotato");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test139");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (short) -1);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl9, 1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl15);
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test140");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl11, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test141");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test142");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl1, "");
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl12, "mappa");
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl14);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl17, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl17, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean22 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl21);
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test143");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "relazione");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl9, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl9, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl9, 10);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test144");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "mappa");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl9, (int) (byte) -1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl15);
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test145");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test146");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        xMLPersistenceMetaDataParser0.setMode(1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser6.setMode((int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl11, false);
        boolean boolean14 = xMLPersistenceMetaDataParser6.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl11);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test147");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl11, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "annotato");
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl15);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl18, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl18, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean23 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl22);
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test148");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl13, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl13, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test149");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl13, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl15, (int) (short) -1);
        boolean boolean18 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl15);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl20, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl22, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl24, (int) (byte) 1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean27 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl26);
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test150");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "hi!");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl7, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl7, (int) (byte) 10);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl19);
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test151");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        xMLPersistenceMetaDataParser0.setMode(2);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test152");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test153");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, true);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl8);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser13 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser13.setMode((int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl16, (int) (byte) 100);
        boolean boolean19 = xMLPersistenceMetaDataParser13.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl16);
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl16);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser22 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl23, false);
        boolean boolean26 = xMLPersistenceMetaDataParser22.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl23);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean27 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl23);
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test154");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test155");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startSystemElement("basic", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test156");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) ' ');
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean8 = xMLPersistenceMetaDataParser6.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "mappa");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl13, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl15, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl17, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl17, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean22 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl21);
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test157");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) (short) 0);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl11, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl11, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl15);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test158");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (short) 10);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test159");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (byte) 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test160");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, true);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test161");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl1, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl1, "mappa");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser8 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl10, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, 1);
        boolean boolean15 = xMLPersistenceMetaDataParser8.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl14);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClass("basic", (org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test162");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test163");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl3, true);
        boolean boolean6 = xMLPersistenceMetaDataParser2.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl5, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test164");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.setMode((int) ' ');
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl7, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test165");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode(7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl10, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl10, false);
        boolean boolean15 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl17, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl19, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl21, (int) (byte) 10);
        boolean boolean24 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl21);
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl26, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl26, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean31 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl26);
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test166");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test167");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "mappa");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser11 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean13 = xMLPersistenceMetaDataParser11.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean15 = xMLPersistenceMetaDataParser11.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("entity-listener", (org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test168");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test169");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        xMLPersistenceMetaDataParser0.setMode((int) 'a');
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "primaDiSalvare");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, true);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl13, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl15, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl15, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl15, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean22 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl21);
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test170");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl3, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) (byte) 100);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl10, (int) (byte) 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test171");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode(1);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl13, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl13, 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl19);
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test172");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser1 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean4 = xMLPersistenceMetaDataParser1.startClassElement("", (org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, false);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl11, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl13, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test173");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl2, "mappa");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl6);
        xMLPersistenceMetaDataParser0.setMode(10);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser11 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "GEN_ORD");
        boolean boolean15 = xMLPersistenceMetaDataParser11.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl14);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl14, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl14, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl19);
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test174");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl10, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test175");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        xMLPersistenceMetaDataParser0.setMode(2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, true);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test176");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(2);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl8, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test177");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test178");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (byte) 10);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test179");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "descrizione");
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("hi!", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl13, false);
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("transient", (org.xml.sax.Attributes) attributesImpl15);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl18, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl20, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl20, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl20, (int) (short) 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean27 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl26);
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test180");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl8, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test181");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl9, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl11, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test182");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test183");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test184");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("entity", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser9 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean12 = xMLPersistenceMetaDataParser9.startClassElement("", (org.xml.sax.Attributes) attributesImpl11);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test185");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl4, "mappa");
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClass("id", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test186");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl6, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test187");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(100);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.documento();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl4, (int) (short) -1);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser11 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser11.setMode((int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl14, "conParametro");
        boolean boolean17 = xMLPersistenceMetaDataParser11.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl16);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl16, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl19);
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test188");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test189");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl3, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl7, "hi!");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test190");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl2, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test191");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test192");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("pre-persist", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test193");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl3, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl3, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl12, "relazione");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl12, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl16, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl16, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClass("transient", (org.xml.sax.Attributes) attributesImpl20);
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test194");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl6, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl10, false);
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("hi!", (org.xml.sax.Attributes) attributesImpl10);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl15, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClass("hi!", (org.xml.sax.Attributes) attributesImpl15);
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test195");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) '4');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) (short) 0);
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl13, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClassElement("entity-listener", (org.xml.sax.Attributes) attributesImpl15);
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC1RandoopSupportoErrorTest0.test196");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (int) (short) -1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl10);
    }
}

