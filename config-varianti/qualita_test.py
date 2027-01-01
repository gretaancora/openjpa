# Chiarezza e manutenibilita' delle suite generate per C_0 e per le varianti.
# Uso, dalla cartella principale del repository: python3 config-varianti/qualita_test.py
# Legge solo i sorgenti dei test: non li compila e non li esegue.
import re, glob, statistics
PK = {'parser': ('openjpa-persistence', 'org/apache/openjpa/persistence/XMLPersistenceMetaDataParser'),
      'versione': ('openjpa-jdbc', 'org/apache/openjpa/jdbc/meta/VersionMappingInfo')}
SUITE = {'LLM': ('LlmCoTTest', '{v}LlmCoTTest'),                        # nome della classe in C_0 e in una variante
         'RND': ('RandoopSupportoTest[0-9]', '{v}RandoopSupportoTest[0-9]'),
         'ES': ('_ESTest', '_{v}_ESTest')}
TOKEN = re.compile(r'"""(?:\\.|[^\\])*?"""|"(?:\\.|[^"\\\n])*"|\'(?:\\.|[^\'\\\n])*\'|/\*.*?\*/|//[^\n]*', re.S)
CONTROLLO = re.compile(r'\b(?:assert\w*|verify)\s*\(')                  # asserzioni di JUnit e verifiche di Mockito
ATTESA = re.compile(r'\bassertThrows\w*\s*\(|\bfail\s*\(')              # eccezione attesa: assertThrows oppure try, fail, catch

def muto(s, stringhe=True):                                             # toglie i commenti e, se richiesto, le stringhe
    return TOKEN.sub(lambda m: re.sub(r'[^\n]', ' ', m[0]) if m[0][0] == '/' or stringhe else m[0], s)

def metodi(s):                                                          # nome -> (annotazioni e commenti che lo precedono, corpo)
    m0, r = muto(s), []
    for m in re.finditer(r'(?m)^(?:  |    )(?=\w)(?:(?:public|protected|private|static|final)\s+)*[\w<>\[\], .?]+?\s+(\w+)\s*\([^)]*\)[^{;=]*\{', m0):
        i, n = m.end(), 1
        while n: n += {'{': 1, '}': -1}.get(m0[i], 0); i += 1
        prima = m0[:m.start()]                                          # fra il metodo precedente e questo
        r.append((m[1], s[max(prima.rfind('}'), prima.rfind(';')) + 1:m.start()], s[m.start():i]))
    return r

def misura(files):
    test, aiuti, righe = [], {}, 0
    for f in files:
        s = open(f).read(); righe += sum(1 for x in s.split('\n') if x.strip())
        for nome, testa, corpo in metodi(s):
            if '@Test' in testa: test.append((nome, testa, corpo))
            else: aiuti[nome] = corpo
    extra = {n: len(CONTROLLO.findall(muto(c))) for n, c in aiuti.items() if n.startswith('assert')}
    dati, linee = [], []
    for nome, testa, corpo in test:
        c = muto(corpo); l = [x.strip() for x in muto(corpo, False).split('\n') if x.strip()]
        controlli = sum(extra.get(re.match(r'\w+', x)[0], 1) for x in CONTROLLO.findall(c)) \
            + len(re.findall(r'\bfail\s*\(', c))
        dati.append((len(l), controlli, bool(ATTESA.search(c)), 'verify' in c and bool(re.search(r'\bverify\s*\(', c)),
                     '// Source' in testa, not re.fullmatch(r'test\d+', nome)))
        # righe con almeno un nome, senza i numeri che gli strumenti aggiungono alle variabili
        linee.append({re.sub(r'(?<=[A-Za-z])\d+\b', '', x) for x in l[1:] if re.search(r'\w{2}', x)})
    volte = {}
    for x in linee:
        for y in x: volte[y] = volte.get(y, 0) + 1
    tot = sum(map(len, linee))
    tutto = ''.join(muto(open(f).read()) for f in files)
    n = len(test)
    return dict(test=n, righe=righe, mediana=statistics.median(d[0] for d in dati), controlli=sum(d[1] for d in dati) / n,
                senza=sum(d[1] == 0 for d in dati), eccezioni=sum(d[2] for d in dati), verify=sum(d[3] for d in dati),
                source=sum(d[4] for d in dati), nomi=sum(d[5] for d in dati), mock=len(re.findall(r'(?<!\w)mock\s*\(', tutto)),
                reflection=len(re.findall(r'setAccessible\s*\(|getDeclaredMethod\s*\(|\.invoke\s*\(', tutto)),
                ripetute=100 * sum(volte[y] > 1 for x in linee for y in x) / tot)

COL = ['test', 'righe', 'mediana', 'controlli', 'senza', 'eccezioni', 'verify', 'mock', 'reflection', 'source', 'nomi', 'ripetute']
if __name__ == '__main__':
    print(f"{'suite':20}" + ''.join(f'{c:>11}' for c in COL))
    for classe, (modulo, base) in PK.items():
        for tipo, (n0, nv) in SUITE.items():
            for v in ('C0', 'C1', 'C2', 'C3', 'C4'):
                dove = 'src/test/java' if v == 'C0' else f'src/variants/{v.lower()}/test/java'
                files = sorted(glob.glob(f'{modulo}/{dove}/{base}' + (n0 if v == 'C0' else nv.format(v=v)) + '.java'))
                if not files or (classe == 'parser' and tipo == 'ES'): continue
                r = misura(files)
                print(f'{classe + " " + tipo + " " + v:20}' + ''.join(
                    f'{r[c]:11.1f}' if isinstance(r[c], float) else f'{r[c]:11}' for c in COL))
