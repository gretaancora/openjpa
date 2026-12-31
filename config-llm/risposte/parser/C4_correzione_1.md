I fixed both reported compilation errors without making any other changes.

[Download the complete corrected XMLPersistenceMetaDataParser.java]

The corrections are:

Line 1751, method parseOneToOne:

this.orphanRemoval = fmd;


Line 1833, method parseOneToMany:

this.orphanRemoval = fmd.getElement();


Both errors resulted from the local boolean variable orphanRemoval shadowing the instance field of the same name.

Using this.orphanRemoval resolves the ambiguity and preserves the intended functionality.

The complete class is included in the downloadable Java file, with its original package and class name.

Verification: Both reported type errors have been corrected. Full project compilation and test execution have not been performed.
