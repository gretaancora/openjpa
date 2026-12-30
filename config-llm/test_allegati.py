# Esiti dei test allegati a Copilot su una variante; se qualcuno e' rosso prepara il messaggio di correzione.
# Uso: python3 test_allegati.py TEST_ALLEGATI CARTELLA_SUREFIRE [FILE_MESSAGGIO]
#   es: python3 config-llm/test_allegati.py config-llm/contesto/parser/c3_tests.txt openjpa-persistence/target/surefire-reports prompt.txt
import sys, re, glob, collections, xml.etree.ElementTree as ET

testo = open(sys.argv[1]).read()
classi = [(m.start(), m[1]) for m in re.finditer(r'^(?:public )?class (\w+)', testo, re.M)]
allegati = {([c for p, c in classi if p < m.start()][-1], m[1])
            for m in re.finditer(r'@(?:Test|ParameterizedTest)\b[\s\S]*?void (\w+)\(', testo)}

visti, gruppi = {}, collections.OrderedDict()              # gruppi: errore -> (traccia del primo test, test)
for f in sorted(glob.glob(f'{sys.argv[2]}/TEST-*.xml')):
    for t in ET.parse(f).getroot().iter('testcase'):
        k = t.get('classname').split('.')[-1], re.split(r'[({\[]', t.get('name'))[0]
        if k not in allegati: continue
        rosso = next((x for x in t if x.tag in ('failure', 'error')), None)
        visti[k] = visti.get(k, False) or rosso is not None  # un test parametrico e' rosso se lo e' un suo caso
        if rosso is None: continue
        righe = (rosso.text or '').split('\n')
        i = next((n for n, r in enumerate(righe) if r.startswith('\tat ')), len(righe))
        errore = re.sub(r'\S*[.$](\w+): ', r'\1: ', '\n'.join(righe[:i]).strip(), count=1)
        traccia = []
        for r in righe[i:]:
            if not r.startswith('\tat '): break
            if 'org.apache.openjpa.' in r and '$MockitoMock$' not in r and 'lambda$stretto' not in r: traccia.append(re.sub(r'\(\w+Test\.java:\d+\)', '', r.strip()))   # nei file allegati le righe dei test sono diverse
        g = gruppi.setdefault(errore, (traccia, collections.OrderedDict()))
        g[1].setdefault(k[0], []).append(k[1])

mancano = allegati - visti.keys()
if mancano: sys.exit(f'{len(mancano)} test allegati non eseguiti, per esempio {sorted(mancano)[0]}')
rossi = sum(visti.values())
print(f'Test allegati: {len(allegati)}, verdi {len(allegati) - rossi}, rossi {rossi}')
if rossi and len(sys.argv) > 3:
    out = [f'The class compiles, but {rossi} of the {len(allegati)} attached tests fail. '
           'These are the errors, each with one stack trace (OpenJPA lines only) and the tests that give it:']
    for errore, (traccia, test) in gruppi.items():
        out += ['', errore] + ['    ' + r for r in traccia]
        out += [f'Tests in {c}: ' + ', '.join(dict.fromkeys(n)) for c, n in test.items()]
    out += ['', 'Fix only what makes these tests fail. Reply with the complete source code of the class.']
    open(sys.argv[3], 'w').write('\n'.join(out) + '\n')
    print(f'Messaggio in {sys.argv[3]}: {len(gruppi)} errori diversi')
