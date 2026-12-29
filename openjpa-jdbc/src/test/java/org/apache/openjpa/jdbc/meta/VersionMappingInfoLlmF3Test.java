package org.apache.openjpa.jdbc.meta;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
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
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.SchemaGroup;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.jdbc.sql.DBDictionary;
import org.apache.openjpa.meta.NoneMetaDataFactory;
import org.apache.openjpa.util.MetaDataException;
import org.apache.openjpa.util.UserException;
import org.junit.jupiter.api.Test;

class VersionMappingInfoLlmF3Test {

    static class Invoice {
    }

    private static Version newVersion() {
        JDBCConfigurationImpl conf = new JDBCConfigurationImpl();
        conf.setDBDictionary(DBDictionary.class.getName());
        conf.setMetaDataFactory(NoneMetaDataFactory.class.getName());

        SchemaGroup group = new SchemaGroup();
        Schema schema = group.addSchema(DBIdentifier.NULL);
        Table table = schema.addTable(DBIdentifier.newTable("INVOICE"));

        ClassMapping mapping = new ClassMapping(
                Invoice.class, conf.getMappingRepositoryInstance());
        mapping.setTable(table);

        return mapping.getVersion();
    }

    private static Column template(String name) {
        Column col = new Column();
        col.setIdentifier(DBIdentifier.newColumn(name));
        col.setType(Types.INTEGER);
        return col;
    }

    private static Column template(String name, String tableName) {
        Column col = template(name);
        col.setTableIdentifier(DBIdentifier.newTable(tableName));
        return col;
    }

    private static Table addSecondaryTable(Version version, String name) {
        Table primary = version.getClassMapping().getTable();
        Table secondary = primary.getSchema().addTable(
                DBIdentifier.newTable(name));

        version.getClassMapping().getMappingInfo()
                .addSecondaryTable(DBIdentifier.newTable(name));

        return secondary;
    }

    private static Column addColumn(Table table, String name) {
        Column col = table.addColumn(DBIdentifier.newColumn(name));
        col.setType(Types.INTEGER);
        return col;
    }

    private static Version mockVersion(
            boolean mapped, VersionStrategy strategy) {
        Version version = mock(Version.class);
        ClassMapping mapping = mock(ClassMapping.class);

        when(version.getClassMapping()).thenReturn(mapping);
        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(strategy);
        when(mapping.isMapped()).thenReturn(mapped);

        return version;
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_nullColumns_returnsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        assertFalse(info.spansMultipleTables(null));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_emptyColumns_returnsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        assertFalse(info.spansMultipleTables(new Column[0]));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_singleColumn_returnsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        assertFalse(info.spansMultipleTables(
                new Column[] { template("VERSN", "INVOICE") }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_columnsInSameTable_returnsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("VERSN_1", "INVOICE");
        Column second = template("VERSN_2", "INVOICE");

        assertFalse(info.spansMultipleTables(
                new Column[] { first, second }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_columnsInDifferentTables_returnsTrue() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("VERSN_1", "INVOICE");
        Column second = template("VERSN_2", "INVOICE_DETAIL");

        assertTrue(info.spansMultipleTables(
                new Column[] { first, second }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_repeatedTableAndDifferentThirdTable_returnsTrue() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("VERSN_1", "INVOICE");
        Column second = template("VERSN_2", "INVOICE");
        Column third = template("VERSN_3", "INVOICE_DETAIL");

        assertTrue(info.spansMultipleTables(
                new Column[] { first, second, third }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_columnsWithoutTableIdentifiers_returnsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("VERSN_1");
        Column second = template("VERSN_2");

        assertFalse(info.spansMultipleTables(
                new Column[] { first, second }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_unqualifiedAndQualifiedColumns_returnsTrue() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("VERSN_1");
        Column second = template("VERSN_2", "INVOICE");

        assertTrue(info.spansMultipleTables(
                new Column[] { first, second }));
    }

    // Source: VersionMappingInfo.getColumns and MappingInfo.createColumns
    @Test
    void getColumns_singleTemplate_createsColumnInPrimaryTable() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getColumns(
                version, new Column[] { template("VERSN") }, true);

        assertEquals(1, result.length);
        assertSame(primary, result[0].getTable());
        assertEquals(DBIdentifier.newColumn("VERSN"),
                result[0].getIdentifier());
        assertSame(result[0],
                primary.getColumn(DBIdentifier.newColumn("VERSN")));
    }

    // Source: VersionMappingInfo.getSingleTable and Jakarta Persistence 3.2 chapter 11, Column Annotation
    @Test
    void getColumns_noExplicitTable_usesPrimaryTable() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        VersionMappingInfo info = new VersionMappingInfo();

        Column col = template("OPTLOCK");

        Column[] result = info.getColumns(
                version, new Column[] { col }, true);

        assertEquals(1, result.length);
        assertSame(primary, result[0].getTable());
        assertEquals(DBIdentifier.newColumn("OPTLOCK"),
                result[0].getIdentifier());
    }

    // Source: VersionMappingInfo.getSingleTable and MappingInfo.createColumns
    @Test
    void getColumns_explicitPrimaryTable_usesPrimaryTable() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        VersionMappingInfo info = new VersionMappingInfo();

        Column col = template("VERSN", "INVOICE");

        Column[] result = info.getColumns(
                version, new Column[] { col }, true);

        assertEquals(1, result.length);
        assertSame(primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getSingleTable and MappingInfo.createColumns
    @Test
    void getColumns_singleSecondaryTable_usesNamedTable() {
        Version version = newVersion();
        Table secondary = addSecondaryTable(version, "INVOICE_DETAIL");
        VersionMappingInfo info = new VersionMappingInfo();

        Column col = template("DETAIL_VERSN", "INVOICE_DETAIL");

        Column[] result = info.getColumns(
                version, new Column[] { col }, true);

        assertEquals(1, result.length);
        assertSame(secondary, result[0].getTable());
        assertEquals(DBIdentifier.newColumn("DETAIL_VERSN"),
                result[0].getIdentifier());
    }

    // Source: VersionMappingInfo.getColumns and MappingInfo.createColumns
    @Test
    void getColumns_multipleTemplatesOnSameTable_preservesOrder() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] templates = {
                template("VERSN_A"),
                template("VERSN_B"),
                template("VERSN_C")
        };

        Column[] result = info.getColumns(version, templates, true);

        assertEquals(3, result.length);
        assertEquals(DBIdentifier.newColumn("VERSN_A"),
                result[0].getIdentifier());
        assertEquals(DBIdentifier.newColumn("VERSN_B"),
                result[1].getIdentifier());
        assertEquals(DBIdentifier.newColumn("VERSN_C"),
                result[2].getIdentifier());

        for (Column col : result) {
            assertSame(primary, col.getTable());
        }
    }

    // Source: MappingInfo.createColumns and MappingInfo.mergeColumn
    @Test
    void getColumns_existingCompatibleColumnWithAdaptFalse_reusesColumn() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        Column existing = addColumn(primary, "VERSN");
        VersionMappingInfo info = new VersionMappingInfo();

        // Set up the required raw mapping information for adapt=false.
        info.setColumns(List.of(template("VERSN")));

        Column[] result = info.getColumns(
                version, new Column[] { template("VERSN") }, false);

        assertEquals(1, result.length);
        assertSame(existing, result[0]);
    }

    // Source: MappingInfo.mergeColumn (adapt controls schema modification)
    @Test
    void getColumns_missingColumnWithAdaptFalse_throwsMetaDataException() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        assertThrows(MetaDataException.class,
                () -> info.getColumns(
                        version, new Column[] { template("MISSING_VERSN") },
                        false));
    }

    // Source: MappingInfo.mergeColumn (adapt permits creation of missing columns)
    @Test
    void getColumns_missingColumnWithAdaptTrue_createsColumn() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getColumns(
                version, new Column[] { template("NEW_VERSN") }, true);

        assertEquals(1, result.length);
        assertNotNull(primary.getColumn(DBIdentifier.newColumn("NEW_VERSN")));
        assertSame(primary.getColumn(DBIdentifier.newColumn("NEW_VERSN")),
                result[0]);
    }

    // Source: MappingInfo.createColumns (user column information overrides templates)
    @Test
    void getColumns_declaredColumnName_overridesTemplateName() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column declared = template("CUSTOM_VERSN");
        info.setColumns(List.of(declared));

        Column[] result = info.getColumns(
                version, new Column[] { template("VERSN") }, true);

        assertEquals(1, result.length);
        assertEquals(DBIdentifier.newColumn("CUSTOM_VERSN"),
                result[0].getIdentifier());
        assertSame(version.getClassMapping().getTable(),
                result[0].getTable());
    }

    // Source: MappingInfo.createColumns (declared column count must match templates)
    @Test
    void getColumns_declaredColumnCountMismatch_throwsMetaDataException() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        info.setColumns(List.of(template("CUSTOM_VERSN")));

        Column[] templates = {
                template("VERSN_1"),
                template("VERSN_2")
        };

        assertThrows(MetaDataException.class,
                () -> info.getColumns(version, templates, true));
    }

    // Source: MappingInfo.mergeColumn (user-specified column properties override template defaults)
    @Test
    void getColumns_declaredColumnProperties_areMerged() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column declared = template("CUSTOM_VERSN");
        declared.setSize(12);
        declared.setNotNull(true);
        declared.setDefaultString("1");

        info.setColumns(List.of(declared));

        Column[] result = info.getColumns(
                version, new Column[] { template("VERSN") }, true);

        assertEquals(1, result.length);
        assertEquals(DBIdentifier.newColumn("CUSTOM_VERSN"),
                result[0].getIdentifier());
        assertEquals(12, result[0].getSize());
        assertTrue(result[0].isNotNull());
        assertEquals("1", result[0].getDefaultString());
    }

    // Source: MappingInfo.createColumns and MappingInfo.setIOFromColumnFlags
    @Test
    void getColumns_uninsertableAndUnupdatableFlags_populatesColumnIO() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column declared = template("VERSN");
        declared.setFlag(Column.FLAG_UNINSERTABLE, true);
        declared.setFlag(Column.FLAG_UNUPDATABLE, true);

        info.setColumns(List.of(declared));

        Column[] result = info.getColumns(
                version, new Column[] { template("VERSN") }, true);

        assertEquals(1, result.length);
        assertNotNull(info.getColumnIO());
        assertFalse(info.getColumnIO().isInsertable(0, false));
        assertFalse(info.getColumnIO().isUpdatable(0, false));
    }

    // Source: VersionMappingInfo.getColumns and MappingInfo.createColumns
    @Test
    void getColumns_emptyTemplates_returnsEmptyArray() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getColumns(version, new Column[0], true);

        assertNotNull(result);
        assertEquals(0, result.length);
    }

    // Source: VersionMappingInfo.getColumns (delegates when templates span multiple tables)
    @Test
    void getColumns_multipleTables_delegatesToMultiTableMapping() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        Table secondary = addSecondaryTable(version, "INVOICE_DETAIL");
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] templates = {
                template("VERSN_MAIN", "INVOICE"),
                template("VERSN_DETAIL", "INVOICE_DETAIL")
        };

        Column[] result = info.getColumns(version, templates, true);

        assertEquals(2, result.length);
        assertSame(primary, result[0].getTable());
        assertSame(secondary, result[1].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns and OpenJPA manual, Surrogate Version Mapping
    @Test
    void getMultiTableColumns_primaryAndSecondaryTables_mapsEachColumn() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        Table secondary = addSecondaryTable(version, "INVOICE_DETAIL");
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] templates = {
                template("VERSN_MAIN", "INVOICE"),
                template("VERSN_DETAIL", "INVOICE_DETAIL")
        };

        Column[] result = info.getMultiTableColumns(
                version, templates, true);

        assertEquals(2, result.length);
        assertSame(primary, result[0].getTable());
        assertSame(secondary, result[1].getTable());

        assertEquals(DBIdentifier.newColumn("VERSN_MAIN"),
                result[0].getIdentifier());
        assertEquals(DBIdentifier.newColumn("VERSN_DETAIL"),
                result[1].getIdentifier());
    }

    // Source: VersionMappingInfo.getMultiTableColumns (empty table identifier selects primary table)
    @Test
    void getMultiTableColumns_unqualifiedColumn_usesPrimaryTable() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getMultiTableColumns(
                version, new Column[] { template("VERSN") }, true);

        assertEquals(1, result.length);
        assertSame(primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns (primary table identifier selects primary table)
    @Test
    void getMultiTableColumns_explicitPrimaryTable_usesPrimaryTable() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] { template("VERSN", "INVOICE") },
                true);

        assertEquals(1, result.length);
        assertSame(primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns (secondary tables must be declared)
    @Test
    void getMultiTableColumns_undeclaredSecondaryTable_throwsUserException() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column col = template("VERSN", "UNKNOWN_TABLE");

        assertThrows(UserException.class,
                () -> info.getMultiTableColumns(
                        version, new Column[] { col }, true));
    }

    // Source: VersionMappingInfo.getMultiTableColumns (groups columns by table in insertion order)
    @Test
    void getMultiTableColumns_interleavedTables_groupsByFirstTableOccurrence() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        Table secondary = addSecondaryTable(version, "INVOICE_DETAIL");
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] templates = {
                template("MAIN_A", "INVOICE"),
                template("DETAIL_A", "INVOICE_DETAIL"),
                template("MAIN_B", "INVOICE"),
                template("DETAIL_B", "INVOICE_DETAIL")
        };

        Column[] result = info.getMultiTableColumns(
                version, templates, true);

        assertEquals(4, result.length);

        assertEquals(DBIdentifier.newColumn("MAIN_A"),
                result[0].getIdentifier());
        assertEquals(DBIdentifier.newColumn("MAIN_B"),
                result[1].getIdentifier());
        assertEquals(DBIdentifier.newColumn("DETAIL_A"),
                result[2].getIdentifier());
        assertEquals(DBIdentifier.newColumn("DETAIL_B"),
                result[3].getIdentifier());

        assertSame(primary, result[0].getTable());
        assertSame(primary, result[1].getTable());
        assertSame(secondary, result[2].getTable());
        assertSame(secondary, result[3].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns and OpenJPA manual, Surrogate Version Mapping
    @Test
    void getMultiTableColumns_twoSecondaryTables_mapsAllColumns() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        Table secondaryOne = addSecondaryTable(version, "DETAIL_ONE");
        Table secondaryTwo = addSecondaryTable(version, "DETAIL_TWO");
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] templates = {
                template("VERSN_MAIN"),
                template("VERSN_ONE", "DETAIL_ONE"),
                template("VERSN_TWO", "DETAIL_TWO")
        };

        Column[] result = info.getMultiTableColumns(
                version, templates, true);

        assertEquals(3, result.length);
        assertSame(primary, result[0].getTable());
        assertSame(secondaryOne, result[1].getTable());
        assertSame(secondaryTwo, result[2].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns and MappingInfo.mergeColumn
    @Test
    void getMultiTableColumns_existingColumnsWithAdaptFalse_reusesColumns() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        Table secondary = addSecondaryTable(version, "INVOICE_DETAIL");

        Column main = addColumn(primary, "VERSN_MAIN");
        Column detail = addColumn(secondary, "VERSN_DETAIL");

        VersionMappingInfo info = new VersionMappingInfo();

        // Set up raw mapping information for both tables before adapt=false.
        info.setColumns(Arrays.asList(
                template("VERSN_MAIN", "INVOICE"),
                template("VERSN_DETAIL", "INVOICE_DETAIL")
        ));

        Column[] templates = {
                template("VERSN_MAIN", "INVOICE"),
                template("VERSN_DETAIL", "INVOICE_DETAIL")
        };

        Column[] result = info.getMultiTableColumns(
                version, templates, false);

        assertArrayEquals(new Column[] { main, detail }, result);
    }

    // Source: MappingInfo.mergeColumn (adapt=false rejects missing schema columns)
    @Test
    void getMultiTableColumns_missingSecondaryColumnWithAdaptFalse_throwsMetaDataException() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        addSecondaryTable(version, "INVOICE_DETAIL");

        addColumn(primary, "VERSN_MAIN");

        VersionMappingInfo info = new VersionMappingInfo();

        Column[] templates = {
                template("VERSN_MAIN", "INVOICE"),
                template("MISSING_DETAIL", "INVOICE_DETAIL")
        };

        assertThrows(MetaDataException.class,
                () -> info.getMultiTableColumns(version, templates, false));
    }

    // Source: MappingInfo.mergeColumn (adapt=true permits missing schema columns)
    @Test
    void getMultiTableColumns_missingColumnsWithAdaptTrue_createsColumns() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();
        Table secondary = addSecondaryTable(version, "INVOICE_DETAIL");

        VersionMappingInfo info = new VersionMappingInfo();

        Column[] templates = {
                template("VERSN_MAIN", "INVOICE"),
                template("VERSN_DETAIL", "INVOICE_DETAIL")
        };

        Column[] result = info.getMultiTableColumns(
                version, templates, true);

        assertEquals(2, result.length);

        assertSame(primary.getColumn(DBIdentifier.newColumn("VERSN_MAIN")),
                result[0]);
        assertSame(secondary.getColumn(DBIdentifier.newColumn("VERSN_DETAIL")),
                result[1]);
    }

    // Source: VersionMappingInfo.getMultiTableColumns (empty input produces an empty result)
    @Test
    void getMultiTableColumns_emptyTemplates_returnsEmptyArray() {
        Version version = newVersion();
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getMultiTableColumns(
                version, new Column[0], true);

        assertNotNull(result);
        assertEquals(0, result.length);
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.clear
    @Test
    void syncWith_emptyVersion_clearsPreviousMappingInformation() {
        VersionMappingInfo info = new VersionMappingInfo();

        info.setStrategy("old-strategy");
        info.setColumns(List.of(template("OLD_VERSN")));
        info.setIndex(new Index());
        info.setColumnIO(new ColumnIO());

        Version version = mockVersion(false, null);

        info.syncWith(version);

        assertNull(info.getStrategy());
        assertTrue(info.getColumns().isEmpty());
        assertNull(info.getIndex());
        assertNull(info.getColumnIO());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.clear(false)
    @Test
    void syncWith_preservesSchemaPermissionFlags() {
        VersionMappingInfo info = new VersionMappingInfo();

        info.setCanIndex(false);
        info.setCanForeignKey(false);
        info.setCanUnique(false);

        Version version = mockVersion(false, null);

        info.syncWith(version);

        assertFalse(info.canIndex());
        assertFalse(info.canForeignKey());
        assertFalse(info.canUnique());
    }

    // Source: VersionMappingInfo.syncWith (copies version ColumnIO)
    @Test
    void syncWith_versionColumnIO_isCopied() {
        VersionMappingInfo info = new VersionMappingInfo();
        Version version = mock(Version.class);
        ClassMapping mapping = mock(ClassMapping.class);

        ColumnIO io = new ColumnIO();
        io.setInsertable(0, false);
        io.setUpdatable(0, false);

        when(version.getClassMapping()).thenReturn(mapping);
        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getColumnIO()).thenReturn(io);

        info.syncWith(version);

        assertSame(io, info.getColumnIO());
        assertFalse(info.getColumnIO().isInsertable(0, false));
        assertFalse(info.getColumnIO().isUpdatable(0, false));
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_mappedVersionColumn_copiesColumnInformation() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();

        Column col = addColumn(primary, "VERSN");
        version.setColumns(new Column[] { col });

        VersionMappingInfo info = new VersionMappingInfo();

        info.syncWith(version);

        assertEquals(1, info.getColumns().size());

        Column copied = info.getColumns().get(0);

        assertEquals(DBIdentifier.newColumn("VERSN"),
                copied.getIdentifier());
        assertEquals(col.getType(), copied.getType());
    }

    // Source: MappingInfo.syncColumns (synchronizes all mapped version columns)
    @Test
    void syncWith_multipleVersionColumns_preservesColumnOrder() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();

        Column first = addColumn(primary, "VERSN_A");
        Column second = addColumn(primary, "VERSN_B");

        version.setColumns(new Column[] { first, second });

        VersionMappingInfo info = new VersionMappingInfo();

        info.syncWith(version);

        assertEquals(2, info.getColumns().size());
        assertEquals(DBIdentifier.newColumn("VERSN_A"),
                info.getColumns().get(0).getIdentifier());
        assertEquals(DBIdentifier.newColumn("VERSN_B"),
                info.getColumns().get(1).getIdentifier());
    }

    // Source: MappingInfo.syncColumns and MappingInfo.setColumnFlagsFromIO
    @Test
    void syncWith_restrictedColumnIO_setsRawColumnFlags() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();

        Column col = addColumn(primary, "VERSN");
        version.setColumns(new Column[] { col });

        ColumnIO io = new ColumnIO();
        io.setInsertable(0, false);
        io.setUpdatable(0, false);
        version.setColumnIO(io);

        VersionMappingInfo info = new VersionMappingInfo();

        info.syncWith(version);

        assertEquals(1, info.getColumns().size());

        Column copied = info.getColumns().get(0);

        assertTrue(copied.getFlag(Column.FLAG_UNINSERTABLE));
        assertTrue(copied.getFlag(Column.FLAG_UNUPDATABLE));
        assertSame(io, info.getColumnIO());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncIndex
    @Test
    void syncWith_versionIndex_copiesIndexInformation() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();

        Column col = addColumn(primary, "VERSN");
        version.setColumns(new Column[] { col });

        Index index = primary.addIndex(
                DBIdentifier.newIndex("IDX_VERSN"));
        index.setUnique(true);
        index.setColumns(new Column[] { col });

        version.setIndex(index);

        VersionMappingInfo info = new VersionMappingInfo();

        info.syncWith(version);

        assertNotNull(info.getIndex());
        assertEquals(DBIdentifier.newIndex("IDX_VERSN"),
                info.getIndex().getIdentifier());
        assertTrue(info.getIndex().isUnique());
        assertFalse(info.getIndex() == index);
    }

    // Source: MappingInfo.syncIndex (preserves explicitly indexed multiple columns)
    @Test
    void syncWith_multiColumnIndex_preservesIndexedColumns() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();

        Column first = addColumn(primary, "VERSN_A");
        Column second = addColumn(primary, "VERSN_B");

        Column[] columns = { first, second };
        version.setColumns(columns);

        Index index = primary.addIndex(
                DBIdentifier.newIndex("IDX_VERSN_MULTI"));
        index.setColumns(columns);
        version.setIndex(index);

        VersionMappingInfo info = new VersionMappingInfo();

        info.syncWith(version);

        assertNotNull(info.getIndex());
        assertArrayEquals(columns, info.getIndex().getColumns());
    }

    // Source: VersionMappingInfo.syncWith (null strategy does not set an explicit strategy)
    @Test
    void syncWith_nullStrategy_leavesStrategyUnset() {
        VersionMappingInfo info = new VersionMappingInfo();
        info.setStrategy("previous-strategy");

        Version version = mockVersion(false, null);

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith (SuperclassVersionStrategy is not recorded explicitly)
    @Test
    void syncWith_superclassVersionStrategy_leavesStrategyUnset() {
        VersionStrategy strategy = mock(SuperclassVersionStrategy.class);
        Version version = mockVersion(true, strategy);

        VersionMappingInfo info = new VersionMappingInfo();
        info.setStrategy("previous-strategy");

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith (unmapped class with none strategy is excluded)
    @Test
    void syncWith_unmappedClassWithNoneStrategy_leavesStrategyUnset() {
        VersionStrategy strategy = mock(VersionStrategy.class);
        when(strategy.getAlias()).thenReturn(NoneVersionStrategy.ALIAS);

        Version version = mockVersion(false, strategy);
        VersionMappingInfo info = new VersionMappingInfo();

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith (unmapped class with non-none strategy records alias)
    @Test
    void syncWith_unmappedClassWithVersionStrategy_recordsAlias() {
        VersionStrategy strategy = mock(VersionStrategy.class);
        when(strategy.getAlias()).thenReturn("version-number");

        Version version = mockVersion(false, strategy);
        VersionMappingInfo info = new VersionMappingInfo();

        info.syncWith(version);

        assertEquals("version-number", info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith (mapped base class records its version strategy)
    @Test
    void syncWith_mappedBaseClass_recordsStrategyAlias() {
        VersionStrategy strategy = mock(VersionStrategy.class);
        when(strategy.getAlias()).thenReturn("version-number");

        Version version = mockVersion(true, strategy);
        VersionMappingInfo info = new VersionMappingInfo();

        info.syncWith(version);

        assertEquals("version-number", info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith (mapped subclass with joinable superclass does not record strategy)
    @Test
    void syncWith_mappedSubclassWithJoinableSuperclass_leavesStrategyUnset() {
        VersionStrategy strategy = mock(VersionStrategy.class);
        when(strategy.getAlias()).thenReturn("version-number");

        Version version = mockVersion(true, strategy);
        ClassMapping mapping = version.getClassMapping();

        ClassMapping superclass = mock(ClassMapping.class);
        when(mapping.getJoinablePCSuperclassMapping())
                .thenReturn(superclass);

        VersionMappingInfo info = new VersionMappingInfo();

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith (mapped class without joinable superclass records strategy)
    @Test
    void syncWith_mappedClassWithoutJoinableSuperclass_recordsStrategy() {
        VersionStrategy strategy = mock(VersionStrategy.class);
        when(strategy.getAlias()).thenReturn("custom-version");

        Version version = mockVersion(true, strategy);
        VersionMappingInfo info = new VersionMappingInfo();

        info.syncWith(version);

        assertEquals("custom-version", info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith (replaces previous strategy with current mapping state)
    @Test
    void syncWith_newStrategy_replacesPreviousStrategy() {
        VersionMappingInfo info = new VersionMappingInfo();
        info.setStrategy("old-version-strategy");

        VersionStrategy strategy = mock(VersionStrategy.class);
        when(strategy.getAlias()).thenReturn("version-number");

        Version version = mockVersion(false, strategy);

        info.syncWith(version);

        assertEquals("version-number", info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.clear(false)
    @Test
    void syncWith_repeatedSynchronization_replacesPreviousColumnInformation() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();

        Column first = addColumn(primary, "VERSN_OLD");
        Column second = addColumn(primary, "VERSN_NEW");

        VersionMappingInfo info = new VersionMappingInfo();

        version.setColumns(new Column[] { first });
        info.syncWith(version);

        assertEquals(1, info.getColumns().size());
        assertEquals(DBIdentifier.newColumn("VERSN_OLD"),
                info.getColumns().get(0).getIdentifier());

        version.setColumns(new Column[] { second });
        info.syncWith(version);

        assertEquals(1, info.getColumns().size());
        assertEquals(DBIdentifier.newColumn("VERSN_NEW"),
                info.getColumns().get(0).getIdentifier());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_versionWithoutColumns_removesPreviouslySynchronizedColumns() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();

        Column col = addColumn(primary, "VERSN");
        version.setColumns(new Column[] { col });

        VersionMappingInfo info = new VersionMappingInfo();

        info.syncWith(version);
        assertEquals(1, info.getColumns().size());

        version.setColumns(new Column[0]);
        info.syncWith(version);

        assertTrue(info.getColumns().isEmpty());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncIndex
    @Test
    void syncWith_versionWithoutIndex_removesPreviousIndexInformation() {
        Version version = newVersion();
        Table primary = version.getClassMapping().getTable();

        Column col = addColumn(primary, "VERSN");
        version.setColumns(new Column[] { col });

        Index index = primary.addIndex(
                DBIdentifier.newIndex("IDX_VERSN"));
        index.setColumns(new Column[] { col });
        version.setIndex(index);

        VersionMappingInfo info = new VersionMappingInfo();

        info.syncWith(version);
        assertNotNull(info.getIndex());

        version.setIndex(null);
        info.syncWith(version);

        assertNull(info.getIndex());
    }
}