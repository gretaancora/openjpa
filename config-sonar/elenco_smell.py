# Trasforma la diagnostica di SonarCloud nell'elenco da allegare a Copilot: una riga per smell, in ordine di riga.
# Uso: python3 config-sonar/elenco_smell.py ISSUES.json SORGENTE.java > smell.txt
# ISSUES.json e' la risposta di api/issues/search per quel file. I messaggi sono quelli di SonarCloud, senza modifiche;
# "related lines" sono le posizioni secondarie che SonarCloud mostra insieme allo smell.
import sys, json, re, os
FIRMA = re.compile(r'^    (?! |/|\*|@|\})[^=;]*?\b(\w+)\s*\(')

def metodi(f):                                         # riga -> metodo che la contiene (membri rientrati di 4 spazi)
    r, m = {}, None
    for i, riga in enumerate(open(f, encoding='utf-8'), 1):
        if m is None and (x := FIRMA.match(riga)): m = x[1]
        if m: r[i] = m
        if riga.startswith('    }') or (m and riga.rstrip().endswith(';') and re.match(r'    \S', riga)): m = None
    return r

dati = json.load(open(sys.argv[1], encoding='utf-8'))
if dati['total'] != len(dati['issues']): sys.exit(f"Scaricati {len(dati['issues'])} smell su {dati['total']}")
dove = metodi(sys.argv[2])
print(f"SonarCloud diagnostic of {os.path.basename(sys.argv[2])}: {dati['total']} smells\n")
for x in sorted(dati['issues'], key=lambda x: (x.get('line', 0), x['rule'])):
    n = x.get('line')
    altre = sorted({l['textRange']['startLine'] for f in x['flows'] for l in f['locations']} - {n})
    print(f"- line {n}" + (f", method {dove[n]}" if n in dove else '') + f", {x['rule']}: {x['message']}"
          + (f" [related lines: {', '.join(map(str, altre))}]" if altre else ''))
