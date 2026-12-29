package org.apache.openjpa.jdbc.meta;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.when;

import java.sql.Types;
import java.util.Arrays;
import java.util.List;

import org.apache.openjpa.jdbc.conf.JDBCConfigurationImpl;
import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.meta.strats.NoneVersionStrategy;
import org.apache.openjpa.jdbc.meta.strats.SuperclassVersionStrategy;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.ColumnIO;
import org.apache.openjpa.jdbc.schema.Index;
import org.apache.openjpa.jdbc.schema.SchemaGroup;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.jdbc.sql.DBDictionary;
import org.apache.openjpa.meta.NoneMetaDataFactory;
import org.apache.openjpa.util.MetaDataException;
import org.apache.openjpa.util.UserException;
import org.junit.jupiter.api.Test;

class VersionMappingInfoLlmF1Test {

    static class Invoice {
    }

    private static final String PRIMARY = "INVOICE";
    private static final String SECONDARY = "INVOICE_DETAIL";
    private static final String OTHER_SECONDARY = "INVOICE_AUDIT";

    private static Version newVersion() {
        JDBCConfigurationImpl conf = new JDBCConfigurationImpl();
        conf.setDBDictionary(DBDictionary.class.getName());
        conf.setMetaDataFactory(NoneMetaDataFactory.class.getName());

        SchemaGroup group = new SchemaGroup();
        Table primary = group.addSchema(DBIdentifier.NULL)
                .addTable(DBIdentifier.newTable(PRIMARY));

        ClassMapping mapping = new ClassMapping(
                Invoice.class, conf.getMappingRepositoryInstance());
        mapping.setTable(primary);

        return mapping.getVersion();
    }

    private static Version newVersionWithDefaults(MappingDefaults defaults) {
        JDBCConfigurationImpl conf = new JDBCConfigurationImpl();
        conf.setDBDictionary(DBDictionary.class.getName());
        conf.setMetaDataFactory(NoneMetaDataFactory.class.getName());
        conf.setMappingDefaults(defaults);

        SchemaGroup group = new SchemaGroup();
        Table primary = group.addSchema(DBIdentifier.NULL)
                .addTable(DBIdentifier.newTable(PRIMARY));

        ClassMapping mapping = new ClassMapping(
                Invoice.class, conf.getMappingRepositoryInstance());
        mapping.setTable(primary);

        return mapping.getVersion();
    }

    /**
     * Creates version metadata whose owning class is explicitly unmapped.
     * The real mapping repository and schema remain available.
     */
    private static Version newUnmappedVersion() {
        Version original = newVersion();
        ClassMapping mapping = spy(original.getClassMapping());
        doReturn(false).when(mapping).isMapped();
        return new Version(mapping);
    }

    private static MappingDefaults permissiveDefaults() {
        MappingDefaults defaults = mock(MappingDefaults.class);
        when(defaults.defaultMissingInfo()).thenReturn(true);
        return defaults;
    }

    private static Table primaryTable(Version version) {
        return version.getClassMapping().getTable();
    }

    private static Table addSecondaryTable(Version version, String name) {
        ClassMapping mapping = version.getClassMapping();
        DBIdentifier identifier = DBIdentifier.newTable(name);

        mapping.getMappingInfo().addSecondaryTable(identifier);

        return mapping.getTable().getSchema().addTable(identifier);
    }

    private static Column template(String name) {
        Column column = new Column();
        column.setIdentifier(DBIdentifier.newColumn(name));
        column.setType(Types.INTEGER);
        return column;
    }

    private static Column template(String name, String tableName) {
        Column column = template(name);
        column.setTableIdentifier(DBIdentifier.newTable(tableName));
        return column;
    }

    private static Column addColumn(Table table, String name) {
        Column column = table.addColumn(DBIdentifier.newColumn(name));
        column.setType(Types.INTEGER);
        return column;
    }

    private static VersionStrategy strategy(String alias) {
        VersionStrategy strategy = mock(VersionStrategy.class);
        when(strategy.getAlias()).thenReturn(alias);
        return strategy;
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_nullArray_returnsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        assertFalse(info.spansMultipleTables(null));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_emptyArray_returnsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        assertFalse(info.spansMultipleTables(new Column[0]));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_singleColumn_returnsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = template("VERSN", SECONDARY);

        assertFalse(info.spansMultipleTables(new Column[] { column }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_twoColumnsInSameTable_returnsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("VERSN_1", PRIMARY);
        Column second = template("VERSN_2", PRIMARY);

        assertFalse(info.spansMultipleTables(
                new Column[] { first, second }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_differentTables_returnsTrue() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("VERSN_1", PRIMARY);
        Column second = template("VERSN_2", SECONDARY);

        assertTrue(info.spansMultipleTables(
                new Column[] { first, second }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_repeatedTableIdentifiers_returnsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("V1", PRIMARY);
        Column second = template("V2", PRIMARY);
        Column third = template("V3", PRIMARY);

        assertFalse(info.spansMultipleTables(
                new Column[] { first, second, third }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_threeColumnsAcrossTwoTables_returnsTrue() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("V1", PRIMARY);
        Column second = template("V2", PRIMARY);
        Column third = template("V3", SECONDARY);

        assertTrue(info.spansMultipleTables(
                new Column[] { first, second, third }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_unqualifiedAndQualifiedColumns_returnsTrue() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("V1");
        Column second = template("V2", PRIMARY);

        assertTrue(info.spansMultipleTables(
                new Column[] { first, second }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_unqualifiedColumns_returnsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("V1");
        Column second = template("V2");

        assertFalse(info.spansMultipleTables(
                new Column[] { first, second }));
    }

    // Source: VersionMappingInfo.getColumns and MappingInfo.createColumns
    @Test
    void getColumns_singleTemplate_createsColumnInPrimaryTable() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getColumns(
                version, new Column[] { template("VERSN") }, true);

        assertEquals(1, result.length);
        assertSame(primaryTable(version), result[0].getTable());
        assertEquals(DBIdentifier.newColumn("VERSN"),
                result[0].getIdentifier());
        assertSame(result[0],
                primaryTable(version).getColumn(DBIdentifier.newColumn("VERSN")));
    }

    // Source: VersionMappingInfo.getSingleTable and MappingInfo.createColumns
    @Test
    void getColumns_emptyTemplates_returnsEmptyArray() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getColumns(version, new Column[0], true);

        assertNotNull(result);
        assertEquals(0, result.length);
        assertEquals(0, primaryTable(version).getColumns().length);
    }

    // Source: VersionMappingInfo.getSingleTable
    @Test
    void getColumns_explicitPrimaryTable_usesPrimaryTable() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getColumns(
                version,
                new Column[] { template("VERSN", PRIMARY) },
                true);

        assertEquals(1, result.length);
        assertSame(primaryTable(version), result[0].getTable());
    }

    // Source: VersionMappingInfo.getSingleTable
    @Test
    void getColumns_singleSecondaryTableTemplate_usesSecondaryTable() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        Table secondary = addSecondaryTable(version, SECONDARY);
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getColumns(
                version,
                new Column[] { template("DETAIL_VERSN", SECONDARY) },
                true);

        assertEquals(1, result.length);
        assertSame(secondary, result[0].getTable());
        assertEquals(DBIdentifier.newColumn("DETAIL_VERSN"),
                result[0].getIdentifier());
    }

    // Source: VersionMappingInfo.getColumns and MappingInfo.createColumns
    @Test
    void getColumns_multipleTemplatesInSameTable_createsAllColumns() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getColumns(
                version,
                new Column[] {
                        template("VERSN_1"),
                        template("VERSN_2")
                },
                true);

        assertEquals(2, result.length);
        assertSame(primaryTable(version), result[0].getTable());
        assertSame(primaryTable(version), result[1].getTable());
        assertEquals(DBIdentifier.newColumn("VERSN_1"),
                result[0].getIdentifier());
        assertEquals(DBIdentifier.newColumn("VERSN_2"),
                result[1].getIdentifier());
    }

    // Source: MappingInfo.createColumns and MappingInfo.mergeColumn
    @Test
    void getColumns_userColumnName_overridesTemplateName() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column declared = new Column();
        declared.setIdentifier(DBIdentifier.newColumn("CUSTOM_VERSION"));
        info.setColumns(List.of(declared));

        Column[] result = info.getColumns(
                version,
                new Column[] { template("VERSN") },
                true);

        assertEquals(1, result.length);
        assertEquals(DBIdentifier.newColumn("CUSTOM_VERSION"),
                result[0].getIdentifier());
        assertSame(primaryTable(version), result[0].getTable());
    }

    // Source: MappingInfo.mergeColumn
    @Test
    void getColumns_userColumnType_overridesTemplateType() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column declared = new Column();
        declared.setIdentifier(DBIdentifier.newColumn("VERSN"));
        declared.setType(Types.BIGINT);
        info.setColumns(List.of(declared));

        Column[] result = info.getColumns(
                version,
                new Column[] { template("VERSN") },
                true);

        assertEquals(1, result.length);
        assertEquals(Types.BIGINT, result[0].getType());
    }

    // Source: MappingInfo.mergeColumn
    @Test
    void getColumns_templateNotNull_isPreserved() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = template("VERSN");
        column.setNotNull(true);

        Column[] result = info.getColumns(
                version, new Column[] { column }, true);

        assertEquals(1, result.length);
        assertTrue(result[0].isNotNull());
    }

    // Source: MappingInfo.mergeColumn
    @Test
    void getColumns_templateDefaultValue_isPreserved() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = template("VERSN");
        column.setDefaultString("1");

        Column[] result = info.getColumns(
                version, new Column[] { column }, true);

        assertEquals(1, result.length);
        assertEquals("1", result[0].getDefaultString());
    }

    // Source: MappingInfo.mergeColumn
    @Test
    void getColumns_templateOptions_arePreserved() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = template("VERSN");
        column.setOptions("CUSTOM_OPTION");

        Column[] result = info.getColumns(
                version, new Column[] { column }, true);

        assertEquals(1, result.length);
        assertEquals("CUSTOM_OPTION", result[0].getOptions());
    }

    // Source: MappingInfo.mergeColumn
    @Test
    void getColumns_templateComment_isPreserved() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = template("VERSN");
        column.setComment("Optimistic locking version");

        Column[] result = info.getColumns(
                version, new Column[] { column }, true);

        assertEquals(1, result.length);
        assertEquals("Optimistic locking version",
                result[0].getComment());
    }

    // Source: MappingInfo.createColumns and MappingInfo.mergeColumn
    @Test
    void getColumns_adaptFalse_reusesExistingColumn() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column existing = addColumn(primaryTable(version), "VERSN");

        Column[] result = info.getColumns(
                version,
                new Column[] { template("VERSN") },
                false);

        assertEquals(1, result.length);
        assertSame(existing, result[0]);
        assertEquals(1, primaryTable(version).getColumns().length);
    }

    // Source: MappingInfo.mergeColumn
    @Test
    void getColumns_adaptFalse_missingColumn_throwsMetaDataException() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        assertThrows(MetaDataException.class,
                () -> info.getColumns(
                        version,
                        new Column[] { template("MISSING_VERSION") },
                        false));
    }

    // Source: MappingInfo.createColumns
    @Test
    void getColumns_wrongNumberOfDeclaredColumns_throwsMetaDataException() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column declared = new Column();
        declared.setIdentifier(DBIdentifier.newColumn("VERSN_1"));
        info.setColumns(List.of(declared));

        assertThrows(MetaDataException.class,
                () -> info.getColumns(
                        version,
                        new Column[] {
                                template("VERSN_1"),
                                template("VERSN_2")
                        },
                        true));
    }

    // Source: MappingInfo.createColumns and MappingInfo.setIOFromColumnFlags
    @Test
    void getColumns_uninsertableDeclaredColumn_setsColumnIO() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column declared = new Column();
        declared.setIdentifier(DBIdentifier.newColumn("VERSN"));
        declared.setFlag(Column.FLAG_UNINSERTABLE, true);
        info.setColumns(List.of(declared));

        info.getColumns(
                version,
                new Column[] { template("VERSN") },
                true);

        ColumnIO io = info.getColumnIO();

        assertNotNull(io);
        assertFalse(io.isInsertable(0, false));
        assertTrue(io.isUpdatable(0, false));
    }

    // Source: MappingInfo.createColumns and MappingInfo.setIOFromColumnFlags
    @Test
    void getColumns_unupdatableDeclaredColumn_setsColumnIO() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column declared = new Column();
        declared.setIdentifier(DBIdentifier.newColumn("VERSN"));
        declared.setFlag(Column.FLAG_UNUPDATABLE, true);
        info.setColumns(List.of(declared));

        info.getColumns(
                version,
                new Column[] { template("VERSN") },
                true);

        ColumnIO io = info.getColumnIO();

        assertNotNull(io);
        assertTrue(io.isInsertable(0, false));
        assertFalse(io.isUpdatable(0, false));
    }

    // Source: MappingInfo.createColumns and MappingInfo.setIOFromColumnFlags
    @Test
    void getColumns_notNullDeclaredColumn_restrictsNullIO() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column declared = new Column();
        declared.setIdentifier(DBIdentifier.newColumn("VERSN"));
        declared.setNotNull(true);
        info.setColumns(List.of(declared));

        info.getColumns(
                version,
                new Column[] { template("VERSN") },
                true);

        ColumnIO io = info.getColumnIO();

        assertNotNull(io);
        assertTrue(io.isInsertable(0, false));
        assertTrue(io.isUpdatable(0, false));
        assertFalse(io.isInsertable(0, true));
        assertFalse(io.isUpdatable(0, true));
    }

    // Source: MappingInfo.createColumns
    @Test
    void getColumns_withoutDeclaredIOFlags_clearsPreviousColumnIO() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        ColumnIO previous = new ColumnIO();
        previous.setInsertable(0, false);
        info.setColumnIO(previous);

        info.getColumns(
                version,
                new Column[] { template("VERSN") },
                true);

        assertNull(info.getColumnIO());
    }

    // Source: VersionMappingInfo.getColumns and VersionMappingInfo.getMultiTableColumns
    @Test
    void getColumns_templatesAcrossTables_dispatchesToMultiTableMapping() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        Table primary = primaryTable(version);
        Table secondary = addSecondaryTable(version, SECONDARY);
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getColumns(
                version,
                new Column[] {
                        template("PRIMARY_VERSN"),
                        template("DETAIL_VERSN", SECONDARY)
                },
                true);

        assertEquals(2, result.length);
        assertSame(primary, result[0].getTable());
        assertSame(secondary, result[1].getTable());
        assertEquals(DBIdentifier.newColumn("PRIMARY_VERSN"),
                result[0].getIdentifier());
        assertEquals(DBIdentifier.newColumn("DETAIL_VERSN"),
                result[1].getIdentifier());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_emptyTemplates_returnsEmptyArray() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getMultiTableColumns(
                version, new Column[0], true);

        assertNotNull(result);
        assertEquals(0, result.length);
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_unqualifiedTemplate_usesPrimaryTable() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] { template("VERSN") },
                true);

        assertEquals(1, result.length);
        assertSame(primaryTable(version), result[0].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_explicitPrimaryTable_usesPrimaryTable() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] { template("VERSN", PRIMARY) },
                true);

        assertEquals(1, result.length);
        assertSame(primaryTable(version), result[0].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_declaredSecondaryTable_usesSecondaryTable() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        Table secondary = addSecondaryTable(version, SECONDARY);
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] { template("DETAIL_VERSN", SECONDARY) },
                true);

        assertEquals(1, result.length);
        assertSame(secondary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_multipleSecondaryTables_mapsEachColumnCorrectly() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        Table primary = primaryTable(version);
        Table detail = addSecondaryTable(version, SECONDARY);
        Table audit = addSecondaryTable(version, OTHER_SECONDARY);
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] {
                        template("V_PRIMARY"),
                        template("V_DETAIL", SECONDARY),
                        template("V_AUDIT", OTHER_SECONDARY)
                },
                true);

        assertEquals(3, result.length);
        assertSame(primary, result[0].getTable());
        assertSame(detail, result[1].getTable());
        assertSame(audit, result[2].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_interleavedTables_groupsColumnsByFirstTableOccurrence() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        Table primary = primaryTable(version);
        Table secondary = addSecondaryTable(version, SECONDARY);
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] {
                        template("P1"),
                        template("S1", SECONDARY),
                        template("P2"),
                        template("S2", SECONDARY)
                },
                true);

        assertEquals(4, result.length);

        assertEquals(DBIdentifier.newColumn("P1"),
                result[0].getIdentifier());
        assertEquals(DBIdentifier.newColumn("P2"),
                result[1].getIdentifier());
        assertEquals(DBIdentifier.newColumn("S1"),
                result[2].getIdentifier());
        assertEquals(DBIdentifier.newColumn("S2"),
                result[3].getIdentifier());

        assertSame(primary, result[0].getTable());
        assertSame(primary, result[1].getTable());
        assertSame(secondary, result[2].getTable());
        assertSame(secondary, result[3].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_secondaryTableFirst_preservesGroupInsertionOrder() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        Table primary = primaryTable(version);
        Table secondary = addSecondaryTable(version, SECONDARY);
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] {
                        template("S1", SECONDARY),
                        template("P1"),
                        template("S2", SECONDARY)
                },
                true);

        assertEquals(3, result.length);

        assertSame(secondary, result[0].getTable());
        assertSame(secondary, result[1].getTable());
        assertSame(primary, result[2].getTable());

        assertEquals(DBIdentifier.newColumn("S1"),
                result[0].getIdentifier());
        assertEquals(DBIdentifier.newColumn("S2"),
                result[1].getIdentifier());
        assertEquals(DBIdentifier.newColumn("P1"),
                result[2].getIdentifier());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_unknownTable_throwsUserException() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        assertThrows(UserException.class,
                () -> info.getMultiTableColumns(
                        version,
                        new Column[] {
                                template("VERSN", "UNKNOWN_TABLE")
                        },
                        true));
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_existingButUndeclaredSecondaryTable_throwsUserException() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        VersionMappingInfo info = new VersionMappingInfo();

        primaryTable(version).getSchema()
                .addTable(DBIdentifier.newTable(SECONDARY));

        assertThrows(UserException.class,
                () -> info.getMultiTableColumns(
                        version,
                        new Column[] {
                                template("DETAIL_VERSN", SECONDARY)
                        },
                        true));
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_unknownTableAmongValidTables_throwsUserException() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        addSecondaryTable(version, SECONDARY);
        VersionMappingInfo info = new VersionMappingInfo();

        assertThrows(UserException.class,
                () -> info.getMultiTableColumns(
                        version,
                        new Column[] {
                                template("PRIMARY_VERSN"),
                                template("DETAIL_VERSN", SECONDARY),
                                template("INVALID_VERSN", "UNKNOWN_TABLE")
                        },
                        true));
    }

    // Source: VersionMappingInfo.getMultiTableColumns and MappingInfo.createColumns
    @Test
    void getMultiTableColumns_adaptFalse_reusesExistingColumns() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        Table primary = primaryTable(version);
        Table secondary = addSecondaryTable(version, SECONDARY);
        VersionMappingInfo info = new VersionMappingInfo();

        Column primaryColumn = addColumn(primary, "PRIMARY_VERSN");
        Column secondaryColumn = addColumn(secondary, "DETAIL_VERSN");

        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] {
                        template("PRIMARY_VERSN"),
                        template("DETAIL_VERSN", SECONDARY)
                },
                false);

        assertArrayEquals(
                new Column[] { primaryColumn, secondaryColumn },
                result);
    }

    // Source: VersionMappingInfo.getMultiTableColumns and MappingInfo.mergeColumn
    @Test
    void getMultiTableColumns_adaptFalse_missingSecondaryColumn_throwsMetaDataException() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        Table primary = primaryTable(version);
        addSecondaryTable(version, SECONDARY);
        VersionMappingInfo info = new VersionMappingInfo();

        addColumn(primary, "PRIMARY_VERSN");

        assertThrows(MetaDataException.class,
                () -> info.getMultiTableColumns(
                        version,
                        new Column[] {
                                template("PRIMARY_VERSN"),
                                template("MISSING_DETAIL_VERSN", SECONDARY)
                        },
                        false));
    }

    // Source: VersionMappingInfo.getMultiTableColumns and MappingInfo.mergeColumn
    @Test
    void getMultiTableColumns_adaptTrue_createsMissingColumnsInEachTable() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        Table primary = primaryTable(version);
        Table secondary = addSecondaryTable(version, SECONDARY);
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] {
                        template("PRIMARY_VERSN"),
                        template("DETAIL_VERSN", SECONDARY)
                },
                true);

        assertEquals(2, result.length);
        assertSame(result[0],
                primary.getColumn(DBIdentifier.newColumn("PRIMARY_VERSN")));
        assertSame(result[1],
                secondary.getColumn(DBIdentifier.newColumn("DETAIL_VERSN")));
    }

    // Source: VersionMappingInfo.getMultiTableColumns and MappingInfo.createColumns
    @Test
    void getMultiTableColumns_userColumnNames_areAppliedPerTable() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        Table primary = primaryTable(version);
        Table secondary = addSecondaryTable(version, SECONDARY);
        VersionMappingInfo info = new VersionMappingInfo();

        Column primaryDeclared = new Column();
        primaryDeclared.setIdentifier(DBIdentifier.newColumn("CUSTOM_PRIMARY"));
        primaryDeclared.setTableIdentifier(DBIdentifier.newTable(PRIMARY));

        Column secondaryDeclared = new Column();
        secondaryDeclared.setIdentifier(DBIdentifier.newColumn("CUSTOM_DETAIL"));
        secondaryDeclared.setTableIdentifier(DBIdentifier.newTable(SECONDARY));

        info.setColumns(Arrays.asList(primaryDeclared, secondaryDeclared));

        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] {
                        template("PRIMARY_VERSN", PRIMARY),
                        template("DETAIL_VERSN", SECONDARY)
                },
                true);

        assertEquals(2, result.length);

        assertEquals(DBIdentifier.newColumn("CUSTOM_PRIMARY"),
                result[0].getIdentifier());
        assertEquals(DBIdentifier.newColumn("CUSTOM_DETAIL"),
                result[1].getIdentifier());

        assertSame(primary, result[0].getTable());
        assertSame(secondary, result[1].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns and MappingInfo.mergeColumn
    @Test
    void getMultiTableColumns_independentColumnTypes_arePreserved() {
        Version version = newVersionWithDefaults(permissiveDefaults());
        addSecondaryTable(version, SECONDARY);
        VersionMappingInfo info = new VersionMappingInfo();

        Column primaryVersion = template("PRIMARY_VERSN");
        primaryVersion.setType(Types.INTEGER);

        Column secondaryVersion = template("DETAIL_VERSN", SECONDARY);
        secondaryVersion.setType(Types.BIGINT);

        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] { primaryVersion, secondaryVersion },
                true);

        assertEquals(2, result.length);
        assertEquals(Types.INTEGER, result[0].getType());
        assertEquals(Types.BIGINT, result[1].getType());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.clear
    @Test
    void syncWith_emptyVersion_clearsPreviousMappingInformation() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        info.setStrategy("obsolete-strategy");
        info.setColumns(List.of(template("OLD_VERSION")));
        info.setIndex(new Index());
        info.setColumnIO(new ColumnIO());

        info.syncWith(version);

        assertNull(info.getStrategy());
        assertTrue(info.getColumns().isEmpty());
        assertNull(info.getIndex());
        assertNull(info.getColumnIO());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.clear
    @Test
    void syncWith_preservesSchemaCapabilityFlags() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        info.setCanIndex(false);
        info.setCanUnique(false);
        info.setCanForeignKey(false);

        info.syncWith(version);

        assertFalse(info.canIndex());
        assertFalse(info.canUnique());
        assertFalse(info.canForeignKey());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_singleVersionColumn_copiesColumnInformation() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = addColumn(primaryTable(version), "VERSN");
        version.setColumns(new Column[] { column });

        info.syncWith(version);

        assertEquals(1, info.getColumns().size());

        Column raw = info.getColumns().get(0);

        assertNotNull(raw);
        assertEquals(column.getIdentifier(), raw.getIdentifier());
        assertNull(raw.getTable());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_multipleVersionColumns_preservesColumnOrder() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Table table = primaryTable(version);
        Column first = addColumn(table, "VERSN_1");
        Column second = addColumn(table, "VERSN_2");

        version.setColumns(new Column[] { second, first });

        info.syncWith(version);

        assertEquals(2, info.getColumns().size());
        assertEquals(second.getIdentifier(),
                info.getColumns().get(0).getIdentifier());
        assertEquals(first.getIdentifier(),
                info.getColumns().get(1).getIdentifier());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_nullVersionColumns_producesEmptyRawColumns() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        info.setColumns(List.of(template("OLD_VERSION")));
        version.setColumns(null);

        info.syncWith(version);

        assertTrue(info.getColumns().isEmpty());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_emptyVersionColumns_producesEmptyRawColumns() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        info.setColumns(List.of(template("OLD_VERSION")));
        version.setColumns(new Column[0]);

        info.syncWith(version);

        assertTrue(info.getColumns().isEmpty());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_columnDefaultValue_isCopiedToRawMapping() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = addColumn(primaryTable(version), "VERSN");
        column.setDefaultString("1");
        version.setColumns(new Column[] { column });

        info.syncWith(version);

        assertEquals(1, info.getColumns().size());
        assertEquals("1", info.getColumns().get(0).getDefaultString());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_columnDecimalDigits_areCopiedToRawMapping() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = addColumn(primaryTable(version), "VERSN");
        column.setType(Types.DECIMAL);
        column.setDecimalDigits(3);
        version.setColumns(new Column[] { column });

        info.syncWith(version);

        assertEquals(1, info.getColumns().size());
        assertEquals(3, info.getColumns().get(0).getDecimalDigits());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_secondaryTableColumn_preservesQualifiedIdentifier() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Table secondary = addSecondaryTable(version, SECONDARY);
        Column column = addColumn(secondary, "DETAIL_VERSN");

        version.setColumns(new Column[] { column });

        info.syncWith(version);

        assertEquals(1, info.getColumns().size());

        Column raw = info.getColumns().get(0);

        assertEquals(DBIdentifier.newColumn("DETAIL_VERSN"),
                raw.getIdentifier());
        assertNull(raw.getTable());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_columnsAcrossMultipleTables_preservesAllColumns() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = primaryTable(version);
        Table secondary = addSecondaryTable(version, SECONDARY);

        Column first = addColumn(primary, "PRIMARY_VERSN");
        Column second = addColumn(secondary, "DETAIL_VERSN");

        version.setColumns(new Column[] { first, second });

        info.syncWith(version);

        assertEquals(2, info.getColumns().size());

        assertEquals(DBIdentifier.newColumn("PRIMARY_VERSN"),
                info.getColumns().get(0).getIdentifier());
        assertEquals(DBIdentifier.newColumn("DETAIL_VERSN"),
                info.getColumns().get(1).getIdentifier());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.setColumnFlagsFromIO
    @Test
    void syncWith_nonInsertableColumnIO_setsRawColumnFlag() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = addColumn(primaryTable(version), "VERSN");
        version.setColumns(new Column[] { column });

        ColumnIO io = new ColumnIO();
        io.setInsertable(0, false);
        version.setColumnIO(io);

        info.syncWith(version);

        assertSame(io, info.getColumnIO());
        assertEquals(1, info.getColumns().size());
        assertTrue(info.getColumns().get(0)
                .getFlag(Column.FLAG_UNINSERTABLE));
        assertFalse(info.getColumns().get(0)
                .getFlag(Column.FLAG_UNUPDATABLE));
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.setColumnFlagsFromIO
    @Test
    void syncWith_nonUpdatableColumnIO_setsRawColumnFlag() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = addColumn(primaryTable(version), "VERSN");
        version.setColumns(new Column[] { column });

        ColumnIO io = new ColumnIO();
        io.setUpdatable(0, false);
        version.setColumnIO(io);

        info.syncWith(version);

        assertSame(io, info.getColumnIO());
        assertEquals(1, info.getColumns().size());
        assertFalse(info.getColumns().get(0)
                .getFlag(Column.FLAG_UNINSERTABLE));
        assertTrue(info.getColumns().get(0)
                .getFlag(Column.FLAG_UNUPDATABLE));
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.setColumnFlagsFromIO
    @Test
    void syncWith_columnIOFlags_areAppliedByColumnIndex() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Table table = primaryTable(version);
        Column first = addColumn(table, "VERSN_1");
        Column second = addColumn(table, "VERSN_2");

        version.setColumns(new Column[] { first, second });

        ColumnIO io = new ColumnIO();
        io.setInsertable(0, false);
        io.setUpdatable(1, false);
        version.setColumnIO(io);

        info.syncWith(version);

        assertEquals(2, info.getColumns().size());

        Column firstRaw = info.getColumns().get(0);
        Column secondRaw = info.getColumns().get(1);

        assertTrue(firstRaw.getFlag(Column.FLAG_UNINSERTABLE));
        assertFalse(firstRaw.getFlag(Column.FLAG_UNUPDATABLE));

        assertFalse(secondRaw.getFlag(Column.FLAG_UNINSERTABLE));
        assertTrue(secondRaw.getFlag(Column.FLAG_UNUPDATABLE));
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncIndex
    @Test
    void syncWith_versionIndex_copiesIndexNameAndUniqueness() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = addColumn(primaryTable(version), "VERSN");
        version.setColumns(new Column[] { column });

        Index index = primaryTable(version)
                .addIndex(DBIdentifier.newIndex("IDX_VERSION"));
        index.setUnique(true);
        index.setColumns(new Column[] { column });

        version.setIndex(index);

        info.syncWith(version);

        Index rawIndex = info.getIndex();

        assertNotNull(rawIndex);
        assertEquals(DBIdentifier.newIndex("IDX_VERSION"),
                rawIndex.getIdentifier());
        assertTrue(rawIndex.isUnique());
        assertTrue(info.canIndex());
    }

    // Source: MappingInfo.syncIndex
    @Test
    void syncWith_nonUniqueIndex_preservesNonUniqueProperty() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = addColumn(primaryTable(version), "VERSN");
        version.setColumns(new Column[] { column });

        Index index = primaryTable(version)
                .addIndex(DBIdentifier.newIndex("IDX_VERSION"));
        index.setUnique(false);
        index.setColumns(new Column[] { column });

        version.setIndex(index);

        info.syncWith(version);

        assertNotNull(info.getIndex());
        assertFalse(info.getIndex().isUnique());
    }

    // Source: MappingInfo.syncIndex
    @Test
    void syncWith_multiColumnIndex_preservesIndexColumns() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Table table = primaryTable(version);
        Column first = addColumn(table, "VERSN_1");
        Column second = addColumn(table, "VERSN_2");

        version.setColumns(new Column[] { first, second });

        Index index = table.addIndex(
                DBIdentifier.newIndex("IDX_MULTI_VERSION"));
        index.setColumns(new Column[] { first, second });
        version.setIndex(index);

        info.syncWith(version);

        assertNotNull(info.getIndex());
        assertArrayEquals(
                new Column[] { first, second },
                info.getIndex().getColumns());
    }

    // Source: MappingInfo.syncIndex
    @Test
    void syncWith_singleColumnIndex_doesNotStoreRedundantIndexColumns() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = addColumn(primaryTable(version), "VERSN");
        version.setColumns(new Column[] { column });

        Index index = primaryTable(version)
                .addIndex(DBIdentifier.newIndex("IDX_VERSION"));
        index.setColumns(new Column[] { column });
        version.setIndex(index);

        info.syncWith(version);

        assertNotNull(info.getIndex());
        assertEquals(DBIdentifier.newIndex("IDX_VERSION"),
                info.getIndex().getIdentifier());

        Column[] rawIndexColumns = info.getIndex().getColumns();
        assertTrue(rawIndexColumns == null || rawIndexColumns.length <= 1);
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncIndex
    @Test
    void syncWith_nullVersionIndex_clearsPreviousIndex() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        info.setIndex(new Index());
        version.setIndex(null);

        info.syncWith(version);

        assertNull(info.getIndex());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWith_nullStrategy_doesNotStoreStrategyName() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        info.setStrategy("obsolete-strategy");

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWith_superclassVersionStrategy_doesNotStoreStrategyName() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        SuperclassVersionStrategy superclassStrategy =
                new SuperclassVersionStrategy();

        version.setStrategy(superclassStrategy, null);

        info.setStrategy("obsolete-strategy");
        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWith_unmappedClassWithNonNoneStrategy_storesStrategyAlias() {
        Version version = newUnmappedVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        VersionStrategy numberStrategy = strategy("version-number");
        version.setStrategy(numberStrategy, null);

        assertFalse(version.getClassMapping().isMapped());

        info.syncWith(version);

        assertEquals("version-number", info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith and NoneVersionStrategy.ALIAS
    @Test
    void syncWith_unmappedClassWithNoneStrategy_doesNotStoreStrategyAlias() {
        Version version = newUnmappedVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        version.setStrategy(NoneVersionStrategy.getInstance(), null);

        assertFalse(version.getClassMapping().isMapped());

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWith_mappedBaseClass_storesStrategyAlias() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        ClassMapping mapping = version.getClassMapping();
        ClassStrategy classStrategy = mock(ClassStrategy.class);

        mapping.setStrategy(classStrategy, null);
        version.setStrategy(strategy("version-number"), null);

        assertTrue(mapping.isMapped());
        assertNull(mapping.getJoinablePCSuperclassMapping());

        info.syncWith(version);

        assertEquals("version-number", info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.clear
    @Test
    void syncWith_repeatedSynchronization_replacesPreviousColumns() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Table table = primaryTable(version);
        Column first = addColumn(table, "VERSN_1");
        Column second = addColumn(table, "VERSN_2");

        version.setColumns(new Column[] { first });
        info.syncWith(version);

        assertEquals(1, info.getColumns().size());
        assertEquals(first.getIdentifier(),
                info.getColumns().get(0).getIdentifier());

        version.setColumns(new Column[] { second });
        info.syncWith(version);

        assertEquals(1, info.getColumns().size());
        assertEquals(second.getIdentifier(),
                info.getColumns().get(0).getIdentifier());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.clear
    @Test
    void syncWith_repeatedSynchronization_replacesPreviousIndex() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Table table = primaryTable(version);
        Column column = addColumn(table, "VERSN");
        version.setColumns(new Column[] { column });

        Index first = table.addIndex(
                DBIdentifier.newIndex("IDX_VERSION_OLD"));
        first.setColumns(new Column[] { column });

        version.setIndex(first);
        info.syncWith(version);

        assertEquals(DBIdentifier.newIndex("IDX_VERSION_OLD"),
                info.getIndex().getIdentifier());

        Index second = table.addIndex(
                DBIdentifier.newIndex("IDX_VERSION_NEW"));
        second.setColumns(new Column[] { column });
        second.setUnique(true);

        version.setIndex(second);
        info.syncWith(version);

        assertNotNull(info.getIndex());
        assertEquals(DBIdentifier.newIndex("IDX_VERSION_NEW"),
                info.getIndex().getIdentifier());
        assertTrue(info.getIndex().isUnique());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.clear
    @Test
    void syncWith_repeatedSynchronization_removesObsoleteStrategy() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        version.setStrategy(strategy("version-number"), null);

        info.syncWith(version);
        assertEquals("version-number", info.getStrategy());

        version.setStrategy(null, null);

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_rawColumnsAreIndependentOfRuntimeColumns() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column runtimeColumn = addColumn(primaryTable(version), "VERSN");
        version.setColumns(new Column[] { runtimeColumn });

        info.syncWith(version);

        Column rawColumn = info.getColumns().get(0);

        assertFalse(rawColumn == runtimeColumn);
        assertEquals(runtimeColumn.getIdentifier(),
                rawColumn.getIdentifier());
        assertNull(rawColumn.getTable());
        assertSame(primaryTable(version), runtimeColumn.getTable());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncIndex
    @Test
    void syncWith_rawIndexIsIndependentOfRuntimeIndex() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = addColumn(primaryTable(version), "VERSN");
        version.setColumns(new Column[] { column });

        Index runtimeIndex = primaryTable(version)
                .addIndex(DBIdentifier.newIndex("IDX_VERSION"));
        runtimeIndex.setColumns(new Column[] { column });
        runtimeIndex.setUnique(true);

        version.setIndex(runtimeIndex);

        info.syncWith(version);

        Index rawIndex = info.getIndex();

        assertNotNull(rawIndex);
        assertFalse(rawIndex == runtimeIndex);
        assertEquals(runtimeIndex.getIdentifier(),
                rawIndex.getIdentifier());
        assertEquals(runtimeIndex.isUnique(), rawIndex.isUnique());
    }
}