# Confronta gli smell di C_0 con quelli di una variante, a partire dai JSON di SonarCloud (api/issues/search).
# Uso: python3 confronta_smell.py C0.json C0.java VARIANTE.json VARIANTE.java
# Due smell sono lo stesso se hanno la stessa regola, stanno nello stesso metodo e hanno lo stesso messaggio, senza
# contare i numeri (righe, complessita') e il trattino basso iniziale dei campi, che Copilot toglie.
import sys, json, re, collections
FIRMA = re.compile(r'^(?: {4}|\t)(?!\s|/|\*|@|\})[^=;]*?\b(\w+)\s*\(')

def metodi(f):                                         # riga -> metodo che la contiene
    r, m = {}, None
    for i, riga in enumerate(open(f, encoding='utf-8'), 1):
        if m is None and (x := FIRMA.match(riga)): m = x[1]
        if m: r[i] = m
        if re.match(r'(?: {4}|\t)?\}', riga) or (m and riga.rstrip().endswith(';') and re.match(r'(?: {4}|\t)\S', riga)): m = None
    return r

def leggi(js, java):
    d = json.load(open(js, encoding='utf-8'))
    if d['total'] != len(d['issues']): sys.exit(f"{js}: scaricati {len(d['issues'])} su {d['total']}")
    dove, r = metodi(java), collections.defaultdict(list)
    for x in d['issues']:
        msg = re.sub(r'\d+', '#', re.sub(r'\b_(?=[a-z])', '', x['message']))
        regola = x['rule'].split(':')[1]               # S1192 indica la prima stringa ripetuta: il metodo puo' cambiare
        r[regola, '-' if regola == 'S1192' else dove.get(x.get('line'), '-'), msg].append(x)
    return r

def confronta(a, b):
    rimossi, rimasti, nuovi = [], [], []
    for k in a.keys() | b.keys():
        n = min(len(a.get(k, ())), len(b.get(k, ())))
        rimasti += b.get(k, [])[:n]; rimossi += a.get(k, [])[n:]; nuovi += b.get(k, [])[n:]
    return rimossi, rimasti, nuovi

if __name__ == '__main__':
    gruppi = confronta(leggi(*sys.argv[1:3]), leggi(*sys.argv[3:5]))
    CAT = {'INTENTIONAL': 'intenzionalita', 'CONSISTENT': 'coerenza', 'ADAPTABLE': 'adattabilita', 'RESPONSIBLE': 'responsabilita'}
    print(f"{'':16}{'rimossi':>9}{'rimasti':>9}{'nuovi':>9}")
    for c, nome in CAT.items():
        print(f'{nome:16}' + ''.join(f"{sum(x['cleanCodeAttributeCategory'] == c for x in g):9}" for g in gruppi))
    print(f"{'totale':16}" + ''.join(f'{len(g):9}' for g in gruppi))
    print(f"\nTra i nuovi: {sum(x['type'] == 'BUG' for x in gruppi[2])} segnalati come bug.\n")
    regole = [collections.Counter(x['rule'].split(':')[1] for x in g) for g in gruppi]
    for r in sorted(set().union(*regole), key=lambda r: int(r[1:])): print(f'{r:16}' + ''.join(f'{c[r]:9}' for c in regole))
