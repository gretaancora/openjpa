The tests below are based exclusively on the three attached files:

code.txt: implementations of VersionMappingInfo and MappingInfo.
api.txt: available OpenJPA classes, constructors, and methods.
spec.txt: Jakarta Persistence 3.2 and OpenJPA mapping requirements.

The test suite uses Java 17, JUnit Jupiter, and Mockito 5, without reflection, database connections, or an EntityManagerFactory.

Step 1. Method behavior, inputs, and dependencies

1. getColumns(Version version, Column[] templates, boolean adapt)

This method resolves version-column templates into schema columns.

Its behavior is:

Check whether the templates reference multiple tables.
If so, delegate to getMultiTableColumns.
Otherwise, determine the appropriate table.
Ask MappingDefaults.populateColumns to populate the templates.
Call MappingInfo.createColumns to resolve or create the columns.

Its dependencies include the owning Version, its ClassMapping, the mapping repository, mapping defaults, the schema, existing columns, and raw mapping information.

The adapt argument determines whether schema modifications are permitted.

2. getMultiTableColumns(Version vers, Column[] templates, boolean adapt)

This method handles version columns distributed across multiple tables.

It:

Retrieves the primary table and declared secondary tables.
Assigns each template to its corresponding table.
Rejects explicitly named tables that are neither the primary table nor declared secondary tables.
Groups columns by table.
Populates and resolves each group.
Returns the resolved columns.

An absent table identifier selects the primary table.

The method depends on secondary-table declarations, schema tables, mapping defaults, and raw column information.

3. syncWith(Version version)

This method synchronizes raw mapping information with the current version mapping.

It:

Clears existing mapping information while preserving capability flags.
Copies column I/O information.
Synchronizes version columns.
Synchronizes index information.
Determines whether the version strategy should be recorded explicitly.

Strategy handling depends on whether the class is mapped, whether it has a joinable mapped superclass, and whether the strategy is null, SuperclassVersionStrategy, or another strategy.

4. spansMultipleTables(Column[] cols)

This package-private method determines whether an array of columns references more than one distinct table identifier.

It returns false for null arrays, arrays containing zero or one column, and arrays whose columns all reference the same table identifier.

It returns true when at least two distinct table identifiers occur.

It depends only on the supplied columns, not on the repository or database schema.

Step 2. Required objects and construction

The tests use the following objects:

Object	Construction
VersionMappingInfo	Default constructor
Column	new Column()
DBIdentifier	DBIdentifier.newColumn() and DBIdentifier.newTable()
Schema	new Schema()
Table	Schema.addTable(DBIdentifier)
Version	Mockito mock
ClassMapping	Mockito mock
MappingRepository	Mockito mock
MappingDefaults	Mockito mock
DBDictionary	new DBDictionary()
ColumnIO	Mockito mock
Index	new Index()
VersionStrategy	Mockito mock

Mockito isolates metadata dependencies without starting OpenJPA persistence infrastructure.

Actual Column, Table, Schema, and VersionMappingInfo objects are used to exercise the mapping logic.

A static nested sample class is unnecessary because these methods operate on mapping metadata rather than entity instances.

Step 3. Test cases and input states

The suite covers the following cases.

Method	Input and state	Scenario
getColumns	One template, primary table, adapt=true	Create version column
getColumns	Existing column, adapt=false	Reuse existing column
getColumns	Missing column, adapt=false	Reject missing schema column
getColumns	Explicit secondary-table identifier	Resolve secondary table
getColumns	Templates referencing two tables	Delegate to multi-table resolution
getMultiTableColumns	Primary and secondary templates	Resolve both tables
getMultiTableColumns	Multiple columns in one secondary table	Group columns correctly
getMultiTableColumns	Undeclared table identifier	Reject invalid table
syncWith	Existing raw mapping state	Clear and synchronize
syncWith	Version columns and column I/O	Synchronize column metadata
syncWith	Version index	Synchronize index metadata
syncWith	Null strategy	Do not record strategy
syncWith	Superclass version strategy	Do not record strategy
syncWith	Unmapped class, non-none strategy	Record strategy
syncWith	Unmapped class, none strategy	Omit strategy
syncWith	Mapped root class	Record strategy
syncWith	Mapped subclass with joinable superclass	Omit strategy
spansMultipleTables	Null array	Return false
spansMultipleTables	Empty array	Return false
spansMultipleTables	One column	Return false
spansMultipleTables	Two columns, same table	Return false
spansMultipleTables	Two columns, different tables	Return true
spansMultipleTables	Multiple columns, repeated identifiers	Detect distinct tables
Step 4. Expected results and their sources

The expected results follow directly from the implementations:

Column creation: MappingInfo.createColumns and mergeColumn determine whether columns are created, reused, or rejected.
Table selection: VersionMappingInfo.getSingleTable selects the primary table when no table is specified.
Multiple tables: VersionMappingInfo.getMultiTableColumns groups templates and validates secondary-table declarations.
Synchronization: VersionMappingInfo.syncWith, MappingInfo.syncColumns, and MappingInfo.syncIndex determine the resulting raw metadata.
Strategy synchronization: The conditional logic in VersionMappingInfo.syncWith determines whether the strategy alias is retained.
Table-span detection: VersionMappingInfo.spansMultipleTables compares distinct table identifiers.

The OpenJPA manual's Surrogate Version Mapping section explicitly supports version columns distributed across primary and secondary tables.

Jakarta Persistence 3.2, chapter 11, Version Annotation, recommends mapping the version field to the primary table. Mapping it elsewhere is nonportable, but OpenJPA's documented surrogate-version extension supports additional arrangements.

Step 5. Complete test class

The following is one Java source file, named VersionMappingInfoC1LlmCoTTest.java.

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
import org.apache.openjpa.util.MetaDataException;
import org.apache.openjpa.util.UserException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Types;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class VersionMappingInfoC1LlmCoTTest {

    private VersionMappingInfo info;
    private Version version;
    private ClassMapping mapping;
    private MappingRepository repository;
    private MappingDefaults defaults;

    private Schema schema;
    private Table primaryTable;
    private Table secondaryTable;

    @BeforeEach
    void setUp() {
        info = new VersionMappingInfo();

        version = mock(Version.class);
        mapping = mock(ClassMapping.class);
        repository = mock(MappingRepository.class);
        defaults = mock(MappingDefaults.class);

        schema = new Schema();

        primaryTable = schema.addTable(
                DBIdentifier.newTable("PRIMARY_TABLE"));

        secondaryTable = schema.addTable(
                DBIdentifier.newTable("SECONDARY_TABLE"));

        when(version.getClassMapping()).thenReturn(mapping);
        when(version.getMappingRepository()).thenReturn(repository);
        when(version.getRepository()).thenReturn(repository);

        when(mapping.getTable()).thenReturn(primaryTable);

        when(repository.getMappingDefaults()).thenReturn(defaults);
        when(repository.getDBDictionary()).thenReturn(new DBDictionary());

        when(defaults.defaultMissingInfo()).thenReturn(true);
    }

    private Column template(String name) {
        Column column = new Column();

        column.setIdentifier(DBIdentifier.newColumn(name));
        column.setType(Types.INTEGER);

        return column;
    }

    private Column template(String name, String tableName) {
        Column column = template(name);

        column.setTableIdentifier(
                DBIdentifier.newTable(tableName));

        return column;
    }

    private Column existingColumn(Table table, String name) {
        Column column = table.addColumn(
                DBIdentifier.newColumn(name));

        column.setType(Types.INTEGER);

        return column;
    }

    private void declareSecondaryTable() {
        ClassMappingInfo classInfo = new ClassMappingInfo();

        classInfo.addSecondaryTable(
                DBIdentifier.newTable("SECONDARY_TABLE"));

        when(mapping.getMappingInfo()).thenReturn(classInfo);
    }

    // Source: VersionMappingInfo.getColumns; MappingInfo.createColumns.
    @Test
    void getColumnsCreatesColumnInPrimaryTableWhenAdapting() {
        Column[] templates = {
                template("VERSION_NUMBER")
        };

        Column[] result = info.getColumns(
                version, templates, true);

        assertEquals(1, result.length);
        assertSame(primaryTable, result[0].getTable());

        assertEquals(
                DBIdentifier.newColumn("VERSION_NUMBER"),
                result[0].getIdentifier());

        assertSame(
                result[0],
                primaryTable.getColumn(
                        DBIdentifier.newColumn("VERSION_NUMBER")));

        verify(defaults).populateColumns(
                eq(version),
                same(primaryTable),
                same(templates));
    }

    // Source: MappingInfo.createColumns; MappingInfo.mergeColumn.
    @Test
    void getColumnsReusesExistingColumnWithoutAdaptation() {
        Column existing = existingColumn(
                primaryTable, "VERSION_NUMBER");

        Column[] result = info.getColumns(
                version,
                new Column[]{template("VERSION_NUMBER")},
                false);

        assertEquals(1, result.length);
        assertSame(existing, result[0]);

        assertEquals(
                1,
                primaryTable.getColumns().length);
    }

    // Source: MappingInfo.mergeColumn.
    @Test
    void getColumnsRejectsMissingColumnWithoutAdaptation() {
        assertThrows(
                MetaDataException.class,
                () -> info.getColumns(
                        version,
                        new Column[]{template("MISSING_VERSION")},
                        false));

        assertNull(
                primaryTable.getColumn(
                        DBIdentifier.newColumn("MISSING_VERSION")));
    }

    // Source: VersionMappingInfo.getSingleTable; VersionMappingInfo.getColumns.
    @Test
    void getColumnsUsesExplicitSecondaryTable() {
        Column[] templates = {
                template("VERSION_SECONDARY", "SECONDARY_TABLE")
        };

        Column[] result = info.getColumns(
                version, templates, true);

        assertEquals(1, result.length);
        assertSame(secondaryTable, result[0].getTable());

        verify(defaults).populateColumns(
                eq(version),
                same(secondaryTable),
                same(templates));
    }

    // Source: VersionMappingInfo.getColumns; OpenJPA manual, Surrogate Version Mapping.
    @Test
    void getColumnsDelegatesWhenTemplatesSpanMultipleTables() {
        declareSecondaryTable();

        Column[] templates = {
                template("VERSION_PRIMARY", "PRIMARY_TABLE"),
                template("VERSION_SECONDARY", "SECONDARY_TABLE")
        };

        Column[] result = info.getColumns(
                version, templates, true);

        assertEquals(2, result.length);

        assertSame(primaryTable, result[0].getTable());
        assertSame(secondaryTable, result[1].getTable());

        verify(defaults).populateColumns(
                eq(version),
                same(primaryTable),
                any(Column[].class));

        verify(defaults).populateColumns(
                eq(version),
                same(secondaryTable),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getMultiTableColumns; OpenJPA manual, Surrogate Version Mapping.
    @Test
    void getMultiTableColumnsResolvesPrimaryAndSecondaryTables() {
        declareSecondaryTable();

        Column[] templates = {
                template("VERSION_A"),
                template("VERSION_B", "SECONDARY_TABLE")
        };

        Column[] result = info.getMultiTableColumns(
                version, templates, true);

        assertEquals(2, result.length);

        assertSame(primaryTable, result[0].getTable());
        assertSame(secondaryTable, result[1].getTable());

        assertEquals(
                DBIdentifier.newColumn("VERSION_A"),
                result[0].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("VERSION_B"),
                result[1].getIdentifier());
    }

    // Source: VersionMappingInfo.getMultiTableColumns.
    @Test
    void getMultiTableColumnsGroupsColumnsByTable() {
        declareSecondaryTable();

        Column[] templates = {
                template("VERSION_A", "SECONDARY_TABLE"),
                template("VERSION_B", "PRIMARY_TABLE"),
                template("VERSION_C", "SECONDARY_TABLE")
        };

        Column[] result = info.getMultiTableColumns(
                version, templates, true);

        assertEquals(3, result.length);

        assertSame(secondaryTable, result[0].getTable());
        assertSame(secondaryTable, result[1].getTable());
        assertSame(primaryTable, result[2].getTable());

        assertEquals(
                DBIdentifier.newColumn("VERSION_A"),
                result[0].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("VERSION_C"),
                result[1].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("VERSION_B"),
                result[2].getIdentifier());

        verify(defaults, times(2)).populateColumns(
                eq(version),
                any(Table.class),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getMultiTableColumns.
    @Test
    void getMultiTableColumnsRejectsUndeclaredTable() {
        declareSecondaryTable();

        Column[] templates = {
                template("VERSION_INVALID", "UNKNOWN_TABLE")
        };

        assertThrows(
                UserException.class,
                () -> info.getMultiTableColumns(
                        version, templates, true));

        verify(defaults, never()).populateColumns(
                any(Version.class),
                any(Table.class),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getMultiTableColumns.
    @Test
    void getMultiTableColumnsUsesPrimaryTableForMissingIdentifier() {
        declareSecondaryTable();

        Column[] templates = {
                template("VERSION_DEFAULT"),
                template("VERSION_SECONDARY", "SECONDARY_TABLE")
        };

        Column[] result = info.getMultiTableColumns(
                version, templates, true);

        assertEquals(2, result.length);

        assertSame(primaryTable, result[0].getTable());
        assertSame(secondaryTable, result[1].getTable());
    }

    // Source: VersionMappingInfo.syncWith; MappingInfo.clear.
    @Test
    void syncWithClearsPreviousMappingInformation() {
        info.setStrategy("OLD_STRATEGY");

        info.setColumns(Arrays.asList(
                template("OLD_VERSION")));

        info.setCanIndex(false);
        info.setCanForeignKey(false);
        info.setCanUnique(false);

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertNull(info.getStrategy());
        assertTrue(info.getColumns().isEmpty());
        assertNull(info.getIndex());

        assertFalse(info.canIndex());
        assertFalse(info.canForeignKey());
        assertFalse(info.canUnique());
    }

    // Source: VersionMappingInfo.syncWith; MappingInfo.syncColumns.
    @Test
    void syncWithCopiesVersionColumnInformation() {
        Column mapped = existingColumn(
                primaryTable, "VERSION_NUMBER");

        when(version.getColumns()).thenReturn(
                new Column[]{mapped});

        info.syncWith(version);

        assertEquals(1, info.getColumns().size());

        Column raw = info.getColumns().get(0);

        assertNotSame(mapped, raw);

        assertEquals(
                mapped.getIdentifier(),
                raw.getIdentifier());
    }

    // Source: VersionMappingInfo.syncWith; MappingInfo.syncColumns; MappingInfo.setColumnFlagsFromIO.
    @Test
    void syncWithCopiesColumnIORestrictions() {
        Column mapped = existingColumn(
                primaryTable, "VERSION_NUMBER");

        ColumnIO io = mock(ColumnIO.class);

        when(io.isInsertable(0, false)).thenReturn(false);
        when(io.isUpdatable(0, false)).thenReturn(false);

        when(version.getColumns()).thenReturn(
                new Column[]{mapped});

        when(version.getColumnIO()).thenReturn(io);

        info.syncWith(version);

        assertSame(io, info.getColumnIO());

        Column raw = info.getColumns().get(0);

        assertTrue(
                raw.getFlag(Column.FLAG_UNINSERTABLE));

        assertTrue(
                raw.getFlag(Column.FLAG_UNUPDATABLE));
    }

    // Source: VersionMappingInfo.syncWith; MappingInfo.syncIndex.
    @Test
    void syncWithCopiesVersionIndex() {
        Column mapped = existingColumn(
                primaryTable, "VERSION_NUMBER");

        Index index = new Index();

        index.setIdentifier(
                DBIdentifier.newIndex("IDX_VERSION"));

        index.setUnique(true);

        when(version.getColumns()).thenReturn(
                new Column[]{mapped});

        when(version.getIndex()).thenReturn(index);

        info.syncWith(version);

        Index raw = info.getIndex();

        assertNotNull(raw);
        assertNotSame(index, raw);

        assertEquals(
                DBIdentifier.newIndex("IDX_VERSION"),
                raw.getIdentifier());

        assertTrue(raw.isUnique());
    }

    // Source: VersionMappingInfo.syncWith.
    @Test
    void syncWithDoesNotRecordNullStrategy() {
        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith.
    @Test
    void syncWithDoesNotRecordSuperclassStrategy() {
        SuperclassVersionStrategy strategy =
                mock(SuperclassVersionStrategy.class);

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(strategy);

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith.
    @Test
    void syncWithRecordsStrategyForUnmappedClass() {
        VersionStrategy strategy = mock(VersionStrategy.class);

        when(strategy.getAlias()).thenReturn("version-number");

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(strategy);

        when(mapping.isMapped()).thenReturn(false);

        info.syncWith(version);

        assertEquals(
                "version-number",
                info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith; NoneVersionStrategy.ALIAS.
    @Test
    void syncWithOmitsNoneStrategyForUnmappedClass() {
        VersionStrategy strategy = mock(VersionStrategy.class);

        when(strategy.getAlias()).thenReturn(
                NoneVersionStrategy.ALIAS);

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(strategy);

        when(mapping.isMapped()).thenReturn(false);

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith.
    @Test
    void syncWithRecordsStrategyForMappedRootClass() {
        VersionStrategy strategy = mock(VersionStrategy.class);

        when(strategy.getAlias()).thenReturn("version-number");

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(strategy);

        when(mapping.isMapped()).thenReturn(true);

        when(mapping.getJoinablePCSuperclassMapping())
                .thenReturn(null);

        info.syncWith(version);

        assertEquals(
                "version-number",
                info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith.
    @Test
    void syncWithOmitsStrategyForMappedSubclass() {
        VersionStrategy strategy = mock(VersionStrategy.class);

        ClassMapping superclass = mock(ClassMapping.class);

        when(strategy.getAlias()).thenReturn("version-number");

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(strategy);

        when(mapping.isMapped()).thenReturn(true);

        when(mapping.getJoinablePCSuperclassMapping())
                .thenReturn(superclass);

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.spansMultipleTables.
    @Test
    void spansMultipleTablesReturnsFalseForNull() {
        assertFalse(
                info.spansMultipleTables(null));
    }

    // Source: VersionMappingInfo.spansMultipleTables.
    @Test
    void spansMultipleTablesReturnsFalseForEmptyArray() {
        assertFalse(
                info.spansMultipleTables(new Column[0]));
    }

    // Source: VersionMappingInfo.spansMultipleTables.
    @Test
    void spansMultipleTablesReturnsFalseForSingleColumn() {
        Column[] columns = {
                template("VERSION_A", "PRIMARY_TABLE")
        };

        assertFalse(
                info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables.
    @Test
    void spansMultipleTablesReturnsFalseForSameTable() {
        Column[] columns = {
                template("VERSION_A", "PRIMARY_TABLE"),
                template("VERSION_B", "PRIMARY_TABLE")
        };

        assertFalse(
                info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables.
    @Test
    void spansMultipleTablesReturnsTrueForDifferentTables() {
        Column[] columns = {
                template("VERSION_A", "PRIMARY_TABLE"),
                template("VERSION_B", "SECONDARY_TABLE")
        };

        assertTrue(
                info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables.
    @Test
    void spansMultipleTablesDetectsDistinctTablesAmongRepeatedNames() {
        Column[] columns = {
                template("VERSION_A", "PRIMARY_TABLE"),
                template("VERSION_B", "PRIMARY_TABLE"),
                template("VERSION_C", "SECONDARY_TABLE"),
                template("VERSION_D", "SECONDARY_TABLE")
        };

        assertTrue(
                info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables.
    @Test
    void spansMultipleTablesReturnsFalseForUnspecifiedTables() {
        Column[] columns = {
                template("VERSION_A"),
                template("VERSION_B")
        };

        assertFalse(
                info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables.
    @Test
    void spansMultipleTablesDistinguishesSpecifiedAndUnspecifiedTables() {
        Column[] columns = {
                template("VERSION_A"),
                template("VERSION_B", "PRIMARY_TABLE")
        };

        assertTrue(
                info.spansMultipleTables(columns));
    }
}

Step 6. API and accessibility checks

The test class has been checked against the supplied source and API declarations.

Package accessibility

VersionMappingInfo.spansMultipleTables has package-private visibility.
The test class belongs to org.apache.openjpa.jdbc.meta.
Therefore, the tests can invoke it directly without reflection.

Constructors and methods

The supplied API includes the constructors and methods used for:

Creating columns, tables, schemas, indexes, and identifiers.
Accessing version metadata.
Accessing mapping repositories and defaults.
Configuring raw mapping information.
Reading and setting column flags.

The test suite does not invoke protected OpenJPA methods from an inaccessible package.

Test isolation

Each test receives fresh mapping information, schema objects, and mocks through @BeforeEach.

Dependencies

Only the permitted dependencies are used:

Java 17
JUnit Jupiter
Mockito 5
OpenJPA

Important verification limitation: This is a source-level API and logic review. The tests have not been compiled or executed against the Apache OpenJPA 4.3 binaries, so successful compilation and execution cannot be claimed.

The suite covers all four requested methods, including successful mappings, invalid mappings, synchronization behavior, strategy conditions, and table-identifier edge cases.
