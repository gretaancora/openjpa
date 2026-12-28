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

class XMLPersistenceMetaDataParserLlmF3Test {

    /**
     * Sample persistent class used without annotations or enhancement.
     */
    public static class SampleEntity {
        private Long id;
        private String description;
        private int version;
        private String propertyValue;

        public SampleEntity() {
        }

        public String getPropertyValue() {
            return propertyValue;
        }

        public void setPropertyValue(String propertyValue) {
            this.propertyValue = propertyValue;
        }

        public void beforePersist() {
        }

        public void afterLoad() {
        }

        public void beforeRemove() {
        }
    }

    private static XMLPersistenceMetaDataParser newParser() {
        OpenJPAConfigurationImpl conf = new OpenJPAConfigurationImpl();
        conf.setSpecification("jpa 3.2");

        XMLPersistenceMetaDataParser parser =
                new XMLPersistenceMetaDataParser(conf);

        LocatorImpl locator = new LocatorImpl();
        locator.setSystemId("unit-test-orm.xml");
        locator.setLineNumber(10);
        locator.setColumnNumber(5);

        parser.setDocumentLocator(locator);
        return parser;
    }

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

    private static AttributesImpl entityAttrs(String... additional) {
        AttributesImpl attributes = attrs(
                "class", SampleEntity.class.getName(),
                "access", "FIELD",
                "metadata-complete", "true");

        for (int i = 0; i < additional.length; i += 2) {
            attributes.addAttribute(
                    "",
                    additional[i],
                    additional[i],
                    "CDATA",
                    additional[i + 1]);
        }

        return attributes;
    }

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
    void startSequenceGenerator_mappingMode_registersSequence() {
        XMLPersistenceMetaDataParser parser = newParser();
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertTrue(parser.startSequenceGenerator(attrs(
                "name", "invoiceGenerator",
                "sequence-name", "INVOICE_SEQ")));

        SequenceMetaData sequence =
                parser.getRepository()
                        .getCachedSequenceMetaData("invoiceGenerator");

        assertNotNull(sequence);
        assertEquals("invoiceGenerator", sequence.getName());
        assertEquals("INVOICE_SEQ", sequence.getSequence());
    }

    // Source: Jakarta Persistence 3.2 SequenceGenerator Javadoc
    @Test
    void startSequenceGenerator_omittedNumericAttributes_usesDefaults() {
        XMLPersistenceMetaDataParser parser = newParser();

        assertTrue(parser.startSequenceGenerator(attrs(
                "name", "defaultGenerator",
                "sequence-name", "DEFAULT_SEQ")));

        SequenceMetaData sequence =
                parser.getRepository()
                        .getCachedSequenceMetaData("defaultGenerator");

        assertNotNull(sequence);
        assertEquals(1, sequence.getInitialValue());
        assertEquals(50, sequence.getAllocate());
    }

    // Source: XML schema orm_3_2.xsd, sequence-generator complexType
    @Test
    void startSequenceGenerator_explicitAttributes_areStored() {
        XMLPersistenceMetaDataParser parser = newParser();

        assertTrue(parser.startSequenceGenerator(attrs(
                "name", "customGenerator",
                "sequence-name", "CUSTOM_SEQ",
                "initial-value", "100",
                "allocation-size", "25",
                "schema", "APP_SCHEMA",
                "catalog", "APP_CATALOG")));

        SequenceMetaData sequence =
                parser.getRepository()
                        .getCachedSequenceMetaData("customGenerator");

        assertNotNull(sequence);
        assertEquals("CUSTOM_SEQ", sequence.getSequence());
        assertEquals(100, sequence.getInitialValue());
        assertEquals(25, sequence.getAllocate());
        assertEquals("APP_SCHEMA", sequence.getSchema());
        assertEquals("APP_CATALOG", sequence.getCatalog());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void startSequenceGenerator_nativeSequence_usesNativePlugin() {
        XMLPersistenceMetaDataParser parser = newParser();

        assertTrue(parser.startSequenceGenerator(attrs(
                "name", "nativeGenerator",
                "sequence-name", "NATIVE_SEQ")));

        SequenceMetaData sequence =
                parser.getRepository()
                        .getCachedSequenceMetaData("nativeGenerator");

        assertNotNull(sequence);
        assertEquals(
                SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin());
        assertEquals("NATIVE_SEQ", sequence.getSequence());
    }

    // Source: OpenJPA manual, Sequence Generator and Named Seq Sequence
    @Test
    void startSequenceGenerator_pluginSequence_usesPluginInsteadOfNativeName() {
        XMLPersistenceMetaDataParser parser = newParser();

        assertTrue(parser.startSequenceGenerator(attrs(
                "name", "tableGenerator",
                "sequence-name", "table(Table=INVOICE_SEQUENCE)")));

        SequenceMetaData sequence =
                parser.getRepository()
                        .getCachedSequenceMetaData("tableGenerator");

        assertNotNull(sequence);
        assertEquals(
                "table(Table=INVOICE_SEQUENCE)",
                sequence.getSequencePlugin());
        assertNull(sequence.getSequence());
    }

    // Source: XMLPersistenceMetaDataParser.isMappingOverrideMode
    @Test
    void startSequenceGenerator_metadataOnlyMode_returnsFalse() {
        XMLPersistenceMetaDataParser parser = newParser();
        parser.setMode(MetaDataModes.MODE_META);

        assertFalse(parser.startSequenceGenerator(attrs(
                "name", "ignoredGenerator",
                "sequence-name", "IGNORED_SEQ")));

        assertNull(parser.getRepository()
                .getCachedSequenceMetaData("ignoredGenerator"));
    }

    // Source: XMLPersistenceMetaDataParser.isMappingOverrideMode
    @Test
    void startSequenceGenerator_metadataModeWithOverride_registersSequence() {
        XMLPersistenceMetaDataParser parser = newParser();
        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(true);

        assertTrue(parser.startSequenceGenerator(attrs(
                "name", "overrideGenerator",
                "sequence-name", "OVERRIDE_SEQ")));

        assertNotNull(parser.getRepository()
                .getCachedSequenceMetaData("overrideGenerator"));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void startSequenceGenerator_classScopedDeclaration_recordsClassScope()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();
        startEntity(parser);

        assertTrue(parser.startClassElement(
                "sequence-generator",
                attrs(
                        "name", "entityGenerator",
                        "sequence-name", "ENTITY_SEQ")));

        SequenceMetaData sequence =
                parser.getRepository()
                        .getCachedSequenceMetaData("entityGenerator");

        assertNotNull(sequence);
        assertEquals(SampleEntity.class, sequence.getSourceScope());
        assertEquals(SourceTracker.SRC_XML, sequence.getSourceType());

        parser.endClassElement("sequence-generator");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClass_entity_createsClassMetadata() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertEquals(SampleEntity.class, meta.getDescribedType());
        assertEquals(SourceTracker.SRC_XML, meta.getSourceType());
        assertFalse(meta.isEmbeddedOnly());

        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity name attribute
    @Test
    void startClass_entityName_setsTypeAlias() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        assertTrue(parser.startClass(
                "entity",
                entityAttrs("name", "InvoiceAlias")));

        ClassMetaData meta =
                parser.getRepository().getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertEquals("InvoiceAlias", meta.getTypeAlias());

        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity access attribute
    @Test
    void startClass_explicitFieldAccess_setsClassAccessType()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData meta = startEntity(parser);

        assertTrue(AccessCode.isField(meta.getAccessType()));
        assertTrue(AccessCode.isExplicit(meta.getAccessType()));

        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 2, Explicit Access Type
    @Test
    void startClass_explicitPropertyAccess_setsClassAccessType()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        assertTrue(parser.startClass(
                "entity",
                attrs(
                        "class", SampleEntity.class.getName(),
                        "access", "PROPERTY",
                        "metadata-complete", "true")));

        ClassMetaData meta =
                parser.getRepository().getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertTrue(AccessCode.isProperty(meta.getAccessType()));
        assertTrue(AccessCode.isExplicit(meta.getAccessType()));

        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity cacheable attribute
    @Test
    void startClass_cacheableFalse_disablesCaching() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        assertTrue(parser.startClass(
                "entity",
                entityAttrs("cacheable", "false")));

        ClassMetaData meta =
                parser.getRepository().getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertEquals(Boolean.FALSE, meta.getCacheEnabled());

        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, entity cacheable attribute
    @Test
    void startClass_cacheableTrue_enablesCaching() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        assertTrue(parser.startClass(
                "entity",
                entityAttrs("cacheable", "true")));

        ClassMetaData meta =
                parser.getRepository().getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertEquals(Boolean.TRUE, meta.getCacheEnabled());

        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClass_mappedSuperclass_setsAbstractAndEmbeddedOnly()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        assertTrue(parser.startClass(
                "mapped-superclass",
                entityAttrs()));

        ClassMetaData meta =
                parser.getRepository().getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertTrue(meta.isAbstract());
        assertTrue(meta.isEmbeddedOnly());

        parser.endClass("mapped-superclass");
    }

    // Source: XML schema orm_3_2.xsd, embeddable complexType
    @Test
    void startClass_embeddable_marksClassAsEmbeddable()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();

        assertTrue(parser.startClass(
                "embeddable",
                entityAttrs()));

        ClassMetaData meta =
                parser.getRepository().getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertTrue(meta.isEmbeddable());
        assertTrue(meta.isEmbeddedOnly());

        parser.endClass("embeddable");
    }

    // Source: XMLPersistenceMetaDataParser.startClass and parseListContains
    @Test
    void startClass_reentrantClass_returnsFalse() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();
        parser.addToParseList(SampleEntity.class);

        assertFalse(parser.startClass("entity", entityAttrs()));

        assertNull(parser.getRepository()
                .getCachedMetaData(SampleEntity.class));
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void startClass_duplicateMetadata_returnsFalse() throws SAXException {
        XMLPersistenceMetaDataParser parser = newParser();

        ClassMetaData original = startEntity(parser);
        parser.endClass("entity");

        assertFalse(parser.startClass("entity", entityAttrs()));

        assertSame(
                original,
                parser.getRepository().getCachedMetaData(SampleEntity.class));
    }

    // Source: XMLPersistenceMetaDataParser.startClass, MODE_QUERY branch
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

    // Source: XMLPersistenceMetaDataParser.startCallback and storeCallbacks
    @Test
    void startCallback_prePersist_registersLifecycleCallback()
            throws SAXException {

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

    // Source: XML schema orm_3_2.xsd, post-load complexType
    @Test
    void startCallback_postLoad_registersCorrectEvent()
            throws SAXException {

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
    void startCallback_differentEvents_registerIndependently()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();
        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "pre-persist",
                attrs("method-name", "beforePersist")));
        parser.endClassElement("pre-persist");

        assertTrue(parser.startClassElement(
                "pre-remove",
                attrs("method-name", "beforeRemove")));
        parser.endClassElement("pre-remove");

        assertTrue(parser.startClassElement(
                "post-load",
                attrs("method-name", "afterLoad")));
        parser.endClassElement("post-load");

        parser.endClass("entity");

        LifecycleCallbacks[] persist =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(LifecycleEvent.BEFORE_PERSIST);

        LifecycleCallbacks[] remove =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(LifecycleEvent.BEFORE_DELETE);

        LifecycleCallbacks[] load =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(LifecycleEvent.AFTER_LOAD);

        assertNotNull(persist);
        assertNotNull(remove);
        assertNotNull(load);

        assertEquals(1, persist.length);
        assertEquals(1, remove.length);
        assertEquals(1, load.length);

        assertEquals(
                "beforePersist",
                ((MethodLifecycleCallbacks) persist[0])
                        .getCallbackMethod().getName());

        assertEquals(
                "beforeRemove",
                ((MethodLifecycleCallbacks) remove[0])
                        .getCallbackMethod().getName());

        assertEquals(
                "afterLoad",
                ((MethodLifecycleCallbacks) load[0])
                        .getCallbackMethod().getName());
    }

    // Source: XMLPersistenceMetaDataParser.startCallback, metadata-mode guard
    @Test
    void startCallback_mappingOnlyMode_returnsFalse()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();
        parser.setMode(MetaDataModes.MODE_MAPPING);

        ClassMetaData meta = startEntity(parser);

        assertFalse(parser.startClassElement(
                "pre-persist",
                attrs("method-name", "beforePersist")));

        parser.endClass("entity");

        LifecycleCallbacks[] callbacks =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(LifecycleEvent.BEFORE_PERSIST);

        assertTrue(callbacks == null || callbacks.length == 0);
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

        parser.endClassElement("version");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField and startStrategy
    @Test
    void parseField_basic_createsPersistentFieldMetadata()
            throws SAXException {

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
        assertEquals(FieldMetaData.MANAGE_PERSISTENT,
                field.getManagement());
        assertTrue(field.isExplicit());
        assertTrue(field.isInDefaultFetchGroup());

        parser.endClassElement("basic");
        parser.endClass("entity");
    }

    // Source: XML schema orm_3_2.xsd, basic complexType
    @Test
    void parseField_basicOptionalFalse_setsNullException()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();
        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "basic",
                attrs(
                        "name", "description",
                        "optional", "false")));

        FieldMetaData field = meta.getDeclaredField("description");

        assertNotNull(field);
        assertEquals(
                FieldMetaData.NULL_EXCEPTION,
                field.getNullValue());

        parser.endClassElement("basic");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseBasic
    @Test
    void parseField_basicLazy_excludesDefaultFetchGroup()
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

    // Source: XMLPersistenceMetaDataParser.parseStrategy, TRANSIENT case
    @Test
    void parseField_transient_disablesFieldManagement()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();
        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "transient",
                attrs("name", "description")));

        FieldMetaData field = meta.getDeclaredField("description");

        assertNotNull(field);
        assertEquals(
                FieldMetaData.MANAGE_NONE,
                field.getManagement());

        parser.endClassElement("transient");
        parser.endClass("entity");
    }

    // Source: Jakarta Persistence 3.2 chapter 12, attribute-level access override
    @Test
    void parseField_propertyAccess_usesGetterInsteadOfField()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();
        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "basic",
                attrs(
                        "name", "propertyValue",
                        "access", "PROPERTY")));

        FieldMetaData field = meta.getDeclaredField("propertyValue");

        assertNotNull(field);
        assertEquals(String.class, field.getDeclaredType());
        assertTrue(AccessCode.isProperty(field.getAccessType()));
        assertTrue(AccessCode.isExplicit(field.getAccessType()));
        assertNotNull(field.getBackingMember());
        assertEquals(
                "getPropertyValue",
                field.getBackingMember().getName());

        parser.endClassElement("basic");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.getFieldAccess and parseField
    @Test
    void parseField_fieldAccess_usesDeclaredField()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();
        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "basic",
                attrs(
                        "name", "description",
                        "access", "FIELD")));

        FieldMetaData field = meta.getDeclaredField("description");

        assertNotNull(field);
        assertTrue(AccessCode.isField(field.getAccessType()));
        assertNotNull(field.getBackingMember());
        assertEquals(
                "description",
                field.getBackingMember().getName());

        parser.endClassElement("basic");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField, listing-index assignment
    @Test
    void parseField_multipleFields_receiveSequentialListingIndexes()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();
        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "id",
                attrs("name", "id")));
        parser.endClassElement("id");

        assertTrue(parser.startClassElement(
                "basic",
                attrs("name", "description")));
        parser.endClassElement("basic");

        assertTrue(parser.startClassElement(
                "version",
                attrs("name", "version")));
        parser.endClassElement("version");

        FieldMetaData id = meta.getDeclaredField("id");
        FieldMetaData description = meta.getDeclaredField("description");
        FieldMetaData version = meta.getDeclaredField("version");

        assertNotNull(id);
        assertNotNull(description);
        assertNotNull(version);

        assertEquals(0, id.getListingIndex());
        assertEquals(1, description.getListingIndex());
        assertEquals(2, version.getListingIndex());

        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField, existing-field lookup
    @Test
    void parseField_existingField_reusesMetadataInstance()
            throws SAXException {

        XMLPersistenceMetaDataParser parser = newParser();
        ClassMetaData meta = startEntity(parser);

        assertTrue(parser.startClassElement(
                "basic",
                attrs("name", "description")));

        FieldMetaData original = meta.getDeclaredField("description");
        assertNotNull(original);

        parser.endClassElement("basic");

        assertTrue(parser.startClassElement(
                "basic",
                attrs(
                        "name", "description",
                        "fetch", "LAZY")));

        FieldMetaData updated = meta.getDeclaredField("description");

        assertSame(original, updated);
        assertFalse(updated.isInDefaultFetchGroup());

        parser.endClassElement("basic");
        parser.endClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField, mapping-mode listing guard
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