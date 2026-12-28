package org.apache.openjpa.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.openjpa.conf.OpenJPAConfigurationImpl;
import org.apache.openjpa.event.LifecycleCallbacks;
import org.apache.openjpa.event.LifecycleEvent;
import org.apache.openjpa.event.MethodLifecycleCallbacks;
import org.apache.openjpa.lib.meta.SourceTracker;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.SequenceMetaData;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.LocatorImpl;

class XMLPersistenceMetaDataParserLlmF1Test {

    /**
     * Sample persistent class used by the tests.
     * No database, enhancement, or persistence context is required.
     */
    public static class SampleEntity {
        public Long id;
        public String name;
        public int version;
        public String description;

        public SampleEntity() {
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void beforePersist() {
        }

        public void afterLoad() {
        }

        public void beforeRemove() {
        }
    }

    public static class SampleMappedSuperclass {
        public Long id;

        public SampleMappedSuperclass() {
        }
    }

    public static class SampleEmbeddable {
        public String value;

        public SampleEmbeddable() {
        }
    }

    /** Creates a parser configured for Jakarta Persistence 3.2. */
    private static XMLPersistenceMetaDataParser newParser() {
        OpenJPAConfigurationImpl conf = new OpenJPAConfigurationImpl();
        conf.setSpecification("jpa 3.2");

        XMLPersistenceMetaDataParser parser =
                new XMLPersistenceMetaDataParser(conf);

        LocatorImpl locator = new LocatorImpl();
        locator.setSystemId("test-orm.xml");
        locator.setLineNumber(12);
        locator.setColumnNumber(5);

        parser.setDocumentLocator(locator);
        return parser;
    }

    /** Creates SAX attributes from alternating names and values. */
    private static AttributesImpl attrs(String... pairs) {
        AttributesImpl attributes = new AttributesImpl();

        for (int i = 0; i < pairs.length; i += 2) {
            attributes.addAttribute(
                    "",
                    pairs[i],
                    pairs[i],
                    "CDATA",
                    pairs[i + 1]);
        }

        return attributes;
    }

    /** Creates attributes for an entity with explicit field access. */
    private static AttributesImpl entityAttrs() {
        return attrs(
                "class", SampleEntity.class.getName(),
                "access", "FIELD",
                "metadata-complete", "true");
    }

    /** Starts an entity and returns its registered metadata. */
    private static ClassMetaData startEntity(
            XMLPersistenceMetaDataParser parser) throws SAXException {

        assertTrue(parser.startClass("entity", entityAttrs()));

        ClassMetaData meta =
                parser.getRepository().getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        return meta;
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void startSequenceGenerator_mappingMode_registersSequenceWithExplicitValues() {
        XMLPersistenceMetaDataParser parser = newParser();

        parser.setMode(MetaDataModes.MODE_MAPPING);

        AttributesImpl attributes = attrs(
                "name", "invoiceGenerator",
                "sequence-name", "INVOICE_SEQ",
                "initial-value", "100",
                "allocation-size", "25",
                "schema", "ACCOUNTING",
                "catalog", "MAIN");

        assertTrue(parser.startSequenceGenerator(attributes));

        SequenceMetaData sequence =
                parser.getRepository()
                        .getCachedSequenceMetaData("invoiceGenerator");

        assertNotNull(sequence);
        assertEquals("invoiceGenerator", sequence.getName());
        assertEquals("INVOICE_SEQ", sequence.getSequence());
        assertEquals(100, sequence.getInitialValue());
        assertEquals(25, sequence.getAllocate());
        assertEquals("ACCOUNTING", sequence.getSchema());
        assertEquals("MAIN", sequence.getCatalog());
        assertEquals(SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin());
        assertEquals(SourceTracker.SRC_XML, sequence.getSourceType());
    }

    // Source: Jakarta Persistence 3.2 SequenceGenerator Javadoc
    @Test
    void startSequenceGenerator_omittedNumericAttributes_usesSpecificationDefaults() {
        XMLPersistenceMetaDataParser parser = newParser();

        AttributesImpl attributes = attrs(
                "name", "defaultGenerator",
                "sequence-name", "DEFAULT_SEQ");

        assertTrue(parser.startSequenceGenerator(attributes));

        SequenceMetaData sequence =
                parser.getRepository()
                        .getCachedSequenceMetaData("defaultGenerator");

        assertNotNull(sequence);
        assertEquals(1, sequence.getInitialValue());
        assertEquals(50, sequence.getAllocate());
        assertEquals("DEFAULT_SEQ", sequence.getSequence());
        assertEquals(SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void startSequenceGenerator_metadataOnlyMode_doesNotRegisterSequence() {
        XMLPersistenceMetaDataParser parser = newParser();

        parser.setMode(MetaDataModes.MODE_META);

        AttributesImpl attributes = attrs(
                "name", "ignoredGenerator",
                "sequence-name", "IGNORED_SEQ");

        assertFalse(parser.startSequenceGenerator(attributes));

        assertNull(parser.getRepository()
                .getCachedSequenceMetaData("ignoredGenerator"));
    }

    // Source: XMLPersistenceMetaDataParser.isMappingOverrideMode
    @Test
    void startSequenceGenerator_metadataModeWithMappingOverride_registersSequence() {
        XMLPersistenceMetaDataParser parser = newParser();

        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(true);

        AttributesImpl attributes = attrs(
                "name", "overrideGenerator",
                "sequence-name", "OVERRIDE_SEQ");

        assertTrue(parser.startSequenceGenerator(attributes));

        SequenceMetaData sequence =
                parser.getRepository()
                        .getCachedSequenceMetaData("overrideGenerator");

        assertNotNull(sequence);
        assertEquals("OVERRIDE_SEQ", sequence.getSequence());
    }

    // Source: OpenJPA manual, Sequence Generator
    @Test
    void startSequenceGenerator_pluginString_isStoredAsPlugin() {
        XMLPersistenceMetaDataParser parser = newParser();

        AttributesImpl attributes = attrs(
                "name", "tableGenerator",
                "sequence-name", "table(Table=AUTO_SEQ)",
                "allocation-size", "100");

        assertTrue(parser.startSequenceGenerator(attributes));

        SequenceMetaData sequence =
                parser.getRepository()
                        .getCachedSequenceMetaData("tableGenerator");

        assertNotNull(sequence);
        assertEquals("table(Table=AUTO_SEQ)",
                sequence.getSequencePlugin());
        assertNull(sequence.getSequence());
        assertEquals(100, sequence.getAllocate());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void startSequenceGenerator_insideEntity_recordsClassScope() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        startEntity(parser);

        AttributesImpl attributes = attrs(
                "name", "entityGenerator",
                "sequence-name", "ENTITY_SEQ");

        assertTrue(parser.startClassElement(
                "sequence-generator", attributes));

        SequenceMetaData sequence =
                parser.getRepository()
                        .getCachedSequenceMetaData("entityGenerator");

        assertNotNull(sequence);
        assertEquals(SampleEntity.class, sequence.getSourceScope());
        assertEquals(SourceTracker.SRC_XML, sequence.getSourceType());
        assertEquals(12, sequence.getLineNumber());
        assertEquals(5, sequence.getColNumber());

        parser.endClassElement("sequence-generator");
        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity Subelements and Attributes
    @Test
    void startClass_entity_registersMetadataAndEntityName() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        AttributesImpl attributes = attrs(
                "class", SampleEntity.class.getName(),
                "name", "Invoice",
                "access", "FIELD",
                "metadata-complete", "true");

        assertTrue(parser.startClass("entity", attributes));

        ClassMetaData meta =
                parser.getRepository().getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertEquals(SampleEntity.class, meta.getDescribedType());
        assertEquals("Invoice", meta.getTypeAlias());
        assertFalse(meta.isEmbeddedOnly());
        assertFalse(meta.isAbstract());
        assertEquals(SourceTracker.SRC_XML, meta.getSourceType());
        assertEquals(12, meta.getLineNumber());
        assertEquals(5, meta.getColNumber());

        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity access attribute
    @Test
    void startClass_explicitFieldAccess_setsClassAccessType() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(AccessCode.isField(meta.getAccessType()));
        assertTrue(AccessCode.isExplicit(meta.getAccessType()));

        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity cacheable attribute
    @Test
    void startClass_cacheableFalse_disablesCaching() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        AttributesImpl attributes = attrs(
                "class", SampleEntity.class.getName(),
                "access", "FIELD",
                "metadata-complete", "true",
                "cacheable", "false");

        assertTrue(parser.startClass("entity", attributes));

        ClassMetaData meta =
                parser.getRepository().getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertEquals(Boolean.FALSE, meta.getCacheEnabled());

        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, mapped-superclass Subelements and Attributes
    @Test
    void startClass_mappedSuperclass_marksClassAbstractAndEmbeddedOnly()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        AttributesImpl attributes = attrs(
                "class", SampleMappedSuperclass.class.getName(),
                "access", "FIELD",
                "metadata-complete", "true");

        assertTrue(parser.startClass("mapped-superclass", attributes));

        ClassMetaData meta = parser.getRepository()
                .getCachedMetaData(SampleMappedSuperclass.class);

        assertNotNull(meta);
        assertTrue(meta.isAbstract());
        assertTrue(meta.isEmbeddedOnly());

        parser.endClass("mapped-superclass");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, embeddable Subelements and Attributes
    @Test
    void startClass_embeddable_marksClassAsEmbeddable() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        AttributesImpl attributes = attrs(
                "class", SampleEmbeddable.class.getName(),
                "access", "FIELD",
                "metadata-complete", "true");

        assertTrue(parser.startClass("embeddable", attributes));

        ClassMetaData meta =
                parser.getRepository()
                        .getCachedMetaData(SampleEmbeddable.class);

        assertNotNull(meta);
        assertTrue(meta.isEmbeddable());
        assertTrue(meta.isEmbeddedOnly());
        assertFalse(meta.isAbstract());

        parser.endClass("embeddable");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClass_classAlreadyInParseList_isSkipped() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        parser.addToParseList(SampleEntity.class);

        assertFalse(parser.startClass("entity", entityAttrs()));

        assertNull(parser.getRepository()
                .getCachedMetaData(SampleEntity.class));
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClass_duplicateMetadata_isSkipped() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        assertTrue(parser.startClass("entity", entityAttrs()));

        ClassMetaData original =
                parser.getRepository().getCachedMetaData(SampleEntity.class);

        assertNotNull(original);

        parser.endClass("entity");

        assertFalse(parser.startClass("entity", entityAttrs()));

        assertSame(original,
                parser.getRepository().getCachedMetaData(SampleEntity.class));
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClass_queryOnlyMode_doesNotCreateClassMetadata()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        parser.setMode(MetaDataModes.MODE_QUERY);

        assertTrue(parser.startClass("entity", entityAttrs()));

        assertEquals(SampleEntity.class, parser.getParseClass());

        assertNull(parser.getRepository()
                .getCachedMetaData(SampleEntity.class));

        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 3, Lifecycle Callback Methods
    @Test
    void startCallback_prePersist_registersDeclaredCallback() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "pre-persist",
                attrs("method-name", "beforePersist")));

        parser.endClassElement("pre-persist");
        parser.endClass("entity");

        LifecycleCallbacks[] callbacks =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(LifecycleEvent.BEFORE_PERSIST);

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);
        assertTrue(callbacks[0] instanceof MethodLifecycleCallbacks);

        MethodLifecycleCallbacks callback =
                (MethodLifecycleCallbacks) callbacks[0];

        assertEquals("beforePersist",
                callback.getCallbackMethod().getName());
        assertEquals(SampleEntity.class,
                callback.getCallbackMethod().getDeclaringClass());
        assertFalse(callback.requiresArgument());
    }

    // Source: Jakarta Persistence 3.2 chapter 3, Lifecycle Callback Methods
    @Test
    void startCallback_postLoad_registersAfterLoadEvent() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "post-load",
                attrs("method-name", "afterLoad")));

        parser.endClassElement("post-load");
        parser.endClass("entity");

        LifecycleCallbacks[] callbacks =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(LifecycleEvent.AFTER_LOAD);

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);

        MethodLifecycleCallbacks callback =
                (MethodLifecycleCallbacks) callbacks[0];

        assertEquals("afterLoad",
                callback.getCallbackMethod().getName());
    }

    // Source: Jakarta Persistence 3.2 chapter 3, Lifecycle Callback Methods
    @Test
    void startCallback_preRemove_registersBeforeDeleteEvent()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "pre-remove",
                attrs("method-name", "beforeRemove")));

        parser.endClassElement("pre-remove");
        parser.endClass("entity");

        LifecycleCallbacks[] callbacks =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(LifecycleEvent.BEFORE_DELETE);

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);

        MethodLifecycleCallbacks callback =
                (MethodLifecycleCallbacks) callbacks[0];

        assertEquals("beforeRemove",
                callback.getCallbackMethod().getName());
    }

    // Source: XMLPersistenceMetaDataParser.startCallback
    @Test
    void startCallback_queryOnlyMode_ignoresCallback() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        parser.setMode(MetaDataModes.MODE_QUERY);

        assertTrue(parser.startClass("entity", entityAttrs()));

        assertFalse(parser.startClassElement(
                "pre-persist",
                attrs("method-name", "beforePersist")));

        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 3, Lifecycle Callback Methods
    @Test
    void startCallback_sameMethodForDifferentEvents_registersBoth()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "pre-persist",
                attrs("method-name", "beforePersist")));

        parser.endClassElement("pre-persist");

        assertTrue(parser.startClassElement(
                "pre-remove",
                attrs("method-name", "beforePersist")));

        parser.endClassElement("pre-remove");
        parser.endClass("entity");

        LifecycleCallbacks[] persistCallbacks =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(LifecycleEvent.BEFORE_PERSIST);

        LifecycleCallbacks[] removeCallbacks =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(LifecycleEvent.BEFORE_DELETE);

        assertNotNull(persistCallbacks);
        assertNotNull(removeCallbacks);
        assertEquals(1, persistCallbacks.length);
        assertEquals(1, removeCallbacks.length);

        assertEquals("beforePersist",
                ((MethodLifecycleCallbacks) persistCallbacks[0])
                        .getCallbackMethod().getName());

        assertEquals("beforePersist",
                ((MethodLifecycleCallbacks) removeCallbacks[0])
                        .getCallbackMethod().getName());
    }

    // Source: XMLPersistenceMetaDataParser.parseField and startId
    @Test
    void parseField_id_createsPrimaryKeyMetadata() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "id",
                attrs("name", "id")));

        FieldMetaData field = meta.getDeclaredField("id");

        assertNotNull(field);
        assertEquals("id", field.getName());
        assertEquals(Long.class, field.getDeclaredType());
        assertTrue(field.isPrimaryKey());
        assertTrue(field.isExplicit());
        assertEquals(0, field.getListingIndex());

        parser.endClassElement("id");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField and startVersion
    @Test
    void parseField_version_marksFieldAsVersion() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "version",
                attrs("name", "version")));

        FieldMetaData field = meta.getDeclaredField("version");

        assertNotNull(field);
        assertEquals(int.class, field.getDeclaredType());
        assertTrue(field.isVersion());
        assertTrue(field.isExplicit());
        assertFalse(field.isPrimaryKey());

        parser.endClassElement("version");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField and startStrategy
    @Test
    void parseField_basic_createsPersistentFieldMetadata() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "basic",
                attrs(
                        "name", "description",
                        "fetch", "EAGER")));

        FieldMetaData field = meta.getDeclaredField("description");

        assertNotNull(field);
        assertEquals(String.class, field.getDeclaredType());
        assertTrue(field.isExplicit());
        assertEquals(FieldMetaData.MANAGE_PERSISTENT,
                field.getManagement());
        assertTrue(field.isInDefaultFetchGroup());

        parser.endClassElement("basic");
        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 XML schema, basic complexType
    @Test
    void parseField_basicLazy_excludesFieldFromDefaultFetchGroup()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "basic",
                attrs(
                        "name", "description",
                        "fetch", "LAZY")));

        FieldMetaData field = meta.getDeclaredField("description");

        assertNotNull(field);
        assertFalse(field.isInDefaultFetchGroup());

        parser.endClassElement("basic");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void parseField_basicOptionalFalse_setsNullException() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "basic",
                attrs(
                        "name", "description",
                        "optional", "false")));

        FieldMetaData field = meta.getDeclaredField("description");

        assertNotNull(field);
        assertEquals(FieldMetaData.NULL_EXCEPTION,
                field.getNullValue());

        parser.endClassElement("basic");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy
    @Test
    void parseField_basicOptionalTrue_resetsPreviousNullException()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        FieldMetaData existing = meta.getDeclaredField("description");

        if (existing == null) {
            existing = meta.addDeclaredField("description", String.class);
        }

        existing.setNullValue(FieldMetaData.NULL_EXCEPTION);

        assertTrue(parser.startClassElement(
                "basic",
                attrs(
                        "name", "description",
                        "optional", "true")));

        FieldMetaData field = meta.getDeclaredField("description");

        assertNotNull(field);
        assertEquals(FieldMetaData.NULL_UNSET,
                field.getNullValue());

        parser.endClassElement("basic");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseField_multipleFields_assignsSequentialListingIndexes()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "id",
                attrs("name", "id")));

        parser.endClassElement("id");

        assertTrue(parser.startClassElement(
                "basic",
                attrs("name", "name")));

        parser.endClassElement("basic");

        assertTrue(parser.startClassElement(
                "version",
                attrs("name", "version")));

        parser.endClassElement("version");

        FieldMetaData id = meta.getDeclaredField("id");
        FieldMetaData name = meta.getDeclaredField("name");
        FieldMetaData version = meta.getDeclaredField("version");

        assertNotNull(id);
        assertNotNull(name);
        assertNotNull(version);

        assertEquals(0, id.getListingIndex());
        assertEquals(1, name.getListingIndex());
        assertEquals(2, version.getListingIndex());

        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.getFieldAccess and parseField
    @Test
    void parseField_explicitPropertyAccess_usesGetterMethod()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "basic",
                attrs(
                        "name", "name",
                        "access", "PROPERTY")));

        FieldMetaData field = meta.getDeclaredField("name");

        assertNotNull(field);
        assertEquals(String.class, field.getDeclaredType());
        assertTrue(AccessCode.isProperty(field.getAccessType()));
        assertTrue(AccessCode.isExplicit(field.getAccessType()));
        assertNotNull(field.getBackingMember());
        assertEquals("getName", field.getBackingMember().getName());

        parser.endClassElement("basic");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.getFieldAccess and parseField
    @Test
    void parseField_explicitFieldAccess_usesJavaField()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "basic",
                attrs(
                        "name", "name",
                        "access", "FIELD")));

        FieldMetaData field = meta.getDeclaredField("name");

        assertNotNull(field);
        assertEquals(String.class, field.getDeclaredType());
        assertTrue(AccessCode.isField(field.getAccessType()));
        assertNotNull(field.getBackingMember());
        assertEquals("name", field.getBackingMember().getName());

        parser.endClassElement("basic");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseField_existingField_reusesMetadataInstance()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        FieldMetaData existing = meta.getDeclaredField("description");

        if (existing == null) {
            existing = meta.addDeclaredField("description", String.class);
        }

        assertTrue(parser.startClassElement(
                "basic",
                attrs("name", "description")));

        FieldMetaData parsed = meta.getDeclaredField("description");

        assertSame(existing, parsed);
        assertTrue(parsed.isExplicit());

        parser.endClassElement("basic");
        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 XML schema, transient complexType
    @Test
    void parseField_transient_setsManagementToNone() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "transient",
                attrs("name", "description")));

        FieldMetaData field = meta.getDeclaredField("description");

        assertNotNull(field);
        assertTrue(field.isExplicit());
        assertEquals(FieldMetaData.MANAGE_NONE,
                field.getManagement());

        parser.endClassElement("transient");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField
    @Test
    void parseField_mappingOnlyMode_doesNotAssignListingIndex()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        parser.setMode(MetaDataModes.MODE_MAPPING);

        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "basic",
                attrs("name", "description")));

        FieldMetaData field = meta.getDeclaredField("description");

        assertNotNull(field);
        assertEquals(-1, field.getListingIndex());

        parser.endClassElement("basic");
        parser.endClass("entity");
    }
}