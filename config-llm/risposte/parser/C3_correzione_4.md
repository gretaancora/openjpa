I identified the cause of the reported failures: several field-renaming changes introduced variable shadowing, preventing the parser from retaining its configuration.

I corrected the following methods:

setRepository(): correctly stores the supplied repository.
getRepository(): correctly assigns the newly created repository to the instance field.
setAnnotationParser(): correctly stores the annotation parser.
setMode(): correctly updates the parser mode.
setMode(int, boolean): correctly combines or removes mode flags.
setMappingOverride(): correctly stores the mapping-override setting.
startCascade(): correctly updates the instance's cascade collection.

These corrections address the causes identified in the stack traces, including why startSequenceGenerator() was not processing generators.

Complete corrected source code

[Download XMLPersistenceMetaDataParser.java]

The file contains the complete Java class, without abbreviated methods.

No unrelated changes were made.

The corrections have been applied, but I cannot confirm that all 71 tests pass without executing them in the OpenJPA project.
