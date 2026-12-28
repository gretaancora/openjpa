package org.apache.openjpa.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.apache.openjpa.conf.OpenJPAConfiguration;
import org.apache.openjpa.event.LifecycleCallbacks;
import org.apache.openjpa.event.LifecycleEvent;
import org.apache.openjpa.event.MethodLifecycleCallbacks;
import org.apache.openjpa.lib.log.Log;
import org.apache.openjpa.lib.meta.SourceTracker;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
import org.apache.openjpa.meta.LifecycleMetaData;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.meta.SequenceMetaData;
import org.junit.jupiter.api.Test;
import org.xml.sax.Attributes;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

class XMLPersistenceMetaDataParserLlmF2Test {

    public static class SampleEntity {
        public Long id;
        public String description;
        public int version;

        public SampleEntity() {
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public void beforePersist() {
        }

        public void afterLoad() {
        }
    }

    private static class Fixture {
        final OpenJPAConfiguration conf =
                mock(OpenJPAConfiguration.class, RETURNS_DEEP_STUBS);

        final MetaDataRepository repository =
                mock(MetaDataRepository.class, RETURNS_DEEP_STUBS);

        final Log log = mock(Log.class);

        final XMLPersistenceMetaDataParser parser;

        Fixture() {
            when(conf.getLog(OpenJPAConfiguration.LOG_METADATA))
                    .thenReturn(log);

            when(repository.getConfiguration()).thenReturn(conf);

            // A new entity must not resolve to an automatically
            // generated deep-stub ClassMetaData.
            when(repository.getCachedMetaData(SampleEntity.class))
                    .thenReturn(null);

            parser = new XMLPersistenceMetaDataParser(conf);
            parser.setRepository(repository);
            parser.setDocumentLocator(mock(Locator.class));
        }
    }

    private static Attributes attributes(String... pairs) {
        Attributes attrs = mock(Attributes.class);

        for (int i = 0; i < pairs.length; i += 2) {
            when(attrs.getValue(pairs[i])).thenReturn(pairs[i + 1]);
        }

        return attrs;
    }

    private static Attributes classAttributes(String... extra) {
        String[] pairs = new String[extra.length + 4];

        pairs[0] = "class";
        pairs[1] = SampleEntity.class.getName();
        pairs[2] = "metadata-complete";
        pairs[3] = "true";

        System.arraycopy(extra, 0, pairs, 4, extra.length);

        return attributes(pairs);
    }

    private static ClassMetaData prepareClass(Fixture fixture) {
        ClassMetaData meta = mock(ClassMetaData.class, RETURNS_DEEP_STUBS);

        when(fixture.repository.addMetaData(
                eq(SampleEntity.class), anyInt(), anyBoolean()))
                .thenReturn(meta);

        doReturn(SampleEntity.class).when(meta).getDescribedType();
        when(meta.getFields()).thenReturn(new FieldMetaData[0]);
        when(meta.getAccessType())
                .thenReturn(AccessCode.EXPLICIT | AccessCode.FIELD);

        return meta;
    }

    private static ClassMetaData startEntity(Fixture fixture)
            throws SAXException {

        ClassMetaData meta = prepareClass(fixture);

        assertTrue(fixture.parser.startClass(
                "entity", classAttributes("access", "FIELD")));

        return meta;
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void startSequenceGenerator_withoutMappingMode_returnsFalse() {
        Fixture fixture = new Fixture();

        fixture.parser.setMode(MetaDataModes.MODE_META);

        assertFalse(fixture.parser.startSequenceGenerator(
                attributes(
                        "name", "invoiceSequence",
                        "sequence-name", "INVOICE_SEQ")));

        verify(fixture.repository, never())
                .addSequenceMetaData(any());
    }

    // Source: XMLPersistenceMetaDataParser.isMappingOverrideMode
    @Test
    void startSequenceGenerator_metadataModeWithOverride_registersSequence() {
        Fixture fixture = new Fixture();

        fixture.parser.setMode(MetaDataModes.MODE_META);
        fixture.parser.setMappingOverride(true);

        SequenceMetaData sequence = mock(SequenceMetaData.class);

        when(fixture.repository.addSequenceMetaData("invoiceSequence"))
                .thenReturn(sequence);

        assertTrue(fixture.parser.startSequenceGenerator(
                attributes(
                        "name", "invoiceSequence",
                        "sequence-name", "INVOICE_SEQ")));

        verify(fixture.repository)
                .addSequenceMetaData("invoiceSequence");

        verify(sequence).setSequence("INVOICE_SEQ");
    }

    // Source: Jakarta Persistence 3.2 SequenceGenerator Javadoc
    @Test
    void startSequenceGenerator_omittedNumericAttributes_useDefaults() {
        Fixture fixture = new Fixture();

        SequenceMetaData sequence = mock(SequenceMetaData.class);

        when(fixture.repository.addSequenceMetaData("orderSequence"))
                .thenReturn(sequence);

        assertTrue(fixture.parser.startSequenceGenerator(
                attributes(
                        "name", "orderSequence",
                        "sequence-name", "ORDER_SEQ")));

        verify(sequence).setInitialValue(1);
        verify(sequence).setAllocate(50);
        verify(sequence).setSequence("ORDER_SEQ");
        verify(sequence).setSequencePlugin(SequenceMetaData.IMPL_NATIVE);
    }

    // Source: XML schema orm_3_2.xsd, complexType sequence-generator
    @Test
    void startSequenceGenerator_explicitAttributes_areStored() {
        Fixture fixture = new Fixture();

        SequenceMetaData sequence = mock(SequenceMetaData.class);

        when(fixture.repository.addSequenceMetaData("customerSequence"))
                .thenReturn(sequence);

        assertTrue(fixture.parser.startSequenceGenerator(
                attributes(
                        "name", "customerSequence",
                        "sequence-name", "CUSTOMER_SEQ",
                        "initial-value", "100",
                        "allocation-size", "25",
                        "schema", "APP_SCHEMA",
                        "catalog", "APP_CATALOG")));

        verify(sequence).setSequence("CUSTOMER_SEQ");
        verify(sequence).setInitialValue(100);
        verify(sequence).setAllocate(25);
        verify(sequence).setSchema("APP_SCHEMA");
        verify(sequence).setCatalog("APP_CATALOG");
    }

    // Source: OpenJPA manual, Sequence Generator
    @Test
    void startSequenceGenerator_pluginString_isNotTreatedAsDatabaseSequence() {
        Fixture fixture = new Fixture();

        SequenceMetaData sequence = mock(SequenceMetaData.class);

        when(fixture.repository.addSequenceMetaData("tableSequence"))
                .thenReturn(sequence);

        assertTrue(fixture.parser.startSequenceGenerator(
                attributes(
                        "name", "tableSequence",
                        "sequence-name", "table(Table=ID_SEQUENCE)")));

        verify(sequence).setSequencePlugin("table(Table=ID_SEQUENCE)");
        verify(sequence).setSequence(null);
    }

    // Source: OpenJPA manual, Named Seq Sequence
    @Test
    void startSequenceGenerator_pluginWithoutProperties_isRecognized() {
        Fixture fixture = new Fixture();

        SequenceMetaData sequence = mock(SequenceMetaData.class);

        when(fixture.repository.addSequenceMetaData("tableSequence"))
                .thenReturn(sequence);

        assertTrue(fixture.parser.startSequenceGenerator(
                attributes(
                        "name", "tableSequence",
                        "sequence-name", "table()")));

        verify(sequence).setSequence(null);
        verify(sequence).setSequencePlugin("table()");
    }

    // Source: Jakarta Persistence 3.2, XML Overriding Rules, sequence-generator
    @Test
    void startSequenceGenerator_existingGenerator_isOverridden() {
        Fixture fixture = new Fixture();

        SequenceMetaData existing = mock(SequenceMetaData.class);
        SequenceMetaData replacement = mock(SequenceMetaData.class);

        when(fixture.repository.getCachedSequenceMetaData("sharedSequence"))
                .thenReturn(existing);

        when(fixture.repository.addSequenceMetaData("sharedSequence"))
                .thenReturn(replacement);

        assertTrue(fixture.parser.startSequenceGenerator(
                attributes(
                        "name", "sharedSequence",
                        "sequence-name", "NEW_SEQUENCE")));

        verify(fixture.repository)
                .addSequenceMetaData("sharedSequence");

        verify(replacement).setSequence("NEW_SEQUENCE");
        verify(existing, never()).setSequence("NEW_SEQUENCE");
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void startSequenceGenerator_invalidInitialValue_throwsNumberFormatException() {
        Fixture fixture = new Fixture();

        when(fixture.repository.addSequenceMetaData("invalidSequence"))
                .thenReturn(mock(SequenceMetaData.class));

        assertThrows(NumberFormatException.class,
                () -> fixture.parser.startSequenceGenerator(
                        attributes(
                                "name", "invalidSequence",
                                "sequence-name", "INVALID_SEQ",
                                "initial-value", "not-a-number")));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void startSequenceGenerator_insideClass_recordsClassScope()
            throws SAXException {

        Fixture fixture = new Fixture();

        startEntity(fixture);

        SequenceMetaData sequence = mock(SequenceMetaData.class);

        when(fixture.repository.addSequenceMetaData("localSequence"))
                .thenReturn(sequence);

        assertTrue(fixture.parser.startClassElement(
                "sequence-generator",
                attributes(
                        "name", "localSequence",
                        "sequence-name", "LOCAL_SEQ")));

        verify(sequence).setSource(
                eq(null),
                eq(SampleEntity.class),
                eq(SourceTracker.SRC_XML));
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClass_newEntity_registersMetadata()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = prepareClass(fixture);

        assertTrue(fixture.parser.startClass(
                "entity", classAttributes("access", "FIELD")));

        verify(fixture.repository).addMetaData(
                eq(SampleEntity.class),
                eq(AccessCode.EXPLICIT | AccessCode.FIELD),
                eq(true));

        assertSame(SampleEntity.class, fixture.parser.getParseClass());
        assertSame(meta, fixture.parser.currentElement());
    }

    // Source: Jakarta Persistence 3.2, entity Subelements and Attributes, name
    @Test
    void startClass_entityName_setsTypeAlias()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = prepareClass(fixture);

        assertTrue(fixture.parser.startClass(
                "entity",
                classAttributes(
                        "access", "FIELD",
                        "name", "CustomerRecord")));

        verify(meta).setTypeAlias("CustomerRecord");
    }

    // Source: Jakarta Persistence 3.2, entity Subelements and Attributes, cacheable
    @Test
    void startClass_cacheableFalse_disablesCaching()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = prepareClass(fixture);

        assertTrue(fixture.parser.startClass(
                "entity",
                classAttributes(
                        "access", "FIELD",
                        "cacheable", "false")));

        verify(meta).setCacheEnabled(false);
    }

    // Source: Jakarta Persistence 3.2, entity Subelements and Attributes, cacheable
    @Test
    void startClass_cacheableTrue_enablesCaching()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = prepareClass(fixture);

        assertTrue(fixture.parser.startClass(
                "entity",
                classAttributes(
                        "access", "FIELD",
                        "cacheable", "true")));

        verify(meta).setCacheEnabled(true);
    }

    // Source: Jakarta Persistence 3.2, XML Overriding Rules, mapped-superclass
    @Test
    void startClass_mappedSuperclass_isAbstractAndEmbeddedOnly()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = prepareClass(fixture);

        assertTrue(fixture.parser.startClass(
                "mapped-superclass",
                classAttributes("access", "FIELD")));

        verify(meta).setAbstract(true);
        verify(meta).setEmbeddedOnly(true);
    }

    // Source: Jakarta Persistence 3.2, XML Overriding Rules, embeddable
    @Test
    void startClass_embeddable_isMarkedEmbeddable()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = prepareClass(fixture);

        assertTrue(fixture.parser.startClass(
                "embeddable",
                classAttributes("access", "FIELD")));

        verify(meta).setAbstract(false);
        verify(meta).setEmbeddedOnly(true);
        verify(meta).setEmbeddable();
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClass_entity_isNeitherAbstractNorEmbeddedOnly()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = prepareClass(fixture);

        assertTrue(fixture.parser.startClass(
                "entity", classAttributes("access", "FIELD")));

        verify(meta).setAbstract(false);
        verify(meta).setEmbeddedOnly(false);
    }

    // Source: Jakarta Persistence 3.2, entity Subelements and Attributes, metadata-complete
    @Test
    void startClass_metadataComplete_marksExistingFieldsExplicit()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = prepareClass(fixture);

        FieldMetaData id = mock(FieldMetaData.class);
        FieldMetaData description = mock(FieldMetaData.class);

        when(meta.getFields())
                .thenReturn(new FieldMetaData[] { id, description });

        assertTrue(fixture.parser.startClass(
                "entity", classAttributes("access", "FIELD")));

        verify(id).setExplicit(true);
        verify(description).setExplicit(true);
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClass_existingMetadataWithSourceMode_isSkipped()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = mock(ClassMetaData.class);

        when(fixture.repository.getCachedMetaData(SampleEntity.class))
                .thenReturn(meta);

        when(meta.getSourceMode()).thenReturn(MetaDataModes.MODE_META);

        assertFalse(fixture.parser.startClass(
                "entity", classAttributes("access", "FIELD")));

        assertNull(fixture.parser.getParseClass());

        verify(fixture.repository, never())
                .addMetaData(any(), anyInt(), anyBoolean());
    }

    // Source: XMLPersistenceMetaDataParser.parseListContains
    @Test
    void startClass_reentrantClass_isSkipped()
            throws SAXException {

        Fixture fixture = new Fixture();

        fixture.parser.addToParseList(SampleEntity.class);

        assertFalse(fixture.parser.startClass(
                "entity", classAttributes("access", "FIELD")));

        verify(fixture.repository, never())
                .addMetaData(any(), anyInt(), anyBoolean());
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClass_queryOnlyMode_doesNotCreateClassMetadata()
            throws SAXException {

        Fixture fixture = new Fixture();

        fixture.parser.setMode(MetaDataModes.MODE_QUERY);

        assertTrue(fixture.parser.startClass(
                "entity", classAttributes("access", "FIELD")));

        assertSame(SampleEntity.class, fixture.parser.getParseClass());

        verify(fixture.repository, never())
                .addMetaData(any(), anyInt(), anyBoolean());
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClass_metadataMode_setsXmlSourceAndListingIndex()
            throws SAXException {

        Fixture fixture = new Fixture();

        fixture.parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = prepareClass(fixture);

        assertTrue(fixture.parser.startClass(
                "entity", classAttributes("access", "FIELD")));

        verify(meta).setSourceMode(MetaDataModes.MODE_META, true);
        verify(meta).setListingIndex(0);
        verify(meta).setAbstract(false);
        verify(meta).setEmbeddedOnly(false);
    }

    // Source: XMLPersistenceMetaDataParser.startCallback
    @Test
    void startCallback_withoutMetadataMode_returnsFalse()
            throws SAXException {

        Fixture fixture = new Fixture();

        fixture.parser.setMode(MetaDataModes.MODE_QUERY);

        assertTrue(fixture.parser.startClass(
                "entity", classAttributes("access", "FIELD")));

        assertFalse(fixture.parser.startClassElement(
                "pre-persist",
                attributes("method-name", "beforePersist")));
    }

    // Source: Jakarta Persistence 3.2, Lifecycle Callback Methods
    @Test
    void startCallback_prePersist_registersEntityMethod()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = startEntity(fixture);
        LifecycleMetaData lifecycle = meta.getLifecycleMetaData();

        assertTrue(fixture.parser.startClassElement(
                "pre-persist",
                attributes("method-name", "beforePersist")));

        fixture.parser.endClass("entity");

        org.mockito.ArgumentCaptor<LifecycleCallbacks[]> callbacks =
                org.mockito.ArgumentCaptor.forClass(LifecycleCallbacks[].class);

        verify(lifecycle).setDeclaredCallbacks(
                eq(LifecycleEvent.BEFORE_PERSIST),
                callbacks.capture(),
                eq(0));

        LifecycleCallbacks[] registered = callbacks.getValue();

        assertEquals(1, registered.length);
        assertTrue(registered[0] instanceof MethodLifecycleCallbacks);

        MethodLifecycleCallbacks callback =
                (MethodLifecycleCallbacks) registered[0];

        assertEquals(
                "beforePersist",
                callback.getCallbackMethod().getName());

        assertEquals(
                SampleEntity.class,
                callback.getCallbackMethod().getDeclaringClass());
    }

    // Source: Jakarta Persistence 3.2, Semantics of Life Cycle Callback Methods
    @Test
    void startCallback_postLoad_registersAfterLoadEvent()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = startEntity(fixture);
        LifecycleMetaData lifecycle = meta.getLifecycleMetaData();

        assertTrue(fixture.parser.startClassElement(
                "post-load",
                attributes("method-name", "afterLoad")));

        fixture.parser.endClass("entity");

        org.mockito.ArgumentCaptor<LifecycleCallbacks[]> callbacks =
                org.mockito.ArgumentCaptor.forClass(LifecycleCallbacks[].class);

        verify(lifecycle).setDeclaredCallbacks(
                eq(LifecycleEvent.AFTER_LOAD),
                callbacks.capture(),
                eq(0));

        assertEquals(1, callbacks.getValue().length);

        MethodLifecycleCallbacks callback =
                (MethodLifecycleCallbacks) callbacks.getValue()[0];

        assertEquals(
                "afterLoad",
                callback.getCallbackMethod().getName());
    }

    // Source: XMLPersistenceMetaDataParser.startCallback
    @Test
    void startCallback_twoDifferentEvents_areStoredSeparately()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = startEntity(fixture);
        LifecycleMetaData lifecycle = meta.getLifecycleMetaData();

        assertTrue(fixture.parser.startClassElement(
                "pre-persist",
                attributes("method-name", "beforePersist")));

        assertTrue(fixture.parser.startClassElement(
                "post-load",
                attributes("method-name", "afterLoad")));

        fixture.parser.endClass("entity");

        org.mockito.ArgumentCaptor<LifecycleCallbacks[]> preCallbacks =
                org.mockito.ArgumentCaptor.forClass(LifecycleCallbacks[].class);

        org.mockito.ArgumentCaptor<LifecycleCallbacks[]> loadCallbacks =
                org.mockito.ArgumentCaptor.forClass(LifecycleCallbacks[].class);

        verify(lifecycle).setDeclaredCallbacks(
                eq(LifecycleEvent.BEFORE_PERSIST),
                preCallbacks.capture(),
                eq(0));

        verify(lifecycle).setDeclaredCallbacks(
                eq(LifecycleEvent.AFTER_LOAD),
                loadCallbacks.capture(),
                eq(0));

        assertEquals(1, preCallbacks.getValue().length);
        assertEquals(1, loadCallbacks.getValue().length);

        assertEquals(
                "beforePersist",
                ((MethodLifecycleCallbacks) preCallbacks.getValue()[0])
                        .getCallbackMethod().getName());

        assertEquals(
                "afterLoad",
                ((MethodLifecycleCallbacks) loadCallbacks.getValue()[0])
                        .getCallbackMethod().getName());
    }

    // Source: XML schema orm_3_2.xsd, complexType pre-persist
    @Test
    void startCallback_unknownMethod_throwsException()
            throws SAXException {

        Fixture fixture = new Fixture();

        startEntity(fixture);

        assertThrows(RuntimeException.class,
                () -> fixture.parser.startClassElement(
                        "pre-persist",
                        attributes(
                                "method-name",
                                "methodThatDoesNotExist")));
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseField_existingField_isReused()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = startEntity(fixture);

        FieldMetaData field = mock(FieldMetaData.class);

        when(meta.getDeclaredField("description")).thenReturn(field);
        when(field.getDeclaredType()).thenReturn(String.class);
        when(field.getAccessType())
                .thenReturn(AccessCode.EXPLICIT | AccessCode.FIELD);

        assertTrue(fixture.parser.startClassElement(
                "basic",
                attributes(
                        "name", "description",
                        "access", "FIELD")));

        assertSame(field, fixture.parser.currentElement());

        verify(meta, never())
                .addDeclaredField(any(), any());

        verify(field).setExplicit(true);
        verify(field).setManagement(FieldMetaData.MANAGE_PERSISTENT);
        verify(field).setListingIndex(0);
    }

    // Source: Jakarta Persistence 3.2, entity attributes, id
    @Test
    void parseField_id_marksFieldAsPrimaryKey()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = startEntity(fixture);

        FieldMetaData field = mock(FieldMetaData.class);

        when(meta.getDeclaredField("id")).thenReturn(field);
        when(field.getDeclaredType()).thenReturn(Long.class);
        when(field.getAccessType())
                .thenReturn(AccessCode.EXPLICIT | AccessCode.FIELD);

        assertTrue(fixture.parser.startClassElement(
                "id",
                attributes(
                        "name", "id",
                        "access", "FIELD")));

        assertSame(field, fixture.parser.currentElement());

        verify(field).setPrimaryKey(true);
        verify(field).setExplicit(true);
        verify(field).setListingIndex(0);
    }

    // Source: Jakarta Persistence 3.2, entity attributes, version
    @Test
    void parseField_version_marksFieldAsVersion()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = startEntity(fixture);

        FieldMetaData field = mock(FieldMetaData.class);

        when(meta.getDeclaredField("version")).thenReturn(field);
        when(field.getDeclaredType()).thenReturn(int.class);
        when(field.getAccessType())
                .thenReturn(AccessCode.EXPLICIT | AccessCode.FIELD);

        assertTrue(fixture.parser.startClassElement(
                "version",
                attributes(
                        "name", "version",
                        "access", "FIELD")));

        assertSame(field, fixture.parser.currentElement());

        verify(field).setVersion(true);
        verify(field).setExplicit(true);
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void parseField_basicOptionalFalse_requiresNonNullValue()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = startEntity(fixture);

        FieldMetaData field = mock(FieldMetaData.class);

        when(meta.getDeclaredField("description")).thenReturn(field);
        when(field.getDeclaredType()).thenReturn(String.class);
        when(field.getAccessType())
                .thenReturn(AccessCode.EXPLICIT | AccessCode.FIELD);

        assertTrue(fixture.parser.startClassElement(
                "basic",
                attributes(
                        "name", "description",
                        "access", "FIELD",
                        "optional", "false")));

        verify(field).setNullValue(FieldMetaData.NULL_EXCEPTION);
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void parseField_basicOptionalTrue_resetsPreviousNonNullConstraint()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = startEntity(fixture);

        FieldMetaData field = mock(FieldMetaData.class);

        when(meta.getDeclaredField("description")).thenReturn(field);
        when(field.getDeclaredType()).thenReturn(String.class);
        when(field.getAccessType())
                .thenReturn(AccessCode.EXPLICIT | AccessCode.FIELD);
        when(field.getNullValue())
                .thenReturn(FieldMetaData.NULL_EXCEPTION);

        assertTrue(fixture.parser.startClassElement(
                "basic",
                attributes(
                        "name", "description",
                        "access", "FIELD",
                        "optional", "true")));

        verify(field).setNullValue(FieldMetaData.NULL_UNSET);
    }

    // Source: XMLPersistenceMetaDataParser.parseBasic
    @Test
    void parseField_basicLazyFetch_excludesDefaultFetchGroup()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = startEntity(fixture);

        FieldMetaData field = mock(FieldMetaData.class);

        when(meta.getDeclaredField("description")).thenReturn(field);
        when(field.getDeclaredType()).thenReturn(String.class);
        when(field.getAccessType())
                .thenReturn(AccessCode.EXPLICIT | AccessCode.FIELD);

        assertTrue(fixture.parser.startClassElement(
                "basic",
                attributes(
                        "name", "description",
                        "access", "FIELD",
                        "fetch", "LAZY")));

        verify(field).setInDefaultFetchGroup(false);
    }

    // Source: XMLPersistenceMetaDataParser.parseBasic
    @Test
    void parseField_basicEagerFetch_includesDefaultFetchGroup()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = startEntity(fixture);

        FieldMetaData field = mock(FieldMetaData.class);

        when(meta.getDeclaredField("description")).thenReturn(field);
        when(field.getDeclaredType()).thenReturn(String.class);
        when(field.getAccessType())
                .thenReturn(AccessCode.EXPLICIT | AccessCode.FIELD);

        assertTrue(fixture.parser.startClassElement(
                "basic",
                attributes(
                        "name", "description",
                        "access", "FIELD",
                        "fetch", "EAGER")));

        verify(field).setInDefaultFetchGroup(true);
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseField_multipleFields_receiveSequentialListingIndexes()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = startEntity(fixture);

        FieldMetaData id = mock(FieldMetaData.class);
        FieldMetaData version = mock(FieldMetaData.class);

        when(meta.getDeclaredField("id")).thenReturn(id);
        when(id.getDeclaredType()).thenReturn(Long.class);
        when(id.getAccessType())
                .thenReturn(AccessCode.EXPLICIT | AccessCode.FIELD);

        when(meta.getDeclaredField("version")).thenReturn(version);
        when(version.getDeclaredType()).thenReturn(int.class);
        when(version.getAccessType())
                .thenReturn(AccessCode.EXPLICIT | AccessCode.FIELD);

        assertTrue(fixture.parser.startClassElement(
                "id",
                attributes(
                        "name", "id",
                        "access", "FIELD")));

        fixture.parser.endClassElement("id");

        assertTrue(fixture.parser.startClassElement(
                "version",
                attributes(
                        "name", "version",
                        "access", "FIELD")));

        verify(id).setListingIndex(0);
        verify(version).setListingIndex(1);
    }

    // Source: XMLPersistenceMetaDataParser.finishField
    @Test
    void parseField_endElement_restoresClassAsCurrentElement()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = startEntity(fixture);

        FieldMetaData field = mock(FieldMetaData.class);

        when(meta.getDeclaredField("id")).thenReturn(field);
        when(field.getDeclaredType()).thenReturn(Long.class);
        when(field.getAccessType())
                .thenReturn(AccessCode.EXPLICIT | AccessCode.FIELD);

        assertTrue(fixture.parser.startClassElement(
                "id",
                attributes(
                        "name", "id",
                        "access", "FIELD")));

        assertSame(field, fixture.parser.currentElement());

        fixture.parser.endClassElement("id");

        assertSame(meta, fixture.parser.currentElement());
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseField_queryOnlyMode_doesNotParseAttributes()
            throws SAXException {

        Fixture fixture = new Fixture();

        fixture.parser.setMode(MetaDataModes.MODE_QUERY);

        assertTrue(fixture.parser.startClass(
                "entity", classAttributes("access", "FIELD")));

        assertFalse(fixture.parser.startClassElement(
                "attributes", attributes()));
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseField_existingFieldWithMatchingAccess_preservesBackingMetadata()
            throws SAXException {

        Fixture fixture = new Fixture();

        ClassMetaData meta = startEntity(fixture);

        FieldMetaData field = mock(FieldMetaData.class);

        when(meta.getDeclaredField("description")).thenReturn(field);
        when(field.getDeclaredType()).thenReturn(String.class);
        when(field.getAccessType())
                .thenReturn(AccessCode.EXPLICIT | AccessCode.FIELD);

        assertTrue(fixture.parser.startClassElement(
                "basic",
                attributes(
                        "name", "description",
                        "access", "FIELD")));

        assertSame(field, fixture.parser.currentElement());

        verify(field, never()).backingMember(any());
        verify(meta, never()).addDeclaredField(any(), any());
    }
}