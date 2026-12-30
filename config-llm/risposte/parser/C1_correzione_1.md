I corrected the three reported compilation errors, without making unrelated changes.

The complete updated class is available here:

[Download XMLPersistenceMetaDataParser.java]

The corrections are:

1. Line 1518: Duplicate variable declaration

Class<?> type = member instanceof Field backingField ?
    backingField.getType() : ((Method) member).getReturnType();


2. Line 1759: Incompatible types in parseOneToOne

if (orphanRemoval) {
    this.orphanRemoval = fmd;
}


3. Line 1841: Incompatible types in parseOneToMany

if (orphanRemoval) {
    this.orphanRemoval = fmd.getElement();
}


The second and third corrections restore assignment to the instance field rather than the local boolean variable.

No other source changes were made.

The complete file contains 3,047 lines. I have not verified compilation against your full OpenJPA project, but these corrections directly address the three compiler errors you reported.
