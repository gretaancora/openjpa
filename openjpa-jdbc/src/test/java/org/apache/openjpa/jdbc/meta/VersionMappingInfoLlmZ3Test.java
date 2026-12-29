package org.apache.openjpa.jdbc.meta;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.sql.Types;
import java.util.Arrays;
import java.util.List;

import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.meta.strats.NoneVersionStrategy;
import org.apache.openjpa.jdbc.meta.strats.NumberVersionStrategy;
import org.apache.openjpa.jdbc.meta.strats.SuperclassVersionStrategy;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.ColumnIO;
import org.apache.openjpa.jdbc.schema.Index;
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.jdbc.sql.DBDictionary;
import org.apache.openjpa.util.UserException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class VersionMappingInfoLlmZ3Test {

    private VersionMappingInfo info;
    private Version version;
    private ClassMapping mapping;
    private ClassMappingInfo classInfo;
    private MappingRepository repository;
    private MappingDefaults defaults;

    private Schema schema;
    private Table primary;
    private Table secondary;

    static class SampleEntity {
        long id;
        int version;
    }

    @BeforeEach
    void setUp() {
        info = new VersionMappingInfo();

        version = mock(Version.class);
        mapping = mock(ClassMapping.class);
        classInfo = mock(ClassMappingInfo.class);
        repository = mock(MappingRepository.class);
        defaults = mock(MappingDefaults.class);

        schema = new Schema();
        primary = schema.addTable(DBIdentifier.newTable("PRIMARY_TABLE"));
        secondary = schema.addTable(DBIdentifier.newTable("SECONDARY_TABLE"));

        when(version.getClassMapping()).thenReturn(mapping);
        when(version.getMappingRepository()).thenReturn(repository);
        when(version.getRepository()).thenReturn(repository);

        when(mapping.getTable()).thenReturn(primary);
        when(mapping.getMappingInfo()).thenReturn(classInfo);

        when(repository.getMappingDefaults()).thenReturn(defaults);
        when(repository.getDBDictionary()).thenReturn(new DBDictionary());

        when(defaults.defaultMissingInfo()).thenReturn(true);

        when(classInfo.getSecondaryTableIdentifiers()).thenReturn(
                new DBIdentifier[] {
                        secondary.getIdentifier()
                }
        );
    }

    private Column template(String name) {
        Column column = new Column();
        column.setIdentifier(DBIdentifier.newColumn(name));
        column.setType(Types.INTEGER);
        return column;
    }

    private Column template(String name, String tableName) {
        Column column = template(name);
        column.setTableIdentifier(DBIdentifier.newTable(tableName));
        return column;
    }

    private Column mappedColumn(Table table, String name) {
        Column column = table.addColumn(DBIdentifier.newColumn(name));
        column.setType(Types.INTEGER);
        return column;
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesReturnsFalseForNullArray() {
        assertFalse(info.spansMultipleTables(null));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesReturnsFalseForEmptyArray() {
        assertFalse(info.spansMultipleTables(new Column[0]));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesReturnsFalseForSingleColumn() {
        Column column = template("VERSION");

        assertFalse(info.spansMultipleTables(new Column[] { column }));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesReturnsFalseForColumnsWithoutTableNames() {
        Column first = template("VERSION_A");
        Column second = template("VERSION_B");

        assertFalse(info.spansMultipleTables(
                new Column[] { first, second }
        ));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesReturnsFalseForColumnsInSameTable() {
        Column first = template("VERSION_A", "PRIMARY_TABLE");
        Column second = template("VERSION_B", "PRIMARY_TABLE");

        assertFalse(info.spansMultipleTables(
                new Column[] { first, second }
        ));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesReturnsTrueForDifferentTables() {
        Column first = template("VERSION_A", "PRIMARY_TABLE");
        Column second = template("VERSION_B", "SECONDARY_TABLE");

        assertTrue(info.spansMultipleTables(
                new Column[] { first, second }
        ));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesDetectsDifferentTableAfterRepeatedNames() {
        Column first = template("VERSION_A", "PRIMARY_TABLE");
        Column second = template("VERSION_B", "PRIMARY_TABLE");
        Column third = template("VERSION_C", "SECONDARY_TABLE");

        assertTrue(info.spansMultipleTables(
                new Column[] { first, second, third }
        ));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesTreatsMissingAndExplicitTableNamesAsDifferent() {
        Column first = template("VERSION_A");
        Column second = template("VERSION_B", "PRIMARY_TABLE");

        assertTrue(info.spansMultipleTables(
                new Column[] { first, second }
        ));
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean).
    @Test
    void getColumnsCreatesVersionColumnInPrimaryTable() {
        Column column = template("VERSION");

        Column[] result = info.getColumns(
                version, new Column[] { column }, true
        );

        assertEquals(1, result.length);
        assertSame(primary, result[0].getTable());
        assertEquals(DBIdentifier.newColumn("VERSION"),
                result[0].getIdentifier());

        assertSame(result[0],
                primary.getColumn(DBIdentifier.newColumn("VERSION")));

        verify(defaults).populateColumns(
                eq(version), eq(primary), any(Column[].class)
        );
    }

    // Source: VersionMappingInfo.getSingleTable(Version, Column[]) and MappingInfo.createColumns.
    @Test
    void getColumnsUsesPrimaryTableWhenTemplateHasNoTableName() {
        Column column = template("OPTLOCK");

        Column[] result = info.getColumns(
                version, new Column[] { column }, true
        );

        assertEquals(1, result.length);
        assertSame(primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getSingleTable(Version, Column[]).
    @Test
    void getColumnsUsesExplicitlyNamedPrimaryTable() {
        Column column = template("OPTLOCK", "PRIMARY_TABLE");

        Column[] result = info.getColumns(
                version, new Column[] { column }, true
        );

        assertEquals(1, result.length);
        assertSame(primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getSingleTable(Version, Column[]).
    @Test
    void getColumnsSupportsSingleColumnInSecondaryTable() {
        Column column = template("VERSION_SECONDARY", "SECONDARY_TABLE");

        Column[] result = info.getColumns(
                version, new Column[] { column }, true
        );

        assertEquals(1, result.length);
        assertSame(secondary, result[0].getTable());

        verify(defaults).populateColumns(
                eq(version), eq(secondary), any(Column[].class)
        );
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean).
    @Test
    void getColumnsSupportsMultipleColumnsInSameTable() {
        Column first = template("VERSION_A");
        Column second = template("VERSION_B");

        Column[] result = info.getColumns(
                version, new Column[] { first, second }, true
        );

        assertEquals(2, result.length);
        assertSame(primary, result[0].getTable());
        assertSame(primary, result[1].getTable());

        assertEquals(DBIdentifier.newColumn("VERSION_A"),
                result[0].getIdentifier());
        assertEquals(DBIdentifier.newColumn("VERSION_B"),
                result[1].getIdentifier());

        verify(defaults, times(1)).populateColumns(
                eq(version), eq(primary), any(Column[].class)
        );
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean) and MappingInfo.mergeColumn.
    @Test
    void getColumnsReusesExistingColumnWhenAdaptIsFalse() {
        Column existing = mappedColumn(primary, "VERSION");
        Column column = template("VERSION");

        Column[] result = info.getColumns(
                version, new Column[] { column }, false
        );

        assertEquals(1, result.length);
        assertSame(existing, result[0]);
        assertEquals(1, primary.getColumns().length);
    }

    // Source: MappingInfo.mergeColumn(MetaDataContext, String, Column, boolean, Column, Table, boolean, boolean).
    @Test
    void getColumnsPreservesTemplateColumnType() {
        Column column = template("VERSION");
        column.setType(Types.BIGINT);

        Column[] result = info.getColumns(
                version, new Column[] { column }, true
        );

        assertEquals(1, result.length);
        assertEquals(Types.BIGINT, result[0].getType());
    }

    // Source: MappingInfo.mergeColumn(MetaDataContext, String, Column, boolean, Column, Table, boolean, boolean).
    @Test
    void getColumnsPreservesExplicitNullability() {
        Column column = template("VERSION");
        column.setNotNull(true);

        Column[] result = info.getColumns(
                version, new Column[] { column }, true
        );

        assertEquals(1, result.length);
        assertTrue(result[0].isNotNull());
    }

    // Source: MappingInfo.mergeColumn(MetaDataContext, String, Column, boolean, Column, Table, boolean, boolean).
    @Test
    void getColumnsPreservesDefaultValue() {
        Column column = template("VERSION");
        column.setDefaultString("1");

        Column[] result = info.getColumns(
                version, new Column[] { column }, true
        );

        assertEquals(1, result.length);
        assertEquals("1", result[0].getDefaultString());
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean) and MappingInfo.createColumns.
    @Test
    void getColumnsReturnsEmptyArrayForEmptyTemplates() {
        Column[] result = info.getColumns(
                version, new Column[0], true
        );

        assertNotNull(result);
        assertEquals(0, result.length);

        verify(defaults).populateColumns(
                eq(version), eq(primary), any(Column[].class)
        );
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean).
    @Test
    void getColumnsDelegatesToMultiTableMapping() {
        Column first = template("VERSION_A", "PRIMARY_TABLE");
        Column second = template("VERSION_B", "SECONDARY_TABLE");

        Column[] result = info.getColumns(
                version, new Column[] { first, second }, true
        );

        assertEquals(2, result.length);
        assertSame(primary, result[0].getTable());
        assertSame(secondary, result[1].getTable());

        verify(defaults).populateColumns(
                eq(version), eq(primary), any(Column[].class)
        );

        verify(defaults).populateColumns(
                eq(version), eq(secondary), any(Column[].class)
        );
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumnsCreatesColumnsInPrimaryAndSecondaryTables() {
        Column first = template("VERSION_A", "PRIMARY_TABLE");
        Column second = template("VERSION_B", "SECONDARY_TABLE");

        Column[] result = info.getMultiTableColumns(
                version, new Column[] { first, second }, true
        );

        assertEquals(2, result.length);

        assertSame(primary, result[0].getTable());
        assertSame(secondary, result[1].getTable());

        assertEquals(DBIdentifier.newColumn("VERSION_A"),
                result[0].getIdentifier());
        assertEquals(DBIdentifier.newColumn("VERSION_B"),
                result[1].getIdentifier());
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumnsAssignsUnnamedTableToPrimaryTable() {
        Column first = template("VERSION_A");
        Column second = template("VERSION_B", "SECONDARY_TABLE");

        Column[] result = info.getMultiTableColumns(
                version, new Column[] { first, second }, true
        );

        assertEquals(2, result.length);
        assertSame(primary, result[0].getTable());
        assertSame(secondary, result[1].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumnsGroupsColumnsByTable() {
        Column first = template("VERSION_A", "PRIMARY_TABLE");
        Column second = template("VERSION_B", "SECONDARY_TABLE");
        Column third = template("VERSION_C", "PRIMARY_TABLE");

        Column[] result = info.getMultiTableColumns(
                version, new Column[] { first, second, third }, true
        );

        assertEquals(3, result.length);

        assertEquals(DBIdentifier.newColumn("VERSION_A"),
                result[0].getIdentifier());
        assertEquals(DBIdentifier.newColumn("VERSION_C"),
                result[1].getIdentifier());
        assertEquals(DBIdentifier.newColumn("VERSION_B"),
                result[2].getIdentifier());

        assertSame(primary, result[0].getTable());
        assertSame(primary, result[1].getTable());
        assertSame(secondary, result[2].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumnsPopulatesDefaultsOncePerTable() {
        Column first = template("VERSION_A", "PRIMARY_TABLE");
        Column second = template("VERSION_B", "SECONDARY_TABLE");
        Column third = template("VERSION_C", "PRIMARY_TABLE");

        info.getMultiTableColumns(
                version, new Column[] { first, second, third }, true
        );

        verify(defaults, times(1)).populateColumns(
                eq(version),
                eq(primary),
                argThat(cols ->
                        cols.length == 2
                                && cols[0] == first
                                && cols[1] == third)
        );

        verify(defaults, times(1)).populateColumns(
                eq(version),
                eq(secondary),
                argThat(cols ->
                        cols.length == 1
                                && cols[0] == second)
        );
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumnsPreservesFirstEncounteredTableOrder() {
        Column first = template("VERSION_S", "SECONDARY_TABLE");
        Column second = template("VERSION_P", "PRIMARY_TABLE");

        Column[] result = info.getMultiTableColumns(
                version, new Column[] { first, second }, true
        );

        assertEquals(2, result.length);
        assertSame(secondary, result[0].getTable());
        assertSame(primary, result[1].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumnsRejectsUnknownTable() {
        Column column = template("VERSION", "UNKNOWN_TABLE");

        assertThrows(
                UserException.class,
                () -> info.getMultiTableColumns(
                        version, new Column[] { column }, true
                )
        );
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumnsRejectsUnknownTableEvenWhenAdapting() {
        Column valid = template("VERSION_A", "PRIMARY_TABLE");
        Column invalid = template("VERSION_B", "UNKNOWN_TABLE");

        assertThrows(
                UserException.class,
                () -> info.getMultiTableColumns(
                        version, new Column[] { valid, invalid }, true
                )
        );
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean) and MappingInfo.mergeColumn.
    @Test
    void getMultiTableColumnsReusesExistingColumnsWithoutAdaptation() {
        Column primaryColumn = mappedColumn(primary, "VERSION_A");
        Column secondaryColumn = mappedColumn(secondary, "VERSION_B");

        Column first = template("VERSION_A", "PRIMARY_TABLE");
        Column second = template("VERSION_B", "SECONDARY_TABLE");

        Column[] result = info.getMultiTableColumns(
                version, new Column[] { first, second }, false
        );

        assertEquals(2, result.length);
        assertSame(primaryColumn, result[0]);
        assertSame(secondaryColumn, result[1]);
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumnsReturnsEmptyArrayForEmptyTemplates() {
        Column[] result = info.getMultiTableColumns(
                version, new Column[0], true
        );

        assertNotNull(result);
        assertEquals(0, result.length);

        verify(defaults, never()).populateColumns(
                any(Version.class),
                any(Table.class),
                any(Column[].class)
        );
    }

    // Source: VersionMappingInfo.syncWith(Version) and MappingInfo.clear(boolean).
    @Test
    void syncWithClearsPreviousMappingInformation() {
        info.setStrategy("old-strategy");
        info.setColumns(Arrays.asList(template("OLD_VERSION")));
        info.setIndex(new Index());

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getIndex()).thenReturn(null);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertNull(info.getStrategy());
        assertTrue(info.getColumns().isEmpty());
        assertNull(info.getIndex());
    }

    // Source: VersionMappingInfo.syncWith(Version) and MappingInfo.syncColumns.
    @Test
    void syncWithCopiesVersionColumnInformation() {
        Column column = mappedColumn(primary, "VERSION");

        when(version.getColumns()).thenReturn(new Column[] { column });
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        List<Column> result = info.getColumns();

        assertEquals(1, result.size());
        assertNotSame(column, result.get(0));
        assertEquals(column.getIdentifier(),
                result.get(0).getIdentifier());
    }

    // Source: VersionMappingInfo.syncWith(Version) and MappingInfo.syncColumns.
    @Test
    void syncWithCopiesMultipleVersionColumns() {
        Column first = mappedColumn(primary, "VERSION_A");
        Column second = mappedColumn(primary, "VERSION_B");

        when(version.getColumns()).thenReturn(
                new Column[] { first, second }
        );
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertEquals(2, info.getColumns().size());

        assertEquals(first.getIdentifier(),
                info.getColumns().get(0).getIdentifier());
        assertEquals(second.getIdentifier(),
                info.getColumns().get(1).getIdentifier());
    }

    // Source: VersionMappingInfo.syncWith(Version) and MappingInfo.syncColumns.
    @Test
    void syncWithHandlesNullVersionColumns() {
        info.setColumns(Arrays.asList(template("OLD_VERSION")));

        when(version.getColumns()).thenReturn(null);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertTrue(info.getColumns().isEmpty());
    }

    // Source: VersionMappingInfo.syncWith(Version) and MappingInfo.syncIndex.
    @Test
    void syncWithCopiesVersionIndexInformation() {
        Column column = mappedColumn(primary, "VERSION");

        Index index = primary.addIndex(
                DBIdentifier.newIndex("VERSION_INDEX")
        );
        index.setUnique(true);
        index.setColumns(new Column[] { column });

        when(version.getColumns()).thenReturn(new Column[] { column });
        when(version.getIndex()).thenReturn(index);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertNotNull(info.getIndex());
        assertNotSame(index, info.getIndex());

        assertEquals(index.getIdentifier(),
                info.getIndex().getIdentifier());
        assertTrue(info.getIndex().isUnique());
    }

    // Source: VersionMappingInfo.syncWith(Version) and MappingInfo.syncIndex.
    @Test
    void syncWithRemovesPreviousIndexWhenVersionHasNoIndex() {
        info.setIndex(new Index());

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getIndex()).thenReturn(null);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertNull(info.getIndex());
    }

    // Source: VersionMappingInfo.syncWith(Version) and MappingInfo.setColumnIO.
    @Test
    void syncWithCopiesColumnIOInformation() {
        ColumnIO io = new ColumnIO();
        io.setInsertable(0, false);
        io.setUpdatable(0, false);

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getColumnIO()).thenReturn(io);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertSame(io, info.getColumnIO());
        assertFalse(info.getColumnIO().isInsertable(0, false));
        assertFalse(info.getColumnIO().isUpdatable(0, false));
    }

    // Source: VersionMappingInfo.syncWith(Version) and MappingInfo.setColumnFlagsFromIO.
    @Test
    void syncWithTransfersColumnIORestrictionsToRawColumnFlags() {
        Column column = mappedColumn(primary, "VERSION");

        ColumnIO io = new ColumnIO();
        io.setInsertable(0, false);
        io.setUpdatable(0, false);

        when(version.getColumns()).thenReturn(new Column[] { column });
        when(version.getColumnIO()).thenReturn(io);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        Column raw = info.getColumns().get(0);

        assertTrue(raw.getFlag(Column.FLAG_UNINSERTABLE));
        assertTrue(raw.getFlag(Column.FLAG_UNUPDATABLE));
    }

    // Source: VersionMappingInfo.syncWith(Version).
    @Test
    void syncWithDoesNotStoreStrategyWhenVersionStrategyIsNull() {
        info.setStrategy("previous-strategy");

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version).
    @Test
    void syncWithDoesNotStoreSuperclassVersionStrategy() {
        VersionStrategy strategy = mock(SuperclassVersionStrategy.class);

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(strategy);

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version) and NoneVersionStrategy.ALIAS.
    @Test
    void syncWithDoesNotStoreNoneStrategyForUnmappedClass() {
        when(mapping.isMapped()).thenReturn(false);

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(
                NoneVersionStrategy.getInstance()
        );

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version).
    @Test
    void syncWithStoresNonNoneStrategyForUnmappedClass() {
        VersionStrategy strategy = mock(NumberVersionStrategy.class);

        when(strategy.getAlias()).thenReturn("version-number");
        when(mapping.isMapped()).thenReturn(false);

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(strategy);

        info.syncWith(version);

        assertEquals("version-number", info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version).
    @Test
    void syncWithStoresStrategyForMappedRootClass() {
        VersionStrategy strategy = mock(NumberVersionStrategy.class);

        when(strategy.getAlias()).thenReturn("version-number");
        when(mapping.isMapped()).thenReturn(true);
        when(mapping.getJoinablePCSuperclassMapping()).thenReturn(null);

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(strategy);

        info.syncWith(version);

        assertEquals("version-number", info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version).
    @Test
    void syncWithDoesNotStoreStrategyForMappedSubclassWithJoinableSuperclass() {
        VersionStrategy strategy = mock(NumberVersionStrategy.class);
        ClassMapping superclass = mock(ClassMapping.class);

        when(strategy.getAlias()).thenReturn("version-number");
        when(mapping.isMapped()).thenReturn(true);
        when(mapping.getJoinablePCSuperclassMapping())
                .thenReturn(superclass);

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(strategy);

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version) and MappingInfo.clear(boolean).
    @Test
    void syncWithPreservesSchemaCapabilityFlags() {
        info.setCanIndex(false);
        info.setCanForeignKey(false);
        info.setCanUnique(false);

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getIndex()).thenReturn(null);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertFalse(info.canIndex());
        assertFalse(info.canForeignKey());
        assertFalse(info.canUnique());
    }

    // Source: VersionMappingInfo.syncWith(Version) and MappingInfo.syncIndex.
    @Test
    void syncWithEnablesIndexCapabilityWhenVersionHasIndex() {
        Column column = mappedColumn(primary, "VERSION");

        Index index = primary.addIndex(
                DBIdentifier.newIndex("VERSION_INDEX")
        );
        index.setColumns(new Column[] { column });

        info.setCanIndex(false);

        when(version.getColumns()).thenReturn(new Column[] { column });
        when(version.getIndex()).thenReturn(index);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertTrue(info.canIndex());
        assertNotNull(info.getIndex());
    }

    // Source: VersionMappingInfo.syncWith(Version) and MappingInfo.clear(boolean).
    @Test
    void syncWithReplacesPreviousStrategyWithCurrentStrategy() {
        VersionStrategy strategy = mock(NumberVersionStrategy.class);

        info.setStrategy("previous-strategy");

        when(strategy.getAlias()).thenReturn("version-number");
        when(mapping.isMapped()).thenReturn(true);
        when(mapping.getJoinablePCSuperclassMapping()).thenReturn(null);

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(strategy);

        info.syncWith(version);

        assertEquals("version-number", info.getStrategy());
    }
}