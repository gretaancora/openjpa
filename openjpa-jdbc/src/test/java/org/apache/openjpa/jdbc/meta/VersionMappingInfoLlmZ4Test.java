package org.apache.openjpa.jdbc.meta;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.sql.Types;
import java.util.Arrays;
import java.util.Collections;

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
import org.apache.openjpa.meta.JavaTypes;
import org.apache.openjpa.util.MetaDataException;
import org.apache.openjpa.util.UserException;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for Apache OpenJPA 4.3 VersionMappingInfo.
 *
 * Test design: Category Partition and Boundary Value Analysis.
 *
 * ================================================================
 * 1. getColumns(Version, Column[], boolean)
 * ================================================================
 *
 * Inputs and categories:
 *
 * A. Version:
 *    A1 Valid: owning ClassMapping has a primary table.
 *    A2 Valid: owning ClassMapping has secondary tables.
 *    A3 Invalid: primary table is null.
 *
 * B. Templates:
 *    B1 Valid: empty array, length 0 (lower boundary).
 *    B2 Valid: one column, length 1.
 *    B3 Valid: two columns on the same table.
 *    B4 Valid: two columns on different tables.
 *    B5 Valid: three or more columns across multiple tables.
 *    B6 Valid: unspecified table identifier.
 *    B7 Valid: explicit primary-table identifier.
 *    B8 Valid: explicit secondary-table identifier.
 *    B9 Invalid: unknown table identifier.
 *    B10 Invalid: null array.
 *
 * C. adapt:
 *    C1 true: missing schema columns may be created.
 *    C2 false: existing schema columns must be reused.
 *
 * Relevant VersionMappingInfo state:
 *
 * D. Raw column metadata:
 *    D1 Empty.
 *    D2 Exactly matches template count.
 *    D3 Fewer columns than templates.
 *    D4 Explicit column name overrides template name.
 *    D5 Insertable/updatable flags explicitly restricted.
 *
 * E. MappingDefaults:
 *    E1 defaultMissingInfo() == true.
 *    E2 defaultMissingInfo() == false.
 *    E3 populateColumns() supplies additional defaults.
 *
 * F. Schema:
 *    F1 Required table and columns exist.
 *    F2 Required table exists but columns are absent.
 *    F3 Required table is absent (invalid).
 *
 * ================================================================
 * 2. getMultiTableColumns(Version, Column[], boolean)
 * ================================================================
 *
 * Inputs and categories:
 *
 * A. Version:
 *    A1 Valid primary table.
 *    A2 Valid primary and registered secondary tables.
 *    A3 Invalid null primary table.
 *
 * B. Templates:
 *    B1 Empty array, length 0.
 *    B2 One primary-table column, length 1.
 *    B3 One secondary-table column.
 *    B4 Two columns on different tables.
 *    B5 Three columns on two tables.
 *    B6 Four columns on three tables.
 *    B7 Multiple columns on the same table.
 *    B8 Unspecified table identifier.
 *    B9 Explicit primary-table identifier.
 *    B10 Registered secondary-table identifier.
 *    B11 Invalid unknown table identifier.
 *    B12 Invalid null array.
 *
 * C. adapt:
 *    C1 true.
 *    C2 false.
 *
 * Relevant object state:
 *
 * D. ClassMappingInfo secondary-table identifiers:
 *    D1 No registered secondary tables.
 *    D2 One registered secondary table.
 *    D3 Two registered secondary tables.
 *    D4 Requested table not registered (invalid).
 *
 * E. Schema:
 *    E1 Required tables and columns exist.
 *    E2 Columns are missing.
 *    E3 Registered secondary table is missing (invalid).
 *
 * F. MappingDefaults:
 *    F1 Missing information permitted.
 *    F2 Missing information prohibited.
 *    F3 Defaults populated separately for each table.
 *
 * G. VersionMappingInfo raw columns:
 *    G1 Empty.
 *    G2 Matching explicit columns.
 *    G3 Mismatched explicit columns.
 *
 * H. Ordering:
 *    H1 One table group.
 *    H2 Two table groups.
 *    H3 Three table groups.
 *    H4 Interleaved input columns are grouped by table.
 *
 * ================================================================
 * 3. syncWith(Version)
 * ================================================================
 *
 * Input:
 *
 * A. Version:
 *    A1 Valid Version with no columns.
 *    A2 Valid Version with one column.
 *    A3 Valid Version with multiple columns.
 *    A4 Invalid null Version.
 *
 * Relevant object state:
 *
 * B. Version columns:
 *    B1 null.
 *    B2 Empty array, length 0.
 *    B3 One column, length 1.
 *    B4 Two columns.
 *
 * C. Version ColumnIO:
 *    C1 null.
 *    C2 Non-null, unrestricted.
 *    C3 Insert disabled.
 *    C4 Update disabled.
 *    C5 Different restrictions for different columns.
 *
 * D. Version index:
 *    D1 null.
 *    D2 Single-column index.
 *    D3 Multi-column index.
 *    D4 Unique index.
 *    D5 Non-unique index.
 *
 * E. Version strategy:
 *    E1 null.
 *    E2 SuperclassVersionStrategy.
 *    E3 NoneVersionStrategy.
 *    E4 Ordinary NumberVersionStrategy.
 *
 * F. ClassMapping.isMapped():
 *    F1 true.
 *    F2 false.
 *
 * G. Joinable superclass:
 *    G1 null.
 *    G2 non-null.
 *
 * H. Previous VersionMappingInfo state:
 *    H1 Empty.
 *    H2 Existing strategy, columns, index and ColumnIO.
 *    H3 canIndex() == false.
 *    H4 canForeignKey() == false.
 *    H5 canUnique() == false.
 *    H6 Existing join direction.
 *
 * Expected strategy partitions:
 *
 * - Null strategy: no synchronized strategy.
 * - Superclass strategy: no synchronized strategy.
 * - Unmapped class with "none": no synchronized strategy.
 * - Unmapped class with ordinary strategy: synchronize alias.
 * - Mapped root class: synchronize alias.
 * - Mapped subclass with joinable superclass: omit alias.
 *
 * ================================================================
 * 4. spansMultipleTables(Column[])
 * ================================================================
 *
 * Input:
 *
 * A. Columns:
 *    A1 null array (invalid input, explicitly handled).
 *    A2 Empty array, length 0.
 *    A3 One column, length 1.
 *    A4 Two columns with identical table identifiers.
 *    A5 Two columns with different table identifiers.
 *    A6 Three columns on one table.
 *    A7 Three columns on two tables.
 *    A8 Three columns on three tables.
 *    A9 All table identifiers unspecified.
 *    A10 Mixed unspecified and named identifiers.
 *
 * Relevant object state:
 *
 * B. Column table identifiers:
 *    B1 All null/unspecified.
 *    B2 All equal.
 *    B3 Two distinct identifiers.
 *    B4 Three distinct identifiers.
 *
 * C. VersionMappingInfo state:
 *    C1 Empty.
 *    C2 Populated.
 *    The method does not consult this state.
 *
 * Boundaries:
 *
 * - Array lengths: 0, 1, 2, 3.
 * - Distinct table counts: 0, 1, 2, 3.
 * - Minimum length producing true: 2.
 * - Minimum distinct table count producing true: 2.
 *
 * ================================================================
 * Test isolation
 * ================================================================
 *
 * - No database.
 * - No EntityManagerFactory.
 * - No reflection.
 * - Mockito mocks metadata collaborators.
 * - Real in-memory Schema, Table and Column objects.
 * - Each test receives an independent fixture.
 */
public class VersionMappingInfoLlmZ4Test {

    static class SampleEntity {
        int version;
    }

    private static final String PRIMARY = "PRIMARY_TABLE";
    private static final String SECONDARY_1 = "SECONDARY_1";
    private static final String SECONDARY_2 = "SECONDARY_2";

    private static final class Fixture {

        final VersionMappingInfo info = new VersionMappingInfo();

        final MappingRepository repository =
                mock(MappingRepository.class);

        final MappingDefaults defaults =
                mock(MappingDefaults.class);

        final ClassMapping mapping =
                mock(ClassMapping.class);

        final ClassMappingInfo classInfo =
                mock(ClassMappingInfo.class);

        final Version version =
                mock(Version.class);

        final DBDictionary dictionary = new DBDictionary();

        final Schema schema = new Schema();

        final Table primary = schema.addTable(
                DBIdentifier.newTable(PRIMARY));

        final Table secondary1 = schema.addTable(
                DBIdentifier.newTable(SECONDARY_1));

        final Table secondary2 = schema.addTable(
                DBIdentifier.newTable(SECONDARY_2));

        Fixture() {
            when(version.getClassMapping()).thenReturn(mapping);
            when(version.getMappingRepository()).thenReturn(repository);
            when(version.getRepository()).thenReturn(repository);

            when(mapping.getTable()).thenReturn(primary);
            when(mapping.getMappingInfo()).thenReturn(classInfo);

            when(repository.getMappingDefaults()).thenReturn(defaults);
            when(repository.getDBDictionary()).thenReturn(dictionary);

            when(defaults.defaultMissingInfo()).thenReturn(true);

            registerSecondaryTables(SECONDARY_1, SECONDARY_2);

            when(version.getColumns()).thenReturn(new Column[0]);
            when(version.getColumnIO()).thenReturn(null);
            when(version.getIndex()).thenReturn(null);
            when(version.getStrategy()).thenReturn(null);

            when(mapping.isMapped()).thenReturn(true);
            when(mapping.getJoinablePCSuperclassMapping())
                    .thenReturn(null);
        }

        void registerSecondaryTables(String... names) {
            DBIdentifier[] identifiers = new DBIdentifier[names.length];

            for (int i = 0; i < names.length; i++) {
                identifiers[i] = DBIdentifier.newTable(names[i]);
            }

            when(classInfo.getSecondaryTableIdentifiers())
                    .thenReturn(identifiers);
        }

        void disableMissingDefaults() {
            when(defaults.defaultMissingInfo()).thenReturn(false);
        }

        Column template(String name) {
            Column column = new Column();

            column.setIdentifier(DBIdentifier.newColumn(name));
            column.setType(Types.INTEGER);
            column.setJavaType(JavaTypes.INT);

            return column;
        }

        Column template(String name, String tableName) {
            Column column = template(name);

            if (tableName != null) {
                column.setTableIdentifier(
                        DBIdentifier.newTable(tableName));
            }

            return column;
        }

        Column existing(Table table, String name) {
            Column column = table.addColumn(
                    DBIdentifier.newColumn(name));

            column.setType(Types.INTEGER);
            column.setJavaType(JavaTypes.INT);

            return column;
        }

        void existingColumns(Table table, String... names) {
            for (String name : names) {
                existing(table, name);
            }
        }

        void setVersionColumns(Column... columns) {
            when(version.getColumns()).thenReturn(columns);
        }

        void setVersionStrategy(VersionStrategy strategy) {
            when(version.getStrategy()).thenReturn(strategy);
        }
    }

    // ============================================================
    // 1. spansMultipleTables
    // ============================================================

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTables_nullArrayReturnsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        assertFalse(info.spansMultipleTables(null));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTables_emptyArrayReturnsFalse() {
        VersionMappingInfo info = new VersionMappingInfo();

        assertFalse(info.spansMultipleTables(new Column[0]));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTables_singleColumnReturnsFalse() {
        Fixture f = new Fixture();

        assertFalse(f.info.spansMultipleTables(
                new Column[] {
                        f.template("V1", PRIMARY)
                }));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTables_twoColumnsOnSameTableReturnFalse() {
        Fixture f = new Fixture();

        Column[] columns = {
                f.template("V1", PRIMARY),
                f.template("V2", PRIMARY)
        };

        assertFalse(f.info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTables_twoDifferentTablesReturnTrue() {
        Fixture f = new Fixture();

        Column[] columns = {
                f.template("V1", PRIMARY),
                f.template("V2", SECONDARY_1)
        };

        assertTrue(f.info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTables_threeColumnsOnSameTableReturnFalse() {
        Fixture f = new Fixture();

        Column[] columns = {
                f.template("V1", PRIMARY),
                f.template("V2", PRIMARY),
                f.template("V3", PRIMARY)
        };

        assertFalse(f.info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTables_threeColumnsOnTwoTablesReturnTrue() {
        Fixture f = new Fixture();

        Column[] columns = {
                f.template("V1", PRIMARY),
                f.template("V2", PRIMARY),
                f.template("V3", SECONDARY_1)
        };

        assertTrue(f.info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTables_threeDistinctTablesReturnTrue() {
        Fixture f = new Fixture();

        Column[] columns = {
                f.template("V1", PRIMARY),
                f.template("V2", SECONDARY_1),
                f.template("V3", SECONDARY_2)
        };

        assertTrue(f.info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTables_allUnspecifiedTablesReturnFalse() {
        Fixture f = new Fixture();

        Column[] columns = {
                f.template("V1"),
                f.template("V2"),
                f.template("V3")
        };

        assertFalse(f.info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTables_unspecifiedAndNamedTablesReturnTrue() {
        Fixture f = new Fixture();

        Column[] columns = {
                f.template("V1"),
                f.template("V2", SECONDARY_1)
        };

        assertTrue(f.info.spansMultipleTables(columns));
    }

    // Source: VersionMappingInfo.spansMultipleTables(Column[]).
    @Test
    void spansMultipleTables_resultIsIndependentOfMappingInfoState() {
        Fixture f = new Fixture();

        Column[] columns = {
                f.template("V1", PRIMARY),
                f.template("V2", SECONDARY_1)
        };

        assertTrue(f.info.spansMultipleTables(columns));

        f.info.setStrategy("version-number");
        f.info.setColumns(
                Collections.singletonList(f.template("OTHER")));

        assertTrue(f.info.spansMultipleTables(columns));
    }

    // ============================================================
    // 2. getColumns
    // ============================================================

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean); MappingInfo.createColumns(MetaDataContext, String, Column[], Table, boolean).
    @Test
    void getColumns_emptyTemplatesReturnEmptyArray() {
        Fixture f = new Fixture();

        Column[] result = f.info.getColumns(
                f.version,
                new Column[0],
                true);

        assertNotNull(result);
        assertEquals(0, result.length);

        verify(f.defaults).populateColumns(
                same(f.version),
                same(f.primary),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getSingleTable(Version, Column[]); Jakarta Persistence 3.2, Column Annotation Elements.
    @Test
    void getColumns_unspecifiedTableUsesPrimaryTable() {
        Fixture f = new Fixture();

        Column[] result = f.info.getColumns(
                f.version,
                new Column[] {
                        f.template("VERSION")
                },
                true);

        assertEquals(1, result.length);
        assertSame(f.primary, result[0].getTable());
        assertEquals(
                DBIdentifier.newColumn("VERSION"),
                result[0].getIdentifier());
    }

    // Source: VersionMappingInfo.getSingleTable(Version, Column[]).
    @Test
    void getColumns_explicitPrimaryTableUsesPrimaryTable() {
        Fixture f = new Fixture();

        Column[] result = f.info.getColumns(
                f.version,
                new Column[] {
                        f.template("VERSION", PRIMARY)
                },
                true);

        assertEquals(1, result.length);
        assertSame(f.primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getSingleTable(Version, Column[]); OpenJPA manual, Surrogate Version Mapping.
    @Test
    void getColumns_singleSecondaryTableColumnUsesSecondaryTable() {
        Fixture f = new Fixture();

        Column[] result = f.info.getColumns(
                f.version,
                new Column[] {
                        f.template("VERSION", SECONDARY_1)
                },
                true);

        assertEquals(1, result.length);
        assertSame(f.secondary1, result[0].getTable());
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean); MappingInfo.createColumns(MetaDataContext, String, Column[], Table, boolean).
    @Test
    void getColumns_twoColumnsOnSameTableRemainOnThatTable() {
        Fixture f = new Fixture();

        Column[] result = f.info.getColumns(
                f.version,
                new Column[] {
                        f.template("V1", PRIMARY),
                        f.template("V2", PRIMARY)
                },
                true);

        assertEquals(2, result.length);
        assertSame(f.primary, result[0].getTable());
        assertSame(f.primary, result[1].getTable());
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean); OpenJPA manual, Surrogate Version Mapping.
    @Test
    void getColumns_multipleTablesDelegateToMultiTableMapping() {
        Fixture f = new Fixture();

        Column[] result = f.info.getColumns(
                f.version,
                new Column[] {
                        f.template("V1", PRIMARY),
                        f.template("V2", SECONDARY_1)
                },
                true);

        assertEquals(2, result.length);
        assertSame(f.primary, result[0].getTable());
        assertSame(f.secondary1, result[1].getTable());
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean); VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getColumns_threeColumnsAcrossTwoTablesAreMapped() {
        Fixture f = new Fixture();

        Column[] result = f.info.getColumns(
                f.version,
                new Column[] {
                        f.template("V1", PRIMARY),
                        f.template("V2", SECONDARY_1),
                        f.template("V3", SECONDARY_1)
                },
                true);

        assertEquals(3, result.length);

        assertSame(f.primary, result[0].getTable());
        assertSame(f.secondary1, result[1].getTable());
        assertSame(f.secondary1, result[2].getTable());
    }

    // Source: MappingInfo.mergeColumn(MetaDataContext, String, Column, boolean, Column, Table, boolean, boolean).
    @Test
    void getColumns_adaptTrueCreatesMissingColumn() {
        Fixture f = new Fixture();

        assertNull(
                f.primary.getColumn(DBIdentifier.newColumn("VERSION")));

        Column[] result = f.info.getColumns(
                f.version,
                new Column[] {
                        f.template("VERSION")
                },
                true);

        assertEquals(1, result.length);

        assertSame(
                result[0],
                f.primary.getColumn(DBIdentifier.newColumn("VERSION")));
    }

    // Source: MappingInfo.createColumns(MetaDataContext, String, Column[], Table, boolean); MappingInfo.mergeColumn(MetaDataContext, String, Column, boolean, Column, Table, boolean, boolean).
    @Test
    void getColumns_adaptFalseReusesExistingColumn() {
        Fixture f = new Fixture();

        Column existing = f.existing(f.primary, "VERSION");

        Column[] result = f.info.getColumns(
                f.version,
                new Column[] {
                        f.template("VERSION")
                },
                false);

        assertEquals(1, result.length);
        assertSame(existing, result[0]);
        assertEquals(1, f.primary.getColumns().length);
    }

    // Source: MappingInfo.mergeColumn(MetaDataContext, String, Column, boolean, Column, Table, boolean, boolean).
    @Test
    void getColumns_adaptFalseRejectsMissingColumn() {
        Fixture f = new Fixture();

        assertThrows(
                MetaDataException.class,
                () -> f.info.getColumns(
                        f.version,
                        new Column[] {
                                f.template("MISSING")
                        },
                        false));
    }

    // Source: MappingInfo.createColumns(MetaDataContext, String, Column[], Table, boolean); OpenJPA manual, Mapping Defaults, DefaultMissingInfo.
    @Test
    void getColumns_missingRawColumnsRejectedWithoutDefaultsOrAdaptation() {
        Fixture f = new Fixture();

        f.disableMissingDefaults();
        f.existing(f.primary, "VERSION");

        assertThrows(
                MetaDataException.class,
                () -> f.info.getColumns(
                        f.version,
                        new Column[] {
                                f.template("VERSION")
                        },
                        false));
    }

    // Source: MappingInfo.createColumns(MetaDataContext, String, Column[], Table, boolean); MappingInfo.mergeColumn(MetaDataContext, String, Column, boolean, Column, Table, boolean, boolean).
    @Test
    void getColumns_matchingExplicitRawColumnIsAccepted() {
        Fixture f = new Fixture();

        f.disableMissingDefaults();

        Column existing = f.existing(f.primary, "EXPLICIT");

        f.info.setColumns(Collections.singletonList(
                f.template("EXPLICIT")));

        Column[] result = f.info.getColumns(
                f.version,
                new Column[] {
                        f.template("DEFAULT_VERSION")
                },
                false);

        assertEquals(1, result.length);
        assertSame(existing, result[0]);
    }

    // Source: MappingInfo.createColumns(MetaDataContext, String, Column[], Table, boolean).
    @Test
    void getColumns_tooFewExplicitColumnsRejectedWithoutDefaults() {
        Fixture f = new Fixture();

        f.disableMissingDefaults();

        f.existingColumns(f.primary, "V1", "V2");

        f.info.setColumns(Collections.singletonList(
                f.template("V1")));

        assertThrows(
                MetaDataException.class,
                () -> f.info.getColumns(
                        f.version,
                        new Column[] {
                                f.template("V1"),
                                f.template("V2")
                        },
                        false));
    }

    // Source: MappingInfo.createColumns(MetaDataContext, String, Column[], Table, boolean); MappingInfo.mergeColumn(MetaDataContext, String, Column, boolean, Column, Table, boolean, boolean).
    @Test
    void getColumns_rawColumnFlagsProduceColumnIORestrictions() {
        Fixture f = new Fixture();

        Column raw = f.template("VERSION");

        raw.setFlag(Column.FLAG_UNINSERTABLE, true);
        raw.setFlag(Column.FLAG_UNUPDATABLE, true);

        f.info.setColumns(Collections.singletonList(raw));

        Column[] result = f.info.getColumns(
                f.version,
                new Column[] {
                        f.template("VERSION")
                },
                true);

        assertEquals(1, result.length);
        assertNotNull(f.info.getColumnIO());

        assertFalse(
                f.info.getColumnIO().isInsertable(0, false));

        assertFalse(
                f.info.getColumnIO().isUpdatable(0, false));
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean); MappingDefaults.populateColumns(Version, Table, Column[]).
    @Test
    void getColumns_mappingDefaultsAreAppliedBeforeColumnCreation() {
        Fixture f = new Fixture();

        doAnswer(invocation -> {
            Column[] templates = invocation.getArgument(2);

            templates[0].setIdentifier(
                    DBIdentifier.newColumn("DEFAULT_VERSION"));

            return null;
        }).when(f.defaults).populateColumns(
                same(f.version),
                same(f.primary),
                any(Column[].class));

        Column[] result = f.info.getColumns(
                f.version,
                new Column[] {
                        f.template("ORIGINAL_VERSION")
                },
                true);

        assertEquals(1, result.length);

        assertEquals(
                DBIdentifier.newColumn("DEFAULT_VERSION"),
                result[0].getIdentifier());
    }

    // Source: VersionMappingInfo.getSingleTable(Version, Column[]); MappingInfo.createColumns(MetaDataContext, String, Column[], Table, boolean).
    @Test
    void getColumns_unknownSingleTableIsRejected() {
        Fixture f = new Fixture();

        assertThrows(
                MetaDataException.class,
                () -> f.info.getColumns(
                        f.version,
                        new Column[] {
                                f.template("VERSION", "UNKNOWN_TABLE")
                        },
                        true));
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean); VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getColumns_unknownTableInMultiTableMappingIsRejected() {
        Fixture f = new Fixture();

        assertThrows(
                UserException.class,
                () -> f.info.getColumns(
                        f.version,
                        new Column[] {
                                f.template("V1", PRIMARY),
                                f.template("V2", "UNKNOWN_TABLE")
                        },
                        true));
    }

    // Source: VersionMappingInfo.getColumns(Version, Column[], boolean); VersionMappingInfo.getSingleTable(Version, Column[]).
    @Test
    void getColumns_nullTemplatesAreRejected() {
        Fixture f = new Fixture();

        assertThrows(
                NullPointerException.class,
                () -> f.info.getColumns(
                        f.version,
                        null,
                        true));
    }

    // Source: MappingInfo.createColumns(MetaDataContext, String, Column[], Table, boolean).
    @Test
    void getColumns_nullPrimaryTableIsRejected() {
        Fixture f = new Fixture();

        when(f.mapping.getTable()).thenReturn(null);

        assertThrows(
                MetaDataException.class,
                () -> f.info.getColumns(
                        f.version,
                        new Column[] {
                                f.template("VERSION")
                        },
                        true));
    }

    // ============================================================
    // 3. getMultiTableColumns
    // ============================================================

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumns_emptyTemplatesReturnEmptyArray() {
        Fixture f = new Fixture();

        Column[] result = f.info.getMultiTableColumns(
                f.version,
                new Column[0],
                true);

        assertNotNull(result);
        assertEquals(0, result.length);
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumns_singleUnspecifiedColumnUsesPrimaryTable() {
        Fixture f = new Fixture();

        Column[] result = f.info.getMultiTableColumns(
                f.version,
                new Column[] {
                        f.template("V1")
                },
                true);

        assertEquals(1, result.length);
        assertSame(f.primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumns_singleExplicitPrimaryColumnUsesPrimaryTable() {
        Fixture f = new Fixture();

        Column[] result = f.info.getMultiTableColumns(
                f.version,
                new Column[] {
                        f.template("V1", PRIMARY)
                },
                true);

        assertEquals(1, result.length);
        assertSame(f.primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumns_singleSecondaryColumnUsesRegisteredTable() {
        Fixture f = new Fixture();

        f.registerSecondaryTables(SECONDARY_1);

        Column[] result = f.info.getMultiTableColumns(
                f.version,
                new Column[] {
                        f.template("V1", SECONDARY_1)
                },
                true);

        assertEquals(1, result.length);
        assertSame(f.secondary1, result[0].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean); OpenJPA manual, Surrogate Version Mapping.
    @Test
    void getMultiTableColumns_twoTablesProduceTwoMappedColumns() {
        Fixture f = new Fixture();

        Column[] result = f.info.getMultiTableColumns(
                f.version,
                new Column[] {
                        f.template("V1", PRIMARY),
                        f.template("V2", SECONDARY_1)
                },
                true);

        assertEquals(2, result.length);

        assertSame(f.primary, result[0].getTable());
        assertSame(f.secondary1, result[1].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumns_threeColumnsOnTwoTablesPreserveGroupOrder() {
        Fixture f = new Fixture();

        Column[] result = f.info.getMultiTableColumns(
                f.version,
                new Column[] {
                        f.template("S1", SECONDARY_1),
                        f.template("P1", PRIMARY),
                        f.template("S2", SECONDARY_1)
                },
                true);

        assertEquals(3, result.length);

        assertEquals(
                DBIdentifier.newColumn("S1"),
                result[0].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("S2"),
                result[1].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("P1"),
                result[2].getIdentifier());

        assertSame(f.secondary1, result[0].getTable());
        assertSame(f.secondary1, result[1].getTable());
        assertSame(f.primary, result[2].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean); OpenJPA manual, Surrogate Version Mapping.
    @Test
    void getMultiTableColumns_fourColumnsAcrossThreeTables() {
        Fixture f = new Fixture();

        Column[] result = f.info.getMultiTableColumns(
                f.version,
                new Column[] {
                        f.template("P1", PRIMARY),
                        f.template("S1", SECONDARY_1),
                        f.template("S2", SECONDARY_1),
                        f.template("T1", SECONDARY_2)
                },
                true);

        assertEquals(4, result.length);

        assertSame(f.primary, result[0].getTable());
        assertSame(f.secondary1, result[1].getTable());
        assertSame(f.secondary1, result[2].getTable());
        assertSame(f.secondary2, result[3].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumns_multipleColumnsOnOneTableAreSupported() {
        Fixture f = new Fixture();

        Column[] result = f.info.getMultiTableColumns(
                f.version,
                new Column[] {
                        f.template("V1", PRIMARY),
                        f.template("V2", PRIMARY)
                },
                true);

        assertEquals(2, result.length);

        assertSame(f.primary, result[0].getTable());
        assertSame(f.primary, result[1].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumns_unspecifiedTableIsGroupedWithPrimaryTable() {
        Fixture f = new Fixture();

        Column[] result = f.info.getMultiTableColumns(
                f.version,
                new Column[] {
                        f.template("P1"),
                        f.template("S1", SECONDARY_1),
                        f.template("P2", PRIMARY)
                },
                true);

        assertEquals(3, result.length);

        assertSame(f.primary, result[0].getTable());
        assertSame(f.primary, result[1].getTable());
        assertSame(f.secondary1, result[2].getTable());

        assertEquals(
                DBIdentifier.newColumn("P1"),
                result[0].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("P2"),
                result[1].getIdentifier());

        assertEquals(
                DBIdentifier.newColumn("S1"),
                result[2].getIdentifier());
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean); MappingInfo.mergeColumn(MetaDataContext, String, Column, boolean, Column, Table, boolean, boolean).
    @Test
    void getMultiTableColumns_adaptFalseReusesExistingColumns() {
        Fixture f = new Fixture();

        Column primaryColumn = f.existing(f.primary, "P1");
        Column secondaryColumn = f.existing(f.secondary1, "S1");

        Column[] result = f.info.getMultiTableColumns(
                f.version,
                new Column[] {
                        f.template("P1", PRIMARY),
                        f.template("S1", SECONDARY_1)
                },
                false);

        assertEquals(2, result.length);

        assertSame(primaryColumn, result[0]);
        assertSame(secondaryColumn, result[1]);
    }

    // Source: MappingInfo.mergeColumn(MetaDataContext, String, Column, boolean, Column, Table, boolean, boolean).
    @Test
    void getMultiTableColumns_adaptTrueCreatesMissingColumns() {
        Fixture f = new Fixture();

        Column[] result = f.info.getMultiTableColumns(
                f.version,
                new Column[] {
                        f.template("P1", PRIMARY),
                        f.template("S1", SECONDARY_1)
                },
                true);

        assertEquals(2, result.length);

        assertSame(
                result[0],
                f.primary.getColumn(DBIdentifier.newColumn("P1")));

        assertSame(
                result[1],
                f.secondary1.getColumn(DBIdentifier.newColumn("S1")));
    }

    // Source: MappingInfo.mergeColumn(MetaDataContext, String, Column, boolean, Column, Table, boolean, boolean).
    @Test
    void getMultiTableColumns_adaptFalseRejectsMissingSecondaryColumn() {
        Fixture f = new Fixture();

        f.existing(f.primary, "P1");

        assertThrows(
                MetaDataException.class,
                () -> f.info.getMultiTableColumns(
                        f.version,
                        new Column[] {
                                f.template("P1", PRIMARY),
                                f.template("MISSING", SECONDARY_1)
                        },
                        false));
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumns_unknownTableThrowsUserException() {
        Fixture f = new Fixture();

        assertThrows(
                UserException.class,
                () -> f.info.getMultiTableColumns(
                        f.version,
                        new Column[] {
                                f.template("V1", "UNKNOWN_TABLE")
                        },
                        true));
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumns_unregisteredSecondaryTableThrowsUserException() {
        Fixture f = new Fixture();

        f.registerSecondaryTables();

        assertThrows(
                UserException.class,
                () -> f.info.getMultiTableColumns(
                        f.version,
                        new Column[] {
                                f.template("V1", SECONDARY_1)
                        },
                        true));
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean); MappingInfo.createColumns(MetaDataContext, String, Column[], Table, boolean).
    @Test
    void getMultiTableColumns_registeredButMissingSecondaryTableIsRejected() {
        Fixture f = new Fixture();

        f.schema.removeTable(f.secondary1);

        assertThrows(
                MetaDataException.class,
                () -> f.info.getMultiTableColumns(
                        f.version,
                        new Column[] {
                                f.template("V1", SECONDARY_1)
                        },
                        true));
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumns_nullTemplatesAreRejected() {
        Fixture f = new Fixture();

        assertThrows(
                NullPointerException.class,
                () -> f.info.getMultiTableColumns(
                        f.version,
                        null,
                        true));
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean).
    @Test
    void getMultiTableColumns_nullPrimaryTableIsRejected() {
        Fixture f = new Fixture();

        when(f.mapping.getTable()).thenReturn(null);

        assertThrows(
                NullPointerException.class,
                () -> f.info.getMultiTableColumns(
                        f.version,
                        new Column[] {
                                f.template("V1")
                        },
                        true));
    }

    // Source: MappingInfo.createColumns(MetaDataContext, String, Column[], Table, boolean); OpenJPA manual, Mapping Defaults, DefaultMissingInfo.
    @Test
    void getMultiTableColumns_missingExplicitInformationRejectedWithoutDefaults() {
        Fixture f = new Fixture();

        f.disableMissingDefaults();

        f.existing(f.primary, "P1");
        f.existing(f.secondary1, "S1");

        assertThrows(
                MetaDataException.class,
                () -> f.info.getMultiTableColumns(
                        f.version,
                        new Column[] {
                                f.template("P1", PRIMARY),
                                f.template("S1", SECONDARY_1)
                        },
                        false));
    }

    // Source: VersionMappingInfo.getMultiTableColumns(Version, Column[], boolean); MappingDefaults.populateColumns(Version, Table, Column[]).
    @Test
    void getMultiTableColumns_populatesDefaultsSeparatelyForEachTable() {
        Fixture f = new Fixture();

        Column[] result = f.info.getMultiTableColumns(
                f.version,
                new Column[] {
                        f.template("P1", PRIMARY),
                        f.template("S1", SECONDARY_1),
                        f.template("S2", SECONDARY_1),
                        f.template("T1", SECONDARY_2)
                },
                true);

        assertEquals(4, result.length);

        verify(f.defaults).populateColumns(
                same(f.version),
                same(f.primary),
                argThat(cols -> cols.length == 1));

        verify(f.defaults).populateColumns(
                same(f.version),
                same(f.secondary1),
                argThat(cols -> cols.length == 2));

        verify(f.defaults).populateColumns(
                same(f.version),
                same(f.secondary2),
                argThat(cols -> cols.length == 1));
    }

    // ============================================================
    // 4. syncWith
    // ============================================================

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.clear(boolean).
    @Test
    void syncWith_nullStrategyClearsPreviousStrategy() {
        Fixture f = new Fixture();

        f.info.setStrategy("OLD_STRATEGY");

        f.setVersionStrategy(null);

        f.info.syncWith(f.version);

        assertNull(f.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.syncColumns(MetaDataContext, Column[], boolean).
    @Test
    void syncWith_nullColumnsClearPreviousRawColumns() {
        Fixture f = new Fixture();

        f.info.setColumns(Collections.singletonList(
                f.template("OLD_VERSION")));

        when(f.version.getColumns()).thenReturn(null);

        f.info.syncWith(f.version);

        assertTrue(f.info.getColumns().isEmpty());
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.syncColumns(MetaDataContext, Column[], boolean).
    @Test
    void syncWith_emptyColumnsClearPreviousRawColumns() {
        Fixture f = new Fixture();

        f.info.setColumns(Collections.singletonList(
                f.template("OLD_VERSION")));

        f.setVersionColumns();

        f.info.syncWith(f.version);

        assertTrue(f.info.getColumns().isEmpty());
    }

    // Source: MappingInfo.syncColumns(MetaDataContext, Column[], boolean); MappingInfo.syncColumn(MetaDataContext, Column, int, boolean, Table, Table, Object, boolean).
    @Test
    void syncWith_oneColumnSynchronizesColumnName() {
        Fixture f = new Fixture();

        Column column = f.existing(f.primary, "VERSION");

        f.setVersionColumns(column);

        f.info.syncWith(f.version);

        assertEquals(1, f.info.getColumns().size());

        Column raw = f.info.getColumns().get(0);

        assertEquals(
                column.getIdentifier(),
                raw.getIdentifier());

        assertNotSame(column, raw);
    }

    // Source: MappingInfo.syncColumns(MetaDataContext, Column[], boolean).
    @Test
    void syncWith_twoColumnsPreservesColumnOrder() {
        Fixture f = new Fixture();

        Column first = f.existing(f.primary, "VERSION_A");
        Column second = f.existing(f.primary, "VERSION_B");

        f.setVersionColumns(first, second);

        f.info.syncWith(f.version);

        assertEquals(2, f.info.getColumns().size());

        assertEquals(
                first.getIdentifier(),
                f.info.getColumns().get(0).getIdentifier());

        assertEquals(
                second.getIdentifier(),
                f.info.getColumns().get(1).getIdentifier());
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.setColumnIO(ColumnIO).
    @Test
    void syncWith_nullColumnIOClearsPreviousColumnIO() {
        Fixture f = new Fixture();

        f.info.setColumnIO(new ColumnIO());

        when(f.version.getColumnIO()).thenReturn(null);

        f.info.syncWith(f.version);

        assertNull(f.info.getColumnIO());
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.setColumnIO(ColumnIO).
    @Test
    void syncWith_nonNullColumnIOIsPreserved() {
        Fixture f = new Fixture();

        ColumnIO io = new ColumnIO();

        when(f.version.getColumnIO()).thenReturn(io);

        f.info.syncWith(f.version);

        assertSame(io, f.info.getColumnIO());
    }

    // Source: MappingInfo.syncColumns(MetaDataContext, Column[], boolean); MappingInfo.setColumnFlagsFromIO(Column, int).
    @Test
    void syncWith_nonInsertableColumnProducesRawInsertFlag() {
        Fixture f = new Fixture();

        Column column = f.existing(f.primary, "VERSION");

        ColumnIO io = new ColumnIO();
        io.setInsertable(0, false);

        f.setVersionColumns(column);

        when(f.version.getColumnIO()).thenReturn(io);

        f.info.syncWith(f.version);

        Column raw = f.info.getColumns().get(0);

        assertTrue(
                raw.getFlag(Column.FLAG_UNINSERTABLE));

        assertFalse(
                raw.getFlag(Column.FLAG_UNUPDATABLE));
    }

    // Source: MappingInfo.syncColumns(MetaDataContext, Column[], boolean); MappingInfo.setColumnFlagsFromIO(Column, int).
    @Test
    void syncWith_nonUpdatableColumnProducesRawUpdateFlag() {
        Fixture f = new Fixture();

        Column column = f.existing(f.primary, "VERSION");

        ColumnIO io = new ColumnIO();
        io.setUpdatable(0, false);

        f.setVersionColumns(column);

        when(f.version.getColumnIO()).thenReturn(io);

        f.info.syncWith(f.version);

        Column raw = f.info.getColumns().get(0);

        assertFalse(
                raw.getFlag(Column.FLAG_UNINSERTABLE));

        assertTrue(
                raw.getFlag(Column.FLAG_UNUPDATABLE));
    }

    // Source: MappingInfo.syncColumns(MetaDataContext, Column[], boolean); MappingInfo.setColumnFlagsFromIO(Column, int).
    @Test
    void syncWith_columnIOFlagsApplyToCorrectColumnIndex() {
        Fixture f = new Fixture();

        Column first = f.existing(f.primary, "V1");
        Column second = f.existing(f.primary, "V2");

        ColumnIO io = new ColumnIO();

        io.setInsertable(0, false);
        io.setUpdatable(1, false);

        f.setVersionColumns(first, second);

        when(f.version.getColumnIO()).thenReturn(io);

        f.info.syncWith(f.version);

        Column rawFirst = f.info.getColumns().get(0);
        Column rawSecond = f.info.getColumns().get(1);

        assertTrue(
                rawFirst.getFlag(Column.FLAG_UNINSERTABLE));

        assertFalse(
                rawFirst.getFlag(Column.FLAG_UNUPDATABLE));

        assertFalse(
                rawSecond.getFlag(Column.FLAG_UNINSERTABLE));

        assertTrue(
                rawSecond.getFlag(Column.FLAG_UNUPDATABLE));
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.syncIndex(MetaDataContext, Index).
    @Test
    void syncWith_nullIndexClearsPreviousIndex() {
        Fixture f = new Fixture();

        f.info.setIndex(new Index());

        when(f.version.getIndex()).thenReturn(null);

        f.info.syncWith(f.version);

        assertNull(f.info.getIndex());
    }

    // Source: MappingInfo.syncIndex(MetaDataContext, Index).
    @Test
    void syncWith_singleColumnIndexCopiesNameAndUniqueness() {
        Fixture f = new Fixture();

        Column column = f.existing(f.primary, "VERSION");

        Index index = new Index();

        index.setIdentifier(
                DBIdentifier.newIndex("IDX_VERSION"));

        index.setUnique(true);
        index.setColumns(new Column[] { column });

        f.setVersionColumns(column);

        when(f.version.getIndex()).thenReturn(index);

        f.info.syncWith(f.version);

        Index rawIndex = f.info.getIndex();

        assertNotNull(rawIndex);
        assertNotSame(index, rawIndex);

        assertEquals(
                DBIdentifier.newIndex("IDX_VERSION"),
                rawIndex.getIdentifier());

        assertTrue(rawIndex.isUnique());

        assertEquals(0, rawIndex.getColumns().length);
    }

    // Source: MappingInfo.syncIndex(MetaDataContext, Index).
    @Test
    void syncWith_multiColumnIndexPreservesIndexColumns() {
        Fixture f = new Fixture();

        Column first = f.existing(f.primary, "V1");
        Column second = f.existing(f.primary, "V2");

        Index index = new Index();

        index.setIdentifier(
                DBIdentifier.newIndex("IDX_VERSIONS"));

        index.setUnique(false);
        index.setColumns(new Column[] { first, second });

        f.setVersionColumns(first, second);

        when(f.version.getIndex()).thenReturn(index);

        f.info.syncWith(f.version);

        Index rawIndex = f.info.getIndex();

        assertNotNull(rawIndex);
        assertFalse(rawIndex.isUnique());

        assertArrayEquals(
                new Column[] { first, second },
                rawIndex.getColumns());
    }

    // Source: VersionMappingInfo.syncWith(Version).
    @Test
    void syncWith_nullStrategyDoesNotSynchronizeAlias() {
        Fixture f = new Fixture();

        f.setVersionStrategy(null);

        f.info.syncWith(f.version);

        assertNull(f.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version); SuperclassVersionStrategy.
    @Test
    void syncWith_superclassStrategyDoesNotSynchronizeAlias() {
        Fixture f = new Fixture();

        SuperclassVersionStrategy strategy =
                mock(SuperclassVersionStrategy.class);

        f.setVersionStrategy(strategy);

        f.info.syncWith(f.version);

        assertNull(f.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version); NoneVersionStrategy.getAlias().
    @Test
    void syncWith_unmappedClassWithNoneStrategyDoesNotSynchronizeAlias() {
        Fixture f = new Fixture();

        when(f.mapping.isMapped()).thenReturn(false);

        f.setVersionStrategy(
                NoneVersionStrategy.getInstance());

        f.info.syncWith(f.version);

        assertNull(f.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version); NumberVersionStrategy.getAlias().
    @Test
    void syncWith_unmappedClassWithOrdinaryStrategySynchronizesAlias() {
        Fixture f = new Fixture();

        when(f.mapping.isMapped()).thenReturn(false);

        NumberVersionStrategy strategy =
                mock(NumberVersionStrategy.class);

        when(strategy.getAlias()).thenReturn(
                NumberVersionStrategy.ALIAS);

        f.setVersionStrategy(strategy);

        f.info.syncWith(f.version);

        assertEquals(
                NumberVersionStrategy.ALIAS,
                f.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version); NumberVersionStrategy.getAlias().
    @Test
    void syncWith_mappedRootClassSynchronizesStrategyAlias() {
        Fixture f = new Fixture();

        when(f.mapping.isMapped()).thenReturn(true);

        when(f.mapping.getJoinablePCSuperclassMapping())
                .thenReturn(null);

        NumberVersionStrategy strategy =
                mock(NumberVersionStrategy.class);

        when(strategy.getAlias()).thenReturn(
                NumberVersionStrategy.ALIAS);

        f.setVersionStrategy(strategy);

        f.info.syncWith(f.version);

        assertEquals(
                NumberVersionStrategy.ALIAS,
                f.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version).
    @Test
    void syncWith_mappedSubclassWithJoinableSuperclassOmitsStrategyAlias() {
        Fixture f = new Fixture();

        ClassMapping superclass = mock(ClassMapping.class);

        when(f.mapping.isMapped()).thenReturn(true);

        when(f.mapping.getJoinablePCSuperclassMapping())
                .thenReturn(superclass);

        NumberVersionStrategy strategy =
                mock(NumberVersionStrategy.class);

        when(strategy.getAlias()).thenReturn(
                NumberVersionStrategy.ALIAS);

        f.setVersionStrategy(strategy);

        f.info.syncWith(f.version);

        assertNull(f.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version).
    @Test
    void syncWith_mappedRootWithNoneStrategySynchronizesNoneAlias() {
        Fixture f = new Fixture();

        when(f.mapping.isMapped()).thenReturn(true);

        when(f.mapping.getJoinablePCSuperclassMapping())
                .thenReturn(null);

        f.setVersionStrategy(
                NoneVersionStrategy.getInstance());

        f.info.syncWith(f.version);

        assertEquals(
                NoneVersionStrategy.ALIAS,
                f.info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.clear(boolean).
    @Test
    void syncWith_preservesCanFlagsWhenClearingMappingInformation() {
        Fixture f = new Fixture();

        f.info.setCanIndex(false);
        f.info.setCanForeignKey(false);
        f.info.setCanUnique(false);

        f.info.syncWith(f.version);

        assertFalse(f.info.canIndex());
        assertFalse(f.info.canForeignKey());
        assertFalse(f.info.canUnique());
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.syncIndex(MetaDataContext, Index).
    @Test
    void syncWith_nonNullIndexEnablesIndexing() {
        Fixture f = new Fixture();

        Column column = f.existing(f.primary, "VERSION");

        Index index = new Index();

        index.setIdentifier(
                DBIdentifier.newIndex("IDX_VERSION"));

        index.setColumns(new Column[] { column });

        f.info.setCanIndex(false);

        f.setVersionColumns(column);

        when(f.version.getIndex()).thenReturn(index);

        f.info.syncWith(f.version);

        assertTrue(f.info.canIndex());
        assertNotNull(f.info.getIndex());
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.clear(boolean).
    @Test
    void syncWith_resetsPreviousJoinDirection() {
        Fixture f = new Fixture();

        f.info.setJoinDirection(MappingInfo.JOIN_INVERSE);

        f.info.syncWith(f.version);

        assertEquals(
                MappingInfo.JOIN_NONE,
                f.info.getJoinDirection());
    }

    // Source: VersionMappingInfo.syncWith(Version); MappingInfo.clear(boolean); MappingInfo.syncColumns(MetaDataContext, Column[], boolean).
    @Test
    void syncWith_replacesPreviousMappingInformation() {
        Fixture f = new Fixture();

        f.info.setStrategy("OLD_STRATEGY");

        f.info.setColumns(Collections.singletonList(
                f.template("OLD_VERSION")));

        f.info.setIndex(new Index());
        f.info.setColumnIO(new ColumnIO());

        Column newColumn = f.existing(f.primary, "NEW_VERSION");

        f.setVersionColumns(newColumn);

        f.info.syncWith(f.version);

        assertNull(f.info.getStrategy());
        assertNull(f.info.getIndex());
        assertNull(f.info.getColumnIO());

        assertEquals(1, f.info.getColumns().size());

        assertEquals(
                DBIdentifier.newColumn("NEW_VERSION"),
                f.info.getColumns().get(0).getIdentifier());
    }

    // Source: VersionMappingInfo.syncWith(Version).
    @Test
    void syncWith_nullVersionIsRejected() {
        VersionMappingInfo info = new VersionMappingInfo();

        assertThrows(
                NullPointerException.class,
                () -> info.syncWith(null));
    }
}