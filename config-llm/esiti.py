# Confronta test per test gli esiti di due esecuzioni: C_0 e una variante.
# Uso: python3 esiti.py CARTELLA_C0 CARTELLA_VARIANTE   (artefatti surefire-reports scompattati)
import sys, glob, re, collections, xml.etree.ElementTree as ET
SUITE = (('ESTest', 'ES'), ('Llm', 'LLM'), ('RandoopSupportoError', 'RND errori'), ('RandoopSupporto', 'RND supporto'),
         ('Randoop', 'RND'), ('MutationTest', 'MT'), ('WhiteBoxTest', 'CF'), ('', 'BB'))

def esiti(cartella):                                   # (classe di test, test) -> (suite, None se verde o motivo del rosso)
    r, visti = {}, collections.Counter()
    for f in sorted(glob.glob(f'{cartella}/**/TEST-*.xml', recursive=True)):
        for t in ET.parse(f).getroot().iter('testcase'):
            if t.find('skipped') is not None: continue
            classe, k = t.get('classname').split('.')[-1], None
            visti[classe, t.get('name')] += 1          # test parametrici con lo stesso nome: li distingue la posizione
            for x in t:
                if x.tag in ('failure', 'error'):
                    testo = x.get('message') or (x.text or '').split('\n')[0]
                    testo = re.sub(r'(hashCode: |@)[0-9a-f]+', r'\1…', ' '.join(testo.split()))   # cambiano a ogni esecuzione
                    k = f"{(x.get('type') or '').split('.')[-1]}: {testo[:160]}"
            r[classe, t.get('name'), visti[classe, t.get('name')]] = (next(s for p, s in SUITE if p in classe), k)
    return r

a, b = esiti(sys.argv[1]), esiti(sys.argv[2])
tab, cambi = collections.defaultdict(collections.Counter), []
for k in a.keys() & b.keys():
    (s, x), y = a[k], b[k][1]
    c = 'parser' if k[0].startswith('XML') else 'versione'
    tipo = f"{'rosso' if x else 'verde'} -> {'rosso' if y else 'verde'}"
    tab[c, s][tipo] += 1
    if bool(x) != bool(y) or (x and x != y): cambi.append((tipo, c, s, k[0], k[1], x, y))
col = ['verde -> verde', 'rosso -> rosso', 'verde -> rosso', 'rosso -> verde']
print(f"{'':22}" + ''.join(f'{t:>16}' for t in col))
for k in sorted(tab): print(f"{k[0]:9}{k[1]:13}" + ''.join(f'{tab[k][t]:16}' for t in col))
print(f'\nSolo in C_0: {len(a.keys() - b.keys())}. Solo nella variante: {len(b.keys() - a.keys())}.')
for t in ('verde -> rosso', 'rosso -> verde', 'rosso -> rosso'):
    righe = sorted(x for x in cambi if x[0] == t)
    if righe: print(f"\n== {t}{' con un motivo diverso' if t == 'rosso -> rosso' else ''} ({len(righe)})")
    for _, c, s, classe, nome, x, y in righe:
        print(f'[{s}] {classe}.{nome}' + (f'\n    C_0:      {x}' if x else '') + (f'\n    variante: {y}' if y else ''))
