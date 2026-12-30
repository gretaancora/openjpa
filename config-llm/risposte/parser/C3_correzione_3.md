The compilation error occurs because XMLPersistenceMappingParser accesses the inherited protected field _cls, which was renamed to cls.

I restored the original field name:

protected Class<?> _cls = null;


I also updated its references within XMLPersistenceMetaDataParser to use _cls, preserving compatibility with the subclass.

Complete corrected Java source:

[Download XMLPersistenceMetaDataParser.java]

No unrelated changes were made. The complete project compilation has not been independently verified.
