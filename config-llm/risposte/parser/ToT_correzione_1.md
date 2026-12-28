package org.apache.openjpa.persistence;

import static org.junit.jupiter.api.Assertions.*;

import org.apache.openjpa.conf.OpenJPAConfigurationImpl;
import org.apache.openjpa.event.LifecycleCallbacks;
import org.apache.openjpa.event.LifecycleEvent;
import org.apache.openjpa.event.MethodLifecycleCallbacks;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.meta.SequenceMetaData;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class XMLPersistenceMetaDataParserLlmToTTest {

    private OpenJPAConfigurationImpl configuration;
    private MetaDataRepository repository;
    private TestParser parser;

    public static class SampleEntity {

        public Long id;
        public String name;
        public int version;
        public String temporary;
        public String propertyValue;

        public SampleEntity() {
        }

        public String getPropertyValue() {
            return propertyValue;
        }

        public void setPropertyValue(String value) {
            propertyValue = value;
        }

        public void beforePersist() {
        }

        public void afterPersist() {
        }

        public void beforeRemove() {
        }

        public void afterRemove() {
        }

        public void beforeUpdate() {
        }

        public void afterUpdate() {
        }

        public void afterLoad() {
        }
    }

    private static class TestParser
            extends XMLPersistenceMetaDataParser {

        TestParser(OpenJPAConfigurationImpl conf) {
            super(conf);
        }

        boolean sequence(Attributes attrs) {
            return super.startSequenceGenerator(attrs);
        }

        boolean beginClass(String element, Attributes attrs)
                throws SAXException {
            return super.startClass(element, attrs);
        }

        void finishClass(String element)
                throws SAXException {
            super.endClass(element);
        }

        boolean beginElement(String element, Attributes attrs)
                throws SAXException {
            return super.startClassElement(element, attrs);
        }

        void finishElement(String element)
                throws SAXException {
            super.endClassElement(element);
        }

        Object element() {
            return super.currentElement();
        }
    }

    @BeforeEach
    void setUp() {
        configuration = new OpenJPAConfigurationImpl(false);

        // Explicitly configure the JPA metadata factory before
        // creating the repository. With global properties disabled,
        // the factory would otherwise be null.
        configuration.setMetaDataFactory(
                PersistenceMetaDataFactory.class.getName());

        repository = configuration.newMetaDataRepositoryInstance();

        parser = new TestParser(configuration);
        parser.setRepository(repository);
        parser.setMode(MetaDataModes.MODE_META
                | MetaDataModes.MODE_MAPPING);
    }

    private static Attributes attrs(String... pairs) {
        AttributesImpl result = new AttributesImpl();

        if (pairs.length % 2 != 0) {
            throw new IllegalArgumentException(
                    "Attributes must be name/value pairs");
        }

        for (int i = 0; i < pairs.length; i += 2) {
            result.addAttribute(
                    "",
                    pairs[i],
                    pairs[i],
                    "CDATA",
                    pairs[i + 1]);
        }

        return result;
    }

    private Attributes classAttrs(String... additional) {
        AttributesImpl result = new AttributesImpl();

        result.addAttribute(
                "", "class", "class", "CDATA",
                SampleEntity.class.getName());

        result.addAttribute(
                "", "metadata-complete",
                "metadata-complete", "CDATA", "true");

        result.addAttribute(
                "", "access", "access", "CDATA", "FIELD");

        for (int i = 0; i < additional.length; i += 2) {
            result.addAttribute(
                    "",
                    additional[i],
                    additional[i],
                    "CDATA",
                    additional[i + 1]);
        }

        return result;
    }

    private ClassMetaData beginEntity() throws SAXException {
        assertTrue(parser.beginClass(
                "entity", classAttrs()));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        return meta;
    }

    private FieldMetaData beginField(
            String element, String... attributes)
            throws SAXException {

        assertTrue(parser.beginElement(
                element, attrs(attributes)));

        assertInstanceOf(
                FieldMetaData.class, parser.element());

        return (FieldMetaData) parser.element();
    }

    private SequenceMetaData sequence(String name) {
        return repository.getCachedSequenceMetaData(name);
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorIsIgnoredOutsideMappingOverrideMode() {
        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(false);

        boolean result = parser.sequence(attrs(
                "name", "seq1",
                "sequence-name", "DATABASE_SEQ"));

        assertFalse(result);
        assertNull(sequence("seq1"));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorUsesDefaultNumericValues() {
        assertTrue(parser.sequence(attrs(
                "name", "defaultSeq",
                "sequence-name", "DATABASE_SEQ")));

        SequenceMetaData meta = sequence("defaultSeq");

        assertNotNull(meta);
        assertEquals("defaultSeq", meta.getName());
        assertEquals("DATABASE_SEQ", meta.getSequence());
        assertEquals(1, meta.getInitialValue());
        assertEquals(50, meta.getAllocate());
    }

    // Source: orm:sequence-generator, Jakarta Persistence 3.2 XML schema
    @Test
    void sequenceGeneratorReadsExplicitAttributes() {
        assertTrue(parser.sequence(attrs(
                "name", "customSeq",
                "sequence-name", "CUSTOM_SEQUENCE",
                "initial-value", "100",
                "allocation-size", "25",
                "schema", "APP_SCHEMA",
                "catalog", "APP_CATALOG")));

        SequenceMetaData meta = sequence("customSeq");

        assertNotNull(meta);
        assertEquals("CUSTOM_SEQUENCE", meta.getSequence());
        assertEquals(100, meta.getInitialValue());
        assertEquals(25, meta.getAllocate());
        assertEquals("APP_SCHEMA", meta.getSchema());
        assertEquals("APP_CATALOG", meta.getCatalog());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void ordinarySequenceUsesNativePlugin() {
        assertTrue(parser.sequence(attrs(
                "name", "nativeSeq",
                "sequence-name", "ORDER_SEQUENCE")));

        SequenceMetaData meta = sequence("nativeSeq");

        assertNotNull(meta);
        assertEquals(
                SequenceMetaData.IMPL_NATIVE,
                meta.getSequencePlugin());
        assertEquals("ORDER_SEQUENCE", meta.getSequence());
    }

    // Source: OpenJPA manual, Sequence Generator
    @Test
    void pluginSequenceIsNotTreatedAsDatabaseSequenceName() {
        assertTrue(parser.sequence(attrs(
                "name", "pluginSeq",
                "sequence-name", "table(Table=MY_SEQUENCE_TABLE)")));

        SequenceMetaData meta = sequence("pluginSeq");

        assertNotNull(meta);
        assertNull(meta.getSequence());
        assertEquals(
                "table(Table=MY_SEQUENCE_TABLE)",
                meta.getSequencePlugin());
    }

    // Source: OpenJPA manual, Named Seq Sequence
    @Test
    void pluginWithoutArgumentsIsRecognized() {
        assertTrue(parser.sequence(attrs(
                "name", "emptyPluginSeq",
                "sequence-name", "table()")));

        SequenceMetaData meta = sequence("emptyPluginSeq");

        assertNotNull(meta);
        assertNull(meta.getSequence());
        assertEquals("table", meta.getSequencePlugin());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorUsesCurrentClassAsSourceScope()
            throws SAXException {

        beginEntity();

        assertTrue(parser.sequence(attrs(
                "name", "entitySeq",
                "sequence-name", "ENTITY_SEQUENCE")));

        SequenceMetaData meta = sequence("entitySeq");

        assertNotNull(meta);
        assertEquals(
                SampleEntity.class,
                meta.getSourceScope());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorRejectsInvalidInitialValue() {
        assertThrows(NumberFormatException.class,
                () -> parser.sequence(attrs(
                        "name", "invalidInitial",
                        "sequence-name", "TEST_SEQUENCE",
                        "initial-value", "not-a-number")));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorRejectsInvalidAllocationSize() {
        assertThrows(NumberFormatException.class,
                () -> parser.sequence(attrs(
                        "name", "invalidAllocation",
                        "sequence-name", "TEST_SEQUENCE",
                        "allocation-size", "invalid")));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void missingSequenceNameCurrentlyThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> parser.sequence(attrs(
                        "name", "missingSequenceName")));
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void entityClassCreatesMetadata() throws SAXException {
        ClassMetaData meta = beginEntity();

        assertEquals(
                SampleEntity.class,
                meta.getDescribedType());

        assertFalse(meta.isEmbeddedOnly());
        assertFalse(meta.isAbstract());

        parser.finishClass("entity");
    }

    // Source: Jakarta Persistence 3.2, section 12, entity name
    @Test
    void entityNameOverridesTypeAlias() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                classAttrs("name", "CustomEntityName")));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertEquals(
                "CustomEntityName",
                meta.getTypeAlias());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void mappedSuperclassIsAbstractAndEmbeddedOnly()
            throws SAXException {

        assertTrue(parser.beginClass(
                "mapped-superclass", classAttrs()));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertTrue(meta.isAbstract());
        assertTrue(meta.isEmbeddedOnly());

        parser.finishClass("mapped-superclass");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void embeddableIsMarkedEmbeddedOnly()
            throws SAXException {

        assertTrue(parser.beginClass(
                "embeddable", classAttrs()));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertTrue(meta.isEmbeddable());
        assertTrue(meta.isEmbeddedOnly());
        assertFalse(meta.isAbstract());

        parser.finishClass("embeddable");
    }

    // Source: Jakarta Persistence 3.2, section 12, cacheable
    @Test
    void cacheableTrueIsStored() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                classAttrs("cacheable", "true")));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertEquals(Boolean.TRUE, meta.getCacheEnabled());

        parser.finishClass("entity");
    }

    // Source: Jakarta Persistence 3.2, section 12, cacheable
    @Test
    void cacheableFalseIsStored() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                classAttrs("cacheable", "false")));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertEquals(Boolean.FALSE, meta.getCacheEnabled());

        parser.finishClass("entity");
    }

    // Source: Jakarta Persistence 3.2, chapter 2, Explicit Access Type
    @Test
    void classAccessCanBePropertyBased() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                classAttrs("access", "PROPERTY")));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertTrue(AccessCode.isProperty(meta.getAccessType()));
        assertTrue(AccessCode.isExplicit(meta.getAccessType()));

        parser.finishClass("entity");
    }

    // Source: Jakarta Persistence 3.2, chapter 2, Explicit Access Type
    @Test
    void classAccessCanBeFieldBased() throws SAXException {
        ClassMetaData meta = beginEntity();

        assertTrue(AccessCode.isField(meta.getAccessType()));
        assertTrue(AccessCode.isExplicit(meta.getAccessType()));

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void classAlreadyInParseListIsSkipped() throws SAXException {
        parser.addToParseList(SampleEntity.class);

        assertFalse(parser.beginClass(
                "entity", classAttrs()));

        assertNull(
                repository.getCachedMetaData(SampleEntity.class));
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void duplicateClassMetadataIsSkipped() throws SAXException {
        beginEntity();
        parser.finishClass("entity");

        assertFalse(parser.beginClass(
                "entity", classAttrs()));
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void queryOnlyModeDoesNotCreateClassMetadata()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_QUERY);

        assertTrue(parser.beginClass(
                "entity", classAttrs()));

        assertNull(
                repository.getCachedMetaData(SampleEntity.class));

        parser.finishClass("entity");
    }

    private void assertCallback(
            String element,
            String method,
            int eventType) throws SAXException {

        ClassMetaData meta = beginEntity();

        assertTrue(parser.beginElement(
                element,
                attrs("method-name", method)));

        parser.finishElement(element);
        parser.finishClass("entity");

        LifecycleCallbacks[] callbacks =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(eventType);

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);

        assertInstanceOf(
                MethodLifecycleCallbacks.class,
                callbacks[0]);

        MethodLifecycleCallbacks callback =
                (MethodLifecycleCallbacks) callbacks[0];

        assertEquals(
                method,
                callback.getCallbackMethod().getName());

        assertEquals(
                SampleEntity.class,
                callback.getCallbackMethod().getDeclaringClass());
    }

    // Source: Jakarta Persistence 3.2, chapter 3, Lifecycle Callback Methods
    @Test
    void prePersistCallbackIsRegistered() throws SAXException {
        assertCallback(
                "pre-persist",
                "beforePersist",
                LifecycleEvent.BEFORE_PERSIST);
    }

    // Source: Jakarta Persistence 3.2, chapter 3, Lifecycle Callback Methods
    @Test
    void postPersistCallbackIsRegistered() throws SAXException {
        assertCallback(
                "post-persist",
                "afterPersist",
                LifecycleEvent.AFTER_PERSIST);
    }

    // Source: Jakarta Persistence 3.2, chapter 3, Lifecycle Callback Methods
    @Test
    void preRemoveCallbackIsRegistered() throws SAXException {
        assertCallback(
                "pre-remove",
                "beforeRemove",
                LifecycleEvent.BEFORE_DELETE);
    }

    // Source: Jakarta Persistence 3.2, chapter 3, Lifecycle Callback Methods
    @Test
    void postRemoveCallbackIsRegistered() throws SAXException {
        assertCallback(
                "post-remove",
                "afterRemove",
                LifecycleEvent.AFTER_DELETE);
    }

    // Source: Jakarta Persistence 3.2, chapter 3, Lifecycle Callback Methods
    @Test
    void preUpdateCallbackIsRegistered() throws SAXException {
        assertCallback(
                "pre-update",
                "beforeUpdate",
                LifecycleEvent.BEFORE_UPDATE);
    }

    // Source: Jakarta Persistence 3.2, chapter 3, Lifecycle Callback Methods
    @Test
    void postUpdateCallbackIsRegistered() throws SAXException {
        assertCallback(
                "post-update",
                "afterUpdate",
                LifecycleEvent.AFTER_UPDATE_PERFORMED);
    }

    // Source: Jakarta Persistence 3.2, chapter 3, Lifecycle Callback Methods
    @Test
    void postLoadCallbackIsRegistered() throws SAXException {
        assertCallback(
                "post-load",
                "afterLoad",
                LifecycleEvent.AFTER_LOAD);
    }

    // Source: XMLPersistenceMetaDataParser.startCallback
    @Test
    void callbackIsIgnoredOutsideMetadataMode()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_MAPPING);

        ClassMetaData meta = beginEntity();

        assertFalse(parser.beginElement(
                "pre-persist",
                attrs("method-name", "beforePersist")));

        parser.finishClass("entity");

        LifecycleCallbacks[] callbacks =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_PERSIST);

        assertTrue(
                callbacks == null || callbacks.length == 0);
    }

    // Source: MethodLifecycleCallbacks.getMethod
    @Test
    void callbackWithUnknownMethodIsRejected()
            throws SAXException {

        beginEntity();

        assertThrows(RuntimeException.class,
                () -> parser.beginElement(
                        "pre-persist",
                        attrs(
                                "method-name",
                                "methodDoesNotExist")));
    }

    // Source: XMLPersistenceMetaDataParser.startId
    @Test
    void idElementCreatesPrimaryKeyMetadata()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData field = beginField(
                "id", "name", "id");

        assertTrue(field.isPrimaryKey());
        assertTrue(field.isExplicit());
        assertEquals("id", field.getName());
        assertEquals(Long.class, field.getDeclaredType());

        parser.finishElement("id");

        assertNotNull(meta.getDeclaredField("id"));

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startVersion
    @Test
    void versionElementMarksVersionField()
            throws SAXException {

        beginEntity();

        FieldMetaData field = beginField(
                "version", "name", "version");

        assertTrue(field.isVersion());
        assertTrue(field.isExplicit());
        assertEquals(int.class, field.getDeclaredType());

        parser.finishElement("version");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void basicFieldIsPersistentAndExplicit()
            throws SAXException {

        beginEntity();

        FieldMetaData field = beginField(
                "basic", "name", "name");

        assertEquals(
                FieldMetaData.MANAGE_PERSISTENT,
                field.getManagement());

        assertTrue(field.isExplicit());
        assertEquals(String.class, field.getDeclaredType());

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void optionalFalseRequiresNonNullValue()
            throws SAXException {

        beginEntity();

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "optional", "false");

        assertEquals(
                FieldMetaData.NULL_EXCEPTION,
                field.getNullValue());

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void optionalTrueResetsPreviousNullRestriction()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData existing =
                meta.getDeclaredField("name");

        if (existing == null) {
            existing = meta.addDeclaredField(
                    "name", String.class);
        }

        existing.setNullValue(
                FieldMetaData.NULL_EXCEPTION);

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "optional", "true");

        assertEquals(
                FieldMetaData.NULL_UNSET,
                field.getNullValue());

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseBasic
    @Test
    void lazyBasicFieldIsNotInDefaultFetchGroup()
            throws SAXException {

        beginEntity();

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "fetch", "LAZY");

        assertFalse(field.isInDefaultFetchGroup());

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseBasic
    @Test
    void eagerBasicFieldIsInDefaultFetchGroup()
            throws SAXException {

        beginEntity();

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "fetch", "EAGER");

        assertTrue(field.isInDefaultFetchGroup());

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseStrategy
    @Test
    void transientElementDisablesFieldManagement()
            throws SAXException {

        beginEntity();

        FieldMetaData field = beginField(
                "transient",
                "name", "temporary");

        assertEquals(
                FieldMetaData.MANAGE_NONE,
                field.getManagement());

        parser.finishElement("transient");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void fieldAccessUsesJavaField()
            throws SAXException {

        beginEntity();

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "access", "FIELD");

        assertTrue(AccessCode.isField(field.getAccessType()));

        assertInstanceOf(
                java.lang.reflect.Field.class,
                field.getBackingMember());

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: Jakarta Persistence 3.2, chapter 2, Explicit Access Type
    @Test
    void propertyAccessUsesGetterMethod()
            throws SAXException {

        beginEntity();

        FieldMetaData field = beginField(
                "basic",
                "name", "propertyValue",
                "access", "PROPERTY");

        assertTrue(
                AccessCode.isProperty(field.getAccessType()));

        assertInstanceOf(
                java.lang.reflect.Method.class,
                field.getBackingMember());

        assertEquals(
                String.class,
                field.getDeclaredType());

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void existingFieldMetadataIsReused()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData existing =
                meta.getDeclaredField("name");

        if (existing == null) {
            existing = meta.addDeclaredField(
                    "name", String.class);
        }

        FieldMetaData parsed = beginField(
                "basic",
                "name", "name");

        assertSame(existing, parsed);

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void fieldsReceiveSuccessiveListingIndexes()
            throws SAXException {

        beginEntity();

        FieldMetaData first = beginField(
                "id", "name", "id");

        assertEquals(0, first.getListingIndex());

        parser.finishElement("id");

        FieldMetaData second = beginField(
                "basic", "name", "name");

        assertEquals(1, second.getListingIndex());

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parsingFieldPushesItAsCurrentElement()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        assertSame(meta, parser.element());

        FieldMetaData field = beginField(
                "basic", "name", "name");

        assertSame(field, parser.element());

        parser.finishElement("basic");

        assertSame(meta, parser.element());

        parser.finishClass("entity");

        assertNull(parser.element());
    }
}