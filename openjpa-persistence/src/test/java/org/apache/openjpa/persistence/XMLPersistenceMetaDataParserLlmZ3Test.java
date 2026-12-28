package org.apache.openjpa.persistence;

import org.apache.openjpa.conf.OpenJPAConfigurationImpl;
import org.apache.openjpa.event.LifecycleCallbacks;
import org.apache.openjpa.event.LifecycleEvent;
import org.apache.openjpa.event.MethodLifecycleCallbacks;
import org.apache.openjpa.lib.meta.SourceTracker;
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

import static org.junit.jupiter.api.Assertions.*;

class XMLPersistenceMetaDataParserLlmZ3Test {

    private OpenJPAConfigurationImpl configuration;
    private MetaDataRepository repository;
    private TestParser parser;

    public static class SampleEntity {
        private Long id;
        private String name;
        private String description;
        private int version;
        private String temporary;

        public SampleEntity() {
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public int getVersion() {
            return version;
        }

        public void setVersion(int version) {
            this.version = version;
        }

        public String getTemporary() {
            return temporary;
        }

        public void setTemporary(String temporary) {
            this.temporary = temporary;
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

    public static class SampleMappedSuperclass {
        private Long id;

        public SampleMappedSuperclass() {
        }
    }

    public static class SampleEmbeddable {
        private String value;

        public SampleEmbeddable() {
        }
    }

    private static class TestParser extends XMLPersistenceMetaDataParser {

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

        Object activeElement() {
            return super.currentElement();
        }
    }

    private static Attributes attributes(String... pairs) {
        if (pairs.length % 2 != 0) {
            throw new IllegalArgumentException(
                    "Attributes must be supplied as name/value pairs");
        }

        AttributesImpl result = new AttributesImpl();

        for (int i = 0; i < pairs.length; i += 2) {
            result.addAttribute(
                    "",
                    pairs[i],
                    pairs[i],
                    "CDATA",
                    pairs[i + 1]
            );
        }

        return result;
    }

    private static Attributes classAttributes(
            Class<?> type, String... additional) {

        String[] pairs = new String[additional.length + 4];

        pairs[0] = "class";
        pairs[1] = type.getName();
        pairs[2] = "metadata-complete";
        pairs[3] = "true";

        System.arraycopy(
                additional, 0, pairs, 4, additional.length);

        return attributes(pairs);
    }

    private ClassMetaData beginEntity() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                classAttributes(
                        SampleEntity.class,
                        "access", "FIELD"
                )
        ));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        return meta;
    }

    private FieldMetaData beginField(
            String element, String... pairs) throws SAXException {

        assertTrue(parser.beginElement(
                element, attributes(pairs)));

        assertInstanceOf(
                FieldMetaData.class,
                parser.activeElement()
        );

        return (FieldMetaData) parser.activeElement();
    }

    @BeforeEach
    void setUp() {
        configuration = new OpenJPAConfigurationImpl(false);

        // Explicitly configure the JPA metadata factory before
        // creating the repository. With global properties disabled,
        // the factory plugin would otherwise be unconfigured.
        configuration.setMetaDataFactory(
                PersistenceMetaDataFactory.class.getName());

        repository =
                configuration.newMetaDataRepositoryInstance();

        repository.setValidate(
                MetaDataRepository.VALIDATE_NONE);

        parser = new TestParser(configuration);
        parser.setRepository(repository);
        parser.setAnnotationParser(null);
        parser.setMode(
                MetaDataModes.MODE_META
                        | MetaDataModes.MODE_MAPPING
        );
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator; Jakarta Persistence 3.2 SequenceGenerator Javadoc.
    @Test
    void sequenceGeneratorParsesExplicitAttributes() {
        Attributes attrs = attributes(
                "name", "orderGenerator",
                "sequence-name", "ORDER_SEQUENCE",
                "initial-value", "100",
                "allocation-size", "25",
                "schema", "APP",
                "catalog", "MAIN"
        );

        assertTrue(parser.beginSequence(attrs));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "orderGenerator");

        assertNotNull(sequence);
        assertEquals("orderGenerator", sequence.getName());
        assertEquals("ORDER_SEQUENCE", sequence.getSequence());
        assertEquals(100, sequence.getInitialValue());
        assertEquals(25, sequence.getAllocate());
        assertEquals("APP", sequence.getSchema());
        assertEquals("MAIN", sequence.getCatalog());
        assertEquals(
                SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin()
        );
        assertEquals(
                SourceTracker.SRC_XML,
                sequence.getSourceType()
        );
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator; XML schema orm_3_2.xsd sequence-generator type.
    @Test
    void sequenceGeneratorAppliesDefaultNumericValues() {
        assertTrue(parser.beginSequence(attributes(
                "name", "defaultGenerator",
                "sequence-name", "DEFAULT_SEQUENCE"
        )));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "defaultGenerator");

        assertNotNull(sequence);
        assertEquals(1, sequence.getInitialValue());
        assertEquals(50, sequence.getAllocate());
        assertEquals(
                "DEFAULT_SEQUENCE",
                sequence.getSequence()
        );
        assertEquals(
                SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin()
        );
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator; OpenJPA manual, Sequence Generator.
    @Test
    void sequenceGeneratorRecognizesPluginSyntax() {
        assertTrue(parser.beginSequence(attributes(
                "name", "pluginGenerator",
                "sequence-name", "table(Table=ORDER_SEQ)",
                "allocation-size", "100"
        )));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "pluginGenerator");

        assertNotNull(sequence);
        assertEquals(
                "table(Table=ORDER_SEQ)",
                sequence.getSequencePlugin()
        );
        assertNull(sequence.getSequence());
        assertEquals(100, sequence.getAllocate());
        assertEquals(1, sequence.getInitialValue());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator; OpenJPA manual, Named Seq Sequence.
    @Test
    void sequenceGeneratorRecognizesPluginWithoutProperties() {
        assertTrue(parser.beginSequence(attributes(
                "name", "tableGenerator",
                "sequence-name", "table()"
        )));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "tableGenerator");

        assertNotNull(sequence);
        assertEquals(
                "table",
                sequence.getSequencePlugin()
        );
        assertNull(sequence.getSequence());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator and isMappingOverrideMode.
    @Test
    void sequenceGeneratorIsIgnoredOutsideMappingOverrideMode() {
        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(false);

        assertFalse(parser.beginSequence(attributes(
                "name", "ignoredGenerator",
                "sequence-name", "IGNORED_SEQUENCE"
        )));

        assertNull(repository.getCachedSequenceMetaData(
                "ignoredGenerator"));
    }

    // Source: XMLPersistenceMetaDataParser.isMappingOverrideMode and startSequenceGenerator.
    @Test
    void sequenceGeneratorIsAcceptedWithMappingOverrideEnabled() {
        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(true);

        assertTrue(parser.beginSequence(attributes(
                "name", "overrideGenerator",
                "sequence-name", "OVERRIDE_SEQUENCE"
        )));

        assertNotNull(repository.getCachedSequenceMetaData(
                "overrideGenerator"));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator; Jakarta Persistence 3.2 XML Overriding Rules, sequence-generator.
    @Test
    void sequenceGeneratorOverridesExistingDefinition() {
        repository.addSequenceMetaData(
                "existingGenerator");

        assertTrue(parser.beginSequence(attributes(
                "name", "existingGenerator",
                "sequence-name", "NEW_SEQUENCE",
                "initial-value", "20",
                "allocation-size", "10"
        )));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "existingGenerator");

        assertNotNull(sequence);
        assertEquals("NEW_SEQUENCE", sequence.getSequence());
        assertEquals(20, sequence.getInitialValue());
        assertEquals(10, sequence.getAllocate());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator; XML schema orm_3_2.xsd sequence-generator type.
    @Test
    void sequenceGeneratorRejectsNonNumericInitialValue() {
        assertThrows(
                NumberFormatException.class,
                () -> parser.beginSequence(attributes(
                        "name", "invalidInitial",
                        "sequence-name", "TEST_SEQUENCE",
                        "initial-value", "invalid"
                ))
        );
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator; XML schema orm_3_2.xsd sequence-generator type.
    @Test
    void sequenceGeneratorRejectsNonNumericAllocationSize() {
        assertThrows(
                NumberFormatException.class,
                () -> parser.beginSequence(attributes(
                        "name", "invalidAllocation",
                        "sequence-name", "TEST_SEQUENCE",
                        "allocation-size", "invalid"
                ))
        );
    }

    // Source: XMLPersistenceMetaDataParser.startClass; Jakarta Persistence 3.2 XML Overriding Rules, entity name and cacheable.
    @Test
    void startClassCreatesEntityMetadata() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                classAttributes(
                        SampleEntity.class,
                        "access", "FIELD",
                        "name", "CustomerAlias",
                        "cacheable", "true"
                )
        ));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertEquals(
                SampleEntity.class,
                meta.getDescribedType()
        );
        assertEquals("CustomerAlias", meta.getTypeAlias());
        assertEquals(Boolean.TRUE, meta.getCacheEnabled());
        assertFalse(meta.isEmbeddedOnly());
        assertFalse(meta.isAbstract());
        assertEquals(
                SourceTracker.SRC_XML,
                meta.getSourceType()
        );
        assertTrue(
                (meta.getSourceMode() & MetaDataModes.MODE_META) != 0
        );
        assertTrue(
                (meta.getSourceMode() & MetaDataModes.MODE_MAPPING) != 0
        );
    }

    // Source: XMLPersistenceMetaDataParser.startClass and toAccessType; Jakarta Persistence 3.2 chapter 2, Explicit Access Type.
    @Test
    void startClassSupportsExplicitPropertyAccess()
            throws SAXException {

        assertTrue(parser.beginClass(
                "entity",
                classAttributes(
                        SampleEntity.class,
                        "access", "PROPERTY"
                )
        ));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertTrue(AccessCode.isProperty(meta));
        assertTrue(meta.isExplicitAccess());
    }

    // Source: XMLPersistenceMetaDataParser.startClass and toAccessType; XML schema orm_3_2.xsd access-type.
    @Test
    void startClassSupportsExplicitFieldAccess()
            throws SAXException {

        assertTrue(parser.beginClass(
                "entity",
                classAttributes(
                        SampleEntity.class,
                        "access", "FIELD"
                )
        ));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertTrue(AccessCode.isField(meta));
        assertTrue(meta.isExplicitAccess());
    }

    // Source: XMLPersistenceMetaDataParser.startClass; Jakarta Persistence 3.2 XML Overriding Rules, mapped-superclass.
    @Test
    void startClassMarksMappedSuperclass()
            throws SAXException {

        assertTrue(parser.beginClass(
                "mapped-superclass",
                classAttributes(
                        SampleMappedSuperclass.class,
                        "access", "FIELD"
                )
        ));

        ClassMetaData meta =
                repository.getCachedMetaData(
                        SampleMappedSuperclass.class);

        assertNotNull(meta);
        assertTrue(meta.isAbstract());
        assertTrue(meta.isEmbeddedOnly());
    }

    // Source: XMLPersistenceMetaDataParser.startClass; XML schema orm_3_2.xsd embeddable type.
    @Test
    void startClassMarksEmbeddable() throws SAXException {
        assertTrue(parser.beginClass(
                "embeddable",
                classAttributes(
                        SampleEmbeddable.class,
                        "access", "FIELD"
                )
        ));

        ClassMetaData meta =
                repository.getCachedMetaData(
                        SampleEmbeddable.class);

        assertNotNull(meta);
        assertTrue(meta.isEmbeddable());
        assertTrue(meta.isEmbeddedOnly());
        assertFalse(meta.isAbstract());
    }

    // Source: XMLPersistenceMetaDataParser.startClass and isMetaDataComplete; Jakarta Persistence 3.2 XML Overriding Rules, metadata-complete.
    @Test
    void startClassDisablesAnnotationParserForMetadataComplete()
            throws SAXException {

        AnnotationPersistenceMetaDataParser annotationParser =
                new AnnotationPersistenceMetaDataParser(
                        configuration);

        annotationParser.setRepository(repository);
        parser.setAnnotationParser(annotationParser);

        assertTrue(parser.beginClass(
                "entity",
                classAttributes(
                        SampleEntity.class,
                        "access", "FIELD"
                )
        ));

        assertNull(parser.getAnnotationParser());

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
    }

    // Source: XMLPersistenceMetaDataParser.startClass and parseListContains.
    @Test
    void startClassSkipsReentrantClassParsing()
            throws SAXException {

        parser.addToParseList(SampleEntity.class);

        assertFalse(parser.beginClass(
                "entity",
                classAttributes(
                        SampleEntity.class,
                        "access", "FIELD"
                )
        ));

        assertNull(repository.getCachedMetaData(
                SampleEntity.class));
    }

    // Source: XMLPersistenceMetaDataParser.startClass, duplicate metadata check.
    @Test
    void startClassSkipsAlreadyParsedMetadata()
            throws SAXException {

        assertTrue(parser.beginClass(
                "entity",
                classAttributes(
                        SampleEntity.class,
                        "access", "FIELD"
                )
        ));

        parser.finishClass("entity");

        assertFalse(parser.beginClass(
                "entity",
                classAttributes(
                        SampleEntity.class,
                        "access", "FIELD"
                )
        ));
    }

    // Source: XMLPersistenceMetaDataParser.startClass, MODE_QUERY branch.
    @Test
    void startClassInQueryOnlyModeDoesNotCreateClassMetadata()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_QUERY);

        assertTrue(parser.beginClass(
                "entity",
                classAttributes(
                        SampleEntity.class,
                        "access", "FIELD"
                )
        ));

        assertNull(repository.getCachedMetaData(
                SampleEntity.class));
    }

    // Source: XMLPersistenceMetaDataParser.startClass; Jakarta Persistence 3.2 XML Overriding Rules, cacheable.
    @Test
    void startClassCanDisableCaching() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                classAttributes(
                        SampleEntity.class,
                        "access", "FIELD",
                        "cacheable", "false"
                )
        ));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertEquals(Boolean.FALSE, meta.getCacheEnabled());
    }

    // Source: XMLPersistenceMetaDataParser.startCallback; Jakarta Persistence 3.2 chapter 3, Lifecycle Callback Methods.
    @Test
    void callbackRegistersPrePersistMethod()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        assertTrue(parser.beginElement(
                "pre-persist",
                attributes("method-name", "beforePersist")
        ));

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
                callbacks[0]
        );

        MethodLifecycleCallbacks callback =
                (MethodLifecycleCallbacks) callbacks[0];

        assertEquals(
                "beforePersist",
                callback.getCallbackMethod().getName()
        );
        assertEquals(
                SampleEntity.class,
                callback.getCallbackMethod()
                        .getDeclaringClass()
        );
        assertFalse(callback.requiresArgument());
    }

    // Source: XMLPersistenceMetaDataParser.startCallback; XML schema orm_3_2.xsd pre-persist, post-persist, pre-remove, post-remove, pre-update, post-update and post-load types.
    @Test
    void callbackRegistersAllSevenLifecycleEvents()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        String[] elements = {
                "pre-persist",
                "post-persist",
                "pre-remove",
                "post-remove",
                "pre-update",
                "post-update",
                "post-load"
        };

        String[] methods = {
                "beforePersist",
                "afterPersist",
                "beforeRemove",
                "afterRemove",
                "beforeUpdate",
                "afterUpdate",
                "afterLoad"
        };

        int[] events = {
                LifecycleEvent.BEFORE_PERSIST,
                LifecycleEvent.AFTER_PERSIST_PERFORMED,
                LifecycleEvent.BEFORE_DELETE,
                LifecycleEvent.AFTER_DELETE_PERFORMED,
                LifecycleEvent.BEFORE_UPDATE,
                LifecycleEvent.AFTER_UPDATE_PERFORMED,
                LifecycleEvent.AFTER_LOAD
        };

        for (int i = 0; i < elements.length; i++) {
            assertTrue(parser.beginElement(
                    elements[i],
                    attributes("method-name", methods[i])
            ));

            parser.finishElement(elements[i]);
        }

        parser.finishClass("entity");

        LifecycleMetaData lifecycle =
                meta.getLifecycleMetaData();

        for (int i = 0; i < events.length; i++) {
            LifecycleCallbacks[] callbacks =
                    lifecycle.getDeclaredCallbacks(events[i]);

            assertNotNull(callbacks);
            assertEquals(
                    1,
                    callbacks.length,
                    elements[i]
            );

            assertInstanceOf(
                    MethodLifecycleCallbacks.class,
                    callbacks[0]
            );

            MethodLifecycleCallbacks callback =
                    (MethodLifecycleCallbacks) callbacks[0];

            assertEquals(
                    methods[i],
                    callback.getCallbackMethod().getName()
            );
        }
    }

    // Source: XMLPersistenceMetaDataParser.startCallback and isMetaDataMode.
    @Test
    void callbackIsIgnoredWhenMetadataModeIsDisabled()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertFalse(parser.beginElement(
                "pre-persist",
                attributes("method-name", "beforePersist")
        ));

        parser.finishClass("entity");

        LifecycleCallbacks[] callbacks =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_PERSIST);

        assertTrue(
                callbacks == null || callbacks.length == 0
        );
    }

    // Source: XMLPersistenceMetaDataParser.startCallback; Jakarta Persistence 3.2 chapter 3, Lifecycle Callback Methods.
    @Test
    void callbackRejectsNonexistentMethod()
            throws SAXException {

        beginEntity();

        assertThrows(
                RuntimeException.class,
                () -> parser.beginElement(
                        "pre-persist",
                        attributes(
                                "method-name",
                                "nonexistentCallback"
                        )
                )
        );
    }

    // Source: XMLPersistenceMetaDataParser.startCallback; Jakarta Persistence 3.2 chapter 3, Entity Listeners and Callback Methods.
    @Test
    void callbackAllowsDifferentEventsOnSameEntity()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        assertTrue(parser.beginElement(
                "pre-persist",
                attributes("method-name", "beforePersist")
        ));
        parser.finishElement("pre-persist");

        assertTrue(parser.beginElement(
                "pre-remove",
                attributes("method-name", "beforeRemove")
        ));
        parser.finishElement("pre-remove");

        parser.finishClass("entity");

        LifecycleMetaData lifecycle =
                meta.getLifecycleMetaData();

        LifecycleCallbacks[] persistCallbacks =
                lifecycle.getDeclaredCallbacks(
                        LifecycleEvent.BEFORE_PERSIST);

        LifecycleCallbacks[] removeCallbacks =
                lifecycle.getDeclaredCallbacks(
                        LifecycleEvent.BEFORE_DELETE);

        assertNotNull(persistCallbacks);
        assertNotNull(removeCallbacks);

        assertEquals(1, persistCallbacks.length);
        assertEquals(1, removeCallbacks.length);
    }

    // Source: XMLPersistenceMetaDataParser.parseField and startId; XML schema orm_3_2.xsd id type.
    @Test
    void parseFieldCreatesPrimaryKeyMetadata()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData field = beginField(
                "id",
                "name", "id"
        );

        assertEquals("id", field.getName());
        assertEquals(Long.class, field.getDeclaredType());
        assertTrue(field.isPrimaryKey());
        assertTrue(field.isExplicit());
        assertSame(field, meta.getDeclaredField("id"));

        parser.finishElement("id");

        assertSame(meta, parser.activeElement());
    }

    // Source: XMLPersistenceMetaDataParser.parseField and startVersion; XML schema orm_3_2.xsd version type.
    @Test
    void parseFieldCreatesVersionMetadata()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData field = beginField(
                "version",
                "name", "version"
        );

        assertEquals("version", field.getName());
        assertEquals(int.class, field.getDeclaredType());
        assertTrue(field.isVersion());
        assertTrue(field.isExplicit());

        parser.finishElement("version");

        assertSame(field, meta.getDeclaredField("version"));
    }

    // Source: XMLPersistenceMetaDataParser.parseField and startStrategy; Jakarta Persistence 3.2 XML Overriding Rules, basic.
    @Test
    void parseFieldCreatesBasicFieldMetadata()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "fetch", "LAZY",
                "optional", "false"
        );

        assertEquals("name", field.getName());
        assertEquals(String.class, field.getDeclaredType());
        assertTrue(field.isExplicit());
        assertEquals(
                FieldMetaData.MANAGE_PERSISTENT,
                field.getManagement()
        );
        assertEquals(
                FieldMetaData.NULL_EXCEPTION,
                field.getNullValue()
        );
        assertFalse(field.isInDefaultFetchGroup());

        parser.finishElement("basic");

        assertSame(field, meta.getDeclaredField("name"));
    }

    // Source: XMLPersistenceMetaDataParser.parseField, getFieldAccess and startStrategy; Jakarta Persistence 3.2 chapter 2, Explicit Access Type.
    @Test
    void parseFieldSupportsPropertyAccessOverride()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "access", "PROPERTY"
        );

        assertTrue(AccessCode.isProperty(field));
        assertEquals(String.class, field.getDeclaredType());
        assertNotNull(field.getBackingMember());

        parser.finishElement("basic");

        assertSame(field, meta.getDeclaredField("name"));
    }

    // Source: XMLPersistenceMetaDataParser.parseField and getFieldAccess; XML schema orm_3_2.xsd basic and access-type.
    @Test
    void parseFieldSupportsExplicitFieldAccess()
            throws SAXException {

        beginEntity();

        FieldMetaData field = beginField(
                "basic",
                "name", "description",
                "access", "FIELD"
        );

        assertTrue(AccessCode.isField(field));
        assertEquals(
                String.class,
                field.getDeclaredType()
        );
        assertNotNull(field.getBackingMember());

        parser.finishElement("basic");
    }

    // Source: XMLPersistenceMetaDataParser.parseField and startStrategy; XML schema orm_3_2.xsd transient type.
    @Test
    void parseFieldSupportsTransientMapping()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData field = beginField(
                "transient",
                "name", "temporary"
        );

        assertEquals(
                FieldMetaData.MANAGE_NONE,
                field.getManagement()
        );
        assertTrue(field.isExplicit());

        parser.finishElement("transient");

        assertSame(
                field,
                meta.getDeclaredField("temporary")
        );
    }

    // Source: XMLPersistenceMetaDataParser.parseField and startStrategy; XML schema orm_3_2.xsd basic type.
    @Test
    void parseFieldSupportsEagerFetch()
            throws SAXException {

        beginEntity();

        FieldMetaData field = beginField(
                "basic",
                "name", "description",
                "fetch", "EAGER"
        );

        assertTrue(field.isInDefaultFetchGroup());

        parser.finishElement("basic");
    }

    // Source: XMLPersistenceMetaDataParser.parseField and startStrategy; Jakarta Persistence 3.2 XML Overriding Rules, basic.
    @Test
    void parseFieldSupportsOptionalTrue()
            throws SAXException {

        beginEntity();

        FieldMetaData field = beginField(
                "basic",
                "name", "description",
                "optional", "true"
        );

        assertEquals(
                FieldMetaData.NULL_UNSET,
                field.getNullValue()
        );

        parser.finishElement("basic");
    }

    // Source: XMLPersistenceMetaDataParser.parseField, startStrategy and finishField.
    @Test
    void parseFieldReusesExistingDeclaredField()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData existing =
                meta.getDeclaredField("name");

        FieldMetaData first = beginField(
                "basic",
                "name", "name"
        );

        parser.finishElement("basic");

        FieldMetaData second = beginField(
                "basic",
                "name", "name"
        );

        assertSame(first, second);
        assertSame(second, meta.getDeclaredField("name"));

        if (existing != null) {
            assertSame(existing, second);
        }

        parser.finishElement("basic");
    }

    // Source: XMLPersistenceMetaDataParser.parseField; Jakarta Persistence 3.2 XML Overriding Rules, attributes.
    @Test
    void parseFieldAssignsListingIndexesInXmlOrder()
            throws SAXException {

        beginEntity();

        FieldMetaData first = beginField(
                "basic",
                "name", "name"
        );
        parser.finishElement("basic");

        FieldMetaData second = beginField(
                "basic",
                "name", "description"
        );
        parser.finishElement("basic");

        assertEquals(0, first.getListingIndex());
        assertEquals(1, second.getListingIndex());
    }

    // Source: XMLPersistenceMetaDataParser.parseField and isMetaDataMode.
    @Test
    void parseFieldDoesNotAssignXmlListingIndexInMappingOnlyMode()
            throws SAXException {

        beginEntity();

        parser.setMode(MetaDataModes.MODE_MAPPING);

        FieldMetaData field = beginField(
                "basic",
                "name", "name"
        );

        assertEquals(-1, field.getListingIndex());

        parser.finishElement("basic");
    }

    // Source: XMLPersistenceMetaDataParser.parseField, startId and finishField.
    @Test
    void parseFieldRestoresClassContextAfterFieldEnds()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        FieldMetaData field = beginField(
                "id",
                "name", "id"
        );

        assertSame(field, parser.activeElement());

        parser.finishElement("id");

        assertSame(meta, parser.activeElement());

        parser.finishClass("entity");

        assertNull(parser.activeElement());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator; Jakarta Persistence 3.2 XML Overriding Rules, entity sequence-generator.
    @Test
    void sequenceGeneratorDeclaredWithinEntityHasClassScope()
            throws SAXException {

        ClassMetaData meta = beginEntity();

        assertTrue(parser.beginElement(
                "sequence-generator",
                attributes(
                        "name", "entitySequence",
                        "sequence-name", "ENTITY_SEQUENCE"
                )
        ));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData(
                        "entitySequence");

        assertNotNull(sequence);
        assertEquals(
                SampleEntity.class,
                sequence.getSourceScope()
        );
        assertEquals(
                SourceTracker.SRC_XML,
                sequence.getSourceType()
        );

        parser.finishElement("sequence-generator");

        assertSame(meta, parser.activeElement());
    }
}