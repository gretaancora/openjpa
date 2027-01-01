package org.apache.openjpa.persistence;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0 {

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
    public void test01() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test01");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl2);
    }

    @Test
    public void test02() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test02");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test03() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test03");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (short) 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test04() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test04");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test05() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test05");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl2, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test06() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test06");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startClassElement("", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        boolean boolean8 = xMLPersistenceMetaDataParser2.startClassElement("", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl10, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test07() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test07");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test08() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test08");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test09() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test09");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl5, (int) (byte) -1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test10() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test10");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test11() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test11");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl5, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean8 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl5);
    }

    @Test
    public void test12() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test12");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser5 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, false);
        boolean boolean10 = xMLPersistenceMetaDataParser5.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl12, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl12, false);
        boolean boolean17 = xMLPersistenceMetaDataParser5.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl16);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean18 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl16);
    }

    @Test
    public void test13() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test13");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "conParametro");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test14() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test14");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClassElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl7, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl7, false);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSystemElement("entity", (org.xml.sax.Attributes) attributesImpl11);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl14, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl16, (int) (short) 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean19 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl18);
    }

    @Test
    public void test15() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test15");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test16() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test16");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl7, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, false);
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl14, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl16, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl16, 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl16);
    }

    @Test
    public void test17() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test17");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl5, (int) (short) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test18() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test18");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (short) 1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test19() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test19");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test20() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test20");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl2, "conParametro");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "conParametro");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl9);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl12, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test21() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test21");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, false);
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test22() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test22");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test23() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test23");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl6, (-1));
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test24() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test24");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test25() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test25");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode(7);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "conParametro");
        boolean boolean9 = xMLPersistenceMetaDataParser4.startClass("post-load", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl11, "conParametro");
        boolean boolean14 = xMLPersistenceMetaDataParser4.startSystemElement("", (org.xml.sax.Attributes) attributesImpl13);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test26() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test26");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test27() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test27");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test28() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test28");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl4, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test29() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test29");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test30() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test30");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.endClass("hi!");
        xMLPersistenceMetaDataParser0.setMode((int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl5, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "hi!");
        boolean boolean12 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser14 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean17 = xMLPersistenceMetaDataParser14.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl16);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl16, "descrizione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl16);
    }

    @Test
    public void test31() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test31");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(7);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl6, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "relazione");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test32() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test32");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl3, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, true);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser10 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean13 = xMLPersistenceMetaDataParser10.startSystemElement("", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl12, (int) (byte) 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test33() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test33");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean2 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClass("pre-update", (org.xml.sax.Attributes) attributesImpl6);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl9, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl9, (int) (short) 0);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl15);
    }

    @Test
    public void test34() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test34");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl5, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test35() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test35");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl5, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean8 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test36() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test36");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean5 = xMLPersistenceMetaDataParser2.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl9, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean12 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl11);
    }

    @Test
    public void test37() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test37");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(4);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "annotato");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl6, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test38() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test38");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode(0);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser4.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean8 = xMLPersistenceMetaDataParser4.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl10, "codice");
        boolean boolean13 = xMLPersistenceMetaDataParser4.startSystemElement("", (org.xml.sax.Attributes) attributesImpl12);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test39() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test39");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl10, "codice");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test40() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test40");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl2, (int) (byte) -1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl6, false);
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl15, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl15, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl15);
    }

    @Test
    public void test41() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test41");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl4);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl7, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl7);
    }

    @Test
    public void test42() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test42");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        xMLPersistenceMetaDataParser0.setMode((int) '#');
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl3, true);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl3);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl10, "annotato");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl12);
    }

    @Test
    public void test43() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test43");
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
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClassElement("id", (org.xml.sax.Attributes) attributesImpl20);
    }

    @Test
    public void test44() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test44");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl1, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl5, (int) ' ');
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser14 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser14.endClass("hi!");
        xMLPersistenceMetaDataParser14.endClass("");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl20, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl20, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl24, "codice");
        boolean boolean27 = xMLPersistenceMetaDataParser14.startClass("id", (org.xml.sax.Attributes) attributesImpl24);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean28 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl24);
    }

    @Test
    public void test45() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test45");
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
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean17 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl16);
    }

    @Test
    public void test46() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test46");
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
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl20, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl20, true);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean25 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl20);
    }

    @Test
    public void test47() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test47");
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
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean20 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl17);
    }

    @Test
    public void test48() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test48");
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
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser20 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean23 = xMLPersistenceMetaDataParser20.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl22);
        org.xml.sax.helpers.AttributesImpl attributesImpl25 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl22, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl27 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl25, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean28 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl25);
    }

    @Test
    public void test49() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test49");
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
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean23 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl22);
    }

    @Test
    public void test50() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test50");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl3, (int) (short) 100);
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl5);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl10, (int) (byte) 10);
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl12, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl12, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl12, "hi!");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean19 = xMLPersistenceMetaDataParser0.startClassElement("pre-update", (org.xml.sax.Attributes) attributesImpl18);
    }

    @Test
    public void test51() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test51");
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
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean22 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl19);
    }

    @Test
    public void test52() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test52");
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
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl17, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl21 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl17, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl23 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl21, (int) (byte) -1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean24 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl23);
    }

    @Test
    public void test53() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test53");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl2, false);
        boolean boolean5 = xMLPersistenceMetaDataParser0.startSystemElement("id", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl7, "annotato");
        boolean boolean10 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl7);
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl12, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl16 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl12, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl18 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl16, "descrizione");
        org.xml.sax.helpers.AttributesImpl attributesImpl20 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl18, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl18, (int) (byte) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl18, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean25 = xMLPersistenceMetaDataParser0.startSystemElement("pre-update", (org.xml.sax.Attributes) attributesImpl24);
    }

    @Test
    public void test54() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test54");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl6, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("post-load", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test55() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test55");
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
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean21 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl18);
    }

    @Test
    public void test56() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test56");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl2, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl8, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test57() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test57");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserQuery();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.campoDescrizione();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("post-load", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("post-load");
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl7, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl9, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl11, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test58() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test58");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 1);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl8, "codice");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl8, "conParametro");
        org.xml.sax.helpers.AttributesImpl attributesImpl14 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl12, (int) (short) -1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean15 = xMLPersistenceMetaDataParser0.startClassElement("transient", (org.xml.sax.Attributes) attributesImpl14);
    }

    @Test
    public void test59() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test59");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl1, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl1, "hi!");
        boolean boolean6 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl8, false);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test60() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test60");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser2 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "mappa");
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl4, "codice");
        boolean boolean9 = xMLPersistenceMetaDataParser2.startSystemElement("mapped-superclass", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, (int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.nome(attributesImpl8, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test61() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test61");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parser();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ascoltatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl2, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl4, (int) (short) -1);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean7 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl6);
    }

    @Test
    public void test62() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test62");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser0.setMode((int) (byte) 0);
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cacheable(attributesImpl4, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl4, "annotato");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean9 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl4);
    }

    @Test
    public void test63() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test63");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startSystemElement("", (org.xml.sax.Attributes) attributesImpl2);
        org.xml.sax.helpers.AttributesImpl attributesImpl5 = org.apache.openjpa.persistence.SupportoRandoop.generatore();
        org.xml.sax.helpers.AttributesImpl attributesImpl7 = org.apache.openjpa.persistence.SupportoRandoop.accesso(attributesImpl5, true);
        org.xml.sax.helpers.AttributesImpl attributesImpl9 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl5, "GEN_ORD");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean10 = xMLPersistenceMetaDataParser0.startSystemElement("post-load", (org.xml.sax.Attributes) attributesImpl9);
    }

    @Test
    public void test64() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test64");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl1 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl3 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl1, "hi!");
        boolean boolean4 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl1);
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl6, "hi!");
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl10, (int) 'a');
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean13 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl10);
    }

    @Test
    public void test65() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test65");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl4 = org.apache.openjpa.persistence.SupportoRandoop.schema(attributesImpl2, "mappa");
        boolean boolean5 = xMLPersistenceMetaDataParser0.startClass("entity", (org.xml.sax.Attributes) attributesImpl4);
        xMLPersistenceMetaDataParser0.setMode((int) (short) 100);
        xMLPersistenceMetaDataParser0.endClass("entity");
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.campoRelazione();
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl11, (int) ' ');
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean14 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl13);
    }

    @Test
    public void test66() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test66");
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
        org.xml.sax.helpers.AttributesImpl attributesImpl24 = org.apache.openjpa.persistence.SupportoRandoop.campoMappa();
        org.xml.sax.helpers.AttributesImpl attributesImpl26 = org.apache.openjpa.persistence.SupportoRandoop.Callback.metodo(attributesImpl24, "");
        org.xml.sax.helpers.AttributesImpl attributesImpl28 = org.apache.openjpa.persistence.SupportoRandoop.metadataComplete(attributesImpl24, false);
        org.xml.sax.helpers.AttributesImpl attributesImpl30 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl28, (int) (short) 100);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean31 = xMLPersistenceMetaDataParser0.startClassElement("pre-persist", (org.xml.sax.Attributes) attributesImpl28);
    }

    @Test
    public void test67() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test67");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode(0);
        xMLPersistenceMetaDataParser0.setMode((int) (short) -1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser6 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean9 = xMLPersistenceMetaDataParser6.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl8);
        org.xml.sax.helpers.AttributesImpl attributesImpl11 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, 100);
        org.xml.sax.helpers.AttributesImpl attributesImpl13 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl8, (-1));
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.initialValue(attributesImpl8, 10);
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startSystemElement("pre-persist", (org.xml.sax.Attributes) attributesImpl8);
    }

    @Test
    public void test68() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test68");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl2 = org.apache.openjpa.persistence.SupportoRandoop.ordine();
        boolean boolean3 = xMLPersistenceMetaDataParser0.startClass("entity-listener", (org.xml.sax.Attributes) attributesImpl2);
        xMLPersistenceMetaDataParser0.endClass("embeddable");
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.cliente();
        org.xml.sax.helpers.AttributesImpl attributesImpl8 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "GEN_ORD");
        org.xml.sax.helpers.AttributesImpl attributesImpl10 = org.apache.openjpa.persistence.SupportoRandoop.catalog(attributesImpl6, "codice");
        boolean boolean11 = xMLPersistenceMetaDataParser0.startSequenceGenerator((org.xml.sax.Attributes) attributesImpl10);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser13 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        xMLPersistenceMetaDataParser13.setMode(7);
        org.xml.sax.helpers.AttributesImpl attributesImpl17 = org.apache.openjpa.persistence.SupportoRandoop.callbackAnnotato();
        org.xml.sax.helpers.AttributesImpl attributesImpl19 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl17, (int) '#');
        boolean boolean20 = xMLPersistenceMetaDataParser13.startClass("", (org.xml.sax.Attributes) attributesImpl19);
        org.xml.sax.helpers.AttributesImpl attributesImpl22 = org.apache.openjpa.persistence.SupportoRandoop.sequenza(attributesImpl19, "");
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean23 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl19);
    }

    @Test
    public void test69() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "XMLPersistenceMetaDataParserC2RandoopSupportoErrorTest0.test69");
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser0 = org.apache.openjpa.persistence.SupportoRandoop.parserMapping();
        xMLPersistenceMetaDataParser0.setMode((int) (short) 1);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser4 = org.apache.openjpa.persistence.SupportoRandoop.parserMetadati();
        org.xml.sax.helpers.AttributesImpl attributesImpl6 = org.apache.openjpa.persistence.SupportoRandoop.campoCodice();
        boolean boolean7 = xMLPersistenceMetaDataParser4.startSystemElement("embeddable", (org.xml.sax.Attributes) attributesImpl6);
        boolean boolean8 = xMLPersistenceMetaDataParser0.startClass("", (org.xml.sax.Attributes) attributesImpl6);
        org.apache.openjpa.persistence.XMLPersistenceMetaDataParser xMLPersistenceMetaDataParser10 = org.apache.openjpa.persistence.SupportoRandoop.parserConLog();
        org.xml.sax.helpers.AttributesImpl attributesImpl12 = org.apache.openjpa.persistence.SupportoRandoop.callback();
        boolean boolean13 = xMLPersistenceMetaDataParser10.startClass("embeddable", (org.xml.sax.Attributes) attributesImpl12);
        org.xml.sax.helpers.AttributesImpl attributesImpl15 = org.apache.openjpa.persistence.SupportoRandoop.allocationSize(attributesImpl12, (int) 'a');
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        boolean boolean16 = xMLPersistenceMetaDataParser0.startClassElement("basic", (org.xml.sax.Attributes) attributesImpl12);
    }
}

