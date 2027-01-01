# Righe, rami e mutanti dei metodi sotto test, piu' i metodi che una variante ha estratto da essi.
# Uso: python3 config-varianti/misure_varianti.py CARTELLA [CARTELLA_C0]
# Le cartelle contengono gli artefatti jacoco-reports e pit-reports scompattati.
# Con CARTELLA_C0 conta anche metodi e classi interne che in C_0 non esistono (riga "nuovi").
import sys, glob, re, collections, xml.etree.ElementTree as ET
METODI = {
    'XMLPersistenceMetaDataParser': ['startSequenceGenerator', 'startClass', 'startCallback', 'parseField'],
    'VersionMappingInfo': ['getColumns', 'getSingleTable', 'getMultiTableColumns', 'syncWith', 'spansMultipleTables']}

def pulito(nome):                                      # la lambda conta nel suo metodo
    m = re.match(r'lambda\$(\w+)\$', nome)
    return m[1] if m else nome

def jacoco(cartella):                                  # (classe, classe interna, metodo) -> contatori
    r = collections.defaultdict(collections.Counter)
    for f in glob.glob(f'{cartella}/**/jacoco.xml', recursive=True):
        for c in ET.parse(f).getroot().iter('class'):
            classe, _, interna = c.get('name').split('/')[-1].partition('$')
            if classe in METODI:
                for m in c.iter('method'):
                    for x in m.iter('counter'):
                        k = r[classe, interna, m.get('name')]
                        k[x.get('type')] += int(x.get('covered'))
                        k[x.get('type') + '_T'] += int(x.get('covered')) + int(x.get('missed'))
    return r

def pit(cartella):
    r = collections.defaultdict(collections.Counter)
    for f in glob.glob(f'{cartella}/**/mutations.xml', recursive=True):
        for m in ET.parse(f).getroot().iter('mutation'):
            classe, _, interna = m.findtext('mutatedClass').split('.')[-1].partition('$')
            if classe in METODI:
                r[classe, interna, m.findtext('mutatedMethod')][m.get('status')] += 1
    return r

J, P = jacoco(sys.argv[1]), pit(sys.argv[1])
C0 = {(c, i, pulito(m)) for c, i, m in jacoco(sys.argv[2])} if len(sys.argv) > 2 else None
tot = collections.Counter()
for classe, metodi in METODI.items():
    righe = collections.defaultdict(collections.Counter)
    for dati, chiavi in ((J, None), (P, None)):
        for (c, i, m), v in dati.items():
            if c != classe: continue
            n = pulito(m)
            if not i and n in metodi:
                # JaCoCo riporta la lambda come metodo a parte: come nelle altre schede, conta solo per PIT
                if dati is P or m == n: righe[n].update(v)
            elif C0 is not None and (c, i, n) not in C0:
                righe['nuovi'].update(v); righe['nuovi']['_' + (i + '.' if i else '') + n] = 1
    parz = collections.Counter()
    for n in metodi + ['nuovi']:
        v = righe[n]
        if n == 'nuovi' and not v: continue
        u = v['KILLED'] + v['TIMED_OUT'] + v['MEMORY_ERROR']
        t = sum(x for k, x in v.items() if k in ('KILLED', 'TIMED_OUT', 'MEMORY_ERROR', 'SURVIVED', 'NO_COVERAGE', 'RUN_ERROR', 'NON_VIABLE'))
        r = dict(r=v['LINE'], rt=v['LINE_T'], b=v['BRANCH'], bt=v['BRANCH_T'], u=u, t=t, nc=v['NO_COVERAGE'])
        parz.update(r)
        print(f"{n:24} righe {r['r']}/{r['rt']}  rami {r['b']}/{r['bt']}  uccisi {u}/{t}  senza copertura {r['nc']}",
              ' '.join(k[1:] for k in v if k.startswith('_')))
    tot.update(parz)
    print(f"= {classe}: righe {parz['r']}/{parz['rt']}  rami {parz['b']}/{parz['bt']}  uccisi {parz['u']}/{parz['t']}\n")
print(f"TOTALE righe {tot['r']}/{tot['rt']}  rami {tot['b']}/{tot['bt']}  uccisi {tot['u']}/{tot['t']}"
      + (f" ({100 * tot['u'] / tot['t']:.1f}%)" if tot['t'] else ''))
