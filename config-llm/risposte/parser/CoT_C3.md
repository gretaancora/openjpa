The tests below are designed specifically for Apache OpenJPA 4.3 and Jakarta Persistence 3.2, using only the three supplied files.

The approach is to test the parser's observable behavior through its metadata repository, without reflection, a database, an EntityManagerFactory, or a complete XML document.

The expected results come from the supplied implementation in code.txt, the APIs in api.txt, and the specification and schema in spec.txt.

Step 1. Methods, inputs, and state dependencies

1. startSequenceGenerator(Attributes attrs)

This method processes a sequence-generator declaration.

Its inputs are the SAX attributes:

name
sequence-name
initial-value
allocation-size
schema
catalog

It depends on:

The parser mode and mapping-override setting.
The metadata repository.
The current class element, if any.
The current source location.

It returns false without creating metadata when mapping overrides are disabled.

Otherwise, it creates or replaces SequenceMetaData, applies defaults of 1 and 50, and distinguishes native sequence names from OpenJPA plugin strings.

2. startClass(String elem, Attributes attrs)

This method processes an entity, mapped-superclass, or embeddable declaration.

Its inputs include:

The XML element name.
The Java class name.
The XML entity name.
The access type.
The metadata-complete flag.
The cacheable flag.

It depends on:

The parser mode.
Previously registered class metadata.
The active parse list.
The annotation parser.
The metadata repository.

It creates or updates ClassMetaData, handles duplicate and reentrant declarations, applies class-specific settings, and pushes the metadata onto the parser's element stack.

3. startCallback(MetaDataTag callback, Attributes attrs)

This private method registers lifecycle callback metadata.

Its inputs are the callback event and the method-name attribute.

It depends on:

Metadata mode.
The current class.
The current listener, if any.
Previously collected callbacks.
Callback configuration options.
The active parse list.

It returns false when callback parsing is disabled or the callback event is unsupported.

For valid callbacks, it constructs a lifecycle callback adapter and registers it for the appropriate event.

The tests reach it through startClassElement, then call endClass to store the callbacks in LifecycleMetaData.

4. parseField(Attributes attrs)

This private method obtains or creates field metadata.

Its principal inputs are:

name
access

It depends on:

The current ClassMetaData.
Existing declared field metadata.
The class access type.
The metadata repository's defaults.
Metadata and mapping modes.
The current field-listing position.

It resolves the backing Java member, creates metadata when necessary, updates access information, records listing order, and pushes the field onto the parser stack.

The tests reach it through id, version, and basic elements handled by startClassElement.

Step 2. Test objects and construction

The test fixture requires four main objects.

Object	Construction
Configuration	new OpenJPAConfigurationImpl(false)
Repository	Obtained through the configuration
Parser	new XMLPersistenceMetaDataParser(configuration)
SAX attributes	new AttributesImpl()

A static nested SampleEntity provides real Java fields, JavaBean properties, and lifecycle callback methods.

A small parser subclass exposes protected methods through package-access test helpers. This is ordinary Java inheritance, not reflection.

Each test uses a fresh fixture to avoid interference from cached metadata and parser state.

For class-based tests, metadata-complete="true" prevents annotation parsing from affecting the expected results.

Step 3. Test cases

The suite covers the following cases.

Method	Cases
startSequenceGenerator	Mapping mode disabled; default values; explicit values; native sequence; plugin sequence; duplicate generator; class scope; invalid numeric attribute
startClass	Entity metadata; mapped superclass; embeddable; property access; cacheable flag; metadata-complete; query-only mode; duplicate class; reentrant class
startCallback	Pre-persist; post-persist; pre-remove; post-remove; pre-update; post-update; post-load; multiple events on one method; metadata mode disabled
parseField	ID field; version field; basic field; property access; field-level access override; existing field metadata; listing order; optional basic attribute
Step 4. Expected results and their sources

The principal assertions are:

Sequence generators: Mapping-disabled calls return false. Successful calls return true and create repository metadata. Missing numeric attributes default to 1 and 50. Invalid integer values cause NumberFormatException. These expectations follow startSequenceGenerator and the sequence-generator schema type.

Class declarations: Entities are registered as managed classes. Mapped superclasses are abstract and embedded-only. Embeddables are marked embeddable and embedded-only. XML access and cache settings are applied. These expectations follow startClass and the corresponding Jakarta Persistence XML overriding rules.

Lifecycle callbacks: Each recognized XML callback creates metadata for the corresponding lifecycle event. A method may serve multiple different events. These expectations follow startCallback, storeCallbacks, and Jakarta Persistence chapter 3.

Fields: An id becomes a primary key, a version becomes a version field, and a basic becomes explicitly persistent. Field-level XML access overrides class access. These expectations follow parseField, startId, startVersion, startStrategy, and the XML overriding rules.

An important distinction is that the tests verify the supplied OpenJPA implementation, not hypothetical behavior. For example, the parser explicitly replaces an existing sequence generator, even though duplicate XML generator declarations across mapping files have undefined behavior under the specification.

Step 5. Complete test class

The following is one Java source file.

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

Step 6. API and accessibility review

The class uses the following accessibility rules.

Protected parser methods: Exposed through TestParser, a subclass of XMLPersistenceMetaDataParser.
Private parser methods: Never called directly. They are reached through the parser's normal dispatch methods.
Metadata constructors: Not called directly. Metadata objects are created through MetaDataRepository.
SAX attributes: Constructed using the standard Java AttributesImpl implementation.
Assertions: Use JUnit Jupiter exclusively.
Mockito: Not required.
Reflection: Not used by the test code.
Database: Not required.
Complete XML documents: Not required.

The supplied files establish the OpenJPA methods used by the tests and their declared accessibility. The tests also use standard Java 17 SAX classes and JUnit Jupiter.

Verification limitation: This is a source-level review against the supplied files, not a successful compilation or test execution against the OpenJPA 4.3 binaries. In particular, the exact runtime initialization behavior of the metadata repository and the callback event mapping cannot be fully verified from the supplied excerpts alone.

The resulting suite exercises all four requested methods, including both private methods through the parser's XML-element dispatch path.
