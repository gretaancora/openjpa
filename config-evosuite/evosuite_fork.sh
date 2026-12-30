#!/bin/bash
# Genera i test EvoSuite per le due classi sotto test, compilate con Java 17.
# Uso, dalla radice del repository: bash evosuite_fork.sh c1   (c0 = classi originali)
# Servono: $EVOSUITE (evosuite-1.2.0.jar), $JDK11 (cartella del JDK 11), $JVMDG (jvmdowngrader-1.3.5-all.jar).
set -euo pipefail
v=$1; V=${v^^}; T=target/evosuite
: "${EVOSUITE:?}" "${JDK11:?}" "${JVMDG:?}"

if [ $v = c0 ]; then VAR=; DEST=src/test/java; else VAR=-Dvariant=$v; DEST=src/variants/$v/test/java; fi

# clean: senza, resterebbe compilata la variante precedente. $VAR vale solo per i due moduli delle classi sotto test
mvn -q clean install -DskipTests -pl openjpa-persistence,openjpa-jdbc -am $VAR
mkdir -p $T/jar $T/j11
mvn -q dependency:build-classpath -Dmdep.outputFile=target/cp.txt -pl openjpa-persistence,openjpa-jdbc

# EvoSuite 1.2.0 legge solo bytecode fino a Java 11: si convertono i moduli del fork e l'API JPA 3.2.
for m in lib kernel jdbc persistence; do jar cf $T/jar/openjpa-$m.jar -C openjpa-$m/target/classes .; done
cp "$(tr ':' '\n' < openjpa-persistence/target/cp.txt | grep jakarta.persistence-api)" $T/jar/jpa.jar
TUTTI=$(ls $T/jar/*.jar | paste -sd:):$(cat openjpa-jdbc/target/cp.txt)
for j in $T/jar/*.jar; do
  java -jar "$JVMDG" -c 55 downgrade -cp "$TUTTI" -t "$j" "$T/j11/$(basename "$j")" > "$T/$(basename "$j").log" 2>&1
done
java -jar "$JVMDG" -c 55 debug downgradeApi $T/j11/jvmdg-api.jar > $T/api.log 2>&1

genera() { # modulo, classe
  local terze cp; mkdir -p $T/$1
  terze=$(tr ':' '\n' < openjpa-$1/target/cp.txt | grep -vE 'openjpa-|jakarta.persistence|junit|mockito|hamcrest|byte-buddy|jmock|opentest4j' | paste -sd:)
  cp=$(for x in openjpa-$1 openjpa-kernel openjpa-lib jpa jvmdg-api; do echo -n "$PWD/$T/j11/$x.jar:"; done)$terze
  JAVA_HOME="$JDK11" "$JDK11/bin/java" -cp "$EVOSUITE:$cp" org.evosuite.EvoSuite -class "$2" -projectCP "$cp" \
    -base_dir "$PWD/$T/$1" -Dreport_dir="$PWD/$T/$1/report" -Djunit_suffix="_${V}_ESTest" \
    -seed 0 -Dsearch_budget=${SECONDI:-60} -Dno_runtime_dependency=true \
    -Dvirtual_fs=false -Dvirtual_net=false -Dreplace_calls=false \
    -Dmock_if_no_generator=false -Dfilter_sandbox_tests=true > "$T/$1.log" 2>&1
  mkdir -p openjpa-$1/$DEST/$(dirname ${2//.//})
  cp $T/$1/evosuite-tests/${2//.//}_${V}_ESTest.java openjpa-$1/$DEST/$(dirname ${2//.//})/
  grep -E "Generated .* tests" "$T/$1.log"
}
genera jdbc org.apache.openjpa.jdbc.meta.VersionMappingInfo
genera persistence org.apache.openjpa.persistence.XMLPersistenceMetaDataParser
rm -rf .jvmdg   # cartella di appoggio di JvmDowngrader
