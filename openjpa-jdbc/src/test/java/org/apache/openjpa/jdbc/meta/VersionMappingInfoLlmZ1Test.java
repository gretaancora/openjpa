package org.apache.openjpa.jdbc.meta;

import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.meta.strats.NoneVersionStrategy;
import org.apache.openjpa.jdbc.meta.strats.SuperclassVersionStrategy;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.ColumnIO;
import org.apache.openjpa.jdbc.schema.Index;
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.jdbc.sql.DBDictionary;
import org.apache.openjpa.util.UserException;
import org.junit.jupiter.api.Test;

import java.sql.Types;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class VersionMappingInfoLlmZ1Test {

    private static final class Fixture {
        final VersionMappingInfo info = new VersionMappingInfo();

        final Version version = mock(Version.class);
        final ClassMapping mapping = mock(ClassMapping.class);
        final ClassMappingInfo classInfo = mock(ClassMappingInfo.class);
        final MappingRepository repository = mock(MappingRepository.class);
        final MappingDefaults defaults = mock(MappingDefaults.class);

        final Schema schema = new Schema();
        final Table primary = schema.addTable(
                DBIdentifier.newTable("PRIMARY_TABLE"));
        final Table secondary = schema.addTable(
                DBIdentifier.newTable("SECONDARY_TABLE"));

        Fixture() {
            when(version.getClassMapping()).thenReturn(mapping);
            when(version.getMappingRepository()).thenReturn(repository);
            when(version.getRepository()).thenReturn(repository);

            when(mapping.getTable()).thenReturn(primary);
            when(mapping.getMappingInfo()).thenReturn(classInfo);

            when(repository.getMappingDefaults()).thenReturn(defaults);
            when(repository.getDBDictionary()).thenReturn(new DBDictionary());

            when(defaults.defaultMissingInfo()).thenReturn(true);

            when(classInfo.getSecondaryTableIdentifiers()).thenReturn(
                    new DBIdentifier[]{
                            secondary.getIdentifier()
                    });

            when(version.getColumns()).thenReturn(new Column[0]);
            when(version.getIndex()).thenReturn(null);
            when(version.getColumnIO()).thenReturn(null);
            when(version.getStrategy()).thenReturn(null);
        }
    }

    private static Column template(String name, String tableName) {
        Column column = new Column();
        column.setIdentifier(DBIdentifier.newColumn(name));
        column.setType(Types.INTEGER);

        if (tableName != null) {
            column.setTableIdentifier(DBIdentifier.newTable(tableName));
        }

        return column;
    }

    private static Column rawColumn(String name, Table table) {
        Column column = new Column();
        column.setIdentifier(DBIdentifier.newColumn(name));
        column.setType(Types.INTEGER);

        if (table != null) {
            column.setTableIdentifier(table.getIdentifier());
        }

        return column;
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTablesReturnsFalseForNullArray() {
        VersionMappingInfo info = new VersionMappingInfo();

        assertFalse(info.spansMultipleTables(null));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTablesReturnsFalseForEmptyArray() {
        VersionMappingInfo info = new VersionMappingInfo();

        assertFalse(info.spansMultipleTables(new Column[0]));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTablesReturnsFalseForSingleColumn() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = template("VERSION", "TABLE_A");

        assertFalse(info.spansMultipleTables(new Column[]{column}));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTablesReturnsFalseForSameTable() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("VERSION_A", "TABLE_A");
        Column second = template("VERSION_B", "TABLE_A");

        assertFalse(info.spansMultipleTables(
                new Column[]{first, second}));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTablesReturnsTrueForDifferentTables() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("VERSION_A", "TABLE_A");
        Column second = template("VERSION_B", "TABLE_B");

        assertTrue(info.spansMultipleTables(
                new Column[]{first, second}));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTablesDetectsDifferenceAfterRepeatedTable() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("VERSION_A", "TABLE_A");
        Column second = template("VERSION_B", "TABLE_A");
        Column third = template("VERSION_C", "TABLE_B");

        assertTrue(info.spansMultipleTables(
                new Column[]{first, second, third}));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTablesTreatsMissingTableNamesAsEqual() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = template("VERSION_A", null);
        Column second = template("VERSION_B", null);

        assertFalse(info.spansMultipleTables(
                new Column[]{first, second}));
    }

    // Source: VersionMappingInfo.getColumns
    @Test
    void getColumnsUsesPrimaryTableForUnqualifiedTemplate() {
        Fixture fixture = new Fixture();

        Column column = template("VERSION", null);

        Column[] result = fixture.info.getColumns(
                fixture.version,
                new Column[]{column},
                true);

        assertEquals(1, result.length);
        assertSame(fixture.primary, result[0].getTable());
        assertEquals(
                DBIdentifier.newColumn("VERSION"),
                result[0].getIdentifier());

        verify(fixture.defaults).populateColumns(
                eq(fixture.version),
                same(fixture.primary),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getColumns
    @Test
    void getColumnsUsesPrimaryTableForEmptyTemplates() {
        Fixture fixture = new Fixture();

        Column[] result = fixture.info.getColumns(
                fixture.version,
                new Column[0],
                true);

        assertNotNull(result);
        assertEquals(0, result.length);

        verify(fixture.defaults).populateColumns(
                eq(fixture.version),
                same(fixture.primary),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getColumns
    @Test
    void getColumnsUsesExplicitlyNamedPrimaryTable() {
        Fixture fixture = new Fixture();

        Column column = template(
                "VERSION",
                "PRIMARY_TABLE");

        Column[] result = fixture.info.getColumns(
                fixture.version,
                new Column[]{column},
                true);

        assertEquals(1, result.length);
        assertSame(fixture.primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getColumns
    @Test
    void getColumnsUsesNamedSecondaryTableForSingleTableMapping() {
        Fixture fixture = new Fixture();

        Column column = template(
                "VERSION",
                "SECONDARY_TABLE");

        Column[] result = fixture.info.getColumns(
                fixture.version,
                new Column[]{column},
                true);

        assertEquals(1, result.length);
        assertSame(fixture.secondary, result[0].getTable());

        verify(fixture.defaults).populateColumns(
                eq(fixture.version),
                same(fixture.secondary),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getColumns
    @Test
    void getColumnsCreatesMultipleColumnsOnSameTable() {
        Fixture fixture = new Fixture();

        Column first = template("VERSION_A", null);
        Column second = template("VERSION_B", null);

        Column[] result = fixture.info.getColumns(
                fixture.version,
                new Column[]{first, second},
                true);

        assertEquals(2, result.length);

        assertSame(fixture.primary, result[0].getTable());
        assertSame(fixture.primary, result[1].getTable());

        assertEquals(
                DBIdentifier.newColumn("VERSION_A"),
                result[0].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("VERSION_B"),
                result[1].getIdentifier());

        verify(fixture.defaults, times(1)).populateColumns(
                eq(fixture.version),
                same(fixture.primary),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getColumns, MappingInfo.mergeColumn
    @Test
    void getColumnsReusesExistingColumnWithoutAdaptation() {
        Fixture fixture = new Fixture();

        Column existing = fixture.primary.addColumn(
                DBIdentifier.newColumn("VERSION"));
        existing.setType(Types.INTEGER);

        Column column = template("VERSION", null);

        Column[] result = fixture.info.getColumns(
                fixture.version,
                new Column[]{column},
                false);

        assertEquals(1, result.length);
        assertSame(existing, result[0]);
        assertEquals(1, fixture.primary.getColumns().length);
    }

    // Source: VersionMappingInfo.getColumns, MappingInfo.mergeColumn
    @Test
    void getColumnsRejectsMissingColumnWithoutAdaptation() {
        Fixture fixture = new Fixture();

        Column column = template("VERSION", null);

        assertThrows(
                org.apache.openjpa.util.MetaDataException.class,
                () -> fixture.info.getColumns(
                        fixture.version,
                        new Column[]{column},
                        false));
    }

    // Source: VersionMappingInfo.getColumns, MappingInfo.mergeColumn
    @Test
    void getColumnsPreservesTemplateSqlType() {
        Fixture fixture = new Fixture();

        Column column = template("VERSION", null);
        column.setType(Types.BIGINT);

        Column[] result = fixture.info.getColumns(
                fixture.version,
                new Column[]{column},
                true);

        assertEquals(1, result.length);
        assertEquals(Types.BIGINT, result[0].getType());
    }

    // Source: VersionMappingInfo.getColumns, MappingInfo.mergeColumn
    @Test
    void getColumnsUsesRawColumnNameInsteadOfTemplateName() {
        Fixture fixture = new Fixture();

        Column column = template("DEFAULT_VERSION", null);
        Column raw = rawColumn("CUSTOM_VERSION", null);

        fixture.info.setColumns(List.of(raw));

        Column[] result = fixture.info.getColumns(
                fixture.version,
                new Column[]{column},
                true);

        assertEquals(1, result.length);
        assertEquals(
                DBIdentifier.newColumn("CUSTOM_VERSION"),
                result[0].getIdentifier());
        assertSame(fixture.primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getColumns, MappingInfo.createColumns
    @Test
    void getColumnsRejectsMismatchedRawColumnCountWithoutAdaptation() {
        Fixture fixture = new Fixture();

        fixture.info.setColumns(List.of(
                rawColumn("ONLY_ONE", null)));

        Column[] templates = {
                template("VERSION_A", null),
                template("VERSION_B", null)
        };

        assertThrows(
                org.apache.openjpa.util.MetaDataException.class,
                () -> fixture.info.getColumns(
                        fixture.version,
                        templates,
                        false));
    }

    // Source: VersionMappingInfo.getColumns, VersionMappingInfo.getMultiTableColumns
    @Test
    void getColumnsDelegatesWhenTemplatesSpanMultipleTables() {
        Fixture fixture = new Fixture();

        Column first = template(
                "PRIMARY_VERSION",
                "PRIMARY_TABLE");

        Column second = template(
                "SECONDARY_VERSION",
                "SECONDARY_TABLE");

        Column[] result = fixture.info.getColumns(
                fixture.version,
                new Column[]{first, second},
                true);

        assertEquals(2, result.length);

        assertSame(fixture.primary, result[0].getTable());
        assertSame(fixture.secondary, result[1].getTable());

        verify(fixture.defaults).populateColumns(
                eq(fixture.version),
                same(fixture.primary),
                any(Column[].class));

        verify(fixture.defaults).populateColumns(
                eq(fixture.version),
                same(fixture.secondary),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumnsReturnsEmptyArrayForNoTemplates() {
        Fixture fixture = new Fixture();

        Column[] result = fixture.info.getMultiTableColumns(
                fixture.version,
                new Column[0],
                true);

        assertNotNull(result);
        assertEquals(0, result.length);

        verify(fixture.defaults, never()).populateColumns(
                any(Version.class),
                any(Table.class),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumnsMapsPrimaryAndSecondaryColumns() {
        Fixture fixture = new Fixture();

        Column first = template(
                "PRIMARY_VERSION",
                "PRIMARY_TABLE");

        Column second = template(
                "SECONDARY_VERSION",
                "SECONDARY_TABLE");

        Column[] result = fixture.info.getMultiTableColumns(
                fixture.version,
                new Column[]{first, second},
                true);

        assertEquals(2, result.length);

        assertSame(fixture.primary, result[0].getTable());
        assertSame(fixture.secondary, result[1].getTable());

        assertEquals(
                DBIdentifier.newColumn("PRIMARY_VERSION"),
                result[0].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("SECONDARY_VERSION"),
                result[1].getIdentifier());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumnsMapsUnqualifiedColumnToPrimaryTable() {
        Fixture fixture = new Fixture();

        Column first = template("PRIMARY_VERSION", null);
        Column second = template(
                "SECONDARY_VERSION",
                "SECONDARY_TABLE");

        Column[] result = fixture.info.getMultiTableColumns(
                fixture.version,
                new Column[]{first, second},
                true);

        assertEquals(2, result.length);
        assertSame(fixture.primary, result[0].getTable());
        assertSame(fixture.secondary, result[1].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumnsGroupsColumnsByTableInFirstEncounterOrder() {
        Fixture fixture = new Fixture();

        Column secondaryFirst = template(
                "SECONDARY_A",
                "SECONDARY_TABLE");

        Column primary = template(
                "PRIMARY_A",
                "PRIMARY_TABLE");

        Column secondarySecond = template(
                "SECONDARY_B",
                "SECONDARY_TABLE");

        Column[] result = fixture.info.getMultiTableColumns(
                fixture.version,
                new Column[]{
                        secondaryFirst,
                        primary,
                        secondarySecond
                },
                true);

        assertEquals(3, result.length);

        assertSame(fixture.secondary, result[0].getTable());
        assertSame(fixture.secondary, result[1].getTable());
        assertSame(fixture.primary, result[2].getTable());

        assertEquals(
                DBIdentifier.newColumn("SECONDARY_A"),
                result[0].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("SECONDARY_B"),
                result[1].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("PRIMARY_A"),
                result[2].getIdentifier());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumnsRejectsUnknownTable() {
        Fixture fixture = new Fixture();

        Column column = template(
                "VERSION",
                "UNKNOWN_TABLE");

        assertThrows(
                UserException.class,
                () -> fixture.info.getMultiTableColumns(
                        fixture.version,
                        new Column[]{column},
                        true));

        verify(fixture.defaults, never()).populateColumns(
                any(Version.class),
                any(Table.class),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getMultiTableColumns, MappingInfo.mergeColumn
    @Test
    void getMultiTableColumnsReusesExistingColumnsWithoutAdaptation() {
        Fixture fixture = new Fixture();

        Column primaryColumn = fixture.primary.addColumn(
                DBIdentifier.newColumn("PRIMARY_VERSION"));
        primaryColumn.setType(Types.INTEGER);

        Column secondaryColumn = fixture.secondary.addColumn(
                DBIdentifier.newColumn("SECONDARY_VERSION"));
        secondaryColumn.setType(Types.INTEGER);

        Column[] templates = {
                template("PRIMARY_VERSION", "PRIMARY_TABLE"),
                template("SECONDARY_VERSION", "SECONDARY_TABLE")
        };

        Column[] result = fixture.info.getMultiTableColumns(
                fixture.version,
                templates,
                false);

        assertEquals(2, result.length);
        assertSame(primaryColumn, result[0]);
        assertSame(secondaryColumn, result[1]);
    }

    // Source: VersionMappingInfo.getMultiTableColumns, MappingInfo.createColumns
    @Test
    void getMultiTableColumnsUsesTableSpecificRawColumns() {
        Fixture fixture = new Fixture();

        Column primaryRaw = rawColumn(
                "CUSTOM_PRIMARY",
                fixture.primary);

        Column secondaryRaw = rawColumn(
                "CUSTOM_SECONDARY",
                fixture.secondary);

        fixture.info.setColumns(List.of(
                primaryRaw,
                secondaryRaw));

        Column[] templates = {
                template("DEFAULT_PRIMARY", "PRIMARY_TABLE"),
                template("DEFAULT_SECONDARY", "SECONDARY_TABLE")
        };

        Column[] result = fixture.info.getMultiTableColumns(
                fixture.version,
                templates,
                true);

        assertEquals(2, result.length);

        assertEquals(
                DBIdentifier.newColumn("CUSTOM_PRIMARY"),
                result[0].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("CUSTOM_SECONDARY"),
                result[1].getIdentifier());

        assertSame(fixture.primary, result[0].getTable());
        assertSame(fixture.secondary, result[1].getTable());
    }

    // Source: VersionMappingInfo.syncWith, MappingInfo.clear
    @Test
    void syncWithClearsPreviousMappingInformation() {
        Fixture fixture = new Fixture();

        fixture.info.setStrategy("old-strategy");
        fixture.info.setColumns(List.of(new Column()));
        fixture.info.setIndex(new Index());
        fixture.info.setColumnIO(new ColumnIO());

        fixture.info.syncWith(fixture.version);

        assertNull(fixture.info.getStrategy());
        assertTrue(fixture.info.getColumns().isEmpty());
        assertNull(fixture.info.getIndex());
        assertNull(fixture.info.getColumnIO());
    }

    // Source: VersionMappingInfo.syncWith, MappingInfo.clear
    @Test
    void syncWithPreservesCapabilityFlags() {
        Fixture fixture = new Fixture();

        fixture.info.setCanIndex(false);
        fixture.info.setCanUnique(false);
        fixture.info.setCanForeignKey(false);

        fixture.info.syncWith(fixture.version);

        assertFalse(fixture.info.canIndex());
        assertFalse(fixture.info.canUnique());
        assertFalse(fixture.info.canForeignKey());
    }

    // Source: VersionMappingInfo.syncWith, MappingInfo.syncColumns
    @Test
    void syncWithCopiesVersionColumnInformation() {
        Fixture fixture = new Fixture();

        Column mapped = fixture.primary.addColumn(
                DBIdentifier.newColumn("VERSION"));
        mapped.setType(Types.INTEGER);

        when(fixture.version.getColumns()).thenReturn(new Column[]{mapped});

        fixture.info.syncWith(fixture.version);

        assertEquals(1, fixture.info.getColumns().size());

        Column raw = fixture.info.getColumns().get(0);

        assertNotSame(mapped, raw);
        assertEquals(mapped.getIdentifier(), raw.getIdentifier());
    }

    // Source: VersionMappingInfo.syncWith, MappingInfo.syncColumns
    @Test
    void syncWithCopiesColumnIoRestrictions() {
        Fixture fixture = new Fixture();

        Column mapped = fixture.primary.addColumn(
                DBIdentifier.newColumn("VERSION"));
        mapped.setType(Types.INTEGER);

        ColumnIO io = new ColumnIO();
        io.setInsertable(0, false);
        io.setUpdatable(0, false);

        when(fixture.version.getColumns()).thenReturn(
                new Column[]{mapped});
        when(fixture.version.getColumnIO()).thenReturn(io);

        fixture.info.syncWith(fixture.version);

        assertSame(io, fixture.info.getColumnIO());
        assertEquals(1, fixture.info.getColumns().size());

        Column raw = fixture.info.getColumns().get(0);

        assertTrue(raw.getFlag(Column.FLAG_UNINSERTABLE));
        assertTrue(raw.getFlag(Column.FLAG_UNUPDATABLE));
    }

    // Source: VersionMappingInfo.syncWith, MappingInfo.syncIndex
    @Test
    void syncWithCopiesVersionIndexInformation() {
        Fixture fixture = new Fixture();

        Index index = new Index();
        index.setIdentifier(DBIdentifier.newIndex("VERSION_IDX"));
        index.setUnique(true);

        when(fixture.version.getIndex()).thenReturn(index);

        fixture.info.syncWith(fixture.version);

        Index copied = fixture.info.getIndex();

        assertNotNull(copied);
        assertNotSame(index, copied);
        assertEquals(index.getIdentifier(), copied.getIdentifier());
        assertTrue(copied.isUnique());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWithDoesNotStoreStrategyWhenVersionStrategyIsNull() {
        Fixture fixture = new Fixture();

        when(fixture.version.getStrategy()).thenReturn(null);

        fixture.info.syncWith(fixture.version);

        assertNull(fixture.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWithDoesNotStoreSuperclassVersionStrategy() {
        Fixture fixture = new Fixture();

        VersionStrategy strategy = mock(SuperclassVersionStrategy.class);

        when(fixture.version.getStrategy()).thenReturn(strategy);

        fixture.info.syncWith(fixture.version);

        assertNull(fixture.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWithStoresNonNoneStrategyForUnmappedClass() {
        Fixture fixture = new Fixture();

        VersionStrategy strategy = mock(VersionStrategy.class);

        when(strategy.getAlias()).thenReturn("version-number");
        when(fixture.version.getStrategy()).thenReturn(strategy);
        when(fixture.mapping.isMapped()).thenReturn(false);

        fixture.info.syncWith(fixture.version);

        assertEquals(
                "version-number",
                fixture.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWithDoesNotStoreNoneStrategyForUnmappedClass() {
        Fixture fixture = new Fixture();

        VersionStrategy strategy = NoneVersionStrategy.getInstance();

        when(fixture.version.getStrategy()).thenReturn(strategy);
        when(fixture.mapping.isMapped()).thenReturn(false);

        fixture.info.syncWith(fixture.version);

        assertNull(fixture.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWithStoresStrategyForMappedBaseClass() {
        Fixture fixture = new Fixture();

        VersionStrategy strategy = mock(VersionStrategy.class);

        when(strategy.getAlias()).thenReturn("version-number");
        when(fixture.version.getStrategy()).thenReturn(strategy);

        when(fixture.mapping.isMapped()).thenReturn(true);
        when(fixture.mapping.getJoinablePCSuperclassMapping())
                .thenReturn(null);

        fixture.info.syncWith(fixture.version);

        assertEquals(
                "version-number",
                fixture.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWithDoesNotStoreStrategyForMappedSubclassWithSuperclass() {
        Fixture fixture = new Fixture();

        VersionStrategy strategy = mock(VersionStrategy.class);
        ClassMapping superclass = mock(ClassMapping.class);

        when(strategy.getAlias()).thenReturn("version-number");
        when(fixture.version.getStrategy()).thenReturn(strategy);

        when(fixture.mapping.isMapped()).thenReturn(true);
        when(fixture.mapping.getJoinablePCSuperclassMapping())
                .thenReturn(superclass);

        fixture.info.syncWith(fixture.version);

        assertNull(fixture.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWithReplacesPreviousStrategyWithCurrentStrategy() {
        Fixture fixture = new Fixture();

        VersionStrategy strategy = mock(VersionStrategy.class);

        fixture.info.setStrategy("old-strategy");

        when(strategy.getAlias()).thenReturn("new-strategy");
        when(fixture.version.getStrategy()).thenReturn(strategy);
        when(fixture.mapping.isMapped()).thenReturn(false);

        fixture.info.syncWith(fixture.version);

        assertEquals(
                "new-strategy",
                fixture.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith, MappingInfo.syncIndex
    @Test
    void syncWithClearsPreviousIndexWhenVersionHasNoIndex() {
        Fixture fixture = new Fixture();

        Index oldIndex = new Index();
        oldIndex.setIdentifier(DBIdentifier.newIndex("OLD_INDEX"));

        fixture.info.setIndex(oldIndex);

        when(fixture.version.getIndex()).thenReturn(null);

        fixture.info.syncWith(fixture.version);

        assertNull(fixture.info.getIndex());
    }

    private static Version versionColumns(Fixture fixture) {
        return fixture.version;
    }
}