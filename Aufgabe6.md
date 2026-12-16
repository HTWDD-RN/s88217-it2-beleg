## Aufgabe 6 – Leistungsfähigkeit des FEC-Verfahrens

### 6.1 Parameterwahl

* eingestellte Kanalverlustrate: 10 %, k = 2
* 5063 RTPs empfangen, 619 verloren
* davon 464 korrigiert (ca. 74,96 %), 155 nicht korrigiert
* Ratio vor FEC: `0.110` (11,0 %), nach FEC: `0.028` (2,8 %)

### 6.2 Bestimmung der Verlustraten mittels Simulation

Die Werte haben wir direkt aus der GUI abgelesen (Ratio nach FEC).

| Kanalverlustrate | k = 2 | k = 6 | k = 12 | k = 48 |
|---|---:|---:|---:|---:|
| 2 % | 0,1 % | 0,2 % | 1,2 % | 1,9 % |
| 5 % | 0,5 % | 1,8 % | 3,6 % | 5,0 % |
| 10 % | 2,0 % | 6,0 % | 8,8 % | 10,0 % |
| 20 % | 7,5 % | 14,5 % | 20,0 % | 20,0 % |
| 40 % | 26,5 % | 39,0 % | 40,0 % | 40,0 % |

Bei k = 2 werden auch bei höheren Verlustraten noch viele Pakete korrigiert. Bei k = 48 hilft FEC schon bei kleinen Verlustraten kaum. In größeren Gruppen fehlen häufiger mehrere Pakete.

**Gnuplot-Diagramm für Aufgabe 6:** [rtp-fec-aufgabe6.gp](statistics/rtp-fec-aufgabe6.gp)

**Messwerte:** [result.txt](statistics/result.txt)

Das Diagramm zeigt die gemessenen und berechneten Restfehlerraten für alle vier Gruppengrößen und die Bilddefektwahrscheinlichkeiten für k = 2. Die Messwerte reichen bis 40 % Kanalverlust, die theoretischen Kurven von 0 bis 1.

Start im Projektverzeichnis:

```bash
cd statistics
gnuplot rtp-fec-aufgabe6.gp
```

Beide Skripte sind noch ungetestet. Gnuplot war auf dem Rechner nicht installiert.

### 6.3 Theoretische Betrachtung

Beim XOR-Verfahren schützt ein Paritätspaket `k` Medienpakete. Fehlt mehr als eins der `k + 1` Pakete, lässt sich die Gruppe nicht mehr vollständig wiederherstellen.

Bei unabhängigen Paketverlusten und der Kanalverlustrate `Pe` gilt (FEC-Einführung, Folie 11):

* kein Paketverlust: `(1 - Pe)^(k+1)`
* genau ein Paketverlust: `(k+1) * Pe * (1 - Pe)^k`
* mehr als ein Verlust (Gruppenfehler): `Pg = 1 - (1 - Pe)^(k+1) - (k+1) * Pe * (1 - Pe)^k`

Für kleine Fehlerraten reicht `Pr ≈ Pg * dmin/k` (Formel 3.7.3 aus der [Aufgabenstellung](Aufgabenstellung.md)). Beim Parity-Check-Code gilt `dmin = 2`, also:

`Pr ≈ Pg * 2/k`

Für die genaue Restfehlerwahrscheinlichkeit `Pr` betrachten wir ein RTP-Paket. Es bleibt verloren, wenn es selbst und mindestens eins der übrigen `k` Pakete fehlen. Dazu zählt auch das Paritätspaket.

* `Pr = Pe * (1 - (1 - Pe)^k)`
* Gnuplot: `p(x,k)=x*(1-(1-x)**k)`

Die Formel gilt auch bei höheren Verlustraten:

| Pe | k = 2 | k = 6 | k = 12 | k = 48 |
|---|---:|---:|---:|---:|
| 0.02 | 0.00079 | 0.00228 | 0.00431 | 0.01242 |
| 0.05 | 0.00488 | 0.01325 | 0.02298 | 0.04574 |
| 0.1 | 0.01900 | 0.04686 | 0.07176 | 0.09936 |
| 0.2 | 0.07200 | 0.14757 | 0.18626 | 0.20000 |
| 0.4 | 0.25600 | 0.38134 | 0.39913 | 0.40000 |

Vergleich mit 6.2 bei 10 % Paketverlust:

* k = 2: fast gleich, theoretisch 1,9 %, gemessen 2,0 %
* k = 12: größere Abweichung, theoretisch ca. 7,2 %, gemessen 8,8 %

Mögliche Gründe: zufällige Verluste, Messdauer und Unterschiede zwischen eingestellter und tatsächlicher Verlustrate.

Kleine Gruppen korrigieren besser, haben aber mehr Overhead: ein FEC-Paket auf `k` Medienpakete, also `1/k`.

| Gruppengröße | Zusätzlicher Overhead bezogen auf Medienpakete |
|---:|---:|
| 2 | 50 % |
| 6 | 16,67 % |
| 12 | 8,33 % |
| 48 | 2,08 % |

### 6.4 Bilddefektwahrscheinlichkeit

Wie in [Aufgabe 4](Aufgabe4.md) reicht ein fehlendes Paket für einen Bilddefekt. Bei `n` RTPs pro Bild rechnen wir mit `Pr` statt `Pe`:

`Pb ≈ 1 - (1 - Pr)^n`

Das ist eine Näherung, weil die Restfehler in einer FEC-Gruppe nicht unabhängig sind.

Beispiel für 10 % Kanalverlustrate und k = 2:

| RTPs pro Bild | Ohne FEC | Mit FEC |
|---|---:|---:|
| 1 | 10,00 % | 1,90 % |
| 5 | 40,95 % | 9,15 % |
| 20 | 87,84 % | 31,86 % |

Mit mehr RTPs pro Bild steigt die Wahrscheinlichkeit für einen Bilddefekt. Bei 20 RTPs senkt FEC sie von ca. 88 % auf 32 %.

Für ein RTP pro Bild gilt die Restfehlerkurve für k = 2. Für 5 und 20 RTPs nutzt Gnuplot `f(p(x,2),5)` und `f(p(x,2),20)`.
