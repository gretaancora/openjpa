The three-engineer review below uses only the supplied code.txt, api.txt, and spec.txt. The tests target Apache OpenJPA 4.3 with Java 17, JUnit Jupiter, and Mockito 5. They do not use reflection, a database, or an EntityManagerFactory`.

The discussion is a simulated collaborative review, with each engineer independently assessing the implementation before the group agrees on the tests.

Step 1. Understand the four methods

Engineer A: Implementation analysis

getColumns(Version, Column[], boolean)

Checks whether the templates span multiple tables.
Delegates to getMultiTableColumns when necessary.
Otherwise selects the appropriate table, populates template defaults, and calls createColumns.
Depends on the version's class mapping, mapping repository, mapping defaults, and inherited raw column metadata.

getMultiTableColumns(Version, Column[], boolean)

Resolves each template to the primary table or a declared secondary table.
Rejects columns referencing undeclared secondary tables.
Groups templates by table, populates defaults for each group, and creates the corresponding columns.
Depends additionally on the class's secondary-table declarations and schema.

syncWith(Version)

Clears existing raw mapping information while preserving capability flags.
Synchronizes column I/O, columns, and index metadata.
Records the version strategy only under specific class-mapping conditions.

spansMultipleTables(Column[])

Returns true when at least two columns have different table identifiers.
Returns false for null arrays, arrays containing at most one column, or columns sharing the same table identifier.

Engineer B: Contract analysis

The Jakarta Persistence specification recommends mapping entity versions to the primary table. However, OpenJPA explicitly supports surrogate version columns distributed across primary and secondary tables.

Therefore, tests must distinguish portable JPA behavior from OpenJPA-specific functionality.

Engineer C: Edge-case analysis

The implementation compares table identifiers, not physical Table object identities, in spansMultipleTables.

Consequently, an unspecified table identifier and an explicit primary-table identifier count as different identifiers.

Group decision: Test the actual OpenJPA implementation, including its identifier-based behavior, rather than imposing additional restrictions from the portability recommendations.

Sources: VersionMappingInfo.getColumns, getMultiTableColumns, syncWith, spansMultipleTables; Jakarta Persistence 3.2, Entity Versions and Version Annotation; OpenJPA manual, Surrogate Version Mapping.

Step 2. Identify and construct dependencies

Engineer A: Real schema objects

Use the constructors and factories documented in api.txt:

new VersionMappingInfo()
new Column()
new Schema()
Schema.addTable(DBIdentifier)
Table.addColumn(DBIdentifier)
DBIdentifier.newTable(String)
DBIdentifier.newColumn(String)

These allow testing schema metadata entirely in memory.

Engineer B: Mocking strategy

Use Mockito for dependencies whose complete initialization would otherwise require OpenJPA configuration:

Version
ClassMapping
MappingRepository
MappingDefaults
DBDictionary
VersionStrategy

Mock their documented methods and use real Column, Table, Schema, Index, and ColumnIO objects where their behavior matters.

Engineer C: Dependency correction

An initial proposal was to instantiate a ClassMapping directly.

Error identified: Its documented constructor is protected, and constructing a functional mapping also requires repository state.

A Mockito mock is simpler and avoids unnecessary initialization.

Another concern is MappingInfo.mergeColumn, which requires a database dictionary even when no database exists.

Correction: Configure the mocked dictionary to return normalized identifiers unchanged. Use explicit SQL column types so that the test does not depend on dictionary-specific type inference.

Group decision: Use a shared fixture with mocked metadata dependencies and real in-memory schema components.

All invoked OpenJPA constructors and methods are declared in the supplied API or implementation files.

Step 3. Define test cases

Engineer A: Normal behavior

Test:

Single primary-table version column.
Multiple columns on the same table.
A version column on a secondary table.
Columns distributed across primary and secondary tables.
Correct preservation of column ordering within table groups.

Engineer B: Error handling

Test:

Undeclared secondary-table references.
Missing physical columns when adaptation is disabled.
Column creation when adaptation is enabled.
Conflicting raw metadata column counts.
Null and empty inputs to spansMultipleTables.

Engineer C: Synchronization

Test:

Synchronization of mapped columns.
Synchronization of column I/O flags.
Synchronization of index metadata.
Preservation of mapping capability flags.
Removal of stale metadata.
Strategy handling for mapped base classes, mapped subclasses, unmapped classes, null strategies, and superclass-delegating strategies.

Group decision: Prioritize independent tests that isolate one observable behavior each.

Step 4. Establish expected results

The engineers agree on these expectations.

Method	Case	Expected result	Source
getColumns	Primary table	Column belongs to primary table	VersionMappingInfo.getSingleTable
getColumns	Explicit secondary table	Column belongs to secondary table	VersionMappingInfo.getSingleTable
getColumns	Adapt enabled	Missing column created	MappingInfo.mergeColumn
getColumns	Adapt disabled	Missing column rejected	MappingInfo.mergeColumn
getColumns	Multiple tables	Delegates to multi-table processing	VersionMappingInfo.getColumns
getMultiTableColumns	Valid secondary tables	Columns created in corresponding tables	VersionMappingInfo.getMultiTableColumns
getMultiTableColumns	Unknown table	UserException	VersionMappingInfo.getMultiTableColumns
getMultiTableColumns	Interleaved templates	Grouped by first table occurrence	VersionMappingInfo.getMultiTableColumns
syncWith	Existing columns	Raw column information synchronized	MappingInfo.syncColumns
syncWith	Existing index	Raw index information synchronized	MappingInfo.syncIndex
syncWith	Column I/O	Insert/update restrictions preserved	MappingInfo.syncColumns
syncWith	Existing capability flags	Flags preserved	MappingInfo.clear(false)
syncWith	Eligible strategy	Strategy alias stored	VersionMappingInfo.syncWith
syncWith	Superclass strategy	No explicit alias stored	VersionMappingInfo.syncWith
spansMultipleTables	Null, empty, singleton	false	VersionMappingInfo.spansMultipleTables
spansMultipleTables	Same identifiers	false	VersionMappingInfo.spansMultipleTables
spansMultipleTables	Different identifiers	true	VersionMappingInfo.spansMultipleTables

Engineer C identifies an important distinction: getMultiTableColumns groups columns using a LinkedHashMap. Therefore, the result preserves the order of first table occurrence and the order within each table group, not necessarily the original interleaved template order.

The group incorporates this behavior into the ordering test.

Step 5. Write the test class

The agreed implementation uses:

JUnit Jupiter assertions and @Test.
Mockito mocks and stubbing.
A static nested sample class.
A reusable fixture.
Explicit source comments above every test.
No reflection or database access.
Step 6. Final API and accessibility review

Engineer A: Confirms that VersionMappingInfo.spansMultipleTables is package-private. The requested test package, org.apache.openjpa.jdbc.meta, permits direct access without reflection.

Engineer B: Confirms that the selected constructors and methods are present in the supplied files. Mockito supplies the Version and ClassMapping objects without invoking their metadata initialization.

Engineer C: Checks the inherited behavior of MappingInfo.createColumns, mergeColumn, syncColumns, and syncIndex.

Two important corrections are retained:

Tests using adapt=false must create the expected physical columns beforehand.
Tests of syncWith must account for clear(false), which clears mapping data but preserves the capability flags.

Final decision: The following is the complete proposed test source. It has been reviewed against the supplied declarations and implementation, but it has not been compiled or executed against an OpenJPA 4.3 build in this environment.

Final test class
package org.apache.openjpa.jdbc.meta;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.sql.Types;
import java.util.Arrays;
import java.util.List;

import org.apache.openjpa.jdbc.identifier.DBIdentifier;
import org.apache.openjpa.jdbc.meta.strats.SuperclassVersionStrategy;
import org.apache.openjpa.jdbc.schema.Column;
import org.apache.openjpa.jdbc.schema.ColumnIO;
import org.apache.openjpa.jdbc.schema.Index;
import org.apache.openjpa.jdbc.schema.Schema;
import org.apache.openjpa.jdbc.schema.Table;
import org.apache.openjpa.jdbc.sql.DBDictionary;
import org.apache.openjpa.util.MetaDataException;
import org.apache.openjpa.util.UserException;
import org.junit.jupiter.api.Test;

/**
* Unit tests for Apache OpenJPA 4.3 VersionMappingInfo.
*
* Tests use in-memory schema objects and Mockito metadata dependencies.
* No database, EntityManagerFactory, or reflection is used.
  */
  public class VersionMappingInfoLlmToTTest {

  static class SampleEntity {
  int id;
  int version;
  }

  /**
    * Creates an unbound version-column template.
      */
      private static Column template(String name) {
      Column col = new Column();
      col.setIdentifier(DBIdentifier.newColumn(name));
      col.setType(Types.INTEGER);
      return col;
      }

  /**
    * Creates a version-column template associated with a table name.
      */
      private static Column template(String name, String tableName) {
      Column col = template(name);
      col.setTableIdentifier(DBIdentifier.newTable(tableName));
      return col;
      }

  /**
    * Creates an actual column in an in-memory table.
      */
      private static Column physicalColumn(Table table, String name) {
      Column col = table.addColumn(DBIdentifier.newColumn(name));
      col.setType(Types.INTEGER);
      return col;
      }

  /**
    * Provides isolated metadata and schema dependencies.
      */
      private static class Fixture {

      final VersionMappingInfo info = new VersionMappingInfo();

      final Version version = mock(Version.class);
      final ClassMapping mapping = mock(ClassMapping.class);
      final MappingRepository repository =
      mock(MappingRepository.class);
      final MappingDefaults defaults = mock(MappingDefaults.class);
      final DBDictionary dictionary = mock(DBDictionary.class);

      final ClassMappingInfo classInfo = new ClassMappingInfo();

      final Schema schema = new Schema();
      final Table primary =
      schema.addTable(DBIdentifier.newTable("PRIMARY"));

      Fixture() {
      when(version.getClassMapping()).thenReturn(mapping);
      when(version.getMappingRepository()).thenReturn(repository);
      when(version.getRepository()).thenReturn(repository);

           when(mapping.getTable()).thenReturn(primary);
           when(mapping.getMappingInfo()).thenReturn(classInfo);

           when(repository.getMappingDefaults()).thenReturn(defaults);
           when(repository.getDBDictionary()).thenReturn(dictionary);

           when(defaults.defaultMissingInfo()).thenReturn(true);

           when(dictionary.normalize(any(DBIdentifier.class)))
                   .thenAnswer(invocation ->
                           invocation.getArgument(0));

           when(dictionary.getPreferredType(Types.INTEGER))
                   .thenReturn(Types.INTEGER);

           when(dictionary.getJDBCType(anyInt(), eq(false)))
                   .thenReturn(Types.INTEGER);
      }

      Table secondary(String name) {
      Table table =
      schema.addTable(DBIdentifier.newTable(name));

           classInfo.addSecondaryTable(DBIdentifier.newTable(name));

           return table;
      }

      void setVersionColumns(Column... columns) {
      when(version.getColumns()).thenReturn(columns);
      }

      void setStrategy(String alias) {
      VersionStrategy strategy = mock(VersionStrategy.class);
      when(strategy.getAlias()).thenReturn(alias);
      when(version.getStrategy()).thenReturn(strategy);
      }
      }

  // ============================================================
  // getColumns(Version, Column[], boolean)
  // ============================================================

  // Source: VersionMappingInfo.getColumns and getSingleTable.
  @Test
  void getColumnsCreatesColumnInPrimaryTable() {
  Fixture f = new Fixture();

       Column[] result = f.info.getColumns(
               f.version,
               new Column[] { template("VERSN") },
               true
       );

       assertEquals(1, result.length);
       assertSame(f.primary, result[0].getTable());

       assertSame(
               result[0],
               f.primary.getColumn(DBIdentifier.newColumn("VERSN"))
       );
  }

  // Source: VersionMappingInfo.getSingleTable.
  @Test
  void getColumnsUsesPrimaryTableWhenTableIsExplicit() {
  Fixture f = new Fixture();

       Column[] result = f.info.getColumns(
               f.version,
               new Column[] { template("VERSN", "PRIMARY") },
               true
       );

       assertEquals(1, result.length);
       assertSame(f.primary, result[0].getTable());
  }

  // Source: VersionMappingInfo.getSingleTable.
  @Test
  void getColumnsUsesExplicitSecondaryTable() {
  Fixture f = new Fixture();

       Table secondary = f.secondary("SECONDARY_1");

       Column[] result = f.info.getColumns(
               f.version,
               new Column[] {
                       template("VERSN", "SECONDARY_1")
               },
               true
       );

       assertEquals(1, result.length);
       assertSame(secondary, result[0].getTable());
  }

  // Source: VersionMappingInfo.getColumns and MappingInfo.createColumns.
  @Test
  void getColumnsSupportsMultipleColumnsOnSameTable() {
  Fixture f = new Fixture();

       Column[] result = f.info.getColumns(
               f.version,
               new Column[] {
                       template("V1"),
                       template("V2")
               },
               true
       );

       assertEquals(2, result.length);

       assertSame(f.primary, result[0].getTable());
       assertSame(f.primary, result[1].getTable());

       assertEquals(
               DBIdentifier.newColumn("V1"),
               result[0].getIdentifier()
       );

       assertEquals(
               DBIdentifier.newColumn("V2"),
               result[1].getIdentifier()
       );
  }

  // Source: MappingInfo.mergeColumn.
  @Test
  void getColumnsReusesExistingColumnWithoutAdaptation() {
  Fixture f = new Fixture();

       Column existing = physicalColumn(f.primary, "VERSN");

       Column[] result = f.info.getColumns(
               f.version,
               new Column[] { template("VERSN") },
               false
       );

       assertEquals(1, result.length);
       assertSame(existing, result[0]);
  }

  // Source: MappingInfo.mergeColumn.
  @Test
  void getColumnsRejectsMissingColumnWithoutAdaptation() {
  Fixture f = new Fixture();

       assertThrows(
               MetaDataException.class,
               () -> f.info.getColumns(
                       f.version,
                       new Column[] { template("MISSING") },
                       false
               )
       );
  }

  // Source: MappingInfo.mergeColumn.
  @Test
  void getColumnsCreatesMissingColumnWithAdaptation() {
  Fixture f = new Fixture();

       assertNull(
               f.primary.getColumn(DBIdentifier.newColumn("NEW_VERSION"))
       );

       Column[] result = f.info.getColumns(
               f.version,
               new Column[] { template("NEW_VERSION") },
               true
       );

       assertEquals(1, result.length);

       assertSame(
               result[0],
               f.primary.getColumn(
                       DBIdentifier.newColumn("NEW_VERSION")
               )
       );
  }

  // Source: MappingInfo.createColumns.
  @Test
  void getColumnsRejectsWrongRawColumnCountWithoutAdaptation() {
  Fixture f = new Fixture();

       physicalColumn(f.primary, "V1");
       physicalColumn(f.primary, "V2");

       when(f.defaults.defaultMissingInfo()).thenReturn(false);

       f.info.setColumns(
               List.of(template("V1"))
       );

       assertThrows(
               MetaDataException.class,
               () -> f.info.getColumns(
                       f.version,
                       new Column[] {
                               template("V1"),
                               template("V2")
                       },
                       false
               )
       );
  }

  // Source: MappingInfo.createColumns and mergeColumn.
  @Test
  void getColumnsUsesExplicitRawColumnName() {
  Fixture f = new Fixture();

       Column raw = template("CUSTOM_VERSION");

       f.info.setColumns(List.of(raw));

       Column[] result = f.info.getColumns(
               f.version,
               new Column[] { template("DEFAULT_VERSION") },
               true
       );

       assertEquals(1, result.length);

       assertEquals(
               DBIdentifier.newColumn("CUSTOM_VERSION"),
               result[0].getIdentifier()
       );

       assertNull(
               f.primary.getColumn(
                       DBIdentifier.newColumn("DEFAULT_VERSION")
               )
       );
  }

  // Source: MappingInfo.mergeColumn.
  @Test
  void getColumnsPreservesExplicitColumnProperties() {
  Fixture f = new Fixture();

       Column raw = template("CUSTOM_VERSION");
       raw.setNotNull(true);
       raw.setDefaultString("1");
       raw.setSize(12);

       f.info.setColumns(List.of(raw));

       Column[] result = f.info.getColumns(
               f.version,
               new Column[] { template("VERSN") },
               true
       );

       assertEquals(1, result.length);

       assertTrue(result[0].isNotNull());
       assertEquals("1", result[0].getDefaultString());
       assertEquals(12, result[0].getSize());
  }

  // Source: VersionMappingInfo.getColumns and getMultiTableColumns.
  @Test
  void getColumnsDelegatesForMultipleTables() {
  Fixture f = new Fixture();

       Table secondary = f.secondary("SECONDARY_1");

       Column[] result = f.info.getColumns(
               f.version,
               new Column[] {
                       template("V_PRIMARY", "PRIMARY"),
                       template("V_SECONDARY", "SECONDARY_1")
               },
               true
       );

       assertEquals(2, result.length);

       assertSame(f.primary, result[0].getTable());
       assertSame(secondary, result[1].getTable());
  }

  // ============================================================
  // getMultiTableColumns(Version, Column[], boolean)
  // ============================================================

  // Source: VersionMappingInfo.getMultiTableColumns.
  @Test
  void getMultiTableColumnsMapsPrimaryAndSecondaryColumns() {
  Fixture f = new Fixture();

       Table secondary = f.secondary("SECONDARY_1");

       Column[] result = f.info.getMultiTableColumns(
               f.version,
               new Column[] {
                       template("V1", "PRIMARY"),
                       template("V2", "SECONDARY_1")
               },
               true
       );

       assertEquals(2, result.length);

       assertSame(f.primary, result[0].getTable());
       assertSame(secondary, result[1].getTable());

       assertNotNull(
               f.primary.getColumn(DBIdentifier.newColumn("V1"))
       );

       assertNotNull(
               secondary.getColumn(DBIdentifier.newColumn("V2"))
       );
  }

  // Source: VersionMappingInfo.getMultiTableColumns.
  @Test
  void getMultiTableColumnsSupportsMultipleSecondaryTables() {
  Fixture f = new Fixture();

       Table secondary1 = f.secondary("SECONDARY_1");
       Table secondary2 = f.secondary("SECONDARY_2");

       Column[] result = f.info.getMultiTableColumns(
               f.version,
               new Column[] {
                       template("V1", "PRIMARY"),
                       template("V2", "SECONDARY_1"),
                       template("V3", "SECONDARY_2")
               },
               true
       );

       assertEquals(3, result.length);

       assertSame(f.primary, result[0].getTable());
       assertSame(secondary1, result[1].getTable());
       assertSame(secondary2, result[2].getTable());
  }

  // Source: VersionMappingInfo.getMultiTableColumns.
  @Test
  void getMultiTableColumnsGroupsInterleavedTemplatesByTable() {
  Fixture f = new Fixture();

       Table secondary = f.secondary("SECONDARY_1");

       Column[] result = f.info.getMultiTableColumns(
               f.version,
               new Column[] {
                       template("P1", "PRIMARY"),
                       template("S1", "SECONDARY_1"),
                       template("P2", "PRIMARY"),
                       template("S2", "SECONDARY_1")
               },
               true
       );

       assertEquals(4, result.length);

       assertEquals(
               DBIdentifier.newColumn("P1"),
               result[0].getIdentifier()
       );

       assertEquals(
               DBIdentifier.newColumn("P2"),
               result[1].getIdentifier()
       );

       assertEquals(
               DBIdentifier.newColumn("S1"),
               result[2].getIdentifier()
       );

       assertEquals(
               DBIdentifier.newColumn("S2"),
               result[3].getIdentifier()
       );

       assertSame(f.primary, result[0].getTable());
       assertSame(f.primary, result[1].getTable());

       assertSame(secondary, result[2].getTable());
       assertSame(secondary, result[3].getTable());
  }

  // Source: VersionMappingInfo.getMultiTableColumns.
  @Test
  void getMultiTableColumnsUsesPrimaryForUnspecifiedTable() {
  Fixture f = new Fixture();

       Column[] result = f.info.getMultiTableColumns(
               f.version,
               new Column[] { template("VERSN") },
               true
       );

       assertEquals(1, result.length);
       assertSame(f.primary, result[0].getTable());
  }

  // Source: VersionMappingInfo.getMultiTableColumns.
  @Test
  void getMultiTableColumnsRejectsUnknownSecondaryTable() {
  Fixture f = new Fixture();

       assertThrows(
               UserException.class,
               () -> f.info.getMultiTableColumns(
                       f.version,
                       new Column[] {
                               template("VERSN", "UNKNOWN_TABLE")
                       },
                       true
               )
       );
  }

  // Source: VersionMappingInfo.getMultiTableColumns.
  @Test
  void getMultiTableColumnsRejectsExistingButUndeclaredTable() {
  Fixture f = new Fixture();

       f.schema.addTable(DBIdentifier.newTable("UNDECLARED"));

       assertThrows(
               UserException.class,
               () -> f.info.getMultiTableColumns(
                       f.version,
                       new Column[] {
                               template("VERSN", "UNDECLARED")
                       },
                       true
               )
       );
  }

  // Source: MappingInfo.mergeColumn.
  @Test
  void getMultiTableColumnsReusesExistingColumnsWithoutAdaptation() {
  Fixture f = new Fixture();

       Table secondary = f.secondary("SECONDARY_1");

       Column primaryCol = physicalColumn(f.primary, "P_VERSION");
       Column secondaryCol =
               physicalColumn(secondary, "S_VERSION");

       Column[] result = f.info.getMultiTableColumns(
               f.version,
               new Column[] {
                       template("P_VERSION", "PRIMARY"),
                       template("S_VERSION", "SECONDARY_1")
               },
               false
       );

       assertEquals(2, result.length);

       assertSame(primaryCol, result[0]);
       assertSame(secondaryCol, result[1]);
  }

  // Source: MappingInfo.mergeColumn.
  @Test
  void getMultiTableColumnsRejectsMissingSecondaryColumnWithoutAdaptation() {
  Fixture f = new Fixture();

       f.secondary("SECONDARY_1");

       physicalColumn(f.primary, "P_VERSION");

       assertThrows(
               MetaDataException.class,
               () -> f.info.getMultiTableColumns(
                       f.version,
                       new Column[] {
                               template("P_VERSION", "PRIMARY"),
                               template("MISSING", "SECONDARY_1")
                       },
                       false
               )
       );
  }

  // Source: VersionMappingInfo.getMultiTableColumns.
  @Test
  void getMultiTableColumnsReturnsEmptyArrayForEmptyTemplates() {
  Fixture f = new Fixture();

       Column[] result = f.info.getMultiTableColumns(
               f.version,
               new Column[0],
               true
       );

       assertNotNull(result);
       assertEquals(0, result.length);
  }

  // ============================================================
  // syncWith(Version)
  // ============================================================

  // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns.
  @Test
  void syncWithCopiesVersionColumnMetadata() {
  Fixture f = new Fixture();

       Column actual = physicalColumn(f.primary, "VERSN");

       f.setVersionColumns(actual);

       f.info.syncWith(f.version);

       assertEquals(1, f.info.getColumns().size());

       assertEquals(
               DBIdentifier.newColumn("VERSN"),
               f.info.getColumns().get(0).getIdentifier()
       );
  }

  // Source: MappingInfo.syncColumns.
  @Test
  void syncWithCopiesMultipleVersionColumns() {
  Fixture f = new Fixture();

       Column first = physicalColumn(f.primary, "V1");
       Column second = physicalColumn(f.primary, "V2");

       f.setVersionColumns(first, second);

       f.info.syncWith(f.version);

       assertEquals(2, f.info.getColumns().size());

       assertEquals(
               DBIdentifier.newColumn("V1"),
               f.info.getColumns().get(0).getIdentifier()
       );

       assertEquals(
               DBIdentifier.newColumn("V2"),
               f.info.getColumns().get(1).getIdentifier()
       );
  }

  // Source: VersionMappingInfo.syncWith and MappingInfo.clear.
  @Test
  void syncWithRemovesStaleColumnMetadata() {
  Fixture f = new Fixture();

       f.info.setColumns(List.of(template("OLD_VERSION")));
       f.info.setStrategy("old-strategy");

       f.setVersionColumns();

       f.info.syncWith(f.version);

       assertTrue(f.info.getColumns().isEmpty());
       assertNull(f.info.getStrategy());
  }

  // Source: MappingInfo.syncColumns.
  @Test
  void syncWithHandlesNullVersionColumns() {
  Fixture f = new Fixture();

       when(f.version.getColumns()).thenReturn(null);

       f.info.syncWith(f.version);

       assertTrue(f.info.getColumns().isEmpty());
  }

  // Source: VersionMappingInfo.syncWith and MappingInfo.setColumnIO.
  @Test
  void syncWithPreservesColumnIOReference() {
  Fixture f = new Fixture();

       ColumnIO io = new ColumnIO();

       f.setVersionColumns();

       when(f.version.getColumnIO()).thenReturn(io);

       f.info.syncWith(f.version);

       assertSame(io, f.info.getColumnIO());
  }

  // Source: MappingInfo.syncColumns and setColumnFlagsFromIO.
  @Test
  void syncWithCopiesInsertAndUpdateRestrictions() {
  Fixture f = new Fixture();

       Column actual = physicalColumn(f.primary, "VERSN");

       ColumnIO io = new ColumnIO();

       io.setInsertable(0, false);
       io.setUpdatable(0, false);

       f.setVersionColumns(actual);

       when(f.version.getColumnIO()).thenReturn(io);

       f.info.syncWith(f.version);

       Column raw = f.info.getColumns().get(0);

       assertTrue(
               raw.getFlag(Column.FLAG_UNINSERTABLE)
       );

       assertTrue(
               raw.getFlag(Column.FLAG_UNUPDATABLE)
       );
  }

  // Source: MappingInfo.syncIndex.
  @Test
  void syncWithCopiesIndexMetadata() {
  Fixture f = new Fixture();

       Column actual = physicalColumn(f.primary, "VERSN");

       Index index = f.primary.addIndex(
               DBIdentifier.newIndex("IDX_VERSION")
       );

       index.setUnique(true);
       index.setColumns(new Column[] { actual });

       f.setVersionColumns(actual);

       when(f.version.getIndex()).thenReturn(index);

       f.info.syncWith(f.version);

       assertNotNull(f.info.getIndex());

       assertEquals(
               DBIdentifier.newIndex("IDX_VERSION"),
               f.info.getIndex().getIdentifier()
       );

       assertTrue(f.info.getIndex().isUnique());

       assertNotSame(index, f.info.getIndex());
  }

  // Source: MappingInfo.syncIndex.
  @Test
  void syncWithPreservesMultiColumnIndexDefinition() {
  Fixture f = new Fixture();

       Column first = physicalColumn(f.primary, "V1");
       Column second = physicalColumn(f.primary, "V2");

       Index index = f.primary.addIndex(
               DBIdentifier.newIndex("IDX_MULTI_VERSION")
       );

       index.setColumns(new Column[] { first, second });

       f.setVersionColumns(first, second);

       when(f.version.getIndex()).thenReturn(index);

       f.info.syncWith(f.version);

       assertNotNull(f.info.getIndex());

       assertArrayEquals(
               new Column[] { first, second },
               f.info.getIndex().getColumns()
       );
  }

  // Source: MappingInfo.syncIndex.
  @Test
  void syncWithClearsStaleIndexWhenVersionHasNoIndex() {
  Fixture f = new Fixture();

       f.info.setIndex(new Index());

       f.setVersionColumns();

       when(f.version.getIndex()).thenReturn(null);

       f.info.syncWith(f.version);

       assertNull(f.info.getIndex());
  }

  // Source: VersionMappingInfo.syncWith and MappingInfo.clear(false).
  @Test
  void syncWithPreservesMappingCapabilityFlags() {
  Fixture f = new Fixture();

       f.info.setCanIndex(false);
       f.info.setCanForeignKey(false);
       f.info.setCanUnique(false);

       f.setVersionColumns();

       f.info.syncWith(f.version);

       assertFalse(f.info.canIndex());
       assertFalse(f.info.canForeignKey());
       assertFalse(f.info.canUnique());
  }

  // Source: VersionMappingInfo.syncWith.
  @Test
  void syncWithStoresStrategyForMappedBaseClass() {
  Fixture f = new Fixture();

       when(f.mapping.isMapped()).thenReturn(true);

       when(f.mapping.getJoinablePCSuperclassMapping())
               .thenReturn(null);

       f.setStrategy("version-number");
       f.setVersionColumns();

       f.info.syncWith(f.version);

       assertEquals(
               "version-number",
               f.info.getStrategy()
       );
  }

  // Source: VersionMappingInfo.syncWith.
  @Test
  void syncWithOmitsStrategyForMappedSubclassWithSuperclass() {
  Fixture f = new Fixture();

       ClassMapping superclass = mock(ClassMapping.class);

       when(f.mapping.isMapped()).thenReturn(true);

       when(f.mapping.getJoinablePCSuperclassMapping())
               .thenReturn(superclass);

       f.setStrategy("version-number");
       f.setVersionColumns();

       f.info.syncWith(f.version);

       assertNull(f.info.getStrategy());
  }

  // Source: VersionMappingInfo.syncWith.
  @Test
  void syncWithStoresStrategyForUnmappedClassWithVersionStrategy() {
  Fixture f = new Fixture();

       when(f.mapping.isMapped()).thenReturn(false);

       f.setStrategy("version-number");
       f.setVersionColumns();

       f.info.syncWith(f.version);

       assertEquals(
               "version-number",
               f.info.getStrategy()
       );
  }

  // Source: VersionMappingInfo.syncWith and NoneVersionStrategy.ALIAS.
  @Test
  void syncWithOmitsNoneStrategyForUnmappedClass() {
  Fixture f = new Fixture();

       when(f.mapping.isMapped()).thenReturn(false);

       f.setStrategy("none");
       f.setVersionColumns();

       f.info.syncWith(f.version);

       assertNull(f.info.getStrategy());
  }

  // Source: VersionMappingInfo.syncWith.
  @Test
  void syncWithOmitsNullStrategy() {
  Fixture f = new Fixture();

       f.setVersionColumns();

       when(f.version.getStrategy()).thenReturn(null);

       f.info.syncWith(f.version);

       assertNull(f.info.getStrategy());
  }

  // Source: VersionMappingInfo.syncWith.
  @Test
  void syncWithOmitsSuperclassVersionStrategy() {
  Fixture f = new Fixture();

       SuperclassVersionStrategy strategy =
               mock(SuperclassVersionStrategy.class);

       when(f.version.getStrategy()).thenReturn(strategy);

       when(f.mapping.isMapped()).thenReturn(true);

       f.setVersionColumns();

       f.info.syncWith(f.version);

       assertNull(f.info.getStrategy());
  }

  // Source: VersionMappingInfo.syncWith and MappingInfo.clear(false).
  @Test
  void syncWithReplacesPreviousStrategy() {
  Fixture f = new Fixture();

       f.info.setStrategy("old-strategy");

       when(f.mapping.isMapped()).thenReturn(true);

       when(f.mapping.getJoinablePCSuperclassMapping())
               .thenReturn(null);

       f.setStrategy("version-number");
       f.setVersionColumns();

       f.info.syncWith(f.version);

       assertEquals(
               "version-number",
               f.info.getStrategy()
       );
  }

  // ============================================================
  // spansMultipleTables(Column[])
  // ============================================================

  // Source: VersionMappingInfo.spansMultipleTables.
  @Test
  void spansMultipleTablesReturnsFalseForNullArray() {
  VersionMappingInfo info = new VersionMappingInfo();

       assertFalse(info.spansMultipleTables(null));
  }

  // Source: VersionMappingInfo.spansMultipleTables.
  @Test
  void spansMultipleTablesReturnsFalseForEmptyArray() {
  VersionMappingInfo info = new VersionMappingInfo();

       assertFalse(
               info.spansMultipleTables(new Column[0])
       );
  }

  // Source: VersionMappingInfo.spansMultipleTables.
  @Test
  void spansMultipleTablesReturnsFalseForSingleColumn() {
  VersionMappingInfo info = new VersionMappingInfo();

       assertFalse(
               info.spansMultipleTables(
                       new Column[] {
                               template("V1", "PRIMARY")
                       }
               )
       );
  }

  // Source: VersionMappingInfo.spansMultipleTables.
  @Test
  void spansMultipleTablesReturnsFalseForSameTable() {
  VersionMappingInfo info = new VersionMappingInfo();

       Column[] columns = {
               template("V1", "PRIMARY"),
               template("V2", "PRIMARY"),
               template("V3", "PRIMARY")
       };

       assertFalse(info.spansMultipleTables(columns));
  }

  // Source: VersionMappingInfo.spansMultipleTables.
  @Test
  void spansMultipleTablesReturnsTrueForDifferentTables() {
  VersionMappingInfo info = new VersionMappingInfo();

       Column[] columns = {
               template("V1", "PRIMARY"),
               template("V2", "SECONDARY_1")
       };

       assertTrue(info.spansMultipleTables(columns));
  }

  // Source: VersionMappingInfo.spansMultipleTables.
  @Test
  void spansMultipleTablesDetectsDifferenceAfterRepeatedTables() {
  VersionMappingInfo info = new VersionMappingInfo();

       Column[] columns = {
               template("V1", "PRIMARY"),
               template("V2", "PRIMARY"),
               template("V3", "SECONDARY_1")
       };

       assertTrue(info.spansMultipleTables(columns));
  }

  // Source: VersionMappingInfo.spansMultipleTables.
  @Test
  void spansMultipleTablesReturnsFalseForUnspecifiedTables() {
  VersionMappingInfo info = new VersionMappingInfo();

       Column[] columns = {
               template("V1"),
               template("V2"),
               template("V3")
       };

       assertFalse(info.spansMultipleTables(columns));
  }

  // Source: VersionMappingInfo.spansMultipleTables.
  @Test
  void spansMultipleTablesDistinguishesUnspecifiedAndExplicitTable() {
  VersionMappingInfo info = new VersionMappingInfo();

       Column[] columns = {
               template("V1"),
               template("V2", "PRIMARY")
       };

       assertTrue(info.spansMultipleTables(columns));
  }

  // Source: VersionMappingInfo.spansMultipleTables.
  @Test
  void spansMultipleTablesComparesIdentifiersRatherThanColumnNames() {
  VersionMappingInfo info = new VersionMappingInfo();

       Column[] columns = {
               template("SAME_NAME", "PRIMARY"),
               template("SAME_NAME", "SECONDARY_1")
       };

       assertTrue(info.spansMultipleTables(columns));
  }
  }


Final review note: The main design choice is to isolate OpenJPA's mapping logic with Mockito while retaining real schema objects for observable column creation and table assignment. This keeps the tests focused on the four requested methods and avoids integration-test dependencies.