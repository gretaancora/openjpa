package org.apache.openjpa.persistence;

import org.apache.openjpa.conf.OpenJPAConfigurationImpl;
import org.apache.openjpa.event.LifecycleCallbacks;
import org.apache.openjpa.event.LifecycleEvent;
import org.apache.openjpa.event.MethodLifecycleCallbacks;
import org.apache.openjpa.lib.meta.SourceTracker;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.meta.SequenceMetaData;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;

import static org.junit.jupiter.api.Assertions.*;

class XMLPersistenceMetaDataParserC2LlmCoTTest {

    private OpenJPAConfigurationImpl conf;
    private MetaDataRepository repository;
    private TestParser parser;

    public static class SampleEntity {

        public Long id;
        public int version;
        public String description;

        private String propertyValue;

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

        public void afterLoad() {
        }

        public void beforeUpdate() {
        }
    }

    private static class TestParser
            extends XMLPersistenceMetaDataParser {

        TestParser(OpenJPAConfigurationImpl conf) {
            super(conf);
        }

        boolean beginClass(String element, Attributes attrs)
                throws SAXException {
            return startClass(element, attrs);
        }

        void finishClass(String element)
                throws SAXException {
            endClass(element);
        }

        boolean beginElement(String element, Attributes attrs)
                throws SAXException {
            return startClassElement(element, attrs);
        }

        void finishElement(String element)
                throws SAXException {
            endClassElement(element);
        }

        boolean beginSequence(Attributes attrs) {
            return startSequenceGenerator(attrs);
        }

        Object activeElement() {
            return currentElement();
        }
    }

    @BeforeEach
    void setUp() {
        conf = new OpenJPAConfigurationImpl(false);

        // Explicitly configure the JPA metadata factory before
        // creating the repository. With loadGlobals=false, the
        // factory plugin is otherwise not configured.
        conf.setMetaDataFactory(
                PersistenceMetaDataFactory.class.getName());

        repository = conf.newMetaDataRepositoryInstance();

        repository.setValidate(
                MetaDataRepository.VALIDATE_NONE);

        parser = new TestParser(conf);
        parser.setRepository(repository);

        parser.setMode(
                MetaDataModes.MODE_META
                        | MetaDataModes.MODE_MAPPING);

        parser.setMappingOverride(false);
    }

    private static Attributes attrs(String... pairs) {
        if (pairs.length % 2 != 0) {
            throw new IllegalArgumentException(
                    "Attributes must be name/value pairs");
        }

        AttributesImpl result = new AttributesImpl();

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

    private static Attributes classAttrs(String... extra) {
        String[] pairs = new String[extra.length + 4];

        pairs[0] = "class";
        pairs[1] = SampleEntity.class.getName();

        pairs[2] = "metadata-complete";
        pairs[3] = "true";

        System.arraycopy(
                extra, 0, pairs, 4, extra.length);

        return attrs(pairs);
    }

    private ClassMetaData beginEntity()
            throws SAXException {

        assertTrue(
                parser.beginClass(
                        "entity",
                        classAttrs("access", "FIELD")));

        ClassMetaData meta =
                repository.getCachedMetaData(
                        SampleEntity.class);

        assertNotNull(meta);

        return meta;
    }

    private FieldMetaData parseAttribute(
            String element,
            String... attributes)
            throws SAXException {

        assertTrue(
                parser.beginElement(
                        element,
                        attrs(attributes)));

        assertInstanceOf(
                FieldMetaData.class,
                parser.activeElement());

        return (FieldMetaData) parser.activeElement();
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorIsIgnoredWithoutMappingOverride() {
        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(false);

        boolean result = parser.beginSequence(
                attrs("name", "disabledSequence"));

        assertFalse(result);

        assertNull(
                repository.getCachedSequenceMetaData(
                        "disabledSequence"));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorUsesDefaultValues() {
        boolean result = parser.beginSequence(
                attrs("name", "defaultSequence"));

        assertTrue(result);

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "defaultSequence");

        assertNotNull(sequence);

        assertEquals(
                "defaultSequence",
                sequence.getName());

        assertEquals(1, sequence.getInitialValue());
        assertEquals(50, sequence.getAllocate());

        assertEquals(
                SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin());

        assertNull(sequence.getSequence());

        assertEquals(
                SourceTracker.SRC_XML,
                sequence.getSourceType());
    }

    // Source: XML schema orm_3_2.xsd, type sequence-generator
    @Test
    void sequenceGeneratorParsesExplicitAttributes() {
        boolean result = parser.beginSequence(
                attrs(
                        "name", "explicitSequence",
                        "sequence-name", "DATABASE_SEQ",
                        "initial-value", "100",
                        "allocation-size", "25",
                        "schema", "APP_SCHEMA",
                        "catalog", "APP_CATALOG"));

        assertTrue(result);

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "explicitSequence");

        assertNotNull(sequence);

        assertEquals(
                "DATABASE_SEQ",
                sequence.getSequence());

        assertEquals(100, sequence.getInitialValue());
        assertEquals(25, sequence.getAllocate());

        assertEquals(
                "APP_SCHEMA",
                sequence.getSchema());

        assertEquals(
                "APP_CATALOG",
                sequence.getCatalog());

        assertEquals(
                SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin());
    }

    // Source: OpenJPA manual, Sequence Generator
    @Test
    void sequenceGeneratorRecognizesPluginSyntax() {
        boolean result = parser.beginSequence(
                attrs(
                        "name", "pluginSequence",
                        "sequence-name",
                        "table(Table=TEST_SEQ)"));

        assertTrue(result);

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "pluginSequence");

        assertNotNull(sequence);

        assertNull(sequence.getSequence());

        assertEquals(
                "table(Table=TEST_SEQ)",
                sequence.getSequencePlugin());

        assertEquals(1, sequence.getInitialValue());
        assertEquals(50, sequence.getAllocate());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorRecordsClassScope()
            throws SAXException {

        beginEntity();

        assertTrue(
                parser.beginSequence(
                        attrs("name", "classSequence")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "classSequence");

        assertNotNull(sequence);

        assertEquals(
                SampleEntity.class,
                sequence.getSourceScope());

        assertEquals(
                SourceTracker.SRC_XML,
                sequence.getSourceType());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorRejectsNonNumericAllocation() {
        assertThrows(
                NumberFormatException.class,
                () -> parser.beginSequence(
                        attrs(
                                "name", "invalidSequence",
                                "allocation-size", "invalid")));
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void entityClassReceivesXmlMetadata()
            throws SAXException {

        boolean result = parser.beginClass(
                "entity",
                classAttrs(
                        "access", "FIELD",
                        "name", "XmlSampleEntity",
                        "cacheable", "false"));

        assertTrue(result);

        ClassMetaData meta =
                repository.getCachedMetaData(
                        SampleEntity.class);

        assertNotNull(meta);

        assertEquals(
                SampleEntity.class,
                meta.getDescribedType());

        assertEquals(
                "XmlSampleEntity",
                meta.getTypeAlias());

        assertTrue(
                AccessCode.isField(meta.getAccessType()));

        assertTrue(meta.isExplicitAccess());

        assertEquals(
                Boolean.FALSE,
                meta.getCacheEnabled());

        assertFalse(meta.isEmbeddedOnly());

        assertEquals(
                SourceTracker.SRC_XML,
                meta.getSourceType());

        assertTrue(
                (meta.getSourceMode()
                        & MetaDataModes.MODE_META) != 0);

        assertTrue(
                (meta.getSourceMode()
                        & MetaDataModes.MODE_MAPPING) != 0);

        assertSame(meta, parser.activeElement());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void mappedSuperclassIsAbstractAndEmbeddedOnly()
            throws SAXException {

        boolean result = parser.beginClass(
                "mapped-superclass",
                classAttrs("access", "FIELD"));

        assertTrue(result);

        ClassMetaData meta =
                repository.getCachedMetaData(
                        SampleEntity.class);

        assertNotNull(meta);

        assertTrue(meta.isAbstract());
        assertTrue(meta.isEmbeddedOnly());

        parser.finishClass("mapped-superclass");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void embeddableClassIsMarkedEmbeddable()
            throws SAXException {

        boolean result = parser.beginClass(
                "embeddable",
                classAttrs("access", "FIELD"));

        assertTrue(result);

        ClassMetaData meta =
                repository.getCachedMetaData(
                        SampleEntity.class);

        assertNotNull(meta);

        assertTrue(meta.isEmbeddable());
        assertTrue(meta.isEmbeddedOnly());
        assertFalse(meta.isAbstract());

        parser.finishClass("embeddable");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void reentrantClassParsingIsRejected()
            throws SAXException {

        parser.addToParseList(SampleEntity.class);

        boolean result = parser.beginClass(
                "entity",
                classAttrs("access", "FIELD"));

        assertFalse(result);

        assertNull(
                repository.getCachedMetaData(
                        SampleEntity.class));
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void duplicateClassMetadataIsSkipped()
            throws SAXException {

        ClassMetaData original = beginEntity();

        parser.finishClass("entity");

        boolean result = parser.beginClass(
                "entity",
                classAttrs("access", "FIELD"));

        assertFalse(result);

        assertSame(
                original,
                repository.getCachedMetaData(
                        SampleEntity.class));

        assertNull(parser.getParseClass());
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void queryOnlyModeDoesNotCreateClassMetadata()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_QUERY);

        boolean result = parser.beginClass(
                "entity",
                classAttrs("access", "FIELD"));

        assertTrue(result);

        assertEquals(
                SampleEntity.class,
                parser.getParseClass());

        assertNull(
                repository.getCachedMetaData(
                        SampleEntity.class));

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startCallback
    @Test
    void prePersistCallbackIsRegistered()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        assertTrue(
                parser.beginElement(
                        "pre-persist",
                        attrs(
                                "method-name",
                                "beforePersist")));

        parser.finishElement("pre-persist");
        parser.finishClass("entity");

        LifecycleCallbacks[] callbacks =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_PERSIST);

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);

        assertInstanceOf(
                MethodLifecycleCallbacks.class,
                callbacks[0]);

        MethodLifecycleCallbacks callback =
                (MethodLifecycleCallbacks) callbacks[0];

        assertEquals(
                "beforePersist",
                callback.getCallbackMethod().getName());

        assertEquals(
                SampleEntity.class,
                callback.getCallbackMethod()
                        .getDeclaringClass());

        assertFalse(callback.requiresArgument());
    }

    // Source: Jakarta Persistence 3.2, Entity Listeners and Callback Methods
    @Test
    void differentLifecycleEventsRegisterSeparateCallbacks()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        assertTrue(
                parser.beginElement(
                        "pre-persist",
                        attrs(
                                "method-name",
                                "beforePersist")));

        parser.finishElement("pre-persist");

        assertTrue(
                parser.beginElement(
                        "post-load",
                        attrs(
                                "method-name",
                                "afterLoad")));

        parser.finishElement("post-load");

        assertTrue(
                parser.beginElement(
                        "pre-update",
                        attrs(
                                "method-name",
                                "beforeUpdate")));

        parser.finishElement("pre-update");

        parser.finishClass("entity");

        LifecycleCallbacks[] beforePersist =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_PERSIST);

        LifecycleCallbacks[] afterLoad =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.AFTER_LOAD);

        LifecycleCallbacks[] beforeUpdate =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_UPDATE);

        assertNotNull(beforePersist);
        assertNotNull(afterLoad);
        assertNotNull(beforeUpdate);

        assertEquals(1, beforePersist.length);
        assertEquals(1, afterLoad.length);
        assertEquals(1, beforeUpdate.length);

        assertEquals(
                "beforePersist",
                ((MethodLifecycleCallbacks)
                        beforePersist[0])
                        .getCallbackMethod().getName());

        assertEquals(
                "afterLoad",
                ((MethodLifecycleCallbacks)
                        afterLoad[0])
                        .getCallbackMethod().getName());

        assertEquals(
                "beforeUpdate",
                ((MethodLifecycleCallbacks)
                        beforeUpdate[0])
                        .getCallbackMethod().getName());
    }

    // Source: XMLPersistenceMetaDataParser.startCallback
    @Test
    void callbackIsIgnoredOutsideMetadataMode()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_MAPPING);

        beginEntity();

        boolean result = parser.beginElement(
                "pre-persist",
                attrs(
                        "method-name",
                        "beforePersist"));

        assertFalse(result);

        parser.finishClass("entity");
    }

    // Source: MethodLifecycleCallbacks.getMethod
    @Test
    void callbackWithUnknownMethodIsRejected()
            throws SAXException {

        beginEntity();

        assertThrows(
                RuntimeException.class,
                () -> parser.beginElement(
                        "pre-persist",
                        attrs(
                                "method-name",
                                "methodDoesNotExist")));
    }

    // Source: XMLPersistenceMetaDataParser.startId
    @Test
    void idElementCreatesPrimaryKeyField()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData field = parseAttribute(
                "id",
                "name", "id");

        assertEquals("id", field.getName());

        assertEquals(
                Long.class,
                field.getDeclaredType());

        assertTrue(field.isPrimaryKey());
        assertTrue(field.isExplicit());

        assertEquals(0, field.getListingIndex());

        assertSame(
                field,
                meta.getDeclaredField("id"));

        parser.finishElement("id");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startVersion
    @Test
    void versionElementMarksVersionField()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData field = parseAttribute(
                "version",
                "name", "version");

        assertEquals(
                int.class,
                field.getDeclaredType());

        assertTrue(field.isVersion());
        assertTrue(field.isExplicit());

        assertFalse(field.isPrimaryKey());

        assertSame(
                field,
                meta.getDeclaredField("version"));

        parser.finishElement("version");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void basicElementCreatesPersistentField()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData field = parseAttribute(
                "basic",
                "name", "description",
                "fetch", "EAGER");

        assertEquals(
                String.class,
                field.getDeclaredType());

        assertEquals(
                FieldMetaData.MANAGE_PERSISTENT,
                field.getManagement());

        assertTrue(field.isExplicit());

        assertTrue(field.isInDefaultFetchGroup());

        assertSame(
                field,
                meta.getDeclaredField("description"));

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: Jakarta Persistence 3.2, Explicit Access Type
    @Test
    void fieldLevelPropertyAccessUsesGetter()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData field = parseAttribute(
                "basic",
                "name", "propertyValue",
                "access", "PROPERTY");

        assertEquals(
                String.class,
                field.getDeclaredType());

        assertTrue(
                AccessCode.isProperty(
                        field.getAccessType()));

        assertNotNull(field.getBackingMember());

        assertEquals(
                "getPropertyValue",
                field.getBackingMember().getName());

        assertSame(
                field,
                meta.getDeclaredField("propertyValue"));

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void existingFieldMetadataIsReused()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData existing =
                meta.addDeclaredField(
                        "description",
                        String.class);

        existing.setAccessType(
                AccessCode.EXPLICIT
                        | AccessCode.FIELD);

        FieldMetaData parsed = parseAttribute(
                "basic",
                "name", "description",
                "access", "FIELD");

        assertSame(existing, parsed);

        assertSame(
                existing,
                meta.getDeclaredField("description"));

        assertTrue(parsed.isExplicit());

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void fieldsReceiveConsecutiveListingIndices()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData id = parseAttribute(
                "id",
                "name", "id");

        assertEquals(0, id.getListingIndex());

        parser.finishElement("id");

        FieldMetaData version = parseAttribute(
                "version",
                "name", "version");

        assertEquals(1, version.getListingIndex());

        parser.finishElement("version");

        FieldMetaData description = parseAttribute(
                "basic",
                "name", "description");

        assertEquals(
                2,
                description.getListingIndex());

        parser.finishElement("basic");

        assertSame(
                id,
                meta.getDeclaredField("id"));

        assertSame(
                version,
                meta.getDeclaredField("version"));

        assertSame(
                description,
                meta.getDeclaredField("description"));

        parser.finishClass("entity");
    }
}
