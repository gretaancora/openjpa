package org.apache.openjpa.jdbc.meta;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.Types;
import java.util.Arrays;
import java.util.List;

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
import org.junit.jupiter.api.Test;

class VersionMappingInfoLlmF2Test {

    private static final class Fixture {
        final MappingRepository repository = mock(MappingRepository.class);
        final MappingDefaults defaults = mock(MappingDefaults.class);
        final DBDictionary dictionary = mock(DBDictionary.class);
        final ClassMapping mapping = mock(ClassMapping.class);
        final ClassMappingInfo classInfo = mock(ClassMappingInfo.class);
        final Version version = mock(Version.class);

        final Schema schema =
                new Schema(DBIdentifier.newSchema("APP"), null);

        final Table primary =
                schema.addTable(DBIdentifier.newTable("PRIMARY_T"));

        final Table secondary =
                schema.addTable(DBIdentifier.newTable("SECONDARY_T"));

        Fixture() {
            when(repository.getMappingDefaults()).thenReturn(defaults);
            when(repository.getDBDictionary()).thenReturn(dictionary);

            when(defaults.defaultMissingInfo()).thenReturn(true);

            when(dictionary.normalize(any(DBIdentifier.class)))
                    .thenAnswer(invocation -> invocation.getArgument(0));

            when(dictionary.getPreferredType(Types.INTEGER))
                    .thenReturn(Types.INTEGER);

            when(dictionary.getJDBCType(eq(0), eq(false)))
                    .thenReturn(Types.INTEGER);

            when(version.getMappingRepository()).thenReturn(repository);
            when(version.getRepository()).thenReturn(repository);
            when(version.getClassMapping()).thenReturn(mapping);

            when(mapping.getTable()).thenReturn(primary);
            when(mapping.getMappingInfo()).thenReturn(classInfo);

            when(classInfo.getSecondaryTableIdentifiers())
                    .thenReturn(new DBIdentifier[] {
                            secondary.getIdentifier()
                    });
        }

        Column template(String name) {
            Column column = new Column();
            column.setIdentifier(DBIdentifier.newColumn(name));
            column.setType(Types.INTEGER);
            return column;
        }

        Column template(String name, String tableName) {
            Column column = template(name);
            column.setTableIdentifier(DBIdentifier.newTable(tableName));
            return column;
        }

        Column mappedColumn(Table table, String name) {
            Column column = table.addColumn(DBIdentifier.newColumn(name));
            column.setType(Types.INTEGER);
            return column;
        }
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
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column column = fixture.template("VERSN", "PRIMARY_T");

        assertFalse(info.spansMultipleTables(new Column[] { column }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_columnsWithSameTableIdentifier_returnsFalse() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = fixture.template("VERSN_A", "PRIMARY_T");
        Column second = fixture.template("VERSN_B", "PRIMARY_T");
        Column third = fixture.template("VERSN_C", "PRIMARY_T");

        assertFalse(info.spansMultipleTables(
                new Column[] { first, second, third }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_columnsWithDifferentTables_returnsTrue() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = fixture.template("VERSN_A", "PRIMARY_T");
        Column second = fixture.template("VERSN_B", "SECONDARY_T");

        assertTrue(info.spansMultipleTables(
                new Column[] { first, second }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_differenceAfterRepeatedTable_returnsTrue() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = fixture.template("VERSN_A", "PRIMARY_T");
        Column second = fixture.template("VERSN_B", "PRIMARY_T");
        Column third = fixture.template("VERSN_C", "SECONDARY_T");

        assertTrue(info.spansMultipleTables(
                new Column[] { first, second, third }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_allUnspecifiedTables_returnsFalse() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = fixture.template("VERSN_A");
        Column second = fixture.template("VERSN_B");

        assertFalse(info.spansMultipleTables(
                new Column[] { first, second }));
    }

    // Source: VersionMappingInfo.spansMultipleTables
    @Test
    void spansMultipleTables_unspecifiedAndExplicitTable_returnsTrue() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = fixture.template("VERSN_A");
        Column second = fixture.template("VERSN_B", "PRIMARY_T");

        assertTrue(info.spansMultipleTables(
                new Column[] { first, second }));
    }

    // Source: VersionMappingInfo.getColumns and MappingInfo.createColumns
    @Test
    void getColumns_singleTemplate_createsColumnInPrimaryTable() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column template = fixture.template("VERSN");

        Column[] result = info.getColumns(
                fixture.version, new Column[] { template }, true);

        assertEquals(1, result.length);
        assertSame(fixture.primary, result[0].getTable());
        assertEquals(DBIdentifier.newColumn("VERSN"),
                result[0].getIdentifier());
        assertSame(result[0],
                fixture.primary.getColumn(DBIdentifier.newColumn("VERSN")));

        verify(fixture.defaults).populateColumns(
                eq(fixture.version),
                eq(fixture.primary),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getSingleTable and VersionMappingInfo.getColumns
    @Test
    void getColumns_explicitPrimaryTable_usesPrimaryTable() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column template = fixture.template("VERSN", "PRIMARY_T");

        Column[] result = info.getColumns(
                fixture.version, new Column[] { template }, true);

        assertEquals(1, result.length);
        assertSame(fixture.primary, result[0].getTable());
        assertEquals(DBIdentifier.newColumn("VERSN"),
                result[0].getIdentifier());
    }

    // Source: VersionMappingInfo.getSingleTable and VersionMappingInfo.getColumns
    @Test
    void getColumns_singleExplicitSecondaryTable_usesSecondaryTable() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column template = fixture.template("VERSN", "SECONDARY_T");

        Column[] result = info.getColumns(
                fixture.version, new Column[] { template }, true);

        assertEquals(1, result.length);
        assertSame(fixture.secondary, result[0].getTable());
        assertEquals(DBIdentifier.newColumn("VERSN"),
                result[0].getIdentifier());

        verify(fixture.defaults).populateColumns(
                eq(fixture.version),
                eq(fixture.secondary),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getColumns and MappingInfo.createColumns
    @Test
    void getColumns_multipleTemplatesOnSameTable_preservesColumnOrder() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = fixture.template("VERSN_A", "PRIMARY_T");
        Column second = fixture.template("VERSN_B", "PRIMARY_T");

        Column[] result = info.getColumns(
                fixture.version,
                new Column[] { first, second },
                true);

        assertEquals(2, result.length);

        assertEquals(DBIdentifier.newColumn("VERSN_A"),
                result[0].getIdentifier());
        assertEquals(DBIdentifier.newColumn("VERSN_B"),
                result[1].getIdentifier());

        assertSame(fixture.primary, result[0].getTable());
        assertSame(fixture.primary, result[1].getTable());
    }

    // Source: MappingInfo.mergeColumn
    @Test
    void getColumns_existingCompatibleColumn_reusesExistingColumn() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column existing = fixture.mappedColumn(
                fixture.primary, "VERSN");

        Column template = fixture.template("VERSN");

        Column[] result = info.getColumns(
                fixture.version,
                new Column[] { template },
                false);

        assertEquals(1, result.length);
        assertSame(existing, result[0]);
    }

    // Source: MappingInfo.mergeColumn
    @Test
    void getColumns_missingColumnWithoutAdaptation_throwsMetaDataException() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column template = fixture.template("MISSING_VERSN");

        assertThrows(MetaDataException.class,
                () -> info.getColumns(
                        fixture.version,
                        new Column[] { template },
                        false));
    }

    // Source: MappingInfo.createColumns
    @Test
    void getColumns_explicitColumnCountMismatch_throwsMetaDataException() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column declared = fixture.template("DECLARED_VERSN");
        info.setColumns(List.of(declared));

        Column first = fixture.template("VERSN_A");
        Column second = fixture.template("VERSN_B");

        assertThrows(MetaDataException.class,
                () -> info.getColumns(
                        fixture.version,
                        new Column[] { first, second },
                        true));
    }

    // Source: MappingInfo.mergeColumn
    @Test
    void getColumns_userColumnName_overridesTemplateName() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column declared = fixture.template("CUSTOM_VERSN");
        info.setColumns(List.of(declared));

        Column template = fixture.template("DEFAULT_VERSN");

        Column[] result = info.getColumns(
                fixture.version,
                new Column[] { template },
                true);

        assertEquals(1, result.length);
        assertEquals(DBIdentifier.newColumn("CUSTOM_VERSN"),
                result[0].getIdentifier());

        assertSame(result[0],
                fixture.primary.getColumn(
                        DBIdentifier.newColumn("CUSTOM_VERSN")));
    }

    // Source: MappingInfo.mergeColumn
    @Test
    void getColumns_userColumnNullability_overridesTemplate() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column declared = fixture.template("VERSN");
        declared.setNotNull(true);

        info.setColumns(List.of(declared));

        Column template = fixture.template("VERSN");

        Column[] result = info.getColumns(
                fixture.version,
                new Column[] { template },
                true);

        assertEquals(1, result.length);
        assertTrue(result[0].isNotNull());
    }

    // Source: MappingInfo.createColumns and MappingInfo.setIOFromColumnFlags
    @Test
    void getColumns_nonInsertableAndNonUpdatableFlags_populateColumnIO() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column declared = fixture.template("VERSN");
        declared.setFlag(Column.FLAG_UNINSERTABLE, true);
        declared.setFlag(Column.FLAG_UNUPDATABLE, true);

        info.setColumns(List.of(declared));

        Column[] result = info.getColumns(
                fixture.version,
                new Column[] { fixture.template("VERSN") },
                true);

        assertEquals(1, result.length);

        ColumnIO io = info.getColumnIO();

        assertNotNull(io);
        assertFalse(io.isInsertable(0, false));
        assertFalse(io.isUpdatable(0, false));
    }

    // Source: VersionMappingInfo.getColumns and VersionMappingInfo.getMultiTableColumns
    @Test
    void getColumns_templatesAcrossTwoTables_dispatchesToMultiTableMapping() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column primaryTemplate =
                fixture.template("VERSN_PRIMARY", "PRIMARY_T");

        Column secondaryTemplate =
                fixture.template("VERSN_SECONDARY", "SECONDARY_T");

        Column[] result = info.getColumns(
                fixture.version,
                new Column[] { primaryTemplate, secondaryTemplate },
                true);

        assertEquals(2, result.length);

        assertSame(fixture.primary, result[0].getTable());
        assertSame(fixture.secondary, result[1].getTable());

        assertEquals(DBIdentifier.newColumn("VERSN_PRIMARY"),
                result[0].getIdentifier());

        assertEquals(DBIdentifier.newColumn("VERSN_SECONDARY"),
                result[1].getIdentifier());

        verify(fixture.defaults).populateColumns(
                eq(fixture.version),
                eq(fixture.primary),
                any(Column[].class));

        verify(fixture.defaults).populateColumns(
                eq(fixture.version),
                eq(fixture.secondary),
                any(Column[].class));
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_primaryAndSecondaryTemplates_createColumnsOnCorrectTables() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = fixture.template("VERSN_A", "PRIMARY_T");
        Column second = fixture.template("VERSN_B", "SECONDARY_T");

        Column[] result = info.getMultiTableColumns(
                fixture.version,
                new Column[] { first, second },
                true);

        assertEquals(2, result.length);

        assertSame(fixture.primary, result[0].getTable());
        assertSame(fixture.secondary, result[1].getTable());

        assertEquals(DBIdentifier.newColumn("VERSN_A"),
                result[0].getIdentifier());

        assertEquals(DBIdentifier.newColumn("VERSN_B"),
                result[1].getIdentifier());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_unspecifiedTable_usesPrimaryTable() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column template = fixture.template("VERSN");

        Column[] result = info.getMultiTableColumns(
                fixture.version,
                new Column[] { template },
                true);

        assertEquals(1, result.length);
        assertSame(fixture.primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_explicitPrimaryTable_usesPrimaryTable() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column template = fixture.template("VERSN", "PRIMARY_T");

        Column[] result = info.getMultiTableColumns(
                fixture.version,
                new Column[] { template },
                true);

        assertEquals(1, result.length);
        assertSame(fixture.primary, result[0].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_multipleColumnsOnSameSecondaryTable_preservesOrder() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = fixture.template("VERSN_A", "SECONDARY_T");
        Column second = fixture.template("VERSN_B", "SECONDARY_T");

        Column[] result = info.getMultiTableColumns(
                fixture.version,
                new Column[] { first, second },
                true);

        assertEquals(2, result.length);

        assertSame(fixture.secondary, result[0].getTable());
        assertSame(fixture.secondary, result[1].getTable());

        assertEquals(DBIdentifier.newColumn("VERSN_A"),
                result[0].getIdentifier());

        assertEquals(DBIdentifier.newColumn("VERSN_B"),
                result[1].getIdentifier());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_interleavedTables_groupsColumnsByTable() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = fixture.template("PRIMARY_A", "PRIMARY_T");
        Column second = fixture.template("SECONDARY_A", "SECONDARY_T");
        Column third = fixture.template("PRIMARY_B", "PRIMARY_T");

        Column[] result = info.getMultiTableColumns(
                fixture.version,
                new Column[] { first, second, third },
                true);

        assertEquals(3, result.length);

        assertEquals(DBIdentifier.newColumn("PRIMARY_A"),
                result[0].getIdentifier());

        assertEquals(DBIdentifier.newColumn("PRIMARY_B"),
                result[1].getIdentifier());

        assertEquals(DBIdentifier.newColumn("SECONDARY_A"),
                result[2].getIdentifier());

        assertSame(fixture.primary, result[0].getTable());
        assertSame(fixture.primary, result[1].getTable());
        assertSame(fixture.secondary, result[2].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_secondaryTableFirst_preservesFirstEncounteredTableOrder() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = fixture.template("SECONDARY_A", "SECONDARY_T");
        Column second = fixture.template("PRIMARY_A", "PRIMARY_T");
        Column third = fixture.template("SECONDARY_B", "SECONDARY_T");

        Column[] result = info.getMultiTableColumns(
                fixture.version,
                new Column[] { first, second, third },
                true);

        assertEquals(3, result.length);

        assertEquals(DBIdentifier.newColumn("SECONDARY_A"),
                result[0].getIdentifier());

        assertEquals(DBIdentifier.newColumn("SECONDARY_B"),
                result[1].getIdentifier());

        assertEquals(DBIdentifier.newColumn("PRIMARY_A"),
                result[2].getIdentifier());

        assertSame(fixture.secondary, result[0].getTable());
        assertSame(fixture.secondary, result[1].getTable());
        assertSame(fixture.primary, result[2].getTable());
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_unknownSecondaryTable_throwsUserException() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column invalid = fixture.template(
                "VERSN", "UNKNOWN_TABLE");

        assertThrows(UserException.class,
                () -> info.getMultiTableColumns(
                        fixture.version,
                        new Column[] { invalid },
                        true));
    }

    // Source: VersionMappingInfo.getColumns and VersionMappingInfo.getMultiTableColumns
    @Test
    void getColumns_unknownTableInMultiTableMapping_throwsUserException() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column valid = fixture.template("VERSN_A", "PRIMARY_T");
        Column invalid = fixture.template("VERSN_B", "UNKNOWN_TABLE");

        assertThrows(UserException.class,
                () -> info.getColumns(
                        fixture.version,
                        new Column[] { valid, invalid },
                        true));
    }

    // Source: VersionMappingInfo.getMultiTableColumns and MappingInfo.mergeColumn
    @Test
    void getMultiTableColumns_existingColumnsWithoutAdaptation_reusesColumns() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column existingPrimary =
                fixture.mappedColumn(fixture.primary, "VERSN_A");

        Column existingSecondary =
                fixture.mappedColumn(fixture.secondary, "VERSN_B");

        Column first = fixture.template("VERSN_A", "PRIMARY_T");
        Column second = fixture.template("VERSN_B", "SECONDARY_T");

        Column[] result = info.getMultiTableColumns(
                fixture.version,
                new Column[] { first, second },
                false);

        assertEquals(2, result.length);

        assertSame(existingPrimary, result[0]);
        assertSame(existingSecondary, result[1]);
    }

    // Source: VersionMappingInfo.getMultiTableColumns and MappingInfo.mergeColumn
    @Test
    void getMultiTableColumns_missingColumnWithoutAdaptation_throwsMetaDataException() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = fixture.template("VERSN_A", "PRIMARY_T");
        Column second = fixture.template("VERSN_B", "SECONDARY_T");

        assertThrows(MetaDataException.class,
                () -> info.getMultiTableColumns(
                        fixture.version,
                        new Column[] { first, second },
                        false));
    }

    // Source: VersionMappingInfo.getMultiTableColumns
    @Test
    void getMultiTableColumns_emptyTemplates_returnsEmptyArray() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column[] result = info.getMultiTableColumns(
                fixture.version,
                new Column[0],
                true);

        assertNotNull(result);
        assertEquals(0, result.length);
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.clear
    @Test
    void syncWith_clearsPreviouslyStoredMappingInformation() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        info.setStrategy("old-strategy");
        info.setColumns(List.of(fixture.template("OLD_VERSN")));
        info.setIndex(new Index());
        info.setColumnIO(new ColumnIO());

        when(fixture.version.getColumns()).thenReturn(new Column[0]);
        when(fixture.version.getIndex()).thenReturn(null);
        when(fixture.version.getColumnIO()).thenReturn(null);
        when(fixture.version.getStrategy()).thenReturn(null);

        info.syncWith(fixture.version);

        assertNull(info.getStrategy());
        assertTrue(info.getColumns().isEmpty());
        assertNull(info.getIndex());
        assertNull(info.getColumnIO());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.clear(false)
    @Test
    void syncWith_preservesConstraintPermissionFlags() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        info.setCanIndex(false);
        info.setCanForeignKey(false);
        info.setCanUnique(false);

        when(fixture.version.getColumns()).thenReturn(new Column[0]);
        when(fixture.version.getStrategy()).thenReturn(null);

        info.syncWith(fixture.version);

        assertFalse(info.canIndex());
        assertFalse(info.canForeignKey());
        assertFalse(info.canUnique());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_mappedVersionColumn_copiesColumnInformation() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column mapped = fixture.mappedColumn(
                fixture.primary, "VERSN");

        when(fixture.version.getColumns())
                .thenReturn(new Column[] { mapped });

        when(fixture.version.getStrategy()).thenReturn(null);

        info.syncWith(fixture.version);

        assertEquals(1, info.getColumns().size());

        Column raw = info.getColumns().get(0);

        assertNotNull(raw);
        assertEquals(mapped.getIdentifier(), raw.getIdentifier());
        assertNull(raw.getTable());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_multipleVersionColumns_preservesColumnOrder() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = fixture.mappedColumn(
                fixture.primary, "VERSN_A");

        Column second = fixture.mappedColumn(
                fixture.primary, "VERSN_B");

        when(fixture.version.getColumns())
                .thenReturn(new Column[] { first, second });

        when(fixture.version.getStrategy()).thenReturn(null);

        info.syncWith(fixture.version);

        assertEquals(2, info.getColumns().size());

        assertEquals(DBIdentifier.newColumn("VERSN_A"),
                info.getColumns().get(0).getIdentifier());

        assertEquals(DBIdentifier.newColumn("VERSN_B"),
                info.getColumns().get(1).getIdentifier());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_nullVersionColumns_clearsRawColumns() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        info.setColumns(List.of(fixture.template("OLD_VERSN")));

        when(fixture.version.getColumns()).thenReturn(null);
        when(fixture.version.getStrategy()).thenReturn(null);

        info.syncWith(fixture.version);

        assertTrue(info.getColumns().isEmpty());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncColumns
    @Test
    void syncWith_columnIORestrictions_areCopiedToRawColumnFlags() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column mapped = fixture.mappedColumn(
                fixture.primary, "VERSN");

        ColumnIO io = new ColumnIO();
        io.setInsertable(0, false);
        io.setUpdatable(0, false);

        when(fixture.version.getColumns())
                .thenReturn(new Column[] { mapped });

        when(fixture.version.getColumnIO()).thenReturn(io);
        when(fixture.version.getStrategy()).thenReturn(null);

        info.syncWith(fixture.version);

        assertSame(io, info.getColumnIO());

        assertEquals(1, info.getColumns().size());

        Column raw = info.getColumns().get(0);

        assertTrue(raw.getFlag(Column.FLAG_UNINSERTABLE));
        assertTrue(raw.getFlag(Column.FLAG_UNUPDATABLE));
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncIndex
    @Test
    void syncWith_versionIndex_copiesIndexNameAndUniqueness() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Index mappedIndex = new Index(
                DBIdentifier.newIndex("IDX_VERSN"), null);

        mappedIndex.setUnique(true);

        when(fixture.version.getColumns()).thenReturn(new Column[0]);
        when(fixture.version.getIndex()).thenReturn(mappedIndex);
        when(fixture.version.getStrategy()).thenReturn(null);

        info.syncWith(fixture.version);

        Index rawIndex = info.getIndex();

        assertNotNull(rawIndex);
        assertEquals(DBIdentifier.newIndex("IDX_VERSN"),
                rawIndex.getIdentifier());
        assertTrue(rawIndex.isUnique());
        assertFalse(rawIndex == mappedIndex);
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.syncIndex
    @Test
    void syncWith_compositeIndex_preservesIndexedColumns() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        Column first = fixture.mappedColumn(
                fixture.primary, "VERSN_A");

        Column second = fixture.mappedColumn(
                fixture.primary, "VERSN_B");

        Index mappedIndex = new Index(
                DBIdentifier.newIndex("IDX_VERSION_PAIR"), null);

        mappedIndex.setColumns(new Column[] { first, second });

        when(fixture.version.getColumns())
                .thenReturn(new Column[] { first, second });

        when(fixture.version.getIndex()).thenReturn(mappedIndex);
        when(fixture.version.getStrategy()).thenReturn(null);

        info.syncWith(fixture.version);

        assertNotNull(info.getIndex());

        assertTrue(Arrays.equals(
                new Column[] { first, second },
                info.getIndex().getColumns()));
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWith_nullStrategy_doesNotStoreExplicitStrategy() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        when(fixture.version.getColumns()).thenReturn(new Column[0]);
        when(fixture.version.getStrategy()).thenReturn(null);

        info.syncWith(fixture.version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWith_superclassVersionStrategy_doesNotStoreExplicitStrategy() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        SuperclassVersionStrategy strategy =
                mock(SuperclassVersionStrategy.class);

        when(fixture.version.getColumns()).thenReturn(new Column[0]);
        when(fixture.version.getStrategy()).thenReturn(strategy);

        info.syncWith(fixture.version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWith_mappedBaseClass_storesExplicitVersionStrategy() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        VersionStrategy strategy = mock(VersionStrategy.class);

        when(strategy.getAlias()).thenReturn("version-number");

        when(fixture.version.getColumns()).thenReturn(new Column[0]);
        when(fixture.version.getStrategy()).thenReturn(strategy);

        when(fixture.mapping.isMapped()).thenReturn(true);
        when(fixture.mapping.getJoinablePCSuperclassMapping())
                .thenReturn(null);

        info.syncWith(fixture.version);

        assertEquals("version-number", info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWith_unmappedClassWithVersionStrategy_storesExplicitStrategy() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        VersionStrategy strategy = mock(VersionStrategy.class);

        when(strategy.getAlias()).thenReturn("version-number");

        when(fixture.version.getColumns()).thenReturn(new Column[0]);
        when(fixture.version.getStrategy()).thenReturn(strategy);

        when(fixture.mapping.isMapped()).thenReturn(false);

        info.syncWith(fixture.version);

        assertEquals("version-number", info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWith_unmappedClassWithNoneStrategy_doesNotStoreStrategy() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        VersionStrategy strategy = mock(VersionStrategy.class);

        when(strategy.getAlias())
                .thenReturn(NoneVersionStrategy.ALIAS);

        when(fixture.version.getColumns()).thenReturn(new Column[0]);
        when(fixture.version.getStrategy()).thenReturn(strategy);

        when(fixture.mapping.isMapped()).thenReturn(false);

        info.syncWith(fixture.version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWith_mappedSubclassWithJoinableSuperclass_doesNotStoreStrategy() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        VersionStrategy strategy = mock(VersionStrategy.class);
        ClassMapping superclass = mock(ClassMapping.class);

        when(strategy.getAlias()).thenReturn("version-number");

        when(fixture.version.getColumns()).thenReturn(new Column[0]);
        when(fixture.version.getStrategy()).thenReturn(strategy);

        when(fixture.mapping.isMapped()).thenReturn(true);
        when(fixture.mapping.getJoinablePCSuperclassMapping())
                .thenReturn(superclass);

        info.syncWith(fixture.version);

        assertNull(info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith
    @Test
    void syncWith_mappedClassWithoutJoinableSuperclass_storesStrategy() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        VersionStrategy strategy = mock(VersionStrategy.class);

        when(strategy.getAlias()).thenReturn("custom-version");

        when(fixture.version.getColumns()).thenReturn(new Column[0]);
        when(fixture.version.getStrategy()).thenReturn(strategy);

        when(fixture.mapping.isMapped()).thenReturn(true);
        when(fixture.mapping.getJoinablePCSuperclassMapping())
                .thenReturn(null);

        info.syncWith(fixture.version);

        assertEquals("custom-version", info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.clear
    @Test
    void syncWith_repeatedSynchronization_replacesPreviousStrategy() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        VersionStrategy firstStrategy = mock(VersionStrategy.class);
        VersionStrategy secondStrategy = mock(VersionStrategy.class);

        when(firstStrategy.getAlias()).thenReturn("first-strategy");
        when(secondStrategy.getAlias()).thenReturn("second-strategy");

        when(fixture.mapping.isMapped()).thenReturn(true);
        when(fixture.mapping.getJoinablePCSuperclassMapping())
                .thenReturn(null);

        when(fixture.version.getColumns()).thenReturn(new Column[0]);

        when(fixture.version.getStrategy()).thenReturn(firstStrategy);

        info.syncWith(fixture.version);

        assertEquals("first-strategy", info.getStrategy());

        when(fixture.version.getStrategy()).thenReturn(secondStrategy);

        info.syncWith(fixture.version);

        assertEquals("second-strategy", info.getStrategy());
    }

    // Source: VersionMappingInfo.syncWith and MappingInfo.clear
    @Test
    void syncWith_repeatedSynchronization_removesObsoleteStrategy() {
        Fixture fixture = new Fixture();
        VersionMappingInfo info = new VersionMappingInfo();

        VersionStrategy strategy = mock(VersionStrategy.class);

        when(strategy.getAlias()).thenReturn("version-number");

        when(fixture.mapping.isMapped()).thenReturn(true);
        when(fixture.mapping.getJoinablePCSuperclassMapping())
                .thenReturn(null);

        when(fixture.version.getColumns()).thenReturn(new Column[0]);
        when(fixture.version.getStrategy()).thenReturn(strategy);

        info.syncWith(fixture.version);

        assertEquals("version-number", info.getStrategy());

        when(fixture.version.getStrategy()).thenReturn(null);

        info.syncWith(fixture.version);

        assertNull(info.getStrategy());
    }
}