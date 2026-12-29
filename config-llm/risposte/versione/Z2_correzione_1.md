package org.apache.openjpa.jdbc.meta;

import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.ColumnIO;
import org.apache.openjpa.jdbc.schema.Index;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.jdbc.sql.DBDictionary;
import org.junit.jupiter.api.Test;

import java.sql.Types;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VersionMappingInfoLlmZ2Test {

    private static Table table(String name) {
        Table table = new Table();
        table.setIdentifier(DBIdentifier.newTable(name));
        return table;
    }

    private static Column column(String name, Table table) {
        Column column = new Column();
        column.setIdentifier(DBIdentifier.newColumn(name));

        if (table != null) {
            column.setTableIdentifier(table.getIdentifier());
        }

        return column;
    }

    private static Column template(String name) {
        Column column = column(name, null);
        column.setType(Types.INTEGER);
        return column;
    }

    /*
     * Set up the metadata dependencies required by VersionMappingInfo
     * and its superclass MappingInfo.
     *
     * No database connection or EntityManagerFactory is involved.
     */
    private static void configureVersion(
            Version version,
            ClassMapping mapping) {

        MappingRepository repository = mock(MappingRepository.class);
        MappingDefaults defaults = mock(MappingDefaults.class);
        DBDictionary dictionary = new DBDictionary();

        when(version.getClassMapping()).thenReturn(mapping);

        when(version.getMappingRepository()).thenReturn(repository);
        when(version.getRepository()).thenReturn(repository);

        when(mapping.getMappingRepository()).thenReturn(repository);
        when(mapping.getRepository()).thenReturn(repository);

        when(repository.getMappingDefaults()).thenReturn(defaults);
        when(repository.getDBDictionary()).thenReturn(dictionary);

        when(defaults.defaultMissingInfo()).thenReturn(true);
    }

    private static Version versionWithTable(Table table) {
        Version version = mock(Version.class);
        ClassMapping mapping = mock(ClassMapping.class);

        configureVersion(version, mapping);

        when(mapping.getTable()).thenReturn(table);
        when(version.getColumns()).thenReturn(new Column[0]);

        return version;
    }

    /*
     * Configure the secondary-table metadata needed by
     * getMultiTableColumns.
     */
    private static void configureSecondaryTable(
            ClassMapping mapping,
            ClassMappingInfo classInfo,
            Table secondary) {

        when(mapping.getMappingInfo()).thenReturn(classInfo);

        when(classInfo.getSecondaryTableIdentifiers()).thenReturn(
                new DBIdentifier[]{secondary.getIdentifier()}
        );

        when(classInfo.getTable(
                eq(mapping),
                eq(secondary.getIdentifier()),
                anyBoolean()
        )).thenReturn(secondary);
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesReturnsFalseForEmptyArray() {
        VersionMappingInfo info = new VersionMappingInfo();

        assertFalse(info.spansMultipleTables(new Column[0]));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesReturnsFalseForSingleColumn() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");
        Column first = column("VERSN", primary);

        assertFalse(info.spansMultipleTables(new Column[]{first}));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesReturnsFalseForColumnsInSameTable() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");

        Column first = column("V01", primary);
        Column second = column("V02", primary);

        assertFalse(info.spansMultipleTables(
                new Column[]{first, second}
        ));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesReturnsTrueForDifferentTables() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");
        Table secondary = table("SECONDARY_1");

        Column first = column("V01", primary);
        Column second = column("V11", secondary);

        assertTrue(info.spansMultipleTables(
                new Column[]{first, second}
        ));
    }

    // Source: OpenJPA manual, Surrogate Version Mapping.
    @Test
    void spansMultipleTablesSupportsPrimaryAndMultipleSecondaryTables() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");
        Table secondary1 = table("SECONDARY_1");
        Table secondary2 = table("SECONDARY_2");

        Column v01 = column("V01", primary);
        Column v11 = column("V11", secondary1);
        Column v12 = column("V12", secondary1);
        Column v21 = column("V21", secondary2);

        assertTrue(info.spansMultipleTables(
                new Column[]{v01, v11, v12, v21}
        ));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesDoesNotDependOnColumnNames() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");
        Table secondary = table("SECONDARY");

        Column first = column("VERSN", primary);
        Column second = column("VERSN", secondary);

        assertTrue(info.spansMultipleTables(
                new Column[]{first, second}
        ));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTablesDoesNotDependOnColumnOrder() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");
        Table secondary = table("SECONDARY");

        Column first = column("V01", primary);
        Column second = column("V11", secondary);
        Column third = column("V02", primary);

        assertTrue(info.spansMultipleTables(
                new Column[]{first, second, third}
        ));

        assertTrue(info.spansMultipleTables(
                new Column[]{third, second, first}
        ));
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean); MappingInfo.createColumns.
    @Test
    void getColumnsReturnsExistingVersionColumnWithoutAdaptation() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");
        Column existing = primary.addColumn(
                DBIdentifier.newColumn("VERSN")
        );
        existing.setType(Types.INTEGER);

        Version version = versionWithTable(primary);

        Column[] templates = {template("VERSN")};

        Column[] result = info.getColumns(version, templates, false);

        assertNotNull(result);
        assertEquals(1, result.length);
        assertSame(existing, result[0]);
        assertSame(primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean); MappingInfo.createColumns.
    @Test
    void getColumnsPreservesOrderOfExistingVersionColumns() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");

        Column first = primary.addColumn(
                DBIdentifier.newColumn("V01")
        );
        Column second = primary.addColumn(
                DBIdentifier.newColumn("V02")
        );

        first.setType(Types.INTEGER);
        second.setType(Types.INTEGER);

        Version version = versionWithTable(primary);

        Column[] templates = {
                template("V02"),
                template("V01")
        };

        Column[] result = info.getColumns(version, templates, false);

        assertNotNull(result);
        assertEquals(2, result.length);
        assertSame(second, result[0]);
        assertSame(first, result[1]);
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean); MappingInfo.createColumns.
    @Test
    void getColumnsUsesExplicitRawColumnName() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");

        Column existing = primary.addColumn(
                DBIdentifier.newColumn("OPTLOCK")
        );
        existing.setType(Types.INTEGER);

        Column raw = column("OPTLOCK", null);
        info.setColumns(Collections.singletonList(raw));

        Version version = versionWithTable(primary);

        Column[] result = info.getColumns(
                version,
                new Column[]{template("VERSN")},
                false
        );

        assertNotNull(result);
        assertEquals(1, result.length);
        assertSame(existing, result[0]);
        assertEquals(
                DBIdentifier.newColumn("OPTLOCK"),
                result[0].getIdentifier()
        );
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean); MappingInfo.createColumns.
    @Test
    void getColumnsDoesNotCreateMissingColumnWhenAdaptIsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");
        Version version = versionWithTable(primary);

        Column[] templates = {template("VERSN")};

        assertThrows(RuntimeException.class,
                () -> info.getColumns(version, templates, false));

        assertEquals(0, primary.getColumns().length);
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean); OpenJPA manual, Surrogate Version Mapping.
    @Test
    void getMultiTableColumnsReturnsColumnsFromPrimaryAndSecondaryTables() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");
        Table secondary = table("SECONDARY_1");

        Column primaryColumn = primary.addColumn(
                DBIdentifier.newColumn("V01")
        );
        Column secondaryColumn = secondary.addColumn(
                DBIdentifier.newColumn("V11")
        );

        primaryColumn.setType(Types.INTEGER);
        secondaryColumn.setType(Types.INTEGER);

        ClassMapping mapping = mock(ClassMapping.class);
        ClassMappingInfo classInfo = mock(ClassMappingInfo.class);
        Version version = mock(Version.class);

        configureVersion(version, mapping);
        configureSecondaryTable(mapping, classInfo, secondary);

        when(mapping.getTable()).thenReturn(primary);
        when(version.getColumns()).thenReturn(
                new Column[]{primaryColumn, secondaryColumn}
        );

        Column rawPrimary = column("V01", primary);
        Column rawSecondary = column("V11", secondary);

        info.setColumns(Arrays.asList(rawPrimary, rawSecondary));

        Column[] templates = {
                template("V01"),
                template("V11")
        };

        Column[] result = info.getMultiTableColumns(
                version, templates, false
        );

        assertNotNull(result);
        assertEquals(2, result.length);

        assertEquals(
                DBIdentifier.newColumn("V01"),
                result[0].getIdentifier()
        );
        assertEquals(
                DBIdentifier.newColumn("V11"),
                result[1].getIdentifier()
        );

        assertSame(primary, result[0].getTable());
        assertSame(secondary, result[1].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean); OpenJPA manual, Surrogate Version Mapping.
    @Test
    void getMultiTableColumnsSupportsTwoColumnsInOneSecondaryTable() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");
        Table secondary = table("SECONDARY_1");

        Column v11 = secondary.addColumn(
                DBIdentifier.newColumn("V11")
        );
        Column v12 = secondary.addColumn(
                DBIdentifier.newColumn("V12")
        );

        v11.setType(Types.INTEGER);
        v12.setType(Types.INTEGER);

        ClassMapping mapping = mock(ClassMapping.class);
        ClassMappingInfo classInfo = mock(ClassMappingInfo.class);
        Version version = mock(Version.class);

        configureVersion(version, mapping);
        configureSecondaryTable(mapping, classInfo, secondary);

        when(mapping.getTable()).thenReturn(primary);
        when(version.getColumns()).thenReturn(
                new Column[]{v11, v12}
        );

        info.setColumns(Arrays.asList(
                column("V11", secondary),
                column("V12", secondary)
        ));

        Column[] result = info.getMultiTableColumns(
                version,
                new Column[]{
                        template("V11"),
                        template("V12")
                },
                false
        );

        assertNotNull(result);
        assertEquals(2, result.length);
        assertSame(secondary, result[0].getTable());
        assertSame(secondary, result[1].getTable());

        assertFalse(info.spansMultipleTables(result));
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean); MappingInfo.createColumns.
    @Test
    void getMultiTableColumnsDoesNotCreateMissingColumnsWithoutAdaptation() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");

        Version version = versionWithTable(primary);

        info.setColumns(Collections.singletonList(
                column("MISSING_VERSION", primary)
        ));

        assertThrows(RuntimeException.class,
                () -> info.getMultiTableColumns(
                        version,
                        new Column[]{template("MISSING_VERSION")},
                        false
                ));

        assertEquals(0, primary.getColumns().length);
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.syncColumns.
    @Test
    void syncWithCopiesMappedVersionColumnsIntoRawMappingInfo() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");

        Column mapped = primary.addColumn(
                DBIdentifier.newColumn("OPTLOCK")
        );
        mapped.setType(Types.INTEGER);

        Version version = versionWithTable(primary);

        when(version.getColumns()).thenReturn(
                new Column[]{mapped}
        );

        info.syncWith(version);

        assertNotNull(info.getColumns());
        assertEquals(1, info.getColumns().size());

        Column raw = info.getColumns().get(0);

        assertNotNull(raw);
        assertEquals(
                DBIdentifier.newColumn("OPTLOCK"),
                raw.getIdentifier()
        );
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.syncColumns.
    @Test
    void syncWithPreservesMultipleVersionColumnNames() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");

        Column first = primary.addColumn(
                DBIdentifier.newColumn("V01")
        );
        Column second = primary.addColumn(
                DBIdentifier.newColumn("V02")
        );

        first.setType(Types.INTEGER);
        second.setType(Types.INTEGER);

        Version version = versionWithTable(primary);

        when(version.getColumns()).thenReturn(
                new Column[]{first, second}
        );

        info.syncWith(version);

        assertEquals(2, info.getColumns().size());

        assertEquals(
                DBIdentifier.newColumn("V01"),
                info.getColumns().get(0).getIdentifier()
        );
        assertEquals(
                DBIdentifier.newColumn("V02"),
                info.getColumns().get(1).getIdentifier()
        );
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.syncColumns.
    @Test
    void syncWithReplacesStaleRawColumnInformation() {
        VersionMappingInfo info = new VersionMappingInfo();

        Column stale = column("OLD_VERSION", null);
        info.setColumns(Collections.singletonList(stale));

        Table primary = table("PRIMARY");

        Column current = primary.addColumn(
                DBIdentifier.newColumn("CURRENT_VERSION")
        );
        current.setType(Types.INTEGER);

        Version version = versionWithTable(primary);

        when(version.getColumns()).thenReturn(
                new Column[]{current}
        );

        info.syncWith(version);

        assertEquals(1, info.getColumns().size());

        assertEquals(
                DBIdentifier.newColumn("CURRENT_VERSION"),
                info.getColumns().get(0).getIdentifier()
        );
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.syncIndex.
    @Test
    void syncWithCopiesMappedVersionIndexInformation() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");

        Column mapped = primary.addColumn(
                DBIdentifier.newColumn("VERSN")
        );
        mapped.setType(Types.INTEGER);

        Index index = primary.addIndex(
                DBIdentifier.newIndex("IDX_VERSION")
        );
        index.addColumn(mapped);

        Version version = versionWithTable(primary);

        when(version.getColumns()).thenReturn(
                new Column[]{mapped}
        );
        when(version.getIndex()).thenReturn(index);

        info.syncWith(version);

        assertNotNull(info.getIndex());

        assertEquals(
                DBIdentifier.newIndex("IDX_VERSION"),
                info.getIndex().getIdentifier()
        );
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.syncIndex.
    @Test
    void syncWithClearsStaleIndexWhenVersionHasNoIndex() {
        VersionMappingInfo info = new VersionMappingInfo();

        Index stale = new Index();
        stale.setIdentifier(DBIdentifier.newIndex("OLD_INDEX"));
        info.setIndex(stale);

        Table primary = table("PRIMARY");

        Column mapped = primary.addColumn(
                DBIdentifier.newColumn("VERSN")
        );
        mapped.setType(Types.INTEGER);

        Version version = versionWithTable(primary);

        when(version.getColumns()).thenReturn(
                new Column[]{mapped}
        );
        when(version.getIndex()).thenReturn(null);

        info.syncWith(version);

        assertNull(info.getIndex());
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.getColumnIO.
    @Test
    void syncWithPreservesVersionColumnInsertAndUpdateRestrictions() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");

        Column mapped = primary.addColumn(
                DBIdentifier.newColumn("VERSN")
        );
        mapped.setType(Types.INTEGER);

        ColumnIO io = new ColumnIO();
        io.setInsertable(0, false);
        io.setUpdatable(0, false);

        Version version = versionWithTable(primary);

        when(version.getColumns()).thenReturn(
                new Column[]{mapped}
        );
        when(version.getColumnIO()).thenReturn(io);

        info.syncWith(version);

        ColumnIO synchronizedIO = info.getColumnIO();

        assertNotNull(synchronizedIO);
        assertFalse(synchronizedIO.isInsertable(0, false));
        assertFalse(synchronizedIO.isUpdatable(0, false));
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.syncColumns.
    @Test
    void syncWithPreservesColumnNullabilityInformation() {
        VersionMappingInfo info = new VersionMappingInfo();

        Table primary = table("PRIMARY");

        Column mapped = primary.addColumn(
                DBIdentifier.newColumn("VERSN")
        );
        mapped.setType(Types.INTEGER);
        mapped.setNotNull(true);

        Version version = versionWithTable(primary);

        when(version.getColumns()).thenReturn(
                new Column[]{mapped}
        );

        info.syncWith(version);

        assertEquals(1, info.getColumns().size());
        assertTrue(info.getColumns().get(0).isNotNull());
    }
}