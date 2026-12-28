package org.apache.openjpa.persistence;

import static org.junit.jupiter.api.Assertions.*;

import org.apache.openjpa.conf.OpenJPAConfigurationImpl;
import org.apache.openjpa.event.LifecycleCallbacks;
import org.apache.openjpa.event.LifecycleEvent;
import org.apache.openjpa.event.MethodLifecycleCallbacks;
import org.apache.openjpa.lib.conf.Configurations;
import org.apache.openjpa.lib.meta.SourceTracker;
import org.apache.openjpa.meta.AccessCode;
import org.apache.openjpa.meta.ClassMetaData;
import org.apache.openjpa.meta.FieldMetaData;
import org.apache.openjpa.meta.MetaDataModes;
import org.apache.openjpa.meta.MetaDataRepository;
import org.apache.openjpa.meta.SequenceMetaData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;

/**
 * Category-partition and boundary-value tests for
 * XMLPersistenceMetaDataParser in Apache OpenJPA 4.3.
 *
 * Methods under test:
 * 1. startSequenceGenerator(Attributes)
 * 2. startClass(String, Attributes)
 * 3. startCallback(MetaDataTag, Attributes), reached through startClassElement
 * 4. parseField(Attributes), reached through startClassElement
 *
 * CATEGORY PARTITIONS
 *
 * 1. startSequenceGenerator
 *
 * State: parsing mode and mapping-override flag.
 *   S1: MODE_NONE, invalid for mapping, returns false.
 *   S2: MODE_META with override=false, returns false.
 *   S3: MODE_META with override=true, accepted.
 *   S4: MODE_MAPPING, accepted.
 *   S5: MODE_QUERY, returns false.
 *
 * Input: generator name.
 *   N1: new nonempty name.
 *   N2: existing name, replacement/override.
 *   N3: empty name, XML schema permits xsd:string.
 *
 * Input: sequence-name.
 *   Q1: ordinary database sequence name.
 *   Q2: plugin string containing parentheses.
 *   Q3: empty string, boundary value.
 *   Q4: missing attribute, invalid for this implementation:
 *       seq.indexOf is called before the null check.
 *
 * Input: initial-value and allocation-size.
 *   I1: omitted, defaults 1 and 50.
 *   I2: zero, lower numerical boundary.
 *   I3: one, positive boundary.
 *   I4: positive values greater than one.
 *   I5: negative values, valid xsd:int but semantically questionable.
 *   I6: Integer.MIN_VALUE and Integer.MAX_VALUE.
 *   I7: malformed integer, invalid.
 *   I8: integer overflow, invalid.
 *
 * Input: schema and catalog.
 *   C1: omitted, null.
 *   C2: empty string.
 *   C3: nonempty strings.
 *
 * State: current element.
 *   E1: no current class, global sequence scope is null.
 *   E2: current ClassMetaData, sequence scope is the described class.
 *
 * State: source locator.
 *   L1: absent, no locator-derived position.
 *
 * 2. startClass
 *
 * Input: element name.
 *   K1: entity.
 *   K2: mapped-superclass.
 *   K3: embeddable.
 *
 * Input: class attribute.
 *   T1: existing loadable class.
 *   T2: nonexistent class, invalid.
 *   T3: missing class, invalid according to the XML schema.
 *
 * Input: access.
 *   A1: FIELD.
 *   A2: PROPERTY.
 *   A3: omitted, default access.
 *   A4: invalid token, implementation falls back to FIELD.
 *
 * Input: metadata-complete.
 *   M1: omitted.
 *   M2: "false".
 *   M3: "true".
 *   M4: other lexical value, treated as false.
 *
 * Input: entity name.
 *   EN1: omitted.
 *   EN2: empty.
 *   EN3: nonempty.
 *
 * Input: cacheable.
 *   CA1: omitted.
 *   CA2: "true".
 *   CA3: "false".
 *
 * State: parsing mode.
 *   P1: MODE_META.
 *   P2: MODE_MAPPING.
 *   P3: MODE_QUERY only.
 *   P4: combined metadata and mapping modes.
 *
 * State: repository and active parse list.
 *   R1: class not cached.
 *   R2: class cached with matching source mode, duplicate rejected.
 *   R3: class cached with no conflicting source mode, reused.
 *   R4: class already in active parse list, rejected.
 *
 * State: annotation parser.
 *   AP1: absent.
 *   AP2: metadata-complete=true, annotation parser disabled.
 *
 * 3. startCallback
 *
 * Input: callback element.
 *   CB1: pre-persist.
 *   CB2: post-persist.
 *   CB3: pre-remove.
 *   CB4: post-remove.
 *   CB5: pre-update.
 *   CB6: post-update.
 *   CB7: post-load.
 *
 * Input: method-name.
 *   CM1: existing zero-argument entity callback.
 *   CM2: another existing method for a different event.
 *   CM3: nonexistent method, invalid.
 *   CM4: missing method-name, invalid according to the XML schema.
 *
 * State: parsing mode.
 *   CP1: metadata mode enabled.
 *   CP2: metadata mode disabled, callback rejected.
 *
 * State: callback collection.
 *   CC1: empty, first callback.
 *   CC2: already contains callback for another event.
 *   CC3: already contains callback for the same event.
 *
 * State: callback owner.
 *   CO1: current entity class, MethodLifecycleCallbacks.
 *   CO2: no class context, system-level callbacks.
 *   CO3: entity-listener context, BeanLifecycleCallbacks.
 *
 * State: callback configuration.
 *   CF1: multiple methods for one event disallowed, default.
 *   CF2: multiple methods for one event allowed.
 *
 * Boundary: zero, one and two callbacks for an event.
 *
 * 4. parseField
 *
 * Input: XML element.
 *   F1: id.
 *   F2: version.
 *   F3: basic.
 *   F4: transient.
 *
 * Input: name.
 *   FN1: existing Java field.
 *   FN2: existing Java property.
 *   FN3: nonexistent member, invalid.
 *   FN4: missing name, invalid according to the XML schema.
 *
 * Input: access.
 *   FA1: omitted, inherit class access.
 *   FA2: FIELD.
 *   FA3: PROPERTY.
 *   FA4: invalid token, implementation uses existing/default access.
 *
 * State: declared field metadata.
 *   FD1: field absent, create metadata.
 *   FD2: field already present with matching type/access, reuse.
 *   FD3: field already present with Object declared type.
 *   FD4: field already present with different access.
 *
 * State: described class.
 *   FC1: ordinary Java class, resolve backing member.
 *   FC2: Object.class, create Object-typed metadata without member lookup.
 *
 * State: metadata mode.
 *   FM1: enabled, assign sequential listing indices.
 *   FM2: disabled, do not assign listing index.
 *
 * Boundary: first field index 0; second field index 1.
 *
 * Invalid inputs are tested at the method boundary without XML schema
 * validation. The tests distinguish schema constraints from parser behavior.
 *
 * No database, EntityManagerFactory, complete XML document, or reflective
 * invocation of private methods is used.
 */
class XMLPersistenceMetaDataParserLlmZ4Test {

    private OpenJPAConfigurationImpl configuration;
    private MetaDataRepository repository;
    private TestParser parser;

    /**
     * Exposes only the protected SAX entry points.
     *
     * The annotation-parser reset is suppressed to isolate XML metadata
     * behavior from annotation scanning and factory parser creation.
     */
    private static final class TestParser
            extends XMLPersistenceMetaDataParser {

        TestParser(OpenJPAConfigurationImpl configuration) {
            super(configuration);
        }

        @Override
        void resetAnnotationParser() {
            // Keep these tests focused on XML metadata.
        }

        boolean beginClass(String element, AttributesImpl attributes)
                throws SAXException {
            return startClass(element, attributes);
        }

        void finishClass(String element) throws SAXException {
            endClass(element);
        }

        boolean beginElement(String element, AttributesImpl attributes)
                throws SAXException {
            return startClassElement(element, attributes);
        }

        void finishElement(String element) throws SAXException {
            endClassElement(element);
        }

        boolean beginSequence(AttributesImpl attributes) {
            return startSequenceGenerator(attributes);
        }

        Object element() {
            return currentElement();
        }
    }

    /**
     * Sample entity containing fields, properties and lifecycle methods.
     *
     * No persistence operations are performed on this class.
     */
    public static class SampleEntity {

        private Long id;
        private String name;
        private int version;
        private String propertyValue;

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

        public int getVersion() {
            return version;
        }

        public void setVersion(int version) {
            this.version = version;
        }

        public String getPropertyValue() {
            return propertyValue;
        }

        public void setPropertyValue(String propertyValue) {
            this.propertyValue = propertyValue;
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

        public void anotherBeforePersist() {
        }
    }

    @BeforeEach
    void setUp() {
        configuration = new OpenJPAConfigurationImpl(false);

        // Explicitly configure the JPA metadata factory.
        // This avoids requiring persistence.xml or external configuration files.
        configuration.setMetaDataFactory(
                PersistenceMetaDataFactory.class.getName());

        repository = configuration.newMetaDataRepositoryInstance();
        repository.setValidate(MetaDataRepository.VALIDATE_NONE);
        repository.setResolve(MetaDataModes.MODE_NONE);

        parser = new TestParser(configuration);
        parser.setRepository(repository);
        parser.setAnnotationParser(null);
        parser.setMode(MetaDataModes.MODE_META
                | MetaDataModes.MODE_MAPPING);
    }

    private static AttributesImpl attributes(String... pairs) {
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
                    pairs[i + 1]);
        }

        return result;
    }

    private static AttributesImpl classAttributes(String... extra) {
        String[] pairs = new String[extra.length + 4];

        pairs[0] = "class";
        pairs[1] = SampleEntity.class.getName();
        pairs[2] = "metadata-complete";
        pairs[3] = "true";

        System.arraycopy(extra, 0, pairs, 4, extra.length);

        return attributes(pairs);
    }

    private ClassMetaData beginEntity(String... extra)
            throws SAXException {

        assertTrue(parser.beginClass(
                "entity",
                classAttributes(extra)));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertSame(meta, parser.element());

        return meta;
    }

    private FieldMetaData beginField(
            String element,
            String... attributePairs) throws SAXException {

        assertTrue(parser.beginElement(
                element,
                attributes(attributePairs)));

        assertInstanceOf(FieldMetaData.class, parser.element());

        return (FieldMetaData) parser.element();
    }

    private void endField(String element) throws SAXException {
        parser.finishElement(element);
    }

    private static AttributesImpl sequenceAttributes(
            String name,
            String sequenceName,
            String... extra) {

        String[] pairs = new String[extra.length + 4];

        pairs[0] = "name";
        pairs[1] = name;
        pairs[2] = "sequence-name";
        pairs[3] = sequenceName;

        System.arraycopy(extra, 0, pairs, 4, extra.length);

        return attributes(pairs);
    }

    // ============================================================
    // 1. startSequenceGenerator
    // ============================================================

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorIsIgnoredOutsideMappingOverrideMode() {
        AttributesImpl attrs =
                sequenceAttributes("ignored", "IGNORED_SEQ");

        parser.setMode(MetaDataModes.MODE_NONE);
        assertFalse(parser.beginSequence(attrs));

        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(false);
        assertFalse(parser.beginSequence(attrs));

        parser.setMode(MetaDataModes.MODE_QUERY);
        assertFalse(parser.beginSequence(attrs));

        assertNull(repository.getCachedSequenceMetaData("ignored"));
    }

    // Source: XMLPersistenceMetaDataParser.isMappingOverrideMode
    @Test
    void sequenceGeneratorIsAcceptedWhenMetadataOverrideIsEnabled() {
        parser.setMode(MetaDataModes.MODE_META);
        parser.setMappingOverride(true);

        assertTrue(parser.beginSequence(
                sequenceAttributes("overridden", "OVERRIDE_SEQ")));

        assertNotNull(repository.getCachedSequenceMetaData("overridden"));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator;
    // Jakarta Persistence 3.2 SequenceGenerator Javadoc
    @Test
    void sequenceGeneratorUsesDefaultInitialAndAllocationValues() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertTrue(parser.beginSequence(
                sequenceAttributes("defaultSeq", "DEFAULT_SEQ")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("defaultSeq");

        assertNotNull(sequence);
        assertEquals("defaultSeq", sequence.getName());
        assertEquals("DEFAULT_SEQ", sequence.getSequence());
        assertEquals(1, sequence.getInitialValue());
        assertEquals(50, sequence.getAllocate());
        assertEquals(SequenceMetaData.IMPL_NATIVE,
                sequence.getSequencePlugin());
        assertNull(sequence.getSchema());
        assertNull(sequence.getCatalog());
        assertEquals(SourceTracker.SRC_XML, sequence.getSourceType());
        assertNull(sequence.getSourceScope());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator;
    // XML schema orm_3_2.xsd sequence-generator type
    @Test
    void sequenceGeneratorPreservesExplicitNumericAndNamespaceValues() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertTrue(parser.beginSequence(sequenceAttributes(
                "customSeq",
                "CUSTOM_SEQ",
                "initial-value", "7",
                "allocation-size", "25",
                "schema", "APP_SCHEMA",
                "catalog", "APP_CATALOG")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("customSeq");

        assertNotNull(sequence);
        assertEquals("CUSTOM_SEQ", sequence.getSequence());
        assertEquals(7, sequence.getInitialValue());
        assertEquals(25, sequence.getAllocate());
        assertEquals("APP_SCHEMA", sequence.getSchema());
        assertEquals("APP_CATALOG", sequence.getCatalog());
    }

    // Source: XML schema orm_3_2.xsd sequence-generator type;
    // XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorAcceptsZeroAndOneIntegerBoundaries() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertTrue(parser.beginSequence(sequenceAttributes(
                "zeroSeq",
                "ZERO_SEQ",
                "initial-value", "0",
                "allocation-size", "0")));

        SequenceMetaData zero =
                repository.getCachedSequenceMetaData("zeroSeq");

        assertEquals(0, zero.getInitialValue());
        assertEquals(0, zero.getAllocate());

        assertTrue(parser.beginSequence(sequenceAttributes(
                "oneSeq",
                "ONE_SEQ",
                "initial-value", "1",
                "allocation-size", "1")));

        SequenceMetaData one =
                repository.getCachedSequenceMetaData("oneSeq");

        assertEquals(1, one.getInitialValue());
        assertEquals(1, one.getAllocate());
    }

    // Source: XML schema orm_3_2.xsd sequence-generator type;
    // XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorParsesSignedIntegerBoundaries() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertTrue(parser.beginSequence(sequenceAttributes(
                "negativeSeq",
                "NEGATIVE_SEQ",
                "initial-value", "-1",
                "allocation-size", "-1")));

        SequenceMetaData negative =
                repository.getCachedSequenceMetaData("negativeSeq");

        assertEquals(-1, negative.getInitialValue());
        assertEquals(-1, negative.getAllocate());

        assertTrue(parser.beginSequence(sequenceAttributes(
                "integerLimits",
                "LIMIT_SEQ",
                "initial-value", String.valueOf(Integer.MIN_VALUE),
                "allocation-size", String.valueOf(Integer.MAX_VALUE))));

        SequenceMetaData limits =
                repository.getCachedSequenceMetaData("integerLimits");

        assertEquals(Integer.MIN_VALUE, limits.getInitialValue());
        assertEquals(Integer.MAX_VALUE, limits.getAllocate());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator;
    // OpenJPA manual, Sequence Generator
    @Test
    void sequenceGeneratorRecognizesOpenJPAPluginSyntax() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        String plugin = "table(Table=AUTO_SEQ)";

        assertTrue(parser.beginSequence(
                sequenceAttributes("pluginSeq", plugin)));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("pluginSeq");

        assertNotNull(sequence);
        assertNull(sequence.getSequence());

        assertEquals(
                Configurations.getPlugin(
                        Configurations.getClassName(plugin),
                        Configurations.getProperties(plugin)),
                sequence.getSequencePlugin());
    }

    // Source: OpenJPA manual, Named Seq Sequence;
    // XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void sequenceGeneratorRecognizesPluginWithEmptyParentheses() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertTrue(parser.beginSequence(
                sequenceAttributes("emptyPlugin", "table()")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("emptyPlugin");

        assertNotNull(sequence);
        assertNull(sequence.getSequence());

        assertEquals(
                Configurations.getPlugin(
                        Configurations.getClassName("table()"),
                        Configurations.getProperties("table()")),
                sequence.getSequencePlugin());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator;
    // XML schema orm_3_2.xsd sequence-generator type
    @Test
    void sequenceGeneratorAcceptsEmptySequenceName() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertTrue(parser.beginSequence(
                sequenceAttributes("", "")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("");

        assertNotNull(sequence);
        assertEquals("", sequence.getSequence());
        assertEquals(1, sequence.getInitialValue());
        assertEquals(50, sequence.getAllocate());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void missingSequenceNameExposesNullDereference() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        AttributesImpl attrs =
                attributes("name", "missingSequenceName");

        assertThrows(
                NullPointerException.class,
                () -> parser.beginSequence(attrs));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator;
    // XML schema orm_3_2.xsd xsd:int
    @Test
    void malformedSequenceInitialValueIsRejected() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertThrows(
                NumberFormatException.class,
                () -> parser.beginSequence(sequenceAttributes(
                        "badInitial",
                        "BAD_INITIAL_SEQ",
                        "initial-value", "not-an-integer")));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator;
    // XML schema orm_3_2.xsd xsd:int
    @Test
    void malformedSequenceAllocationSizeIsRejected() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertThrows(
                NumberFormatException.class,
                () -> parser.beginSequence(sequenceAttributes(
                        "badAllocation",
                        "BAD_ALLOCATION_SEQ",
                        "allocation-size", "1.5")));
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator;
    // XML schema orm_3_2.xsd xsd:int
    @Test
    void sequenceIntegerOverflowIsRejected() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertThrows(
                NumberFormatException.class,
                () -> parser.beginSequence(sequenceAttributes(
                        "overflow",
                        "OVERFLOW_SEQ",
                        "initial-value", "2147483648")));

        assertThrows(
                NumberFormatException.class,
                () -> parser.beginSequence(sequenceAttributes(
                        "underflow",
                        "UNDERFLOW_SEQ",
                        "allocation-size", "-2147483649")));
    }

    // Source: Jakarta Persistence 3.2 chapter 12,
    // entity sequence-generator overriding rules
    @Test
    void sequenceGeneratorReplacesExistingGeneratorDefinition() {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        repository.addSequenceMetaData("duplicateSeq")
                .setSequence("OLD_SEQ");

        assertTrue(parser.beginSequence(sequenceAttributes(
                "duplicateSeq",
                "NEW_SEQ",
                "initial-value", "11",
                "allocation-size", "12")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("duplicateSeq");

        assertNotNull(sequence);
        assertEquals("NEW_SEQ", sequence.getSequence());
        assertEquals(11, sequence.getInitialValue());
        assertEquals(12, sequence.getAllocate());
    }

    // Source: XMLPersistenceMetaDataParser.startSequenceGenerator
    @Test
    void classScopedSequenceRecordsItsDeclaringClass() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META
                | MetaDataModes.MODE_MAPPING);

        beginEntity("access", "FIELD");

        assertTrue(parser.beginSequence(sequenceAttributes(
                "classSeq",
                "CLASS_SEQ")));

        SequenceMetaData sequence =
                repository.getCachedSequenceMetaData("classSeq");

        assertNotNull(sequence);
        assertEquals(SampleEntity.class, sequence.getSourceScope());
        assertEquals(SourceTracker.SRC_XML, sequence.getSourceType());

        parser.finishClass("entity");
    }

    // ============================================================
    // 2. startClass
    // ============================================================

    // Source: XMLPersistenceMetaDataParser.startClass;
    // Jakarta Persistence 3.2 chapter 12, entity name
    @Test
    void entityClassIsRegisteredWithAliasAndFieldAccess() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity(
                "name", "CustomEntity",
                "access", "FIELD");

        assertEquals(SampleEntity.class, meta.getDescribedType());
        assertEquals("CustomEntity", meta.getTypeAlias());
        assertTrue(AccessCode.isField(meta));
        assertTrue(meta.isExplicitAccess());
        assertFalse(meta.isEmbeddedOnly());
        assertFalse(meta.isAbstract());

        assertEquals(SourceTracker.SRC_XML, meta.getSourceType());
        assertEquals(0, meta.getListingIndex());

        assertNotEquals(
                0,
                meta.getSourceMode() & MetaDataModes.MODE_META);

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.toAccessType;
    // Jakarta Persistence 3.2 chapter 2, Explicit Access Type
    @Test
    void entityClassSupportsExplicitPropertyAccess() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "PROPERTY");

        assertTrue(AccessCode.isProperty(meta));
        assertTrue(meta.isExplicitAccess());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.toAccessType
    @Test
    void invalidClassAccessTokenFallsBackToFieldAccess() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "INVALID");

        assertTrue(AccessCode.isField(meta));
        assertTrue(meta.isExplicitAccess());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass;
    // Jakarta Persistence 3.2 chapter 12, entity metadata-complete
    @Test
    void metadataCompleteDisablesAnnotationParser() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        assertTrue(parser.beginClass(
                "entity",
                classAttributes("access", "FIELD")));

        assertNull(parser.getAnnotationParser());

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.isMetaDataComplete
    @Test
    void metadataCompleteRecognizesOnlyLiteralTrue() {
        assertFalse(parser.isMetaDataComplete(attributes()));

        assertFalse(parser.isMetaDataComplete(
                attributes("metadata-complete", "false")));

        assertTrue(parser.isMetaDataComplete(
                attributes("metadata-complete", "true")));

        assertFalse(parser.isMetaDataComplete(
                attributes("metadata-complete", "TRUE")));

        assertFalse(parser.isMetaDataComplete(
                attributes("metadata-complete", "invalid")));
    }

    // Source: XMLPersistenceMetaDataParser.startClass;
    // XML schema orm_3_2.xsd entity type
    @Test
    void entityCacheableTrueIsStored() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity(
                "access", "FIELD",
                "cacheable", "true");

        assertEquals(Boolean.TRUE, meta.getCacheEnabled());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass;
    // Jakarta Persistence 3.2 chapter 12, cacheable
    @Test
    void entityCacheableFalseIsStored() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity(
                "access", "FIELD",
                "cacheable", "false");

        assertEquals(Boolean.FALSE, meta.getCacheEnabled());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass;
    // XML schema orm_3_2.xsd entity type
    @Test
    void emptyEntityNameDoesNotSetAlias() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity(
                "access", "FIELD",
                "name", "");

        assertNull(meta.getTypeAlias());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass;
    // Jakarta Persistence 3.2 chapter 12, mapped-superclass
    @Test
    void mappedSuperclassIsAbstractAndEmbeddedOnly() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        assertTrue(parser.beginClass(
                "mapped-superclass",
                classAttributes("access", "FIELD")));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertTrue(meta.isAbstract());
        assertTrue(meta.isEmbeddedOnly());

        parser.finishClass("mapped-superclass");
    }

    // Source: XMLPersistenceMetaDataParser.startClass;
    // Jakarta Persistence 3.2 chapter 12, embeddable
    @Test
    void embeddableClassIsMarkedEmbeddedOnly() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        assertTrue(parser.beginClass(
                "embeddable",
                classAttributes("access", "FIELD")));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);
        assertTrue(meta.isEmbeddedOnly());
        assertTrue(meta.isEmbeddable());
        assertFalse(meta.isAbstract());

        parser.finishClass("embeddable");
    }

    // Source: XMLPersistenceMetaDataParser.startClass;
    // XMLPersistenceMetaDataParser.parseListContains
    @Test
    void classAlreadyInActiveParseListIsRejected() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        parser.addToParseList(SampleEntity.class);

        assertTrue(parser.parseListContains(SampleEntity.class));

        assertFalse(parser.beginClass(
                "entity",
                classAttributes("access", "FIELD")));

        assertNull(repository.getCachedMetaData(SampleEntity.class));
    }

    // Source: XMLPersistenceMetaDataParser.startClass;
    // XMLPersistenceMetaDataParser.isDuplicateClass
    @Test
    void duplicateClassMetadataIsRejected() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData existing =
                repository.addMetaData(
                        SampleEntity.class,
                        AccessCode.EXPLICIT | AccessCode.FIELD,
                        true);

        existing.setSourceMode(MetaDataModes.MODE_META);

        assertFalse(parser.beginClass(
                "entity",
                classAttributes("access", "FIELD")));

        assertSame(
                existing,
                repository.getCachedMetaData(SampleEntity.class));
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void existingMetadataWithoutConflictingSourceModeIsReused()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData existing =
                repository.addMetaData(
                        SampleEntity.class,
                        AccessCode.EXPLICIT | AccessCode.FIELD,
                        true);

        existing.setSourceMode(MetaDataModes.MODE_NONE);

        assertTrue(parser.beginClass(
                "entity",
                classAttributes(
                        "access", "FIELD",
                        "name", "ReusedEntity")));

        assertSame(
                existing,
                repository.getCachedMetaData(SampleEntity.class));

        assertEquals("ReusedEntity", existing.getTypeAlias());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass
    @Test
    void queryOnlyModeDoesNotCreateClassMetadata() throws SAXException {
        parser.setMode(MetaDataModes.MODE_QUERY);

        assertTrue(parser.beginClass(
                "entity",
                classAttributes("access", "FIELD")));

        assertNull(repository.getCachedMetaData(SampleEntity.class));

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass;
    // MetaDataModes.MODE_MAPPING
    @Test
    void mappingModeMarksMappingSourceMode() throws SAXException {
        parser.setMode(MetaDataModes.MODE_MAPPING);

        assertTrue(parser.beginClass(
                "entity",
                classAttributes("access", "FIELD")));

        ClassMetaData meta =
                repository.getCachedMetaData(SampleEntity.class);

        assertNotNull(meta);

        assertNotEquals(
                0,
                meta.getSourceMode() & MetaDataModes.MODE_MAPPING);

        assertEquals(
                0,
                meta.getSourceMode() & MetaDataModes.MODE_META);

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startClass;
    // MetaDataModes.MODE_META and MODE_MAPPING
    @Test
    void combinedModeMarksBothMetadataAndMapping() throws SAXException {
        parser.setMode(
                MetaDataModes.MODE_META | MetaDataModes.MODE_MAPPING);

        ClassMetaData meta = beginEntity("access", "FIELD");

        assertNotEquals(
                0,
                meta.getSourceMode() & MetaDataModes.MODE_META);

        assertNotEquals(
                0,
                meta.getSourceMode() & MetaDataModes.MODE_MAPPING);

        parser.finishClass("entity");
    }

    // Source: CFMetaDataParser.classForName;
    // XML schema orm_3_2.xsd entity class attribute
    @Test
    void nonexistentEntityClassIsRejected() {
        parser.setMode(MetaDataModes.MODE_META);

        assertThrows(
                SAXException.class,
                () -> parser.beginClass(
                        "entity",
                        attributes(
                                "class", "org.example.DoesNotExist",
                                "metadata-complete", "true",
                                "access", "FIELD")));
    }

    // ============================================================
    // 3. startCallback, reached through startClassElement
    // ============================================================

    // Source: XMLPersistenceMetaDataParser.startCallback;
    // Jakarta Persistence 3.2 chapter 3, Lifecycle Callback Methods
    @Test
    void prePersistCallbackIsRegistered() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "FIELD");

        assertTrue(parser.beginElement(
                "pre-persist",
                attributes("method-name", "beforePersist")));

        parser.finishElement("pre-persist");
        parser.finishClass("entity");

        LifecycleCallbacks[] callbacks =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(LifecycleEvent.BEFORE_PERSIST);

        assertNotNull(callbacks);
        assertEquals(1, callbacks.length);

        assertInstanceOf(MethodLifecycleCallbacks.class, callbacks[0]);

        MethodLifecycleCallbacks callback =
                (MethodLifecycleCallbacks) callbacks[0];

        assertEquals(
                "beforePersist",
                callback.getCallbackMethod().getName());

        assertEquals(
                SampleEntity.class,
                callback.getCallbackMethod().getDeclaringClass());

        assertFalse(callback.requiresArgument());
    }

    // Source: XMLPersistenceMetaDataParser.startCallback;
    // Jakarta Persistence 3.2 chapter 3, Lifecycle Callback Methods
    @Test
    void allSevenStandardLifecycleEventsAreMapped() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "FIELD");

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
                LifecycleEvent.AFTER_PERSIST,
                LifecycleEvent.BEFORE_DELETE,
                LifecycleEvent.AFTER_DELETE,
                LifecycleEvent.BEFORE_UPDATE,
                LifecycleEvent.AFTER_UPDATE_PERFORMED,
                LifecycleEvent.AFTER_LOAD
        };

        for (int i = 0; i < elements.length; i++) {
            assertTrue(parser.beginElement(
                    elements[i],
                    attributes("method-name", methods[i])));

            parser.finishElement(elements[i]);
        }

        parser.finishClass("entity");

        for (int i = 0; i < events.length; i++) {
            LifecycleCallbacks[] callbacks =
                    meta.getLifecycleMetaData()
                            .getDeclaredCallbacks(events[i]);

            assertNotNull(callbacks, elements[i]);
            assertEquals(1, callbacks.length, elements[i]);

            MethodLifecycleCallbacks callback =
                    assertInstanceOf(
                            MethodLifecycleCallbacks.class,
                            callbacks[0]);

            assertEquals(
                    methods[i],
                    callback.getCallbackMethod().getName(),
                    elements[i]);
        }
    }

    // Source: XMLPersistenceMetaDataParser.startCallback;
    // XMLPersistenceMetaDataParser.isMetaDataMode
    @Test
    void callbacksAreIgnoredWhenMetadataModeIsDisabled()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_MAPPING);

        ClassMetaData meta = beginEntity("access", "FIELD");

        assertFalse(parser.beginElement(
                "pre-persist",
                attributes("method-name", "beforePersist")));

        parser.finishClass("entity");

        LifecycleCallbacks[] callbacks =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(LifecycleEvent.BEFORE_PERSIST);

        assertTrue(callbacks == null || callbacks.length == 0);
    }

    // Source: XMLPersistenceMetaDataParser.startCallback;
    // MethodLifecycleCallbacks.getMethod
    @Test
    void nonexistentCallbackMethodIsRejected() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        beginEntity("access", "FIELD");

        assertThrows(
                RuntimeException.class,
                () -> parser.beginElement(
                        "pre-persist",
                        attributes(
                                "method-name",
                                "methodThatDoesNotExist")));
    }

    // Source: XML schema orm_3_2.xsd pre-persist type;
    // XMLPersistenceMetaDataParser.startCallback
    @Test
    void missingCallbackMethodNameIsRejected() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        beginEntity("access", "FIELD");

        assertThrows(
                RuntimeException.class,
                () -> parser.beginElement(
                        "pre-persist",
                        attributes()));
    }

    // Source: Jakarta Persistence 3.2 chapter 3,
    // Multiple Lifecycle Callback Methods for an Entity Lifecycle Event
    @Test
    void differentCallbackEventsCanUseDifferentMethods()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "FIELD");

        assertTrue(parser.beginElement(
                "pre-persist",
                attributes("method-name", "beforePersist")));

        parser.finishElement("pre-persist");

        assertTrue(parser.beginElement(
                "pre-remove",
                attributes("method-name", "beforeRemove")));

        parser.finishElement("pre-remove");

        parser.finishClass("entity");

        assertEquals(
                1,
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_PERSIST).length);

        assertEquals(
                1,
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(
                                LifecycleEvent.BEFORE_DELETE).length);
    }

    // Source: Jakarta Persistence 3.2 chapter 3,
    // Lifecycle Callback Methods;
    // CallbackOptions.getAllowsMultipleMethodsForSameCallback
    @Test
    void multipleMethodsForSameEventCanBeExplicitlyEnabled()
            throws SAXException {

        configuration.getCallbackOptionsInstance()
                .setAllowsMultipleMethodsForSameCallback(true);

        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "FIELD");

        assertTrue(parser.beginElement(
                "pre-persist",
                attributes("method-name", "beforePersist")));

        parser.finishElement("pre-persist");

        assertTrue(parser.beginElement(
                "pre-persist",
                attributes(
                        "method-name",
                        "anotherBeforePersist")));

        parser.finishElement("pre-persist");

        parser.finishClass("entity");

        LifecycleCallbacks[] callbacks =
                meta.getLifecycleMetaData()
                        .getDeclaredCallbacks(LifecycleEvent.BEFORE_PERSIST);

        assertNotNull(callbacks);
        assertEquals(2, callbacks.length);

        MethodLifecycleCallbacks first =
                assertInstanceOf(
                        MethodLifecycleCallbacks.class,
                        callbacks[0]);

        MethodLifecycleCallbacks second =
                assertInstanceOf(
                        MethodLifecycleCallbacks.class,
                        callbacks[1]);

        assertEquals(
                "beforePersist",
                first.getCallbackMethod().getName());

        assertEquals(
                "anotherBeforePersist",
                second.getCallbackMethod().getName());
    }

    // ============================================================
    // 4. parseField, reached through startClassElement
    // ============================================================

    // Source: XMLPersistenceMetaDataParser.parseField;
    // XMLPersistenceMetaDataParser.startId
    @Test
    void idElementCreatesPrimaryKeyFieldMetadata() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "FIELD");

        FieldMetaData field = beginField(
                "id",
                "name", "id");

        assertEquals("id", field.getName());
        assertEquals(Long.class, field.getDeclaredType());
        assertTrue(field.isPrimaryKey());
        assertTrue(field.isExplicit());
        assertEquals(0, field.getListingIndex());

        assertNotNull(field.getBackingMember());

        assertSame(field, meta.getDeclaredField("id"));

        endField("id");

        assertSame(meta, parser.element());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField;
    // XMLPersistenceMetaDataParser.startVersion
    @Test
    void versionElementCreatesVersionFieldMetadata() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "FIELD");

        FieldMetaData field = beginField(
                "version",
                "name", "version");

        assertEquals("version", field.getName());
        assertEquals(int.class, field.getDeclaredType());
        assertTrue(field.isVersion());
        assertTrue(field.isExplicit());
        assertFalse(field.isPrimaryKey());

        endField("version");

        assertSame(meta, parser.element());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField;
    // XMLPersistenceMetaDataParser.startStrategy
    @Test
    void basicElementCreatesPersistentFieldMetadata() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "FIELD");

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "fetch", "EAGER",
                "optional", "true");

        assertEquals("name", field.getName());
        assertEquals(String.class, field.getDeclaredType());

        assertEquals(
                FieldMetaData.MANAGE_PERSISTENT,
                field.getManagement());

        assertTrue(field.isExplicit());
        assertTrue(field.isInDefaultFetchGroup());

        endField("basic");

        assertSame(meta, parser.element());

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy;
    // XML schema orm_3_2.xsd basic type
    @Test
    void basicOptionalFalseSetsNullExceptionPolicy() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        beginEntity("access", "FIELD");

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "optional", "false");

        assertEquals(
                FieldMetaData.NULL_EXCEPTION,
                field.getNullValue());

        endField("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.startStrategy;
    // XMLPersistenceMetaDataParser.parseBasic
    @Test
    void basicLazyFetchIsExcludedFromDefaultFetchGroup()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_META);

        beginEntity("access", "FIELD");

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "fetch", "LAZY");

        assertFalse(field.isInDefaultFetchGroup());

        endField("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField;
    // XMLPersistenceMetaDataParser.parseStrategy
    @Test
    void transientElementCreatesUnmanagedFieldMetadata()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_META);

        beginEntity("access", "FIELD");

        FieldMetaData field = beginField(
                "transient",
                "name", "name");

        assertEquals(
                FieldMetaData.MANAGE_NONE,
                field.getManagement());

        assertTrue(field.isExplicit());

        endField("transient");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField;
    // XMLPersistenceMetaDataParser.getFieldAccess
    @Test
    void fieldInheritsClassFieldAccessWhenNotOverridden()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_META);

        beginEntity("access", "FIELD");

        FieldMetaData field = beginField(
                "basic",
                "name", "name");

        assertTrue(AccessCode.isField(field));
        assertEquals(String.class, field.getDeclaredType());

        endField("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.getFieldAccess;
    // Jakarta Persistence 3.2 chapter 2, Explicit Access Type
    @Test
    void propertyAccessUsesJavaGetter() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        beginEntity("access", "PROPERTY");

        FieldMetaData field = beginField(
                "basic",
                "name", "propertyValue",
                "access", "PROPERTY");

        assertTrue(AccessCode.isProperty(field));
        assertEquals(String.class, field.getDeclaredType());

        assertInstanceOf(
                java.lang.reflect.Method.class,
                field.getBackingMember());

        endField("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.getFieldAccess;
    // Jakarta Persistence 3.2 chapter 12, access overriding rules
    @Test
    void attributeFieldAccessOverridesClassPropertyAccess()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_META);

        beginEntity("access", "PROPERTY");

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "access", "FIELD");

        assertTrue(AccessCode.isField(field));
        assertEquals(String.class, field.getDeclaredType());

        assertInstanceOf(
                java.lang.reflect.Field.class,
                field.getBackingMember());

        endField("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.getFieldAccess;
    // Jakarta Persistence 3.2 chapter 12, access overriding rules
    @Test
    void attributePropertyAccessOverridesClassFieldAccess()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_META);

        beginEntity("access", "FIELD");

        FieldMetaData field = beginField(
                "basic",
                "name", "propertyValue",
                "access", "PROPERTY");

        assertTrue(AccessCode.isProperty(field));

        assertInstanceOf(
                java.lang.reflect.Method.class,
                field.getBackingMember());

        endField("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.getFieldAccess
    @Test
    void invalidAttributeAccessUsesClassDefault() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        beginEntity("access", "FIELD");

        FieldMetaData field = beginField(
                "basic",
                "name", "name",
                "access", "INVALID");

        assertTrue(AccessCode.isField(field));

        endField("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField;
    // FieldMetaData.getListingIndex
    @Test
    void fieldListingIndicesStartAtZeroAndIncrease()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_META);

        beginEntity("access", "FIELD");

        FieldMetaData first = beginField(
                "id",
                "name", "id");

        assertEquals(0, first.getListingIndex());

        endField("id");

        FieldMetaData second = beginField(
                "basic",
                "name", "name");

        assertEquals(1, second.getListingIndex());

        endField("basic");

        FieldMetaData third = beginField(
                "version",
                "name", "version");

        assertEquals(2, third.getListingIndex());

        endField("version");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField;
    // FieldMetaData.getListingIndex
    @Test
    void mappingOnlyModeDoesNotAssignFieldListingIndex()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_MAPPING);

        beginEntity("access", "FIELD");

        FieldMetaData field = beginField(
                "basic",
                "name", "name");

        assertEquals(-1, field.getListingIndex());

        endField("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField;
    // ClassMetaData.getDeclaredField
    @Test
    void existingFieldMetadataIsReused() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "FIELD");

        FieldMetaData first = beginField(
                "basic",
                "name", "name");

        endField("basic");

        FieldMetaData second = beginField(
                "basic",
                "name", "name");

        assertSame(first, second);
        assertSame(first, meta.getDeclaredField("name"));

        assertEquals(1, second.getListingIndex());

        endField("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField;
    // FieldMetaData.getDeclaredType
    @Test
    void existingObjectTypedFieldMetadataIsReprocessed()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "FIELD");

        FieldMetaData existing =
                meta.addDeclaredField("name", Object.class);

        assertEquals(Object.class, existing.getDeclaredType());

        FieldMetaData parsed = beginField(
                "basic",
                "name", "name",
                "access", "FIELD");

        assertSame(existing, parsed);
        assertNotNull(parsed.getBackingMember());

        endField("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField;
    // XMLPersistenceMetaDataParser.getFieldAccess
    @Test
    void existingFieldWithDifferentAccessGetsNewBackingMember()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "FIELD");

        FieldMetaData existing = beginField(
                "basic",
                "name", "propertyValue",
                "access", "FIELD");

        assertInstanceOf(
                java.lang.reflect.Field.class,
                existing.getBackingMember());

        endField("basic");

        FieldMetaData updated = beginField(
                "basic",
                "name", "propertyValue",
                "access", "PROPERTY");

        assertSame(existing, updated);

        assertInstanceOf(
                java.lang.reflect.Method.class,
                updated.getBackingMember());

        assertTrue(AccessCode.isProperty(updated));

        endField("basic");
        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField;
    // MetaDataDefaults.getMemberByProperty
    @Test
    void nonexistentFieldNameIsRejected() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        beginEntity("access", "FIELD");

        assertThrows(
                RuntimeException.class,
                () -> parser.beginElement(
                        "basic",
                        attributes(
                                "name", "fieldThatDoesNotExist",
                                "access", "FIELD")));
    }

    // Source: XML schema orm_3_2.xsd basic type;
    // XMLPersistenceMetaDataParser.parseField
    @Test
    void missingFieldNameIsRejected() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        beginEntity("access", "FIELD");

        assertThrows(
                RuntimeException.class,
                () -> parser.beginElement(
                        "basic",
                        attributes("access", "FIELD")));
    }

    // Source: XMLPersistenceMetaDataParser.parseField;
    // ClassMetaData.addDeclaredField
    @Test
    void fieldMetadataRetainsDeclaredJavaType() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "FIELD");

        FieldMetaData id = beginField(
                "id",
                "name", "id");

        assertEquals(Long.class, id.getDeclaredType());
        endField("id");

        FieldMetaData name = beginField(
                "basic",
                "name", "name");

        assertEquals(String.class, name.getDeclaredType());
        endField("basic");

        FieldMetaData version = beginField(
                "version",
                "name", "version");

        assertEquals(int.class, version.getDeclaredType());
        endField("version");

        assertSame(id, meta.getDeclaredField("id"));
        assertSame(name, meta.getDeclaredField("name"));
        assertSame(version, meta.getDeclaredField("version"));

        parser.finishClass("entity");
    }

    // Source: XMLPersistenceMetaDataParser.parseField;
    // XMLPersistenceMetaDataParser.finishField
    @Test
    void finishingFieldRestoresCurrentClassContext()
            throws SAXException {

        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "FIELD");

        FieldMetaData field = beginField(
                "basic",
                "name", "name");

        assertSame(field, parser.element());

        endField("basic");

        assertSame(meta, parser.element());

        parser.finishClass("entity");

        assertNull(parser.element());
    }

    // Source: XMLPersistenceMetaDataParser.startId;
    // XMLPersistenceMetaDataParser.startVersion;
    // Jakarta Persistence 3.2 chapter 12, attributes
    @Test
    void idAndVersionFlagsRemainIndependent() throws SAXException {
        parser.setMode(MetaDataModes.MODE_META);

        ClassMetaData meta = beginEntity("access", "FIELD");

        FieldMetaData id = beginField(
                "id",
                "name", "id");

        assertTrue(id.isPrimaryKey());
        assertFalse(id.isVersion());

        endField("id");

        FieldMetaData version = beginField(
                "version",
                "name", "version");

        assertFalse(version.isPrimaryKey());
        assertTrue(version.isVersion());

        endField("version");

        assertSame(id, meta.getDeclaredField("id"));
        assertSame(version, meta.getDeclaredField("version"));

        parser.finishClass("entity");
    }
}