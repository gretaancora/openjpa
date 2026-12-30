# Prepara i test di C_0 da allegare a Copilot insieme alla classe, un file per variante:
#   c2_tests.txt  black box originali (BB)
#   c3_tests.txt  BB + control flow (CF)
#   c4_tests.txt  BB + CF + suite estesa con il mutation testing (MT)
# Solo test verdi su C_0: chiedere a Copilot di superare un test rosso vorrebbe dire chiedergli di cambiare le
# funzionalita'. L'esito si legge dai report di Surefire dell'originale, non da un elenco scritto a mano.
# Le suite sono cumulative: un test gia' presente nella suite piu' recente (stesso metodo sotto test, stesso nome)
# non si ripete. I commenti si tolgono, perche' descrivono difetti e mutanti; il codice dei test non cambia.
# Uso, dalla cartella principale del repository, dopo aver eseguito le suite manuali su C_0:
#   python3 config-llm/prepara_test.py [CARTELLA_CON_I_REPORT_SUREFIRE]     (predefinita: i due moduli)
import sys, re, glob, os, collections, xml.etree.ElementTree as ET
CLASSI = {
    'parser': ('openjpa-persistence/src/test/java/org/apache/openjpa/persistence/XMLPersistenceMetaDataParser',
               ['StartSequenceGenerator', 'StartClass', 'StartCallback', 'ParseField']),
    'versione': ('openjpa-jdbc/src/test/java/org/apache/openjpa/jdbc/meta/VersionMappingInfo',
                 ['GetColumns', 'GetMultiTableColumns', 'SyncWith', 'SpansMultipleTables'])}
SUITE = {'c2': [''], 'c3': ['', 'WhiteBox'], 'c4': ['', 'WhiteBox', 'Mutation']}
NOMI = {'': 'black box', 'WhiteBox': 'control flow', 'Mutation': 'mutation testing'}
TOKEN = re.compile(r'"""(?:\\.|[^\\])*?"""|"(?:\\.|[^"\\\n])*"|\'(?:\\.|[^\'\\\n])*\'|/\*.*?\*/|//[^\n]*', re.S)

def senza_commenti(s):                                 # le stringhe restano intatte
    s = TOKEN.sub(lambda m: '' if m[0].startswith(('/*', '//')) else m[0], s)
    s = re.sub(r'[ \t]+\n', '\n', s)
    return re.sub(r'\n{3,}', '\n\n', s).strip() + '\n'

def esiti(cartelle):                                   # (classe, metodo di test) -> verde; un caso parametrico rosso basta
    r = {}
    for c in cartelle:
        for f in glob.glob(f'{c}/**/TEST-*.xml', recursive=True):
            for t in ET.parse(f).getroot().iter('testcase'):
                k = t.get('classname').split('.')[-1], re.match(r'\w+', t.get('name'))[0]
                r[k] = r.get(k, True) and t.find('failure') is None and t.find('error') is None
    return r

def test(s):                                           # nome -> (inizio, fine) nel testo, annotazioni comprese
    muto = TOKEN.sub(lambda m: ' ' * len(m[0]), s); r = {}
    for m in re.finditer(r'(?m)^    @(?:Test|ParameterizedTest)\b', muto):
        a = muto.rfind('\n\n', 0, m.start()) + 2       # prima del test c'e' sempre una riga vuota
        n = re.compile(r'\bvoid\s+(\w+)\s*\(').search(muto, m.end())
        r[n[1]] = a, re.compile(r'(?m)^    \}\n').search(muto, n.end()).end()
    return r

cartelle = sys.argv[1:] or ['openjpa-persistence/target/surefire-reports', 'openjpa-jdbc/target/surefire-reports']
verde = esiti(cartelle)
for gruppo, (base, metodi) in CLASSI.items():
    out = f'config-llm/contesto/{gruppo}'; os.makedirs(out, exist_ok=True)
    for variante, suite in SUITE.items():
        pezzi, conta, visti = [], collections.Counter(), collections.defaultdict(set)
        for tipo in reversed(suite):                   # dalla suite piu' recente, che contiene le versioni corrette
            for metodo in metodi:
                f = f'{base}{metodo}{tipo}Test.java'; classe = os.path.basename(f)[:-5]
                s = senza_commenti(open(f, encoding='utf-8').read()); tutti = test(s)
                mancano = [n for n in tutti if (classe, n) not in verde]
                if mancano: sys.exit(f'Nessun esito per {classe}: {mancano[:3]}. Eseguire prima le suite manuali su C_0.')
                tengo = [n for n in tutti if verde[classe, n] and n not in visti[metodo]]
                for n in sorted(set(tutti) - set(tengo), key=lambda n: -tutti[n][0]):
                    s = s[:tutti[n][0]] + s[tutti[n][1]:].lstrip('\n')
                visti[metodo] |= set(tengo); conta[NOMI[tipo]] += len(tengo)
                if tengo: pezzi.append((SUITE['c4'].index(tipo), metodi.index(metodo), f'// ===== {classe}.java =====\n{s}'))
        testo = '\n'.join(p[2] for p in sorted(pezzi))
        open(f'{out}/{variante}_tests.txt', 'w', encoding='utf-8').write(testo)
        print(f'{out}/{variante}_tests.txt: {sum(conta.values())} test, {len(testo.encode()) / 1000:.0f} KB ('
              + ', '.join(f'{v} {k}' for k, v in conta.items() if v) + ')')
