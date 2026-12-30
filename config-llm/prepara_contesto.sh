#!/bin/bash
# Crea i file di contesto da allegare a Copilot, a partire dal codice del repository.
# Copilot accetta al massimo 3 allegati: per ogni classe crea code.txt, api.txt, api_class.txt e spec.txt,
# di cui ogni prompt usa al massimo tre.
# Uso, dalla cartella principale del repository: bash config-llm/prepara_contesto.sh [variante]
# Con una variante (c1, c2...) la classe sotto test e' quella di src/variants e i file vanno in contesto/<variante>.
# Serve un JDK 17 o superiore (java, non solo il JRE) e la rete per scaricare la specifica.
set -euo pipefail

QUI=$(cd "$(dirname "$0")" && pwd)
VARIANTE=${1:-}
OUT=$QUI/contesto${VARIANTE:+/$VARIANTE}
TMP=$(mktemp -d)
trap 'rm -rf "$TMP"' EXIT
rm -rf "$OUT"
mkdir -p "$OUT/parser" "$OUT/versione"

JDBC=openjpa-jdbc/src/main/java/org/apache/openjpa/jdbc
KERNEL=openjpa-kernel/src/main/java/org/apache/openjpa
LIB=openjpa-lib/src/main/java/org/apache/openjpa/lib
PERS=openjpa-persistence/src/main/java/org/apache/openjpa/persistence
XSD=openjpa-persistence/src/main/resources/org/apache/openjpa/persistence/orm_3_2.xsd.rsrc
PARSER=$PERS/XMLPersistenceMetaDataParser.java
VERSIONE=$JDBC/meta/VersionMappingInfo.java
if [ -n "$VARIANTE" ]; then
  PARSER=${PARSER/src\/main/src\/variants\/$VARIANTE\/main}
  VERSIONE=${VERSIONE/src\/main/src\/variants\/$VARIANTE\/main}
fi
MANUALE=openjpa-project/src/docs/asciidoc
JPA=https://raw.githubusercontent.com/jakartaee/persistence/3.2-3.2.0-RELEASE

JAVA=${JAVA_HOME:+$JAVA_HOME/bin/}java
api() { "$JAVA" "$QUI/EstraiApi.java" "$@" 2> "$TMP/err" || { cat "$TMP/err" >&2; exit 1; }; }

scarica() { curl -fsSL "$JPA/$1" -o "$TMP/$(basename "$1")"; }

# Stampa una sezione AsciiDoc: dal titolo indicato fino al titolo successivo di livello uguale o superiore.
sezione() { # file, titolo, eventuale titolo a cui fermarsi
  awk -v t="$2" -v stop="${3:-}" '
    /^=+ / { l = index($0, " ") - 1; n = $0; sub(/^=+ /, "", n); sub(/ *\[\[.*$/, "", n)
             if (p && (l <= liv || (stop != "" && n == stop))) exit
             if (!p && n == t) { p = 1; liv = l } }
    p { print; r++ }
    END { if (!r) { print "Sezione non trovata: " t > "/dev/stderr"; exit 1 } }' "$1"
  echo
}

# Stampa i tipi indicati dello schema orm_3_2.xsd.
tipi() {
  for t in "$@"; do
    awk -v t="$t" '$0 ~ "<xsd:(complexType|simpleType) name=\"" t "\"" { p = 1 }
      p { print; r++ } p && /<\/xsd:(complexType|simpleType)>/ { exit }
      END { if (!r) { print "Tipo non trovato: " t > "/dev/stderr"; exit 1 } }' "$XSD"
  done
}

# Divide un file in parti: ogni parte comincia dal commento Javadoc che precede la riga trovata.
dividi() { # file, prefisso di uscita, espressioni che aprono la parte 2, 3...
  local f=$1 pre=$2 da=1 n=1 r; shift 2
  for e in "$@"; do
    r=$(grep -nE -m1 "$e" "$f" | cut -d: -f1) || { echo "Non trovato in $f: $e" >&2; exit 1; }
    r=$(head -n "$r" "$f" | grep -n '^    /\*\*' | tail -1 | cut -d: -f1)
    sed -n "${da},$((r - 1))p" "$f" > "${pre}_part$n.java"
    da=$r; n=$((n + 1))
  done
  sed -n "${da},\$p" "$f" > "${pre}_part$n.java"
}

# Un file intero, con la sua intestazione.
intero() { echo "// ===== $(basename "$1") ====="; cat "$1"; echo; }

for c in ch02-entities ch03-entity-operations ch04-query-language ch11-metadata-for-or-mapping \
         ch12-xml-or-mapping-descriptor; do
  scarica "spec/src/main/asciidoc/$c.adoc"
done
scarica api/src/main/java/jakarta/persistence/SequenceGenerator.java
scarica api/src/main/java/jakarta/persistence/Entity.java

# ---------------------------------------------------------------- XMLPersistenceMetaDataParser
P=$OUT/parser

# Codice: per prima la parte della classe con i 4 metodi sotto test, poi il resto e le superclassi.
dividi "$PARSER" "$TMP/parser" \
  '^    protected boolean startClass\(' '^    private void storeCallbacks\('
{
  for n in 2 1 3; do
    echo "// ===== XMLPersistenceMetaDataParser.java, part $n of 3 ====="
    cat "$TMP/parser_part$n.java"
  done
  intero $LIB/meta/CFMetaDataParser.java
  intero $LIB/meta/XMLMetaDataParser.java
} > "$P/code.txt"

# La stessa classe e le superclassi, solo firme e Javadoc (per Z2).
api "$PARSER+startCallback,parseField" $LIB/meta/CFMetaDataParser.java \
  $LIB/meta/XMLMetaDataParser.java > "$P/api_class.txt"

# Collaboratori, solo firme e Javadoc.
api $KERNEL/meta/{SequenceMetaData,ClassMetaData,FieldMetaData,MetaDataModes,AccessCode}.java \
  $LIB/meta/SourceTracker.java $KERNEL/meta/{MetaDataRepository,LifecycleMetaData}.java \
  $KERNEL/event/{LifecycleEvent,LifecycleCallbacks,MethodLifecycleCallbacks,BeanLifecycleCallbacks}.java \
  $KERNEL/conf/{OpenJPAConfigurationImpl,CallbackOptions}.java $KERNEL/cdi/EntityListenerFactory.java \
  $PERS/PersistenceMetaDataFactory.java "$PERS/AnnotationPersistenceMetaDataParser.java:<init>,setRepository" \
  "$LIB/conf/Configurations.java:getClassName,getProperties,getPlugin" $LIB/log/Log.java \
  > "$P/api.txt"

# Specifica: le stesse fonti usate come oracolo nei test black box.
{
  echo "##### Jakarta Persistence 3.2, chapter 2"
  sezione "$TMP/ch02-entities.adoc" "Access Type"
  echo "##### Jakarta Persistence 3.2, chapter 3"
  sezione "$TMP/ch03-entity-operations.adoc" "Entity Listeners and Callback Methods"
  echo "##### Jakarta Persistence 3.2, chapter 4"
  sezione "$TMP/ch04-query-language.adoc" "Naming"
  sezione "$TMP/ch04-query-language.adoc" "Identifiers"
  echo "##### Jakarta Persistence 3.2, chapter 12"
  sezione "$TMP/ch12-xml-or-mapping-descriptor.adoc" "XML Overriding Rules"
  echo "##### Jakarta Persistence 3.2, Javadoc"
  api "$TMP/SequenceGenerator.java" "$TMP/Entity.java"
  echo "##### XML schema orm_3_2.xsd"
  awk '/<xsd:element name="entity-mappings">/ { p = 1 } p { print } p && /^  <\/xsd:element>/ { exit }' $XSD
  tipi persistence-unit-metadata persistence-unit-defaults sequence-generator entity mapped-superclass \
    embeddable access-type entity-listeners entity-listener pre-persist post-persist pre-remove post-remove \
    pre-update post-update post-load attributes embeddable-attributes id basic version transient
  echo
  echo "##### OpenJPA manual"
  sezione $MANUALE/jpa_overview_mapping.adoc "Sequence Generator"
  sezione $MANUALE/ref_guide_runtime.adoc "Generators"
  sezione $MANUALE/ref_guide_conf.adoc "openjpa.Callbacks"
} > "$P/spec.txt"

# ---------------------------------------------------------------- VersionMappingInfo
V=$OUT/versione

{
  intero "$VERSIONE"
  intero $JDBC/meta/MappingInfo.java
} > "$V/code.txt"

api "$VERSIONE" $JDBC/meta/MappingInfo.java > "$V/api_class.txt"

api $JDBC/meta/{Version,VersionStrategy,Strategy,ClassMapping,ClassMappingInfo,MappingRepository}.java \
  $JDBC/meta/strats/{SuperclassVersionStrategy,NoneVersionStrategy,NumberVersionStrategy}.java \
  $JDBC/meta/MappingDefaults.java > "$V/api.txt"
# DBDictionary e' enorme: solo i metodi che MappingInfo chiama.
DIZ=$(grep -oE '(dict|getDBDictionary\(\))\.[a-zA-Z]+\(' $JDBC/meta/MappingInfo.java | sed 's/.*\.//; s/(//' | sort -u | paste -sd,)
api $JDBC/schema/{Column,ColumnIO,Table,Schema,SchemaGroup,Index,LocalConstraint,Constraint}.java $JDBC/identifier/DBIdentifier.java \
  $JDBC/conf/JDBCConfigurationImpl.java $KERNEL/conf/OpenJPAConfigurationImpl.java \
  $KERNEL/meta/NoneMetaDataFactory.java "$JDBC/sql/DBDictionary.java:<init>,$DIZ" >> "$V/api.txt"

{
  echo "##### Jakarta Persistence 3.2, chapter 2"
  sezione "$TMP/ch02-entities.adoc" "Entity Versions"
  echo "##### Jakarta Persistence 3.2, chapter 11"
  sezione "$TMP/ch11-metadata-for-or-mapping.adoc" "Column Annotation"
  sezione "$TMP/ch11-metadata-for-or-mapping.adoc" "Version Annotation"
  echo "##### OpenJPA manual"
  sezione $MANUALE/ref_guide_mapping.adoc "Surrogate Version Mapping"
  sezione $MANUALE/ref_guide_mapping.adoc "Mapping Defaults"
  sezione $MANUALE/ref_guide_mapping.adoc "Using the Mapping Tool"
} > "$V/spec.txt"

echo "Creati in $OUT (dimensioni in byte):"
wc -c "$P"/* "$V"/* | sed "s#$OUT/##"
