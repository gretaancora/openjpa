The compilation error occurs because XMLPersistenceMappingParser accesses the protected field _cls, which was renamed to cls during refactoring.

I restored the original field name and updated its references within XMLPersistenceMetaDataParser.

The declaration is now:

protected Class<?> _cls = null;


This preserves compatibility with the subclass without modifying XMLPersistenceMappingParser or introducing additional fields.

Complete corrected Java source:

[Download XMLPersistenceMetaDataParser.java]

No unrelated changes were made. The reported compatibility issue has been addressed, but full system compilation has not been independently verified.
