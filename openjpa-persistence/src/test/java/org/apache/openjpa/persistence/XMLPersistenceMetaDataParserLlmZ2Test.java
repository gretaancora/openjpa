package org.apache.openjpa.persistence;

import static org.junit.jupiter.api.Assertions.*;

import org.apache.openjpa.conf.OpenJPAConfigurationImpl;
import org.apache.openjpa.event.LifecycleEvent;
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

class XMLPersistenceMetaDataParserLlmZ2Test {

    private TestParser parser;
    private MetaDataRepository repository;

    public static class SampleEntity {
        public Long id;
        public String name;
        public int version;
        public String ignored;

        public SampleEntity() {
        }

        public void beforePersist() {
        }

        public void afterLoad() {
        }

        public void beforeRemove() {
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
    }

    private static class TestParser extends XMLPersistenceMetaDataParser {

        TestParser(OpenJPAConfigurationImpl configuration) {
            super(configuration);
        }

        boolean startSequence(Attributes attrs) {
            return super.startSequenceGenerator(attrs);
        }

        boolean startEntity(String element, Attributes attrs)
                throws SAXException {
            return super.startClass(element, attrs);
        }

        boolean startChild(String element, Attributes attrs)
                throws SAXException {
            return super.startClassElement(element, attrs);
        }

        void endChild(String element) throws SAXException {
            super.endClassElement(element);
        }

        public void endEntity(String element) throws SAXException {
            super.endClass(element);
        }
    }

    @BeforeEach
    void setUp() {
        OpenJPAConfigurationImpl configuration =
                new OpenJPAConfigurationImpl(false);

        configuration.setMetaDataFactory(
                PersistenceMetaDataFactory.class.getName());

        repository = new MetaDataRepository();
        repository.setConfiguration(configuration);
        repository.setMetaDataFactory(
                configuration.newMetaDataFactoryInstance());
        repository.setValidate(MetaDataRepository.VALIDATE_NONE);
        repository.setResolve(MetaDataModes.MODE_NONE);

        parser = new TestParser(configuration);
        parser.setRepository(repository);
        parser.setMode(MetaDataModes.MODE_META
                | MetaDataModes.MODE_MAPPING);
        parser.setEnvClassLoader(SampleEntity.class.getClassLoader());
        parser.setClassLoader(SampleEntity.class.getClassLoader());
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

    private ClassMetaData startSampleEntity(String... attributes)
            throws SAXException {

        AttributesImpl xml = new AttributesImpl(attrs(
                "class", SampleEntity.class.getName(),
                "access", "FIELD",
                "metadata-complete", "true"));

        for (int i = 0; i < attributes.length; i += 2) {
            int existing = xml.getIndex(attributes[i]);

            if (existing >= 0) {
                xml.setValue(existing, attributes[i + 1]);
            } else {
                xml.addAttribute(
                        "",
                        attributes[i],
                        attributes[i],
                        "CDATA",
                        attributes[i + 1]);
            }
        }

        assertTrue(parser.startEntity("entity", xml));

        ClassMetaData metadata =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(metadata);
        return metadata;
    }

    // Source: Jakarta Persistence 3.2 XML schema, sequence-generator type.
    @Test
    void sequenceGeneratorParsesExplicitAttributes() {
        boolean started = parser.startSequence(attrs(
                "name", "orderGenerator",
                "sequence-name", "ORDER_SEQUENCE",
                "schema", "APP_SCHEMA",
                "catalog", "APP_CATALOG",
                "initial-value", "100",
                "allocation-size", "25"));

        assertTrue(started);

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("orderGenerator");

        assertNotNull(sequence);
        assertEquals("orderGenerator", sequence.getName());
        assertEquals("ORDER_SEQUENCE", sequence.getSequence());
        assertEquals("APP_SCHEMA", sequence.getSchema());
        assertEquals("APP_CATALOG", sequence.getCatalog());
        assertEquals(100, sequence.getInitialValue());
        assertEquals(25, sequence.getAllocate());
    }

    // Source: Jakarta Persistence 3.2 SequenceGenerator Javadoc, default initialValue and allocationSize.
    @Test
    void sequenceGeneratorUsesSpecificationDefaults() {
        assertTrue(parser.startSequence(attrs(
                "name", "defaultGenerator")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("defaultGenerator");

        assertNotNull(sequence);
        assertEquals(1, sequence.getInitialValue());
        assertEquals(50, sequence.getAllocate());
    }

    // Source: OpenJPA manual, Sequence Generator section.
    @Test
    void sequenceGeneratorSupportsSystemSequence() {
        assertTrue(parser.startSequence(attrs(
                "name", "systemGenerator",
                "sequence-name", "system")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("systemGenerator");

        assertNotNull(sequence);
        assertEquals(SequenceMetaData.NAME_SYSTEM,
                sequence.getSequence());
    }

    // Source: OpenJPA manual, Named Seq Sequence section.
    @Test
    void sequenceGeneratorSupportsPluginSyntax() {
        assertTrue(parser.startSequence(attrs(
                "name", "pluginGenerator",
                "sequence-name", "table()",
                "allocation-size", "100")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("pluginGenerator");

        assertNotNull(sequence);
        assertEquals(100, sequence.getAllocate());
        assertNotNull(sequence.getSequencePlugin());
        assertTrue(sequence.getSequencePlugin().contains("table"));
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity access and name attributes.
    @Test
    void startClassCreatesEntityMetadataWithFieldAccess()
            throws SAXException {

        ClassMetaData metadata =
                startSampleEntity("name", "SampleAlias");

        assertEquals(SampleEntity.class, metadata.getDescribedType());
        assertEquals("SampleAlias", metadata.getTypeAlias());
        assertTrue(AccessCode.isField(metadata));
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity access attribute.
    @Test
    void startClassSupportsPropertyAccess() throws SAXException {
        ClassMetaData metadata =
                startSampleEntity("access", "PROPERTY");

        assertTrue(AccessCode.isProperty(metadata));
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity name attribute.
    @Test
    void startClassUsesExplicitEntityName() throws SAXException {
        ClassMetaData metadata =
                startSampleEntity("name", "CustomerRecord");

        assertEquals("CustomerRecord", metadata.getTypeAlias());
    }

    // Source: Jakarta Persistence 3.2 chapter 4, Naming section.
    @Test
    void startClassDefaultsEntityNameToSimpleClassName()
            throws SAXException {

        ClassMetaData metadata = startSampleEntity();

        assertEquals("SampleEntity", metadata.getTypeAlias());
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity cacheable attribute.
    @Test
    void startClassSupportsCacheableFalse() throws SAXException {
        ClassMetaData metadata =
                startSampleEntity("cacheable", "false");

        assertEquals(Boolean.FALSE, metadata.getCacheEnabled());
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity cacheable attribute.
    @Test
    void startClassSupportsCacheableTrue() throws SAXException {
        ClassMetaData metadata =
                startSampleEntity("cacheable", "true");

        assertEquals(Boolean.TRUE, metadata.getCacheEnabled());
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity metadata-complete attribute.
    @Test
    void startClassAcceptsMetadataCompleteEntity()
            throws SAXException {

        ClassMetaData metadata =
                startSampleEntity("metadata-complete", "true");

        assertNotNull(metadata);
        assertEquals(SampleEntity.class, metadata.getDescribedType());
    }

    // Source: Jakarta Persistence 3.2 chapter 3, Lifecycle Callback Methods.
    @Test
    void prePersistCallbackIsRegisteredThroughClassElement()
            throws SAXException {

        ClassMetaData metadata = startSampleEntity();

        assertTrue(parser.startChild(
                "pre-persist",
                attrs("method-name", "beforePersist")));

        parser.endChild("pre-persist");
        parser.endEntity("entity");

        assertNotNull(metadata.getLifecycleMetaData()
                .getDeclaredCallbacks(LifecycleEvent.BEFORE_PERSIST));

        assertEquals(1, metadata.getLifecycleMetaData()
                .getDeclaredCallbacks(
                        LifecycleEvent.BEFORE_PERSIST).length);
    }

    // Source: Jakarta Persistence 3.2 XML schema, post-load type.
    @Test
    void postLoadCallbackIsRegisteredThroughClassElement()
            throws SAXException {

        ClassMetaData metadata = startSampleEntity();

        assertTrue(parser.startChild(
                "post-load",
                attrs("method-name", "afterLoad")));

        parser.endChild("post-load");
        parser.endEntity("entity");

        assertEquals(1, metadata.getLifecycleMetaData()
                .getDeclaredCallbacks(
                        LifecycleEvent.AFTER_LOAD).length);
    }

    // Source: Jakarta Persistence 3.2 XML schema, pre-remove type.
    @Test
    void preRemoveCallbackIsRegisteredThroughClassElement()
            throws SAXException {

        ClassMetaData metadata = startSampleEntity();

        assertTrue(parser.startChild(
                "pre-remove",
                attrs("method-name", "beforeRemove")));

        parser.endChild("pre-remove");
        parser.endEntity("entity");

        assertEquals(1, metadata.getLifecycleMetaData()
                .getDeclaredCallbacks(
                        LifecycleEvent.BEFORE_DELETE).length);
    }

    // Source: Jakarta Persistence 3.2 chapter 3, Lifecycle Callback Methods.
    @Test
    void differentLifecycleEventsCanHaveDifferentMethods()
            throws SAXException {

        ClassMetaData metadata = startSampleEntity();

        assertTrue(parser.startChild(
                "pre-persist",
                attrs("method-name", "beforePersist")));
        parser.endChild("pre-persist");

        assertTrue(parser.startChild(
                "post-load",
                attrs("method-name", "afterLoad")));
        parser.endChild("post-load");

        parser.endEntity("entity");

        assertEquals(1, metadata.getLifecycleMetaData()
                .getDeclaredCallbacks(
                        LifecycleEvent.BEFORE_PERSIST).length);

        assertEquals(1, metadata.getLifecycleMetaData()
                .getDeclaredCallbacks(
                        LifecycleEvent.AFTER_LOAD).length);
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity attributes and basic subelement.
    @Test
    void parseFieldCreatesBasicFieldMetadata() throws SAXException {
        ClassMetaData metadata = startSampleEntity();

        assertTrue(parser.startChild("attributes", attrs()));

        assertTrue(parser.startChild(
                "basic",
                attrs("name", "name")));

        FieldMetaData field = metadata.getDeclaredField("name");

        assertNotNull(field);
        assertEquals("name", field.getName());
        assertEquals(String.class, field.getDeclaredType());
        assertEquals(FieldMetaData.MANAGE_PERSISTENT,
                field.getManagement());
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity attributes and id subelement.
    @Test
    void parseFieldCreatesPrimaryKeyMetadata() throws SAXException {
        ClassMetaData metadata = startSampleEntity();

        assertTrue(parser.startChild("attributes", attrs()));

        assertTrue(parser.startChild(
                "id",
                attrs("name", "id")));

        FieldMetaData field = metadata.getDeclaredField("id");

        assertNotNull(field);
        assertEquals(Long.class, field.getDeclaredType());
        assertTrue(field.isPrimaryKey());
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity attributes and version subelement.
    @Test
    void parseFieldCreatesVersionMetadata() throws SAXException {
        ClassMetaData metadata = startSampleEntity();

        assertTrue(parser.startChild("attributes", attrs()));

        assertTrue(parser.startChild(
                "version",
                attrs("name", "version")));

        FieldMetaData field = metadata.getDeclaredField("version");

        assertNotNull(field);
        assertTrue(field.isVersion());
        assertEquals(int.class, field.getDeclaredType());
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity attributes and transient subelement.
    @Test
    void parseFieldMarksTransientAttributeAsUnmanaged()
            throws SAXException {

        ClassMetaData metadata = startSampleEntity();

        assertTrue(parser.startChild("attributes", attrs()));

        assertTrue(parser.startChild(
                "transient",
                attrs("name", "ignored")));

        FieldMetaData field = metadata.getDeclaredField("ignored");

        assertTrue(field == null
                || field.getManagement() == FieldMetaData.MANAGE_NONE
                || field.isTransient());
    }

    // Source: Jakarta Persistence 3.2 chapter 12, attribute-level access overrides.
    @Test
    void parseFieldSupportsExplicitPropertyAccess()
            throws SAXException {

        ClassMetaData metadata = startSampleEntity();

        assertTrue(parser.startChild("attributes", attrs()));

        assertTrue(parser.startChild(
                "basic",
                attrs(
                        "name", "name",
                        "access", "PROPERTY")));

        FieldMetaData field = metadata.getDeclaredField("name");

        assertNotNull(field);
        assertTrue(AccessCode.isProperty(field));
    }

    // Source: Jakarta Persistence 3.2 chapter 12, attribute-level access overrides.
    @Test
    void parseFieldSupportsExplicitFieldAccess()
            throws SAXException {

        ClassMetaData metadata =
                startSampleEntity("access", "PROPERTY");

        assertTrue(parser.startChild("attributes", attrs()));

        assertTrue(parser.startChild(
                "basic",
                attrs(
                        "name", "name",
                        "access", "FIELD")));

        FieldMetaData field = metadata.getDeclaredField("name");

        assertNotNull(field);
        assertTrue(AccessCode.isField(field));
    }

    // Source: Jakarta Persistence 3.2 XML schema, basic type and optional attribute.
    @Test
    void parseFieldSupportsNonOptionalBasicAttribute()
            throws SAXException {

        ClassMetaData metadata = startSampleEntity();

        assertTrue(parser.startChild("attributes", attrs()));

        assertTrue(parser.startChild(
                "basic",
                attrs(
                        "name", "name",
                        "optional", "false")));

        FieldMetaData field = metadata.getDeclaredField("name");

        assertNotNull(field);
        assertEquals(FieldMetaData.NULL_EXCEPTION,
                field.getNullValue());
    }

    // Source: Jakarta Persistence 3.2 XML schema, basic type and fetch attribute.
    @Test
    void parseFieldSupportsLazyBasicAttribute()
            throws SAXException {

        ClassMetaData metadata = startSampleEntity();

        assertTrue(parser.startChild("attributes", attrs()));

        assertTrue(parser.startChild(
                "basic",
                attrs(
                        "name", "name",
                        "fetch", "LAZY")));

        FieldMetaData field = metadata.getDeclaredField("name");

        assertNotNull(field);
        assertFalse(field.isInDefaultFetchGroup());
    }

    // Source: Jakarta Persistence 3.2 XML schema, basic type and fetch attribute.
    @Test
    void parseFieldSupportsEagerBasicAttribute()
            throws SAXException {

        ClassMetaData metadata = startSampleEntity();

        assertTrue(parser.startChild("attributes", attrs()));

        assertTrue(parser.startChild(
                "basic",
                attrs(
                        "name", "name",
                        "fetch", "EAGER")));

        FieldMetaData field = metadata.getDeclaredField("name");

        assertNotNull(field);
        assertTrue(field.isInDefaultFetchGroup());
    }

    // Source: Jakarta Persistence 3.2 chapter 12, attributes may be sparsely populated.
    @Test
    void parseFieldHandlesMultipleDeclaredAttributes()
            throws SAXException {

        ClassMetaData metadata = startSampleEntity();

        assertTrue(parser.startChild("attributes", attrs()));

        assertTrue(parser.startChild(
                "id",
                attrs("name", "id")));
        parser.endChild("id");

        assertTrue(parser.startChild(
                "basic",
                attrs("name", "name")));
        parser.endChild("basic");

        assertTrue(parser.startChild(
                "version",
                attrs("name", "version")));
        parser.endChild("version");

        assertNotNull(metadata.getDeclaredField("id"));
        assertNotNull(metadata.getDeclaredField("name"));
        assertNotNull(metadata.getDeclaredField("version"));

        assertTrue(metadata.getDeclaredField("id").isPrimaryKey());
        assertTrue(metadata.getDeclaredField("version").isVersion());
    }
}