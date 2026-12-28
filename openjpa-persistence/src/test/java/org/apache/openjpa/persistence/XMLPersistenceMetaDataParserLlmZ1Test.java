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

class XMLPersistenceMetaDataParserLlmZ1Test {

    private OpenJPAConfigurationImpl configuration;
    private MetaDataRepository repository;
    private TestParser parser;

    public static class SampleEntity {
        public Long id;
        public String name;
        public int version;
        public String description;

        public void beforePersist() {
        }

        public void afterLoad() {
        }
    }

    private static class TestParser extends XMLPersistenceMetaDataParser {

        TestParser(OpenJPAConfigurationImpl configuration) {
            super(configuration);
        }

        boolean beginClass(String element, Attributes attributes)
                throws SAXException {
            return startClass(element, attributes);
        }

        boolean beginClassElement(String element, Attributes attributes)
                throws SAXException {
            return startClassElement(element, attributes);
        }

        void finishClassElement(String element) throws SAXException {
            endClassElement(element);
        }

        void finishClass(String element) throws SAXException {
            endClass(element);
        }

        boolean beginSequenceGenerator(Attributes attributes) {
            return startSequenceGenerator(attributes);
        }

        Object activeElement() {
            return currentElement();
        }
    }

    @BeforeEach
    void setUp() {
        configuration = new OpenJPAConfigurationImpl(false);

        // Explicitly configure the JPA metadata factory before
        // initializing the repository. Without product-derived defaults,
        // newMetaDataFactoryInstance() can otherwise return null.
        configuration.setMetaDataFactory(
                PersistenceMetaDataFactory.class.getName()
        );

        repository = configuration.getMetaDataRepositoryInstance();

        parser = new TestParser(configuration);
        parser.setRepository(repository);
        parser.setMode(MetaDataModes.MODE_META
                | MetaDataModes.MODE_MAPPING);
    }

    private static Attributes attributes(String... pairs) {
        if (pairs.length % 2 != 0) {
            throw new IllegalArgumentException(
                    "Attributes must be supplied as name/value pairs");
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

    private static Attributes entityAttributes(String... additional) {
        String[] pairs = new String[additional.length + 4];

        pairs[0] = "class";
        pairs[1] = SampleEntity.class.getName();
        pairs[2] = "metadata-complete";
        pairs[3] = "true";

        System.arraycopy(
                additional, 0,
                pairs, 4,
                additional.length
        );

        return attributes(pairs);
    }

    private ClassMetaData beginEntity() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                entityAttributes("access", "FIELD")
        ));

        assertInstanceOf(
                ClassMetaData.class,
                parser.activeElement()
        );

        return (ClassMetaData) parser.activeElement();
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorIsIgnoredWithoutMappingOverrideMode() {
        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(false);

        Attributes attrs = attributes(
                "name", "ignoredSequence",
                "sequence-name", "SEQ_IGNORED"
        );

        assertFalse(parser.beginSequenceGenerator(attrs));

        assertNull(repository.getCachedSequenceMetaData(
                "ignoredSequence"
        ));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorUsesExplicitValues() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        Attributes attrs = attributes(
                "name", "orderSequence",
                "sequence-name", "SEQ_ORDERS",
                "initial-value", "100",
                "allocation-size", "25",
                "schema", "APP_SCHEMA",
                "catalog", "APP_CATALOG"
        );

        assertTrue(parser.beginSequenceGenerator(attrs));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("orderSequence");

        assertNotNull(sequence);
        assertEquals("orderSequence", sequence.getName());
        assertEquals("SEQ_ORDERS", sequence.getSequence());
        assertEquals(100, sequence.getInitialValue());
        assertEquals(25, sequence.getAllocate());
        assertEquals("APP_SCHEMA", sequence.getSchema());
        assertEquals("APP_CATALOG", sequence.getCatalog());
        assertEquals(
                SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin()
        );
        assertEquals(SourceTracker.SRC_XML, sequence.getSourceType());
        assertNull(sequence.getSourceScope());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorUsesJpaDefaultValues() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        Attributes attrs = attributes(
                "name", "defaultSequence",
                "sequence-name", "SEQ_DEFAULT"
        );

        assertTrue(parser.beginSequenceGenerator(attrs));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("defaultSequence");

        assertNotNull(sequence);
        assertEquals(1, sequence.getInitialValue());
        assertEquals(50, sequence.getAllocate());
        assertEquals("SEQ_DEFAULT", sequence.getSequence());
        assertEquals(
                SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin()
        );
        assertNull(sequence.getSchema());
        assertNull(sequence.getCatalog());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorPreservesPluginSpecification() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        Attributes attrs = attributes(
                "name", "pluginSequence",
                "sequence-name", "time(Increment=5)",
                "initial-value", "10",
                "allocation-size", "5"
        );

        assertTrue(parser.beginSequenceGenerator(attrs));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("pluginSequence");

        assertNotNull(sequence);
        assertEquals(
                "time(Increment=5)",
                sequence.getSequencePlugin()
        );
        assertNull(sequence.getSequence());
        assertEquals(10, sequence.getInitialValue());
        assertEquals(5, sequence.getAllocate());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorRecordsEnclosingClassAsSourceScope()
            throws SAXException {
        ClassMetaData entity = beginEntity();

        Attributes attrs = attributes(
                "name", "entitySequence",
                "sequence-name", "SEQ_ENTITY"
        );

        assertTrue(parser.beginSequenceGenerator(attrs));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("entitySequence");

        assertNotNull(sequence);
        assertEquals(
                SampleEntity.class,
                sequence.getSourceScope()
        );
        assertEquals(SourceTracker.SRC_XML, sequence.getSourceType());
        assertSame(entity, parser.activeElement());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassCreatesEntityMetadataAndAppliesAttributes()
            throws SAXException {
        Attributes attrs = entityAttributes(
                "access", "FIELD",
                "name", "SampleAlias",
                "cacheable", "false"
        );

        assertTrue(parser.beginClass("entity", attrs));

        ClassMetaData metadata =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(metadata);
        assertSame(metadata, parser.activeElement());
        assertEquals(SampleEntity.class, metadata.getDescribedType());
        assertEquals("SampleAlias", metadata.getTypeAlias());

        assertTrue(AccessCode.isField(metadata.getAccessType()));
        assertTrue(metadata.isExplicitAccess());

        assertFalse(metadata.isEmbeddedOnly());
        assertFalse(metadata.isAbstract());
        assertEquals(Boolean.FALSE, metadata.getCacheEnabled());

        assertEquals(
                MetaDataModes.MODE_META,
                metadata.getSourceMode() & MetaDataModes.MODE_META
        );

        assertEquals(
                MetaDataModes.MODE_MAPPING,
                metadata.getSourceMode() & MetaDataModes.MODE_MAPPING
        );

        assertEquals(
                SourceTracker.SRC_XML,
                metadata.getSourceType()
        );

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassRecognizesMappedSuperclass() throws SAXException {
        Attributes attrs = entityAttributes(
                "access", "FIELD"
        );

        assertTrue(parser.beginClass("mapped-superclass", attrs));

        ClassMetaData metadata =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(metadata);
        assertTrue(metadata.isAbstract());
        assertTrue(metadata.isEmbeddedOnly());

        parser.finishClass("mapped-superclass");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassRecognizesEmbeddable() throws SAXException {
        Attributes attrs = entityAttributes(
                "access", "FIELD"
        );

        assertTrue(parser.beginClass("embeddable", attrs));

        ClassMetaData metadata =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(metadata);
        assertTrue(metadata.isEmbeddable());
        assertTrue(metadata.isEmbeddedOnly());
        assertFalse(metadata.isAbstract());

        parser.finishClass("embeddable");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassRecognizesPropertyAccess() throws SAXException {
        Attributes attrs = entityAttributes(
                "access", "PROPERTY"
        );

        assertTrue(parser.beginClass("entity", attrs));

        ClassMetaData metadata =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(metadata);
        assertTrue(AccessCode.isProperty(metadata.getAccessType()));
        assertTrue(metadata.isExplicitAccess());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassRejectsClassAlreadyInParseList()
            throws SAXException {
        parser.addToParseList(SampleEntity.class);

        assertTrue(parser.parseListContains(SampleEntity.class));

        assertFalse(parser.beginClass(
                "entity",
                entityAttributes("access", "FIELD")
        ));

        assertNull(parser.activeElement());
        assertNull(repository.getCachedMetaData(SampleEntity.class));
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassSkipsPreviouslyParsedMetadata()
            throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                entityAttributes("access", "FIELD")
        ));

        ClassMetaData original =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(original);

        parser.finishClass("entity");

        assertFalse(parser.beginClass(
                "entity",
                entityAttributes("access", "FIELD")
        ));

        assertSame(
                original,
                repository.getCachedMetaData(SampleEntity.class)
        );

        assertNull(parser.activeElement());
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClassInQueryOnlyModeDoesNotCreateClassMetadata()
            throws SAXException {
        parser.setMode(MetaDataModes.MODE_QUERY);

        assertTrue(parser.beginClass(
                "entity",
                entityAttributes("access", "FIELD")
        ));

        assertEquals(
                SampleEntity.class,
                parser.getParseClass()
        );

        assertNull(repository.getCachedMetaData(SampleEntity.class));
        assertNull(parser.activeElement());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startCallback
    @Test
    void callbackIsIgnoredWhenMetadataModeIsDisabled()
            throws SAXException {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertTrue(parser.beginClass(
                "entity",
                entityAttributes("access", "FIELD")
        ));

        assertFalse(parser.beginClassElement(
                "pre-persist",
                attributes("method-name", "beforePersist")
        ));

        ClassMetaData metadata =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(metadata);

        parser.finishClass("entity");

        LifecycleCallbacks[] callbacks =
                metadata.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_PERSIST
                        );

        assertTrue(callbacks == null || callbacks.length == 0);
    }

    // Source: XMLPersistenceMetaDataParser.startCallback
    @Test
    void prePersistCallbackIsRegisteredThroughClassElement()
            throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginClassElement(
                "pre-persist",
                attributes("method-name", "beforePersist")
        ));

        assertSame(metadata, parser.activeElement());

        parser.finishClassElement("pre-persist");
        parser.finishClass("entity");

        LifecycleCallbacks[] callbacks =
                metadata.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_PERSIST
                        );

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
                callback.getCallbackMethod().getDeclaringClass()
        );

        assertFalse(callback.requiresArgument());

        assertTrue(
                callback.hasCallback(
                        new SampleEntity(),
                        LifecycleEvent.BEFORE_PERSIST
                )
        );
    }

    // Source: XMLPersistenceMetaDataParser.startCallback
    @Test
    void postLoadCallbackIsRegisteredForCorrectEvent()
            throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginClassElement(
                "post-load",
                attributes("method-name", "afterLoad")
        ));

        parser.finishClassElement("post-load");
        parser.finishClass("entity");

        LifecycleCallbacks[] callbacks =
                metadata.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.AFTER_LOAD
                        );

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);

        assertInstanceOf(
                MethodLifecycleCallbacks.class,
                callbacks[0]
        );

        MethodLifecycleCallbacks callback =
                (MethodLifecycleCallbacks) callbacks[0];

        assertEquals(
                "afterLoad",
                callback.getCallbackMethod().getName()
        );

        assertEquals(
                SampleEntity.class,
                callback.getCallbackMethod().getDeclaringClass()
        );

        LifecycleCallbacks[] prePersist =
                metadata.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_PERSIST
                        );

        assertTrue(prePersist == null || prePersist.length == 0);
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void idElementCreatesPrimaryKeyFieldMetadata()
            throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginClassElement(
                "id",
                attributes("name", "id")
        ));

        assertInstanceOf(
                FieldMetaData.class,
                parser.activeElement()
        );

        FieldMetaData field =
                (FieldMetaData) parser.activeElement();

        assertEquals("id", field.getName());
        assertEquals(Long.class, field.getDeclaredType());
        assertTrue(field.isExplicit());
        assertTrue(field.isPrimaryKey());
        assertEquals(0, field.getListingIndex());

        assertSame(
                field,
                metadata.getDeclaredField("id")
        );

        parser.finishClassElement("id");

        assertSame(metadata, parser.activeElement());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void versionElementCreatesVersionFieldMetadata()
            throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginClassElement(
                "version",
                attributes("name", "version")
        ));

        FieldMetaData field =
                (FieldMetaData) parser.activeElement();

        assertEquals("version", field.getName());
        assertEquals(int.class, field.getDeclaredType());
        assertTrue(field.isExplicit());
        assertTrue(field.isVersion());
        assertFalse(field.isPrimaryKey());
        assertEquals(0, field.getListingIndex());

        parser.finishClassElement("version");

        assertSame(metadata, parser.activeElement());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void basicElementCreatesFieldAndAppliesOptionalFalse()
            throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginClassElement(
                "basic",
                attributes(
                        "name", "name",
                        "optional", "false",
                        "fetch", "LAZY"
                )
        ));

        FieldMetaData field =
                (FieldMetaData) parser.activeElement();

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

        assertSame(
                field,
                metadata.getDeclaredField("name")
        );

        parser.finishClassElement("basic");

        assertSame(metadata, parser.activeElement());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void basicElementResetsPreviouslyRequiredField()
            throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginClassElement(
                "basic",
                attributes(
                        "name", "name",
                        "optional", "false"
                )
        ));

        FieldMetaData first =
                (FieldMetaData) parser.activeElement();

        assertEquals(
                FieldMetaData.NULL_EXCEPTION,
                first.getNullValue()
        );

        parser.finishClassElement("basic");

        assertTrue(parser.beginClassElement(
                "basic",
                attributes(
                        "name", "name",
                        "optional", "true"
                )
        ));

        FieldMetaData second =
                (FieldMetaData) parser.activeElement();

        assertSame(first, second);

        assertEquals(
                FieldMetaData.NULL_UNSET,
                second.getNullValue()
        );

        parser.finishClassElement("basic");

        assertSame(
                first,
                metadata.getDeclaredField("name")
        );

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseFieldReusesExistingDeclaredField()
            throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginClassElement(
                "basic",
                attributes("name", "description")
        ));

        FieldMetaData first =
                (FieldMetaData) parser.activeElement();

        parser.finishClassElement("basic");

        assertTrue(parser.beginClassElement(
                "basic",
                attributes("name", "description")
        ));

        FieldMetaData second =
                (FieldMetaData) parser.activeElement();

        assertSame(first, second);

        assertSame(
                first,
                metadata.getDeclaredField("description")
        );

        parser.finishClassElement("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseFieldAssignsSequentialListingIndexes()
            throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginClassElement(
                "id",
                attributes("name", "id")
        ));

        FieldMetaData id =
                (FieldMetaData) parser.activeElement();

        assertEquals(0, id.getListingIndex());

        parser.finishClassElement("id");

        assertTrue(parser.beginClassElement(
                "basic",
                attributes("name", "name")
        ));

        FieldMetaData name =
                (FieldMetaData) parser.activeElement();

        assertEquals(1, name.getListingIndex());

        parser.finishClassElement("basic");

        assertTrue(parser.beginClassElement(
                "version",
                attributes("name", "version")
        ));

        FieldMetaData version =
                (FieldMetaData) parser.activeElement();

        assertEquals(2, version.getListingIndex());

        parser.finishClassElement("version");

        assertSame(id, metadata.getDeclaredField("id"));
        assertSame(name, metadata.getDeclaredField("name"));
        assertSame(version, metadata.getDeclaredField("version"));

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    // Source: XMLPersistenceMetaDataParser.getFieldAccess
    @Test
    void parseFieldHonorsExplicitFieldAccess()
            throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginClassElement(
                "basic",
                attributes(
                        "name", "description",
                        "access", "FIELD"
                )
        ));

        FieldMetaData field =
                (FieldMetaData) parser.activeElement();

        assertNotNull(field);

        assertEquals(
                String.class,
                field.getDeclaredType()
        );

        assertTrue(
                AccessCode.isField(field.getAccessType())
        );

        assertTrue(
                AccessCode.isExplicit(field.getAccessType())
        );

        parser.finishClassElement("basic");

        assertSame(metadata, parser.activeElement());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void transientElementMarksFieldAsUnmanaged()
            throws SAXException {
        ClassMetaData metadata = beginEntity();

        assertTrue(parser.beginClassElement(
                "transient",
                attributes(
                        "name", "description",
                        "fetch", "LAZY"
                )
        ));

        FieldMetaData field =
                (FieldMetaData) parser.activeElement();

        assertEquals("description", field.getName());
        assertTrue(field.isExplicit());

        assertEquals(
                FieldMetaData.MANAGE_NONE,
                field.getManagement()
        );

        assertFalse(field.isInDefaultFetchGroup());

        parser.finishClassElement("transient");

        assertSame(metadata, parser.activeElement());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseFieldDoesNotAssignListingIndexOutsideMetadataMode()
            throws SAXException {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertTrue(parser.beginClass(
                "entity",
                entityAttributes("access", "FIELD")
        ));

        assertTrue(parser.beginClassElement(
                "id",
                attributes("name", "id")
        ));

        FieldMetaData field =
                (FieldMetaData) parser.activeElement();

        assertNotNull(field);

        assertEquals(
                -1,
                field.getListingIndex()
        );

        assertTrue(field.isPrimaryKey());

        parser.finishClassElement("id");
        parser.finishClass("entity");
    }
}