package org.apache.openjpa.persistence;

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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;

import static org.junit.jupiter.api.Assertions.*;

class XMLPersistenceMetaDataParserC3LlmCoTTest {

    private OpenJPAConfigurationImpl configuration;
    private MetaDataRepository repository;
    private TestParser parser;

    public static class SampleEntity {

        public Long id;
        public String name;
        public int version;
        public String propertyValue;
        public String first;
        public String second;

        public SampleEntity() {
        }

        public String getPropertyValue() {
            return propertyValue;
        }

        public void setPropertyValue(String value) {
            this.propertyValue = value;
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

        public void multipleEvents() {
        }
    }

    private static class TestParser
            extends XMLPersistenceMetaDataParser {

        TestParser(OpenJPAConfigurationImpl configuration) {
            super(configuration);
        }

        boolean beginClass(String element, Attributes attributes)
                throws SAXException {
            return super.startClass(element, attributes);
        }

        void finishClass(String element) throws SAXException {
            super.endClass(element);
        }

        boolean beginElement(String element, Attributes attributes)
                throws SAXException {
            return super.startClassElement(element, attributes);
        }

        void finishElement(String element) throws SAXException {
            super.endClassElement(element);
        }

        boolean beginSequence(Attributes attributes) {
            return super.startSequenceGenerator(attributes);
        }

        Object currentMetadata() {
            return super.currentElement();
        }
    }

    @BeforeEach
    void setUp() {
        configuration = new OpenJPAConfigurationImpl(false);

        // Explicitly configure the JPA metadata factory before the
        // repository is instantiated. This avoids relying on external
        // configuration files or META-INF/persistence.xml.
        configuration.setMetaDataFactory(
                PersistenceMetaDataFactory.class.getName()
        );

        repository = configuration.getMetaDataRepositoryInstance();

        parser = new TestParser(configuration);
        parser.setRepository(repository);

        parser.setMode(
                MetaDataModes.MODE_META
                        | MetaDataModes.MODE_MAPPING
        );
    }

    private static AttributesImpl attributes(String... pairs) {
        if (pairs.length % 2 != 0) {
            throw new IllegalArgumentException(
                    "Attributes must be name/value pairs"
            );
        }

        AttributesImpl attributes = new AttributesImpl();

        for (int i = 0; i < pairs.length; i += 2) {
            attributes.addAttribute(
                    "",
                    pairs[i],
                    pairs[i],
                    "CDATA",
                    pairs[i + 1]
            );
        }

        return attributes;
    }

    private AttributesImpl classAttributes(String... extra) {
        AttributesImpl result = attributes(
                "class", SampleEntity.class.getName(),
                "access", "FIELD",
                "metadata-complete", "true"
        );

        for (int i = 0; i < extra.length; i += 2) {
            result.addAttribute(
                    "",
                    extra[i],
                    extra[i],
                    "CDATA",
                    extra[i + 1]
            );
        }

        return result;
    }

    private ClassMetaData beginEntity() throws SAXException {
        assertTrue(
                parser.beginClass(
                        "entity",
                        classAttributes()
                )
        );

        return (ClassMetaData) parser.currentMetadata();
    }

    private FieldMetaData beginField(
            String element,
            String... pairs
    ) throws SAXException {

        assertTrue(
                parser.beginElement(
                        element,
                        attributes(pairs)
                )
        );

        return (FieldMetaData) parser.currentMetadata();
    }

    private LifecycleCallbacks[] callbacksFor(int event)
            throws SAXException {

        parser.finishClass("entity");

        ClassMetaData metadata =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(metadata);

        return metadata.getLifecycleMetaData()
                .getDeclaredCallbacks(event);
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorIsIgnoredWithoutMappingMode() {
        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(false);

        boolean result = parser.beginSequence(
                attributes("name", "disabledSequence")
        );

        assertFalse(result);

        assertNull(
                repository.getCachedSequenceMetaData(
                        "disabledSequence"
                )
        );
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void mappingOverrideEnablesSequenceInMetadataMode() {
        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(true);

        assertTrue(
                parser.beginSequence(
                        attributes("name", "overrideSequence")
                )
        );

        assertNotNull(
                repository.getCachedSequenceMetaData(
                        "overrideSequence"
                )
        );
    }

    // Source: orm_3_2.xsd sequence-generator type
    @Test
    void sequenceGeneratorUsesDefaultValues() {
        assertTrue(
                parser.beginSequence(
                        attributes("name", "defaultSequence")
                )
        );

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "defaultSequence"
                );

        assertNotNull(sequence);
        assertEquals("defaultSequence", sequence.getName());
        assertEquals(1, sequence.getInitialValue());
        assertEquals(50, sequence.getAllocate());
        assertEquals(
                SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin()
        );
        assertNull(sequence.getSequence());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorParsesExplicitValues() {
        assertTrue(
                parser.beginSequence(
                        attributes(
                                "name", "explicitSequence",
                                "sequence-name", "DATABASE_SEQ",
                                "initial-value", "100",
                                "allocation-size", "25",
                                "schema", "APP_SCHEMA",
                                "catalog", "APP_CATALOG"
                        )
                )
        );

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "explicitSequence"
                );

        assertNotNull(sequence);
        assertEquals("DATABASE_SEQ", sequence.getSequence());
        assertEquals(100, sequence.getInitialValue());
        assertEquals(25, sequence.getAllocate());
        assertEquals("APP_SCHEMA", sequence.getSchema());
        assertEquals("APP_CATALOG", sequence.getCatalog());
        assertEquals(
                SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin()
        );
    }

    // Source: OpenJPA manual, Sequence Generator
    @Test
    void sequenceGeneratorRecognizesPluginSyntax() {
        assertTrue(
                parser.beginSequence(
                        attributes(
                                "name", "pluginSequence",
                                "sequence-name", "table()"
                        )
                )
        );

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "pluginSequence"
                );

        assertNotNull(sequence);
        assertNull(sequence.getSequence());
        assertEquals(
                "table()",
                sequence.getSequencePlugin()
        );
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void duplicateSequenceGeneratorReplacesMetadata() {
        assertTrue(
                parser.beginSequence(
                        attributes(
                                "name", "duplicateSequence",
                                "initial-value", "10"
                        )
                )
        );

        SequenceMetaData original =
                repository.getCachedSequenceMetaData(
                        "duplicateSequence"
                );

        assertNotNull(original);

        assertTrue(
                parser.beginSequence(
                        attributes(
                                "name", "duplicateSequence",
                                "initial-value", "200"
                        )
                )
        );

        SequenceMetaData replacement =
                repository.getCachedSequenceMetaData(
                        "duplicateSequence"
                );

        assertNotNull(replacement);
        assertEquals(200, replacement.getInitialValue());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorRecordsClassScope() throws SAXException {
        beginEntity();

        assertTrue(
                parser.beginSequence(
                        attributes("name", "classSequence")
                )
        );

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "classSequence"
                );

        assertNotNull(sequence);

        assertEquals(
                SampleEntity.class,
                sequence.getSourceScope()
        );

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void invalidSequenceInitialValueThrows() {
        assertThrows(
                NumberFormatException.class,
                () -> parser.beginSequence(
                        attributes(
                                "name", "invalidSequence",
                                "initial-value", "not-a-number"
                        )
                )
        );
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void entityCreatesClassMetadata() throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertNotNull(metadata);
        assertEquals(
                SampleEntity.class,
                metadata.getDescribedType()
        );

        assertSame(
                metadata,
                repository.getCachedMetaData(SampleEntity.class)
        );

        assertFalse(metadata.isEmbeddedOnly());

        parser.finishClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity name
    @Test
    void entityNameOverridesTypeAlias() throws SAXException {
        assertTrue(
                parser.beginClass(
                        "entity",
                        classAttributes(
                                "name", "CustomEntityName"
                        )
                )
        );

        ClassMetaData metadata =
                (ClassMetaData) parser.currentMetadata();

        assertEquals(
                "CustomEntityName",
                metadata.getTypeAlias()
        );

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void mappedSuperclassIsAbstractAndEmbeddedOnly()
            throws SAXException {

        assertTrue(
                parser.beginClass(
                        "mapped-superclass",
                        classAttributes()
                )
        );

        ClassMetaData metadata =
                (ClassMetaData) parser.currentMetadata();

        assertTrue(metadata.isAbstract());
        assertTrue(metadata.isEmbeddedOnly());

        parser.finishClass("mapped-superclass");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void embeddableIsMarkedEmbeddedOnly()
            throws SAXException {

        assertTrue(
                parser.beginClass(
                        "embeddable",
                        classAttributes()
                )
        );

        ClassMetaData metadata =
                (ClassMetaData) parser.currentMetadata();

        assertTrue(metadata.isEmbeddable());
        assertTrue(metadata.isEmbeddedOnly());

        parser.finishClass("embeddable");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity access
    @Test
    void entitySupportsPropertyAccess() throws SAXException {
        assertTrue(
                parser.beginClass(
                        "entity",
                        attributes(
                                "class", SampleEntity.class.getName(),
                                "access", "PROPERTY",
                                "metadata-complete", "true"
                        )
                )
        );

        ClassMetaData metadata =
                (ClassMetaData) parser.currentMetadata();

        assertTrue(
                AccessCode.isProperty(metadata.getAccessType())
        );

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void entityCacheableAttributeIsApplied()
            throws SAXException {

        assertTrue(
                parser.beginClass(
                        "entity",
                        classAttributes("cacheable", "false")
                )
        );

        ClassMetaData metadata =
                (ClassMetaData) parser.currentMetadata();

        assertEquals(
                Boolean.FALSE,
                metadata.getCacheEnabled()
        );

        parser.finishClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, metadata-complete
    @Test
    void metadataCompleteCreatesMetadataWithoutAnnotations()
            throws SAXException {

        ClassMetaData metadata = beginEntity();

        assertNotNull(metadata);
        assertNotNull(
                repository.getCachedMetaData(SampleEntity.class)
        );

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void queryOnlyModeDoesNotPushClassMetadata()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_QUERY);

        assertTrue(
                parser.beginClass(
                        "entity",
                        classAttributes()
                )
        );

        assertNull(parser.currentMetadata());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void duplicateClassIsSkipped() throws SAXException {
        beginEntity();
        parser.finishClass("entity");

        boolean result = parser.beginClass(
                "entity",
                classAttributes()
        );

        assertFalse(result);
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void reentrantClassIsSkipped() throws SAXException {
        parser.addToParseList(SampleEntity.class);

        boolean result = parser.beginClass(
                "entity",
                classAttributes()
        );

        assertFalse(result);
    }

    // Source: Jakarta Persistence 3.2 chapter 3, lifecycle callbacks
    @Test
    void prePersistCallbackIsRegistered()
            throws SAXException {

        beginEntity();

        assertTrue(
                parser.beginElement(
                        "pre-persist",
                        attributes(
                                "method-name", "beforePersist"
                        )
                )
        );

        LifecycleCallbacks[] callbacks =
                callbacksFor(LifecycleEvent.BEFORE_PERSIST);

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);
        assertTrue(
                callbacks[0] instanceof MethodLifecycleCallbacks
        );
    }

    // Source: Jakarta Persistence 3.2 chapter 3, lifecycle callbacks
    @Test
    void postPersistCallbackIsRegistered()
            throws SAXException {

        beginEntity();

        assertTrue(
                parser.beginElement(
                        "post-persist",
                        attributes(
                                "method-name", "afterPersist"
                        )
                )
        );

        LifecycleCallbacks[] callbacks =
                callbacksFor(
                        LifecycleEvent.AFTER_PERSIST_PERFORMED
                );

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);
    }

    // Source: Jakarta Persistence 3.2 chapter 3, lifecycle callbacks
    @Test
    void preRemoveCallbackIsRegistered()
            throws SAXException {

        beginEntity();

        assertTrue(
                parser.beginElement(
                        "pre-remove",
                        attributes(
                                "method-name", "beforeRemove"
                        )
                )
        );

        LifecycleCallbacks[] callbacks =
                callbacksFor(LifecycleEvent.BEFORE_DELETE);

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);
    }

    // Source: Jakarta Persistence 3.2 chapter 3, lifecycle callbacks
    @Test
    void postRemoveCallbackIsRegistered()
            throws SAXException {

        beginEntity();

        assertTrue(
                parser.beginElement(
                        "post-remove",
                        attributes(
                                "method-name", "afterRemove"
                        )
                )
        );

        LifecycleCallbacks[] callbacks =
                callbacksFor(
                        LifecycleEvent.AFTER_DELETE_PERFORMED
                );

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);
    }

    // Source: Jakarta Persistence 3.2 chapter 3, lifecycle callbacks
    @Test
    void preUpdateCallbackIsRegistered()
            throws SAXException {

        beginEntity();

        assertTrue(
                parser.beginElement(
                        "pre-update",
                        attributes(
                                "method-name", "beforeUpdate"
                        )
                )
        );

        LifecycleCallbacks[] callbacks =
                callbacksFor(LifecycleEvent.BEFORE_UPDATE);

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);
    }

    // Source: Jakarta Persistence 3.2 chapter 3, lifecycle callbacks
    @Test
    void postUpdateCallbackIsRegistered()
            throws SAXException {

        beginEntity();

        assertTrue(
                parser.beginElement(
                        "post-update",
                        attributes(
                                "method-name", "afterUpdate"
                        )
                )
        );

        LifecycleCallbacks[] callbacks =
                callbacksFor(
                        LifecycleEvent.AFTER_UPDATE_PERFORMED
                );

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);
    }

    // Source: Jakarta Persistence 3.2 chapter 3, lifecycle callbacks
    @Test
    void postLoadCallbackIsRegistered()
            throws SAXException {

        beginEntity();

        assertTrue(
                parser.beginElement(
                        "post-load",
                        attributes(
                                "method-name", "afterLoad"
                        )
                )
        );

        LifecycleCallbacks[] callbacks =
                callbacksFor(LifecycleEvent.AFTER_LOAD);

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);
    }

    // Source: Jakarta Persistence 3.2 chapter 3, callback methods
    @Test
    void sameMethodCanHandleDifferentEvents()
            throws SAXException {

        beginEntity();

        assertTrue(
                parser.beginElement(
                        "pre-persist",
                        attributes(
                                "method-name", "multipleEvents"
                        )
                )
        );

        assertTrue(
                parser.beginElement(
                        "pre-remove",
                        attributes(
                                "method-name", "multipleEvents"
                        )
                )
        );

        parser.finishClass("entity");

        ClassMetaData metadata =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(metadata);

        assertEquals(
                1,
                metadata.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_PERSIST
                        ).length
        );

        assertEquals(
                1,
                metadata.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_DELETE
                        ).length
        );
    }

    // Source: XMLPersistenceMetaDataParser.startCallback
    @Test
    void callbackIsIgnoredOutsideMetadataMode()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_MAPPING);

        beginEntity();

        assertFalse(
                parser.beginElement(
                        "pre-persist",
                        attributes(
                                "method-name", "beforePersist"
                        )
                )
        );

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startId
    @Test
    void idElementCreatesPrimaryKeyField()
            throws SAXException {

        ClassMetaData metadata = beginEntity();

        FieldMetaData field =
                beginField("id", "name", "id");

        assertNotNull(field);
        assertEquals("id", field.getName());
        assertEquals(Long.class, field.getDeclaredType());
        assertTrue(field.isPrimaryKey());
        assertTrue(field.isExplicit());

        assertSame(
                field,
                metadata.getDeclaredField("id")
        );

        parser.finishElement("id");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startVersion
    @Test
    void versionElementMarksVersionField()
            throws SAXException {

        beginEntity();

        FieldMetaData field =
                beginField("version", "name", "version");

        assertEquals("version", field.getName());
        assertTrue(field.isVersion());
        assertTrue(field.isExplicit());

        parser.finishElement("version");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void basicElementCreatesPersistentField()
            throws SAXException {

        beginEntity();

        FieldMetaData field =
                beginField("basic", "name", "name");

        assertNotNull(field);
        assertEquals(String.class, field.getDeclaredType());
        assertTrue(field.isExplicit());

        assertEquals(
                FieldMetaData.MANAGE_PERSISTENT,
                field.getManagement()
        );

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, attribute access
    @Test
    void fieldLevelPropertyAccessOverridesClassAccess()
            throws SAXException {

        beginEntity();

        FieldMetaData field = beginField(
                "basic",
                "name", "propertyValue",
                "access", "PROPERTY"
        );

        assertTrue(
                AccessCode.isProperty(field.getAccessType())
        );

        assertEquals(
                String.class,
                field.getDeclaredType()
        );

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.getFieldAccess
    @Test
    void fieldAccessDefaultsToClassAccess()
            throws SAXException {

        beginEntity();

        FieldMetaData field =
                beginField("basic", "name", "name");

        assertTrue(
                AccessCode.isField(field.getAccessType())
        );

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void existingFieldMetadataIsReused()
            throws SAXException {

        ClassMetaData metadata = beginEntity();

        FieldMetaData existing =
                metadata.addDeclaredField(
                        "name",
                        String.class
                );

        assertNotNull(existing);

        FieldMetaData parsed =
                beginField("basic", "name", "name");

        assertSame(existing, parsed);

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void fieldsReceiveSequentialListingIndexes()
            throws SAXException {

        beginEntity();

        FieldMetaData first =
                beginField("basic", "name", "first");

        assertEquals(0, first.getListingIndex());

        parser.finishElement("basic");

        FieldMetaData second =
                beginField("basic", "name", "second");

        assertEquals(1, second.getListingIndex());

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void optionalFalseSetsNullException()
            throws SAXException {

        beginEntity();

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "optional", "false"
        );

        assertEquals(
                FieldMetaData.NULL_EXCEPTION,
                field.getNullValue()
        );

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void optionalTrueResetsNullException()
            throws SAXException {

        ClassMetaData metadata = beginEntity();

        FieldMetaData existing =
                metadata.addDeclaredField(
                        "name",
                        String.class
                );

        existing.setNullValue(
                FieldMetaData.NULL_EXCEPTION
        );

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "optional", "true"
        );

        assertEquals(
                FieldMetaData.NULL_UNSET,
                field.getNullValue()
        );

        parser.finishElement("basic");
        parser.finishClass("entity");
    }
}
