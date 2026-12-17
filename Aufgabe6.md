## Aufgabe 6 – Leistungsfähigkeit des FEC-Verfahrens

### 6.1 Parameterwahl

* eingestellte Kanalverlustrate: 10 %, k = 2
* 5063 RTPs empfangen, 619 verloren
* davon 464 korrigiert (ca. 74,96 %), 155 nicht korrigiert
* Ratio vor FEC: `0.110` (11,0 %), nach FEC: `0.028` (2,8 %)

### 6.2 Simulation

Restverluste laut GUI (Ratio nach FEC):

| Kanalverlustrate | k = 2 | k = 6 | k = 12 | k = 48 |
|---|---:|---:|---:|---:|
| 2 % | 0,1 % | 0,2 % | 1,2 % | 1,9 % |
| 5 % | 0,5 % | 1,8 % | 3,6 % | 5,0 % |
| 10 % | 2,0 % | 6,0 % | 8,8 % | 10,0 % |
| 20 % | 7,5 % | 14,5 % | 20,0 % | 20,0 % |
| 40 % | 26,5 % | 39,0 % | 40,0 % | 40,0 % |

Bei 10 % Paketverlust bleiben mit k = 2 nur 2 % übrig, mit k = 48 dagegen 10 %. In größeren Gruppen fehlen häufiger mehrere Pakete.

**Gnuplot-Diagramm für Aufgabe 6:** [rtp-fec-aufgabe6.gp](statistics/rtp-fec-aufgabe6.gp)

**Messwerte:** [result.txt](statistics/result.txt)

Messwerte bis 40 % Paketverlust, theoretische Kurven von 0 bis 1

Start im Projektverzeichnis:

```bash
cd statistics
gnuplot rtp-fec-aufgabe6.gp
```

### 6.3 Theoretische Betrachtung

Beispiel: k = 2, 10 % Paketverlust, unabhängige Verluste. Fehlt das erste Medienpaket, braucht man zur Korrektur das zweite und das FEC-Paket.

* beide anderen Pakete kommen an: `0,9 · 0,9 = 0,81`
* mindestens eins davon fehlt: `1 - 0,81 = 0,19`
* erstes Paket fehlt und ist nicht korrigierbar: `0,1 · 0,19 = 0,019` (1,9 %)

Allgemein für `k` Medienpakete, ein FEC-Paket und die Kanalverlustrate `Pe`:

* Restfehlerwahrscheinlichkeit: `Pr = Pe * (1 - (1 - Pe)^k)`
* Gnuplot: `p(x,k)=x*(1-(1-x)**k)`

Näherung für kleine Verlustraten: `Pr ≈ Pg * 2/k` ([Aufgabenstellung](Aufgabenstellung.md), Formel 3.7.3). `Pg` steht für die Wahrscheinlichkeit von mindestens zwei Verlusten in der Gruppe (Folie 11).

Berechnete Restfehlerraten mit der genauen Formel:

| Pe | k = 2 | k = 6 | k = 12 | k = 48 |
|---|---:|---:|---:|---:|
| 0.02 | 0.00079 | 0.00228 | 0.00431 | 0.01242 |
| 0.05 | 0.00488 | 0.01325 | 0.02298 | 0.04574 |
| 0.1 | 0.01900 | 0.04686 | 0.07176 | 0.09936 |
| 0.2 | 0.07200 | 0.14757 | 0.18626 | 0.20000 |
| 0.4 | 0.25600 | 0.38134 | 0.39913 | 0.40000 |

Bei 10 % Paketverlust (Messreihe aus 6.2):

* k = 2: 1,9 % berechnet, 2,0 % gemessen
* k = 12: ca. 7,2 % berechnet, 8,8 % gemessen

Mögliche Gründe: Zufall, Messdauer, tatsächliche Verlustrate weicht vom eingestellten Wert ab

Kleinere Gruppen korrigieren besser, kosten aber mehr Bandbreite. Pro `k` Medienpakete kommt ein FEC-Paket dazu (`1/k`).

| Gruppengröße | Zusätzlicher Overhead bezogen auf Medienpakete |
|---:|---:|
| 2 | 50 % |
| 6 | 16,67 % |
| 12 | 8,33 % |
| 48 | 2,08 % |

### 6.4 Bilddefektwahrscheinlichkeit

Wie in [Aufgabe 4](Aufgabe4.md), nur mit der Restfehlerrate `Pr` statt `Pe`:

`Pb ≈ 1 - (1 - Pr)^n`

`n` = RTPs pro Bild. Nur eine Näherung, weil die Restfehler in einer FEC-Gruppe voneinander abhängen.

Beispiel für 10 % Kanalverlustrate und k = 2:

| RTPs pro Bild | Ohne FEC | Mit FEC |
|---|---:|---:|
| 1 | 10,00 % | 1,90 % |
| 5 | 40,95 % | 9,15 % |
| 20 | 87,84 % | 31,86 % |

Bei 20 RTPs pro Bild sinkt die Bilddefektwahrscheinlichkeit mit FEC von ca. 88 % auf 32 %.

Im Diagramm entspricht ein RTP pro Bild der Restfehlerkurve für k = 2. Zusätzliche Kurven: `f(p(x,2),5)` und `f(p(x,2),20)`.
