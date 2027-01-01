package org.apache.openjpa.persistence;

import org.apache.openjpa.conf.OpenJPAConfigurationImpl;
import org.apache.openjpa.event.LifecycleCallbacks;
import org.apache.openjpa.event.LifecycleEvent;
import org.apache.openjpa.event.MethodLifecycleCallbacks;
import org.apache.openjpa.lib.log.Log;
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
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class XMLPersistenceMetaDataParserC1LlmCoTTest {

    private OpenJPAConfigurationImpl configuration;
    private MetaDataRepository repository;
    private Log log;
    private TestParser parser;

    private ClassMetaData classMeta;
    private LifecycleMetaData lifecycleMeta;

    public static class SampleEntity {
        public long id;
        public int version;
        public String name;
        public String description;

        public SampleEntity() {
        }

        public long getId() {
            return id;
        }

        public void setId(long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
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

        private final MetaDataRepository repository;

        private int testMode =
                MetaDataModes.MODE_META |
                MetaDataModes.MODE_MAPPING;

        private boolean mappingOverride = true;

        TestParser(
                OpenJPAConfigurationImpl configuration,
                MetaDataRepository repository) {

            super(configuration);
            this.repository = repository;
        }

        @Override
        public MetaDataRepository getRepository() {
            return repository;
        }

        @Override
        protected boolean isMetaDataMode() {
            return (testMode & MetaDataModes.MODE_META) != 0;
        }

        @Override
        protected boolean isMappingMode() {
            return (testMode & MetaDataModes.MODE_MAPPING) != 0;
        }

        @Override
        protected boolean isQueryMode() {
            return (testMode & MetaDataModes.MODE_QUERY) != 0;
        }

        @Override
        protected boolean isMappingOverrideMode() {
            return isMappingMode()
                    || (mappingOverride && isMetaDataMode());
        }

        void useMode(int mode) {
            this.testMode = mode;
        }

        void useMappingOverride(boolean enabled) {
            this.mappingOverride = enabled;
        }

        @Override
        protected Class<?> classForName(String name)
                throws SAXException {

            if (SampleEntity.class.getName().equals(name)) {
                return SampleEntity.class;
            }

            return super.classForName(name);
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

        Object element() {
            return currentElement();
        }
    }

    @BeforeEach
    void setUp() {
        configuration = new OpenJPAConfigurationImpl(false);

        repository = mock(MetaDataRepository.class);
        log = mock(Log.class);

        parser = new TestParser(configuration, repository);
        parser.setLog(log);

        classMeta = mock(ClassMetaData.class);
        lifecycleMeta = mock(LifecycleMetaData.class);

        doReturn(SampleEntity.class)
                .when(classMeta).getDescribedType();

        when(classMeta.getFields())
                .thenReturn(new FieldMetaData[0]);

        when(classMeta.getLifecycleMetaData())
                .thenReturn(lifecycleMeta);

        when(repository.getCachedMetaData(SampleEntity.class))
                .thenReturn(null);

        when(repository.addMetaData(
                eq(SampleEntity.class),
                anyInt(),
                anyBoolean()))
                .thenReturn(classMeta);
    }

    private static Attributes attrs(String... values) {
        if (values.length % 2 != 0) {
            throw new IllegalArgumentException(
                    "Attributes must be name/value pairs");
        }

        AttributesImpl result = new AttributesImpl();

        for (int i = 0; i < values.length; i += 2) {
            result.addAttribute(
                    "",
                    values[i],
                    values[i],
                    "CDATA",
                    values[i + 1]);
        }

        return result;
    }

    private Attributes entityAttrs(String... extra) {
        String[] values = new String[extra.length + 4];

        values[0] = "class";
        values[1] = SampleEntity.class.getName();
        values[2] = "metadata-complete";
        values[3] = "true";

        System.arraycopy(extra, 0, values, 4, extra.length);

        return attrs(values);
    }

    private void beginEntity() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                entityAttrs("access", "FIELD")));
    }

    private SequenceMetaData sequence(String name) {
        SequenceMetaData meta = mock(SequenceMetaData.class);

        when(repository.addSequenceMetaData(name))
                .thenReturn(meta);

        return meta;
    }

    private FieldMetaData field(String name) {
        FieldMetaData fmd = mock(FieldMetaData.class);

        when(classMeta.getDeclaredField(name))
                .thenReturn(null);

        when(classMeta.addDeclaredField(
                eq(name),
                any()))
                .thenReturn(fmd);

        return fmd;
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator.
    @Test
    void sequenceGeneratorIsSkippedWithoutMappingOverride() {
        parser.useMode(MetaDataModes.MODE_META);
        parser.useMappingOverride(false);

        assertFalse(parser.beginSequence(attrs(
                "name", "disabled",
                "sequence-name", "SEQ_DISABLED")));

        verify(repository, never())
                .addSequenceMetaData(anyString());
    }

    // Source: Jakarta Persistence 3.2 SequenceGenerator Javadoc.
    @Test
    void sequenceGeneratorUsesDefaultNumericValues() {
        SequenceMetaData meta = sequence("defaultSeq");

        assertTrue(parser.beginSequence(attrs(
                "name", "defaultSeq",
                "sequence-name", "SEQ_DEFAULT")));

        verify(meta).setInitialValue(1);
        verify(meta).setAllocate(50);
        verify(meta).setSequence("SEQ_DEFAULT");
        verify(meta).setSequencePlugin(
                SequenceMetaData.IMPL_NATIVE);
    }

    // Source: orm_3_2.xsd, sequence-generator complex type.
    @Test
    void sequenceGeneratorUsesExplicitAttributes() {
        SequenceMetaData meta = sequence("customSeq");

        assertTrue(parser.beginSequence(attrs(
                "name", "customSeq",
                "sequence-name", "CUSTOM_SEQUENCE",
                "initial-value", "100",
                "allocation-size", "25",
                "schema", "APP",
                "catalog", "MAIN")));

        verify(meta).setSequence("CUSTOM_SEQUENCE");
        verify(meta).setInitialValue(100);
        verify(meta).setAllocate(25);
        verify(meta).setSchema("APP");
        verify(meta).setCatalog("MAIN");
    }

    // Source: OpenJPA manual, Sequence Generator.
    @Test
    void sequenceGeneratorRecognizesPluginSyntax() {
        SequenceMetaData meta = sequence("pluginSeq");

        assertTrue(parser.beginSequence(attrs(
                "name", "pluginSeq",
                "sequence-name", "table(Table=AUTO_SEQ)",
                "allocation-size", "100")));

        verify(meta).setSequencePlugin(
                "table(Table=AUTO_SEQ)");
        verify(meta).setSequence(null);
        verify(meta).setAllocate(100);
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator.
    @Test
    void sequenceGeneratorReplacesExistingDefinition() {
        SequenceMetaData oldMeta = mock(SequenceMetaData.class);
        SequenceMetaData newMeta = sequence("existing");

        when(repository.getCachedSequenceMetaData("existing"))
                .thenReturn(oldMeta);

        assertTrue(parser.beginSequence(attrs(
                "name", "existing",
                "sequence-name", "NEW_SEQ")));

        verify(repository).addSequenceMetaData("existing");
        verify(newMeta).setSequence("NEW_SEQ");
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator.
    @Test
    void sequenceGeneratorRejectsInvalidInitialValue() {
        sequence("invalid");

        assertThrows(NumberFormatException.class,
                () -> parser.beginSequence(attrs(
                        "name", "invalid",
                        "sequence-name", "SEQ",
                        "initial-value", "not-a-number")));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator.
    @Test
    void sequenceGeneratorRejectsInvalidAllocationSize() {
        sequence("invalidAllocation");

        assertThrows(NumberFormatException.class,
                () -> parser.beginSequence(attrs(
                        "name", "invalidAllocation",
                        "sequence-name", "SEQ",
                        "allocation-size", "invalid")));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator.
    @Test
    void classScopedSequenceRecordsItsOwningClass()
            throws SAXException {

        beginEntity();

        SequenceMetaData meta = sequence("classSeq");

        assertTrue(parser.beginSequence(attrs(
                "name", "classSeq",
                "sequence-name", "CLASS_SEQ")));

        verify(meta).setSource(
                isNull(),
                eq(SampleEntity.class),
                eq(org.apache.openjpa.lib.meta.SourceTracker.SRC_XML));
    }

    // Source: Jakarta Persistence 3.2, Access Type.
    @Test
    void entityUsesExplicitFieldAccess() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                entityAttrs("access", "FIELD")));

        verify(repository).addMetaData(
                eq(SampleEntity.class),
                eq(AccessCode.EXPLICIT | AccessCode.FIELD),
                eq(true));

        assertSame(classMeta, parser.element());
    }

    // Source: Jakarta Persistence 3.2, Explicit Access Type.
    @Test
    void entityUsesExplicitPropertyAccess() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                entityAttrs("access", "PROPERTY")));

        verify(repository).addMetaData(
                eq(SampleEntity.class),
                eq(AccessCode.EXPLICIT | AccessCode.PROPERTY),
                eq(true));
    }

    // Source: Jakarta Persistence 3.2, entity Subelements and Attributes.
    @Test
    void entityNameOverridesDefaultAlias() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                entityAttrs(
                        "access", "FIELD",
                        "name", "RenamedEntity")));

        verify(classMeta).setTypeAlias("RenamedEntity");
    }

    // Source: Jakarta Persistence 3.2, entity cacheable attribute.
    @Test
    void entityCacheableFalseDisablesCaching() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                entityAttrs(
                        "access", "FIELD",
                        "cacheable", "false")));

        verify(classMeta).setCacheEnabled(false);
    }

    // Source: Jakarta Persistence 3.2, entity cacheable attribute.
    @Test
    void entityCacheableTrueEnablesCaching() throws SAXException {
        assertTrue(parser.beginClass(
                "entity",
                entityAttrs(
                        "access", "FIELD",
                        "cacheable", "true")));

        verify(classMeta).setCacheEnabled(true);
    }

    // Source: XMLPersistenceMetaDataParser.startClass.
    @Test
    void mappedSuperclassIsAbstractAndEmbeddedOnly()
            throws SAXException {

        assertTrue(parser.beginClass(
                "mapped-superclass",
                entityAttrs("access", "FIELD")));

        verify(classMeta).setAbstract(true);
        verify(classMeta).setEmbeddedOnly(true);
    }

    // Source: XMLPersistenceMetaDataParser.startClass.
    @Test
    void embeddableIsMarkedAsEmbeddable()
            throws SAXException {

        assertTrue(parser.beginClass(
                "embeddable",
                entityAttrs("access", "FIELD")));

        verify(classMeta).setEmbeddable();
        verify(classMeta).setEmbeddedOnly(true);
        verify(classMeta).setAbstract(false);
    }

    // Source: Jakarta Persistence 3.2, XML Overriding Rules, metadata-complete.
    @Test
    void metadataCompleteMarksExistingFieldsExplicit()
            throws SAXException {

        FieldMetaData existing = mock(FieldMetaData.class);

        when(classMeta.getFields())
                .thenReturn(new FieldMetaData[]{existing});

        beginEntity();

        verify(existing).setExplicit(true);
    }

    // Source: XMLPersistenceMetaDataParser.startClass.
    @Test
    void classInActiveParseListIsSkipped()
            throws SAXException {

        parser.addToParseList(SampleEntity.class);

        assertFalse(parser.beginClass(
                "entity",
                entityAttrs("access", "FIELD")));

        verify(repository, never())
                .addMetaData(
                        eq(SampleEntity.class),
                        anyInt(),
                        anyBoolean());
    }

    // Source: XMLPersistenceMetaDataParser.startClass.
    @Test
    void alreadyLoadedClassMetadataIsSkipped()
            throws SAXException {

        when(repository.getCachedMetaData(SampleEntity.class))
                .thenReturn(classMeta);

        when(classMeta.getSourceMode())
                .thenReturn(MetaDataModes.MODE_META);

        assertFalse(parser.beginClass(
                "entity",
                entityAttrs("access", "FIELD")));

        verify(repository, never())
                .addMetaData(
                        eq(SampleEntity.class),
                        anyInt(),
                        anyBoolean());
    }

    // Source: XMLPersistenceMetaDataParser.startClass.
    @Test
    void queryOnlyModeDoesNotCreateClassMetadata()
            throws SAXException {

        parser.useMode(MetaDataModes.MODE_QUERY);

        assertTrue(parser.beginClass(
                "entity",
                entityAttrs("access", "FIELD")));

        verify(repository, never())
                .addMetaData(
                        eq(SampleEntity.class),
                        anyInt(),
                        anyBoolean());
    }

    // Source: Jakarta Persistence 3.2, Lifecycle Callback Methods.
    @Test
    void prePersistCallbackIsRegistered()
            throws SAXException {

        beginEntity();

        assertTrue(parser.beginElement(
                "pre-persist",
                attrs("method-name", "beforePersist")));

        parser.finishElement("pre-persist");
        parser.finishClass("entity");

        verify(lifecycleMeta).setDeclaredCallbacks(
                eq(LifecycleEvent.BEFORE_PERSIST),
                argThat(callbacks ->
                        callbacks != null
                                && callbacks.length == 1
                                && callbacks[0]
                                instanceof MethodLifecycleCallbacks),
                eq(0));
    }

    // Source: Jakarta Persistence 3.2, Entity Listeners and Callback Methods.
    @Test
    void postPersistCallbackIsRegistered()
            throws SAXException {

        assertCallback(
                "post-persist",
                "afterPersist",
                LifecycleEvent.AFTER_PERSIST_PERFORMED);
    }

    // Source: Jakarta Persistence 3.2, Entity Listeners and Callback Methods.
    @Test
    void preRemoveCallbackIsRegistered()
            throws SAXException {

        assertCallback(
                "pre-remove",
                "beforeRemove",
                LifecycleEvent.BEFORE_DELETE);
    }

    // Source: Jakarta Persistence 3.2, Entity Listeners and Callback Methods.
    @Test
    void postRemoveCallbackIsRegistered()
            throws SAXException {

        assertCallback(
                "post-remove",
                "afterRemove",
                LifecycleEvent.AFTER_DELETE_PERFORMED);
    }

    // Source: Jakarta Persistence 3.2, Entity Listeners and Callback Methods.
    @Test
    void preUpdateCallbackIsRegistered()
            throws SAXException {

        assertCallback(
                "pre-update",
                "beforeUpdate",
                LifecycleEvent.BEFORE_UPDATE);
    }

    // Source: Jakarta Persistence 3.2, Entity Listeners and Callback Methods.
    @Test
    void postUpdateCallbackIsRegistered()
            throws SAXException {

        assertCallback(
                "post-update",
                "afterUpdate",
                LifecycleEvent.AFTER_UPDATE_PERFORMED);
    }

    // Source: Jakarta Persistence 3.2, Entity Listeners and Callback Methods.
    @Test
    void postLoadCallbackIsRegistered()
            throws SAXException {

        assertCallback(
                "post-load",
                "afterLoad",
                LifecycleEvent.AFTER_LOAD);
    }

    private void assertCallback(
            String element,
            String method,
            int event) throws SAXException {

        beginEntity();

        assertTrue(parser.beginElement(
                element,
                attrs("method-name", method)));

        parser.finishElement(element);
        parser.finishClass("entity");

        verify(lifecycleMeta).setDeclaredCallbacks(
                eq(event),
                argThat(callbacks ->
                        callbacks != null
                                && callbacks.length == 1),
                eq(0));
    }

    // Source: XMLPersistenceMetaDataParser.startCallback.
    @Test
    void callbackIsSkippedOutsideMetadataMode()
            throws SAXException {

        parser.useMode(MetaDataModes.MODE_MAPPING);

        beginEntity();

        assertFalse(parser.beginElement(
                "pre-persist",
                attrs("method-name", "beforePersist")));
    }

    // Source: Jakarta Persistence 3.2, Lifecycle Callback Methods.
    @Test
    void differentLifecycleEventsCanUseDifferentMethods()
            throws SAXException {

        beginEntity();

        assertTrue(parser.beginElement(
                "pre-persist",
                attrs("method-name", "beforePersist")));

        parser.finishElement("pre-persist");

        assertTrue(parser.beginElement(
                "post-load",
                attrs("method-name", "afterLoad")));

        parser.finishElement("post-load");
        parser.finishClass("entity");

        verify(lifecycleMeta).setDeclaredCallbacks(
                eq(LifecycleEvent.BEFORE_PERSIST),
                any(LifecycleCallbacks[].class),
                eq(0));

        verify(lifecycleMeta).setDeclaredCallbacks(
                eq(LifecycleEvent.AFTER_LOAD),
                any(LifecycleCallbacks[].class),
                eq(0));
    }

    // Source: XMLPersistenceMetaDataParser.startId.
    @Test
    void idElementMarksFieldAsPrimaryKey()
            throws SAXException {

        beginEntity();

        FieldMetaData fmd = field("id");

        assertTrue(parser.beginElement(
                "id",
                attrs("name", "id")));

        verify(fmd).setExplicit(true);
        verify(fmd).setPrimaryKey(true);

        assertSame(fmd, parser.element());
    }

    // Source: XMLPersistenceMetaDataParser.startVersion.
    @Test
    void versionElementMarksVersionField()
            throws SAXException {

        beginEntity();

        FieldMetaData fmd = field("version");

        assertTrue(parser.beginElement(
                "version",
                attrs("name", "version")));

        verify(fmd).setExplicit(true);
        verify(fmd).setVersion(true);
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy.
    @Test
    void basicElementMarksFieldPersistent()
            throws SAXException {

        beginEntity();

        FieldMetaData fmd = field("name");

        assertTrue(parser.beginElement(
                "basic",
                attrs("name", "name")));

        verify(fmd).setExplicit(true);
        verify(fmd).setManagement(
                FieldMetaData.MANAGE_PERSISTENT);
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy.
    @Test
    void optionalFalseRequiresNonNullField()
            throws SAXException {

        beginEntity();

        FieldMetaData fmd = field("name");

        assertTrue(parser.beginElement(
                "basic",
                attrs(
                        "name", "name",
                        "optional", "false")));

        verify(fmd).setNullValue(
                FieldMetaData.NULL_EXCEPTION);
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy.
    @Test
    void optionalTrueResetsPreviousNullRestriction()
            throws SAXException {

        beginEntity();

        FieldMetaData fmd = field("name");

        when(fmd.getNullValue())
                .thenReturn(FieldMetaData.NULL_EXCEPTION);

        assertTrue(parser.beginElement(
                "basic",
                attrs(
                        "name", "name",
                        "optional", "true")));

        verify(fmd).setNullValue(
                FieldMetaData.NULL_UNSET);
    }

    // Source: XMLPersistenceMetaDataParser.parseBasic.
    @Test
    void lazyBasicFieldIsExcludedFromDefaultFetchGroup()
            throws SAXException {

        beginEntity();

        FieldMetaData fmd = field("description");

        assertTrue(parser.beginElement(
                "basic",
                attrs(
                        "name", "description",
                        "fetch", "LAZY")));

        verify(fmd).setInDefaultFetchGroup(false);
    }

    // Source: XMLPersistenceMetaDataParser.parseBasic.
    @Test
    void eagerBasicFieldIsIncludedInDefaultFetchGroup()
            throws SAXException {

        beginEntity();

        FieldMetaData fmd = field("description");

        assertTrue(parser.beginElement(
                "basic",
                attrs(
                        "name", "description",
                        "fetch", "EAGER")));

        verify(fmd).setInDefaultFetchGroup(true);
    }

    // Source: XMLPersistenceMetaDataParser.parseField.
    @Test
    void existingFieldMetadataIsReused()
            throws SAXException {

        beginEntity();

        FieldMetaData existing = mock(FieldMetaData.class);

        when(classMeta.getDeclaredField("name"))
                .thenReturn(existing);

        when(existing.getDeclaredType())
                .thenReturn(String.class);

        when(existing.getAccessType())
                .thenReturn(AccessCode.FIELD);

        when(classMeta.getAccessType())
                .thenReturn(AccessCode.FIELD);

        assertTrue(parser.beginElement(
                "basic",
                attrs("name", "name")));

        assertSame(existing, parser.element());

        verify(classMeta, never())
                .addDeclaredField(
                        eq("name"),
                        any());
    }

    // Source: XMLPersistenceMetaDataParser.parseField.
    @Test
    void fieldListingPositionIncreases()
            throws SAXException {

        beginEntity();

        FieldMetaData first = field("id");

        assertTrue(parser.beginElement(
                "id",
                attrs("name", "id")));

        verify(first).setListingIndex(0);

        parser.finishElement("id");

        FieldMetaData second = field("version");

        assertTrue(parser.beginElement(
                "version",
                attrs("name", "version")));

        verify(second).setListingIndex(1);
    }

    // Source: XMLPersistenceMetaDataParser.getFieldAccess.
    @Test
    void explicitFieldAccessIsAccepted()
            throws SAXException {

        beginEntity();

        FieldMetaData fmd = field("name");

        assertTrue(parser.beginElement(
                "basic",
                attrs(
                        "name", "name",
                        "access", "FIELD")));

        assertSame(fmd, parser.element());
        verify(fmd).setExplicit(true);
    }
}
