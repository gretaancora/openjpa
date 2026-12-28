The failure occurs because OpenJPAConfigurationImpl(false) does not provide a configured metadata factory. The setup can be fixed without changing any tests by explicitly configuring PersistenceMetaDataFactory before creating the repository.

Replace only the setUp() method with:

@BeforeEach
void setUp() {
configuration = new OpenJPAConfigurationImpl(false);

    // Explicitly configure the JPA metadata factory.
    // This avoids requiring persistence.xml or external configuration files.
    configuration.setMetaDataFactory(
            PersistenceMetaDataFactory.class.getName());

    repository = configuration.newMetaDataRepositoryInstance();
    repository.setValidate(MetaDataRepository.VALIDATE_NONE);
    repository.setResolve(MetaDataModes.MODE_NONE);

    parser = new TestParser(configuration);
    parser.setRepository(repository);
    parser.setAnnotationParser(null);
    parser.setMode(MetaDataModes.MODE_META
            | MetaDataModes.MODE_MAPPING);
}


This preserves every test, input, and assertion. The only change is initializing the metadata factory before newMetaDataRepositoryInstance() attempts to configure the repository.