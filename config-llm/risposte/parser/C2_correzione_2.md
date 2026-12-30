Fixed the compilation error in XMLPersistenceMappingParser by restoring the original protected field _cls in XMLPersistenceMetaDataParser.

The correction preserves subclass access and updates the corresponding references within the parent class. No other changes were made.

Complete corrected Java source

[Download XMLPersistenceMetaDataParser.java]

The file contains the complete, unabridged class, including its original package declaration and class name.

The corrected field declaration is:

protected Class<?> _cls = null;


This restores the field expected by XMLPersistenceMappingParser without introducing a duplicate field or changing the parser's behavior.
