The tests below are based exclusively on the three attached files:

code.txt: implementations of VersionMappingInfo and MappingInfo.
api.txt: available constructors, methods, and access modifiers.
spec.txt: Jakarta Persistence 3.2 and OpenJPA mapping requirements.

The implementation uses Java 17, JUnit Jupiter, and Mockito 5, without reflection, database connections, or an EntityManagerFactory.

Step 1. Methods, inputs, and dependencies

1. getColumns(Version version, Column[] templates, boolean adapt)

This method resolves the database columns used for entity versioning.

Checks whether templates reference multiple tables.
Delegates to getMultiTableColumns when necessary.
Otherwise selects the primary table or the table explicitly named by the first template.
Calls MappingDefaults.populateColumns.
Calls the inherited MappingInfo.createColumns to resolve or create columns.

Its behavior depends on the owning class mapping, mapping repository, mapping defaults, schema tables, raw column metadata, and the adapt flag.

2. getMultiTableColumns(Version vers, Column[] templates, boolean adapt)

This method handles version columns distributed across multiple tables.

Resolves each template to the primary or a declared secondary table.
Rejects undeclared secondary tables with UserException.
Groups templates by table, preserving the order in which tables first appear.
Populates defaults and creates columns separately for each group.
Concatenates the results.

It depends on the primary table, secondary-table declarations, mapping defaults, and raw column metadata.

3. syncWith(Version version)

This method synchronizes raw mapping information with the current runtime version mapping.

It:

Clears existing mapping information while preserving capability flags.
Synchronizes column I/O information.
Copies runtime column metadata into raw mapping information.
Synchronizes index metadata.
Determines whether the version strategy must be explicitly recorded.

The strategy decision depends on whether the class is mapped, whether it has a joinable mapped superclass, and which version strategy is installed.

4. spansMultipleTables(Column[] cols)

This package-private method determines whether the supplied columns reference more than one distinct table identifier.

Returns false for null, empty, or single-element arrays.
Returns false when all identifiers are equal.
Returns true when at least two identifiers differ.

It depends only on its input array, not on repository or schema state.

Step 2. Required objects and construction

The tests use the following objects:

Object	Construction
VersionMappingInfo	new VersionMappingInfo()
Version	Mockito mock
ClassMapping	Mockito mock
MappingRepository	Mockito mock
MappingDefaults	Mockito mock
DBDictionary	Mockito mock
ClassMappingInfo	Mockito mock
Schema	new Schema()
Table	schema.addTable(DBIdentifier.newTable(...))
Column	new Column() or table.addColumn(...)
ColumnIO	new ColumnIO()
Index	new Index()
VersionStrategy	Mockito mock

A static nested SampleEntity supplies a representative entity type without requiring persistence infrastructure.

Real schema objects are used to exercise table assignment and column creation. Mockito isolates the repository, mapping defaults, dictionary, and version metadata.

This keeps the tests focused on VersionMappingInfo rather than database integration.

Step 3. Test cases

The suite covers these cases.

Method	Input and state	Scenario
getColumns	One template, no table identifier, adapt=true	Primary-table mapping
getColumns	Two templates, same table	Multiple columns on one table
getColumns	Template explicitly naming a secondary table	Single secondary-table mapping
getColumns	Templates naming different tables	Delegation to multi-table mapping
getColumns	Existing schema column, adapt=false	Reuse existing column
getColumns	Missing schema column, adapt=false	Reject missing column
getMultiTableColumns	Primary and secondary templates	Correct table assignment
getMultiTableColumns	Interleaved templates	Grouping and result ordering
getMultiTableColumns	Unknown secondary table	Reject invalid mapping
syncWith	Existing raw metadata, no runtime columns	Clear stale information
syncWith	Runtime columns and I/O restrictions	Synchronize column metadata
syncWith	Runtime index	Synchronize index metadata
syncWith	Null strategy	No explicit strategy
syncWith	Superclass version strategy	No explicit strategy
syncWith	Mapped root class	Record strategy
syncWith	Mapped subclass with joinable superclass	Do not record strategy
syncWith	Unmapped class, non-none strategy	Record strategy
syncWith	Unmapped class, none strategy	Do not record strategy
spansMultipleTables	Null or empty array	No multiple tables
spansMultipleTables	One column	No multiple tables
spansMultipleTables	Equal table identifiers	No multiple tables
spansMultipleTables	Different table identifiers	Multiple tables
Step 4. Expected results and their sources

The expectations follow directly from the supplied implementations.

Column resolution

Primary-table templates produce columns belonging to the primary table.
Explicit secondary-table templates produce columns belonging to that secondary table.
Multiple-table templates are grouped by table.
Existing columns are reused when adaptation is disabled.
Missing columns cause MetaDataException when adaptation is disabled.

Sources: VersionMappingInfo.getColumns, VersionMappingInfo.getMultiTableColumns, and MappingInfo.createColumns.

Invalid table references

An undeclared secondary-table identifier causes UserException.

Source: VersionMappingInfo.getMultiTableColumns.

Synchronization

Existing raw metadata is cleared before synchronization.
Runtime columns become raw column descriptions.
Column I/O restrictions become column flags.
Index properties are copied.
Strategy aliases are stored only under the conditions implemented by syncWith.

Sources: VersionMappingInfo.syncWith, MappingInfo.clear, MappingInfo.syncColumns, and MappingInfo.syncIndex.

Multiple-table detection

The result is determined by the number of distinct table identifiers, not the number of columns.

Source: VersionMappingInfo.spansMultipleTables.

The specification also establishes that ordinary portable version mappings should use the primary table, while the OpenJPA manual explicitly supports multiple surrogate version columns distributed across primary and secondary tables.

Step 5. Complete test class

The following is one Java source file, intended for:

org/apache/openjpa/jdbc/meta/VersionMappingInfoLlmCoTTest.java

Step 6. API and accessibility checks

The implementation respects the supplied API:

All OpenJPA constructors and methods used are present in api.txt or code.txt.
spansMultipleTables is accessible because the test belongs to org.apache.openjpa.jdbc.meta.
No private methods or fields are accessed.
No reflection is used.
No database or persistence bootstrap is required.
The nested sample class is static.
Every test has a // Source: ... comment identifying its expected behavior.

The source has been checked against the supplied declarations, but it has not been compiled or executed against OpenJPA 4.3 binaries. Runtime compatibility therefore remains unverified.

package org.apache.openjpa.jdbc.meta;

import java.sql.Types;
import java.util.Arrays;

import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.ColumnIO;
import org.apache.openjpa.jdbc.schema.Index;
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.jdbc.sql.DBDictionary;
import org.apache.openjpa.meta.JavaTypes;
import org.apache.openjpa.util.MetaDataException;
import org.apache.openjpa.util.UserException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class VersionMappingInfoLlmCoTTest {

    static class SampleEntity {
        int version;
    }

    private VersionMappingInfo info;
    private Version version;
    private ClassMapping mapping;
    private MappingRepository repository;
    private MappingDefaults defaults;
    private DBDictionary dictionary;
    private ClassMappingInfo classInfo;

    private Schema schema;
    private Table primary;
    private Table secondary1;
    private Table secondary2;

    @BeforeEach
    void setUp() {
        info = new VersionMappingInfo();

        version = mock(Version.class);
        mapping = mock(ClassMapping.class);
        repository = mock(MappingRepository.class);
        defaults = mock(MappingDefaults.class);
        dictionary = mock(DBDictionary.class);
        classInfo = mock(ClassMappingInfo.class);

        schema = new Schema();

        primary = schema.addTable(
                DBIdentifier.newTable("PRIMARY"));

        secondary1 = schema.addTable(
                DBIdentifier.newTable("SECONDARY_1"));

        secondary2 = schema.addTable(
                DBIdentifier.newTable("SECONDARY_2"));

        when(version.getClassMapping()).thenReturn(mapping);
        when(version.getMappingRepository()).thenReturn(repository);
        when(version.getRepository()).thenReturn(repository);

        when(mapping.getTable()).thenReturn(primary);
        when(mapping.getMappingInfo()).thenReturn(classInfo);

        when(repository.getMappingDefaults()).thenReturn(defaults);
        when(repository.getDBDictionary()).thenReturn(dictionary);

        when(defaults.defaultMissingInfo()).thenReturn(true);

        when(dictionary.normalize(any(DBIdentifier.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        when(classInfo.getSecondaryTableIdentifiers())
                .thenReturn(new DBIdentifier[] {
                        secondary1.getIdentifier(),
                        secondary2.getIdentifier()
                });
    }

    private Column template(String name) {
        Column column = new Column();

        column.setIdentifier(DBIdentifier.newColumn(name));
        column.setType(Types.INTEGER);
        column.setJavaType(JavaTypes.INT);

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
        column.setJavaType(JavaTypes.INT);

        return column;
    }

    private void configureStrategy(
            VersionStrategy strategy,
            boolean mapped,
            ClassMapping superclass) {

        when(version.getStrategy()).thenReturn(strategy);
        when(mapping.isMapped()).thenReturn(mapped);

        if (mapped) {
            when(mapping.getJoinablePCSuperclassMapping())
                    .thenReturn(superclass);
        }
    }

    // Source: VersionMappingInfo.getColumns and MappingInfo.createColumns.
    @Test
    void getColumnsUsesPrimaryTableWhenTableIsUnspecified() {
        Column[] result = info.getColumns(
                version,
                new Column[] { template("VERSN") },
                true);

        assertEquals(1, result.length);
        assertSame(primary, result[0].getTable());

        assertEquals(
                DBIdentifier.newColumn("VERSN"),
                result[0].getIdentifier());

        verify(defaults).populateColumns(
                eq(version),
                eq(primary),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getColumns and MappingInfo.createColumns.
    @Test
    void getColumnsCreatesMultipleColumnsOnSameTable() {
        Column[] result = info.getColumns(
                version,
                new Column[] {
                        template("V1"),
                        template("V2")
                },
                true);

        assertEquals(2, result.length);

        assertSame(primary, result[0].getTable());
        assertSame(primary, result[1].getTable());

        assertEquals(
                DBIdentifier.newColumn("V1"),
                result[0].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("V2"),
                result[1].getIdentifier());
    }

    // Source: VersionMappingInfo.getSingleTable and getColumns.
    @Test
    void getColumnsUsesExplicitSecondaryTable() {
        Column[] result = info.getColumns(
                version,
                new Column[] {
                        template("VERSN", "SECONDARY_1")
                },
                true);

        assertEquals(1, result.length);
        assertSame(secondary1, result[0].getTable());

        verify(defaults).populateColumns(
                eq(version),
                eq(secondary1),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getColumns and getMultiTableColumns.
    @Test
    void getColumnsDelegatesForMultipleTables() {
        Column[] result = info.getColumns(
                version,
                new Column[] {
                        template("V_PRIMARY"),
                        template("V_SECONDARY", "SECONDARY_1")
                },
                true);

        assertEquals(2, result.length);

        assertSame(primary, result[0].getTable());
        assertSame(secondary1, result[1].getTable());

        verify(defaults).populateColumns(
                eq(version),
                eq(primary),
                any(Column[].class));

        verify(defaults).populateColumns(
                eq(version),
                eq(secondary1),
                any(Column[].class));
    }

    // Source: MappingInfo.mergeColumn, existing-column lookup.
    @Test
    void getColumnsReusesExistingColumnWithoutAdaptation() {
        Column existing = existingColumn(primary, "VERSN");

        Column[] result = info.getColumns(
                version,
                new Column[] { template("VERSN") },
                false);

        assertEquals(1, result.length);
        assertSame(existing, result[0]);
        assertEquals(1, primary.getColumns().length);
    }

    // Source: MappingInfo.mergeColumn, missing column with adapt=false.
    @Test
    void getColumnsRejectsMissingColumnWithoutAdaptation() {
        assertThrows(
                MetaDataException.class,
                () -> info.getColumns(
                        version,
                        new Column[] { template("MISSING") },
                        false));

        assertEquals(0, primary.getColumns().length);
    }

    // Source: VersionMappingInfo.getMultiTableColumns.
    @Test
    void getMultiTableColumnsAssignsPrimaryAndSecondaryTables() {
        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] {
                        template("V0"),
                        template("V1", "SECONDARY_1"),
                        template("V2", "SECONDARY_2")
                },
                true);

        assertEquals(3, result.length);

        assertSame(primary, result[0].getTable());
        assertSame(secondary1, result[1].getTable());
        assertSame(secondary2, result[2].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns, LinkedHashMap grouping.
    @Test
    void getMultiTableColumnsPreservesTableGroupOrder() {
        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] {
                        template("S1_A", "SECONDARY_1"),
                        template("P_A"),
                        template("S1_B", "SECONDARY_1"),
                        template("S2_A", "SECONDARY_2")
                },
                true);

        assertEquals(4, result.length);

        assertEquals(
                DBIdentifier.newColumn("S1_A"),
                result[0].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("S1_B"),
                result[1].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("P_A"),
                result[2].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("S2_A"),
                result[3].getIdentifier());

        assertSame(secondary1, result[0].getTable());
        assertSame(secondary1, result[1].getTable());
        assertSame(primary, result[2].getTable());
        assertSame(secondary2, result[3].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns, invalid table branch.
    @Test
    void getMultiTableColumnsRejectsUnknownSecondaryTable() {
        Column invalid = template("VERSN", "UNKNOWN_TABLE");

        assertThrows(
                UserException.class,
                () -> info.getMultiTableColumns(
                        version,
                        new Column[] { invalid },
                        true));
    }

    // Source: VersionMappingInfo.getMultiTableColumns, primary-table branch.
    @Test
    void getMultiTableColumnsAcceptsExplicitPrimaryTable() {
        Column[] result = info.getMultiTableColumns(
                version,
                new Column[] {
                        template("VERSN", "PRIMARY")
                },
                true);

        assertEquals(1, result.length);
        assertSame(primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns, empty input loop.
    @Test
    void getMultiTableColumnsReturnsEmptyArrayForEmptyTemplates() {
        Column[] result = info.getMultiTableColumns(
                version,
                new Column[0],
                true);

        assertNotNull(result);
        assertEquals(0, result.length);

        verify(defaults, never()).populateColumns(
                eq(version),
                any(Table.class),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.clear.
    @Test
    void syncWithClearsStaleMappingInformation() {
        info.setStrategy("old-strategy");

        info.setColumns(Arrays.asList(
                template("OLD_VERSION")));

        info.setIndex(new Index());

        info.setCanIndex(false);
        info.setCanForeignKey(false);
        info.setCanUnique(false);

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getIndex()).thenReturn(null);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertNull(info.getStrategy());
        assertTrue(info.getColumns().isEmpty());
        assertNull(info.getIndex());

        assertFalse(info.canIndex());
        assertFalse(info.canForeignKey());
        assertFalse(info.canUnique());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns.
    @Test
    void syncWithCopiesRuntimeColumnMetadata() {
        Column runtime = existingColumn(primary, "VERSN");

        when(version.getColumns()).thenReturn(
                new Column[] { runtime });

        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertEquals(1, info.getColumns().size());

        Column raw = info.getColumns().get(0);

        assertNotSame(runtime, raw);

        assertEquals(
                runtime.getIdentifier(),
                raw.getIdentifier());

        assertNull(raw.getTable());
    }

    // Source: MappingInfo.setColumnFlagsFromIO and syncColumns.
    @Test
    void syncWithCopiesColumnIORestrictions() {
        Column runtime = existingColumn(primary, "VERSN");

        ColumnIO io = new ColumnIO();
        io.setInsertable(0, false);
        io.setUpdatable(0, false);

        when(version.getColumns()).thenReturn(
                new Column[] { runtime });

        when(version.getColumnIO()).thenReturn(io);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertSame(io, info.getColumnIO());

        Column raw = info.getColumns().get(0);

        assertTrue(
                raw.getFlag(Column.FLAG_UNINSERTABLE));

        assertTrue(
                raw.getFlag(Column.FLAG_UNUPDATABLE));
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncIndex.
    @Test
    void syncWithCopiesRuntimeIndexMetadata() {
        Column runtime = existingColumn(primary, "VERSN");

        Index runtimeIndex = new Index();
        runtimeIndex.setIdentifier(
                DBIdentifier.newIndex("IDX_VERSION"));
        runtimeIndex.setUnique(true);

        when(version.getColumns()).thenReturn(
                new Column[] { runtime });

        when(version.getIndex()).thenReturn(runtimeIndex);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        Index rawIndex = info.getIndex();

        assertNotNull(rawIndex);
        assertNotSame(runtimeIndex, rawIndex);

        assertEquals(
                runtimeIndex.getIdentifier(),
                rawIndex.getIdentifier());

        assertTrue(rawIndex.isUnique());
    }

    // Source: VersionMappingInfo.syncWith, null strategy branch.
    @Test
    void syncWithDoesNotRecordNullStrategy() {
        info.setStrategy("stale-strategy");

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(null);

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith, SuperclassVersionStrategy branch.
    @Test
    void syncWithDoesNotRecordSuperclassVersionStrategy() {
        VersionStrategy strategy =
                mock(org.apache.openjpa.jdbc.meta.strats
                        .SuperclassVersionStrategy.class);

        when(version.getColumns()).thenReturn(new Column[0]);
        when(version.getStrategy()).thenReturn(strategy);

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith, mapped root-class branch.
    @Test
    void syncWithRecordsStrategyForMappedRootClass() {
        VersionStrategy strategy = mock(VersionStrategy.class);

        when(strategy.getAlias()).thenReturn("version-number");
        when(version.getColumns()).thenReturn(new Column[0]);

        configureStrategy(strategy, true, null);

        info.syncWith(version);

        assertEquals(
                "version-number",
                info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith, mapped subclass branch.
    @Test
    void syncWithOmitsStrategyForMappedSubclassWithSuperclass() {
        VersionStrategy strategy = mock(VersionStrategy.class);
        ClassMapping superclass = mock(ClassMapping.class);

        when(strategy.getAlias()).thenReturn("version-number");
        when(version.getColumns()).thenReturn(new Column[0]);

        configureStrategy(strategy, true, superclass);

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith, unmapped class branch.
    @Test
    void syncWithRecordsNonNoneStrategyForUnmappedClass() {
        VersionStrategy strategy = mock(VersionStrategy.class);

        when(strategy.getAlias()).thenReturn("version-number");
        when(version.getColumns()).thenReturn(new Column[0]);

        configureStrategy(strategy, false, null);

        info.syncWith(version);

        assertEquals(
                "version-number",
                info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith and NoneVersionStrategy.ALIAS.
    @Test
    void syncWithOmitsNoneStrategyForUnmappedClass() {
        VersionStrategy strategy = mock(VersionStrategy.class);

        when(strategy.getAlias()).thenReturn("none");
        when(version.getColumns()).thenReturn(new Column[0]);

        configureStrategy(strategy, false, null);

        info.syncWith(version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.spansMultipleTables, null guard.
    @Test
    void spansMultipleTablesReturnsFalseForNull() {
        assertFalse(info.spansMultipleTables(null));
    }

    // Source: VersionMappingInfo.spansMultipleTables, length guard.
    @Test
    void spansMultipleTablesReturnsFalseForEmptyArray() {
        assertFalse(
                info.spansMultipleTables(new Column[0]));
    }

    // Source: VersionMappingInfo.spansMultipleTables, length guard.
    @Test
    void spansMultipleTablesReturnsFalseForSingleColumn() {
        assertFalse(
                info.spansMultipleTables(
                        new Column[] {
                                template("VERSN", "PRIMARY")
                        }));
    }

    // Source: VersionMappingInfo.spansMultipleTables, HashSet uniqueness.
    @Test
    void spansMultipleTablesReturnsFalseForSameTable() {
        Column[] columns = {
                template("V1", "PRIMARY"),
                template("V2", "PRIMARY"),
                template("V3", "PRIMARY")
        };

        assertFalse(info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables, distinct identifiers.
    @Test
    void spansMultipleTablesReturnsTrueForDifferentTables() {
        Column[] columns = {
                template("V1", "PRIMARY"),
                template("V2", "SECONDARY_1")
        };

        assertTrue(info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables, distinct identifiers.
    @Test
    void spansMultipleTablesDetectsDifferenceAfterRepeatedTables() {
        Column[] columns = {
                template("V1", "PRIMARY"),
                template("V2", "PRIMARY"),
                template("V3", "SECONDARY_2")
        };

        assertTrue(info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables, null identifiers.
    @Test
    void spansMultipleTablesReturnsFalseForUnspecifiedTables() {
        Column[] columns = {
                template("V1"),
                template("V2")
        };

        assertFalse(info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables, distinct table identifiers.
    @Test
    void spansMultipleTablesDistinguishesUnspecifiedAndExplicitTable() {
        Column[] columns = {
                template("V1"),
                template("V2", "PRIMARY")
        };

        assertTrue(info.spansMultipleTables(columns));
    }
}


Final review: The suite covers all four requested methods, including successful mappings, error paths, synchronization rules, and table-identifier edge cases. It deliberately distinguishes the implementation's literal identifier comparison from the semantic meaning of an unspecified primary table.

The main design choice is to use real in-memory Schema, Table, and Column objects while mocking repository infrastructure. This tests actual mapping behavior without introducing database dependencies.