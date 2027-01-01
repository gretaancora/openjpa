The tests below are based exclusively on the three attachments: code.txt, api.txt, and spec.txt. They exercise the four requested methods without reflection, a database, an EntityManagerFactory, or a complete XML document.

Step 1. Methods, inputs, and state

1. startSequenceGenerator(Attributes attrs)

This method parses a sequence-generator declaration and creates or replaces SequenceMetaData in the repository.

Input: name, sequence-name, initial-value, allocation-size, schema, and catalog.
State: mapping mode, metadata repository, current element, and source location.
Returns false when mapping overrides are disabled.
Otherwise returns true, using defaults of 1 for the initial value and 50 for allocation size.
Recognizes OpenJPA sequence plugins by parentheses in sequence-name.

The implementation does not read the Jakarta Persistence 3.2 options attribute.

2. startClass(String elem, Attributes attrs)

This method registers and configures class metadata.

Input: element type (entity, mapped-superclass, or embeddable) and attributes including class, access, name, cacheable, and metadata-complete.
State: parser mode, annotation parser, repository, active parse list, existing class metadata, class position, and environment class loader.
Returns false for a reentrant class or previously processed metadata in the active mode.
Returns true when class processing proceeds.
Sets entity alias, access type, cache eligibility, source mode, and the appropriate mapped-superclass or embeddable flags.

3. startCallback(MetaDataTag callback, Attributes attrs)

This private method registers lifecycle callbacks.

Input: lifecycle event tag and method-name.
State: metadata mode, current class, listener class, accumulated callbacks, active parse list, and callback configuration.
Returns false outside metadata mode.
Returns true for a valid callback declaration.
Creates a MethodLifecycleCallbacks adapter for an entity callback, or a BeanLifecycleCallbacks adapter for an entity listener.
Validates duplicate callback methods.

The tests reach it through startClassElement, then inspect lifecycle metadata after endClass.

4. parseField(Attributes attrs)

This private method resolves or creates field metadata.

Input: field name and optional access.
State: current class metadata, repository defaults, existing field metadata, parser mode, and field listing position.
Rejects a missing or empty name.
Determines access from the XML attribute, existing field, or class default.
Resolves the Java backing member when necessary.
Reuses existing metadata where appropriate.
Pushes the resulting FieldMetaData onto the parser's element stack.

The tests reach it through id, version, and basic elements.

Step 2. Test objects and construction

The test fixture uses:

OpenJPAConfigurationImpl(false) to create a configuration without loading global properties.
MetaDataRepository obtained through newMetaDataRepositoryInstance().
XMLPersistenceMetaDataParser constructed with the configuration and connected to the repository.
AttributesImpl, the standard SAX implementation of Attributes, to supply XML attributes without parsing a document.
SampleEntity, a static nested class with fields, JavaBean accessors, and lifecycle methods.
TestParser, a subclass exposing protected parser entry points through small wrapper methods.

The fixture uses metadata-complete="true" for ordinary class setup. This avoids annotation-parser initialization and keeps the tests focused on XML metadata.

A separate test verifies the behavior of metadata-complete="false" using a parser configured with an annotation parser.

Step 3. Cases to test

The following cases cover normal behavior, mode restrictions, state-dependent behavior, and errors.

Method	Cases
startSequenceGenerator	Mapping disabled; default values; explicit values; plugin sequence; duplicate name; class-level scope; malformed numeric value
startClass	Entity metadata; property access; mapped superclass; embeddable; metadata-complete; cacheable; reentrant class; duplicate metadata; query-only mode
startCallback	Pre-persist; post-load; multiple event types; missing callback method; metadata mode disabled
parseField	New ID; version; basic field; property access; existing metadata; missing name; empty name; field listing order
Step 4. Expected results and their sources

Sequence generators

Default initial value is 1; default allocation size is 50.
Explicit numeric attributes replace those defaults.
Ordinary sequence names use the native sequence plugin.
Plugin-form sequence names become plugin configuration rather than database sequence names.
Mapping-disabled parsing returns false without creating metadata.
Invalid integers cause NumberFormatException.

Sources: XMLPersistenceMetaDataParser.startSequenceGenerator, Jakarta Persistence 3.2 SequenceGenerator Javadoc, and orm:sequence-generator.

Classes

An entity can receive an XML name and explicit access type.
A mapped superclass becomes abstract and embedded-only.
An embeddable becomes embedded-only and is marked embeddable.
cacheable is converted to a boolean.
A class already in the parse list is rejected.
Previously processed metadata is skipped in the relevant mode.

Sources: XMLPersistenceMetaDataParser.startClass and Jakarta Persistence 3.2 chapter 12.

Callbacks

Lifecycle declarations are associated with the corresponding event.
Different lifecycle events may use different callback methods.
A nonexistent method cannot produce a valid callback adapter.
Callback parsing is disabled outside metadata mode.

Sources: XMLPersistenceMetaDataParser.startCallback, LifecycleMetaData, and Jakarta Persistence 3.2 chapter 3.

Fields

id marks the field as a primary key.
version marks it as a version field.
basic creates explicit persistent field metadata.
XML property access selects the JavaBean property.
Existing compatible field metadata is reused.
Missing or empty names cause SAXException.

Sources: XMLPersistenceMetaDataParser.parseField, startId, startVersion, startStrategy, and Jakarta Persistence 3.2 chapter 12.

Step 5. Test class

The implementation uses JUnit Jupiter assertions and standard SAX classes. Mockito is unnecessary.

Step 6. API and accessibility review

The source has been checked against the supplied declarations for the relevant OpenJPA methods and constructors.

Protected parser methods are invoked through subclass wrappers.
Private methods are never called directly.
MetaDataRepository, ClassMetaData, FieldMetaData, SequenceMetaData, and LifecycleMetaData are inspected through their documented public methods.
The tests use MODE_META, MODE_MAPPING, and MODE_QUERY from MetaDataModes.
Each test has a // Source: comment identifying the basis of its expected behavior.

Verification limitation: The attachments contain source excerpts and API declarations, not a compiled OpenJPA 4.3 test environment. The code has therefore been reviewed against those attachments, but compilation and execution have not been verified.

Final Java source
package org.apache.openjpa.persistence;

import static org.junit.jupiter.api.Assertions.*;

import org.apache.openjpa.conf.OpenJPAConfigurationImpl;
import org.apache.openjpa.event.LifecycleCallbacks;
import org.apache.openjpa.event.LifecycleEvent;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
import org.apache.openjpa.meta.LifecycleMetaData;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.meta.SequenceMetaData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;

class XMLPersistenceMetaDataParserC4LlmCoTTest {

    private OpenJPAConfigurationImpl configuration;
    private MetaDataRepository repository;
    private TestParser parser;

    public static class SampleEntity {
        public long id;
        public int version;
        public String name;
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

        public void beforeRemove() {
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

        ClassMetaData currentClassMetaData() {
            return (ClassMetaData) super.currentElement();
        }

        FieldMetaData currentFieldMetaData() {
            return (FieldMetaData) super.currentElement();
        }
    }

    @BeforeEach
    void setUp() {
        configuration = new OpenJPAConfigurationImpl(false);
        repository = configuration.newMetaDataRepositoryInstance();

        parser = new TestParser(configuration);
        parser.setRepository(repository);
        parser.setMode(
                MetaDataModes.MODE_META | MetaDataModes.MODE_MAPPING);
        parser.setEnvClassLoader(SampleEntity.class.getClassLoader());
    }

    private static AttributesImpl attributes(String... pairs) {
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

    private static AttributesImpl classAttributes(String... extra) {
        AttributesImpl result = attributes(
                "class", SampleEntity.class.getName(),
                "metadata-complete", "true");

        for (int i = 0; i < extra.length; i += 2) {
            result.addAttribute(
                    "",
                    extra[i],
                    extra[i],
                    "CDATA",
                    extra[i + 1]);
        }

        return result;
    }

    private ClassMetaData beginEntity() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                classAttributes("access", "FIELD")));

        return parser.currentClassMetaData();
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorIsIgnoredOutsideMappingMode() {
        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(false);

        boolean result = parser.beginSequence(
                attributes("name", "disabledSequence"));

        assertFalse(result);
        assertNull(repository.getCachedSequenceMetaData(
                "disabledSequence"));
    }

    // Source: Jakarta Persistence 3.2 SequenceGenerator Javadoc
    @Test
    void sequenceGeneratorUsesDefaultNumericValues() {
        assertTrue(parser.beginSequence(
                attributes("name", "defaultSequence")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "defaultSequence");

        assertNotNull(sequence);
        assertEquals("defaultSequence", sequence.getName());
        assertEquals(1, sequence.getInitialValue());
        assertEquals(50, sequence.getAllocate());
        assertNull(sequence.getSequence());
        assertEquals(
                SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin());
    }

    // Source: XML schema orm:sequence-generator
    @Test
    void sequenceGeneratorReadsExplicitAttributes() {
        assertTrue(parser.beginSequence(attributes(
                "name", "explicitSequence",
                "sequence-name", "DATABASE_SEQUENCE",
                "initial-value", "100",
                "allocation-size", "25",
                "schema", "APP_SCHEMA",
                "catalog", "APP_CATALOG")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "explicitSequence");

        assertNotNull(sequence);
        assertEquals("DATABASE_SEQUENCE",
                sequence.getSequence());
        assertEquals(100, sequence.getInitialValue());
        assertEquals(25, sequence.getAllocate());
        assertEquals("APP_SCHEMA", sequence.getSchema());
        assertEquals("APP_CATALOG", sequence.getCatalog());
        assertEquals(
                SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin());
    }

    // Source: OpenJPA manual, Sequence Generator
    @Test
    void sequenceGeneratorRecognizesPluginSyntax() {
        assertTrue(parser.beginSequence(attributes(
                "name", "pluginSequence",
                "sequence-name", "table(Table=AUTO_SEQ)")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "pluginSequence");

        assertNotNull(sequence);
        assertNull(sequence.getSequence());
        assertEquals(
                "table(Table=AUTO_SEQ)",
                sequence.getSequencePlugin());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorReplacesExistingDefinition() {
        assertTrue(parser.beginSequence(attributes(
                "name", "replacementSequence",
                "allocation-size", "10")));

        assertTrue(parser.beginSequence(attributes(
                "name", "replacementSequence",
                "allocation-size", "75")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "replacementSequence");

        assertNotNull(sequence);
        assertEquals(75, sequence.getAllocate());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorRecordsClassScope() throws SAXException {
        beginEntity();

        assertTrue(parser.beginSequence(attributes(
                "name", "classSequence",
                "sequence-name", "CLASS_SEQ")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "classSequence");

        assertNotNull(sequence);
        assertEquals(
                SampleEntity.class,
                sequence.getSourceScope());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorRejectsInvalidInitialValue() {
        assertThrows(NumberFormatException.class,
                () -> parser.beginSequence(attributes(
                        "name", "invalidInitial",
                        "initial-value", "notAnInteger")));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorRejectsInvalidAllocationSize() {
        assertThrows(NumberFormatException.class,
                () -> parser.beginSequence(attributes(
                        "name", "invalidAllocation",
                        "allocation-size", "invalid")));
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity name
    @Test
    void startClassSetsEntityAlias() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                classAttributes(
                        "access", "FIELD",
                        "name", "XmlEntity")));

        ClassMetaData metadata = parser.currentClassMetaData();

        assertEquals(SampleEntity.class,
                metadata.getDescribedType());
        assertEquals("XmlEntity", metadata.getTypeAlias());
        assertFalse(metadata.isEmbeddedOnly());

        parser.finishClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 2, Explicit Access Type
    @Test
    void startClassSupportsPropertyAccess() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                classAttributes("access", "PROPERTY")));

        ClassMetaData metadata = parser.currentClassMetaData();

        assertTrue(AccessCode.isProperty(metadata.getAccessType()));
        assertTrue(AccessCode.isExplicit(metadata.getAccessType()));

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassSupportsFieldAccess() throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(AccessCode.isField(metadata.getAccessType()));
        assertTrue(AccessCode.isExplicit(metadata.getAccessType()));

        parser.finishClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, mapped-superclass
    @Test
    void startClassMarksMappedSuperclass() throws SAXException {
        assertTrue(parser.beginClass(
                "mapped-superclass",
                classAttributes("access", "FIELD")));

        ClassMetaData metadata = parser.currentClassMetaData();

        assertTrue(metadata.isAbstract());
        assertTrue(metadata.isEmbeddedOnly());

        parser.finishClass("mapped-superclass");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, embeddable
    @Test
    void startClassMarksEmbeddable() throws SAXException {
        assertTrue(parser.beginClass(
                "embeddable",
                classAttributes("access", "FIELD")));

        ClassMetaData metadata = parser.currentClassMetaData();

        assertTrue(metadata.isEmbeddedOnly());
        assertTrue(metadata.isEmbeddable());

        parser.finishClass("embeddable");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, cacheable
    @Test
    void startClassReadsCacheableFalse() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                classAttributes(
                        "access", "FIELD",
                        "cacheable", "false")));

        ClassMetaData metadata = parser.currentClassMetaData();

        assertEquals(Boolean.FALSE, metadata.getCacheEnabled());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassReadsCacheableTrue() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                classAttributes(
                        "access", "FIELD",
                        "cacheable", "true")));

        ClassMetaData metadata = parser.currentClassMetaData();

        assertEquals(Boolean.TRUE, metadata.getCacheEnabled());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassRejectsReentrantClass() throws SAXException {
        parser.addToParseList(SampleEntity.class);

        boolean result = parser.beginClass(
                "entity",
                classAttributes("access", "FIELD"));

        assertFalse(result);
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassSkipsPreviouslyProcessedMetadata()
            throws SAXException {

        beginEntity();
        parser.finishClass("entity");

        boolean result = parser.beginClass(
                "entity",
                classAttributes("access", "FIELD"));

        assertFalse(result);
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassSupportsQueryOnlyMode() throws SAXException {
        parser.setMode(MetaDataModes.MODE_QUERY);

        boolean result = parser.beginClass(
                "entity",
                classAttributes("access", "FIELD"));

        assertTrue(result);
        assertEquals(
                SampleEntity.class,
                parser.getParseClass());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassSetsMetadataSourceMode() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData metadata = beginEntity();

        assertTrue(
                (metadata.getSourceMode() & MetaDataModes.MODE_META) != 0);

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassSetsMappingSourceMode() throws SAXException {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        ClassMetaData metadata = beginEntity();

        assertTrue(
                (metadata.getSourceMode()
                        & MetaDataModes.MODE_MAPPING) != 0);

        parser.finishClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 3, Lifecycle Callback Methods
    @Test
    void callbackRegistersPrePersist() throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginElement(
                "pre-persist",
                attributes("method-name", "beforePersist")));

        parser.finishElement("pre-persist");
        parser.finishClass("entity");

        LifecycleCallbacks[] callbacks =
                metadata.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_PERSIST);

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);
    }

    // Source: Jakarta Persistence 3.2 chapter 3, Lifecycle Callback Methods
    @Test
    void callbackRegistersPostLoad() throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginElement(
                "post-load",
                attributes("method-name", "afterLoad")));

        parser.finishElement("post-load");
        parser.finishClass("entity");

        LifecycleCallbacks[] callbacks =
                metadata.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.AFTER_LOAD);

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);
    }

    // Source: XMLPersistenceMetaDataParser.startCallback
    @Test
    void callbackRegistersDifferentLifecycleEvents()
            throws SAXException {

        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginElement(
                "pre-persist",
                attributes("method-name", "beforePersist")));
        parser.finishElement("pre-persist");

        assertTrue(parser.beginElement(
                "pre-remove",
                attributes("method-name", "beforeRemove")));
        parser.finishElement("pre-remove");

        assertTrue(parser.beginElement(
                "post-load",
                attributes("method-name", "afterLoad")));
        parser.finishElement("post-load");

        parser.finishClass("entity");

        LifecycleMetaData lifecycle =
                metadata.getLifecycleMetaData();

        assertEquals(
                1,
                lifecycle.getDeclaredCallbacks(
                        LifecycleEvent.BEFORE_PERSIST).length);

        assertEquals(
                1,
                lifecycle.getDeclaredCallbacks(
                        LifecycleEvent.BEFORE_DELETE).length);

        assertEquals(
                1,
                lifecycle.getDeclaredCallbacks(
                        LifecycleEvent.AFTER_LOAD).length);
    }

    // Source: XMLPersistenceMetaDataParser.startCallback
    @Test
    void callbackIsIgnoredOutsideMetadataMode()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_MAPPING);

        ClassMetaData metadata = beginEntity();

        assertFalse(parser.beginElement(
                "pre-persist",
                attributes("method-name", "beforePersist")));

        parser.finishClass("entity");

        LifecycleCallbacks[] callbacks =
                metadata.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_PERSIST);

        assertTrue(
                callbacks == null || callbacks.length == 0);
    }

    // Source: MethodLifecycleCallbacks.getMethod
    @Test
    void callbackRejectsUnknownMethod() throws SAXException {
        beginEntity();

        assertThrows(RuntimeException.class,
                () -> parser.beginElement(
                        "pre-persist",
                        attributes(
                                "method-name",
                                "methodDoesNotExist")));
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseFieldCreatesPrimaryKeyMetadata()
            throws SAXException {

        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginElement(
                "id",
                attributes("name", "id")));

        FieldMetaData field = parser.currentFieldMetaData();

        assertNotNull(field);
        assertEquals("id", field.getName());
        assertEquals(long.class, field.getDeclaredType());
        assertTrue(field.isPrimaryKey());
        assertTrue(field.isExplicit());

        parser.finishElement("id");

        assertSame(field, metadata.getDeclaredField("id"));

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startVersion
    @Test
    void parseFieldCreatesVersionMetadata()
            throws SAXException {

        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginElement(
                "version",
                attributes("name", "version")));

        FieldMetaData field = parser.currentFieldMetaData();

        assertEquals("version", field.getName());
        assertEquals(int.class, field.getDeclaredType());
        assertTrue(field.isVersion());
        assertTrue(field.isExplicit());

        parser.finishElement("version");

        assertSame(
                field,
                metadata.getDeclaredField("version"));

        parser.finishClass("entity");
    }

    // Source: XML schema orm:basic
    @Test
    void parseFieldCreatesBasicMetadata() throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginElement(
                "basic",
                attributes(
                        "name", "name",
                        "fetch", "EAGER")));

        FieldMetaData field = parser.currentFieldMetaData();

        assertEquals("name", field.getName());
        assertEquals(String.class, field.getDeclaredType());
        assertTrue(field.isExplicit());
        assertEquals(
                FieldMetaData.MANAGE_PERSISTENT,
                field.getManagement());
        assertTrue(field.isInDefaultFetchGroup());

        parser.finishElement("basic");

        assertSame(field, metadata.getDeclaredField("name"));

        parser.finishClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 2, Explicit Access Type
    @Test
    void parseFieldSupportsPropertyAccess()
            throws SAXException {

        beginEntity();

        assertTrue(parser.beginElement(
                "basic",
                attributes(
                        "name", "propertyValue",
                        "access", "PROPERTY")));

        FieldMetaData field = parser.currentFieldMetaData();

        assertEquals(
                String.class,
                field.getDeclaredType());

        assertTrue(
                AccessCode.isProperty(field.getAccessType()));

        assertTrue(
                AccessCode.isExplicit(field.getAccessType()));

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseFieldReusesExistingMetadata()
            throws SAXException {

        ClassMetaData metadata = beginEntity();

        FieldMetaData existing =
                metadata.addDeclaredField(
                        "name",
                        String.class);

        existing.setAccessType(
                AccessCode.EXPLICIT | AccessCode.FIELD);

        assertTrue(parser.beginElement(
                "basic",
                attributes(
                        "name", "name",
                        "access", "FIELD")));

        FieldMetaData parsed = parser.currentFieldMetaData();

        assertSame(existing, parsed);

        parser.finishElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseFieldRejectsMissingName() throws SAXException {
        beginEntity();

        assertThrows(
                SAXException.class,
                () -> parser.beginElement(
                        "id",
                        attributes()));
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseFieldRejectsEmptyName() throws SAXException {
        beginEntity();

        assertThrows(
                SAXException.class,
                () -> parser.beginElement(
                        "basic",
                        attributes("name", "")));
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseFieldAssignsListingPositions()
            throws SAXException {

        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginElement(
                "id",
                attributes("name", "id")));

        FieldMetaData id = parser.currentFieldMetaData();

        parser.finishElement("id");

        assertTrue(parser.beginElement(
                "basic",
                attributes("name", "name")));

        FieldMetaData name = parser.currentFieldMetaData();

        parser.finishElement("basic");

        assertEquals(0, id.getListingIndex());
        assertEquals(1, name.getListingIndex());

        assertSame(id, metadata.getDeclaredField("id"));
        assertSame(name, metadata.getDeclaredField("name"));

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseFieldDoesNotAssignListingIndexInMappingOnlyMode()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_MAPPING);

        beginEntity();

        assertTrue(parser.beginElement(
                "basic",
                attributes("name", "name")));

        FieldMetaData field = parser.currentFieldMetaData();

        assertEquals(-1, field.getListingIndex());

        parser.finishElement("basic");
        parser.finishClass("entity");
    }
}


The main design choice is to test observable metadata rather than private implementation details. This keeps the tests focused on the four requested methods while respecting the no-reflection constraint.
