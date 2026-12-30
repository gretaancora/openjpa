I corrected the two compilation errors without making any other changes.

Both errors were caused by a local boolean orphanRemoval variable shadowing the ValueMetaData orphanRemoval field.

The correction renames the local boolean to removeOrphans in parseOneToOne and parseOneToMany.

The complete corrected Java source is available here:

[Download XMLPersistenceMetaDataParser.java]

Only the two reported locations were modified. The complete project compilation has not been rerun.
