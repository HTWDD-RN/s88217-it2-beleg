## Aufgabe 6

### 6.1 Parameterwahl

* Verlustrate von 10%, k = 2
* 5063 RTPs, 619 verloren, 464 korrigiert, 155 nicht korrigiert
* Ratio vor FEC: 0.110, nach FEC: 0.028

Von den 619 verlorenen Paketen konnten 464 korrigiert werden.
Das entspricht ca. 75%. Die tatsächliche Verlustrate konnte
durch FEC von 11% auf 2,8% reduziert werden.

### 6.2 Bestimmung der Verlustraten mittels Simulation

| Drop Rate | k=2 | k=6 | k=12 | k=48 |
|---|---:|---:|---:|---:|
| 0.02 | 0.001 | 0.002 | 0.012 | 0.019 |
| 0.05 | 0.005 | 0.018 | 0.036 | 0.05 |
| 0.1 | 0.02 | 0.06 | 0.088 | 0.1 |
| 0.2 | 0.075 | 0.145 | 0.2 | 0.2 |
| 0.4 | 0.265 | 0.39 | 0.4 | 0.4 |

Die Werte wurden direkt aus der GUI abgelesen (Ratio nach FEC)
und werden in Gnuplot dargestellt.

Bei k=2 werden auch bei höheren Verlustraten noch viele Pakete
korrigiert. Bei k=48 ist schon bei kleinen Verlustraten kaum
eine Verbesserung zu erkennen. Je größer k ist, desto höher
ist die Wahrscheinlichkeit, dass mehrere Pakete innerhalb
einer Gruppe verloren gehen.

### 6.3 Theoretische Betrachtung

Beim XOR-Verfahren werden k Medienpakete durch ein zusätzliches
Paritätspaket geschützt (p=1). Insgesamt werden also k+1 Pakete
pro Gruppe übertragen. Geht mehr als ein Paket innerhalb dieser
Gruppe verloren, ist keine vollständige Rekonstruktion mehr möglich.

Nach Folie 11 der Vorlesung FEC-Einführung ergibt sich unter
der Annahme unabhängiger Paketverluste folgende Formel für
die Gruppenfehlerwahrscheinlichkeit:

* Kein Paketverlust: (1-Pe)^(k+1)
* Genau ein Paketverlust: (k+1) * Pe * (1-Pe)^k
* Gruppenfehler: Pg = 1 - ((1-Pe)^(k+1) + (k+1)*Pe*(1-Pe)^k)

Da wir die Paketverlustwahrscheinlichkeit und nicht die
Gruppenfehlerwahrscheinlichkeit benötigen, kann diese für
kleine Fehlerraten nach Formel 3.7.3 angenähert werden:

* dmin = 2 (Parity-Check-Code)
* Pr ≈ Pg * dmin/k
* Pr ≈ Pg * 2/k

Eine genauere Berechnung ist möglich, wenn man ein einzelnes
RTP-Paket betrachtet. Dieses kann nicht rekonstruiert werden,
wenn es selbst und mindestens eines der übrigen k Pakete
(einschließlich des Paritätspakets) verloren gehen.

* Pr = Pe * (1-(1-Pe)^k)
* Gnuplot: p(x,k)=x*(1-(1-x)**k)

Diese Formel wird für die theoretischen Werte im Diagramm
verwendet, da sie auch bei höheren Verlustraten gültig ist.

| Drop Rate | k=2 | k=6 | k=12 | k=48 |
|---|---:|---:|---:|---:|
| 0.02 | 0.00079 | 0.00228 | 0.00431 | 0.01242 |
| 0.05 | 0.00488 | 0.01325 | 0.02298 | 0.04574 |
| 0.1 | 0.01900 | 0.04686 | 0.07176 | 0.09936 |
| 0.2 | 0.07200 | 0.14757 | 0.18626 | 0.20000 |
| 0.4 | 0.25600 | 0.38134 | 0.39913 | 0.40000 |

#### Vergleich

Die theoretischen Werte stimmen in ihrer Tendenz mit den
gemessenen Werten überein. Bei 10% Paketverlust und k=2
liegt der theoretische Wert bei 1,9% und der gemessene
Wert aus 6.2 bei 2%.

Bei k=12 sind die Abweichungen teilweise größer.
Bei 10% Paketverlust wurden 8,8% gemessen, theoretisch
ergeben sich ca. 7,2%.

Die Abweichungen können durch zufällige Paketverluste,
die Dauer der Messung und Unterschiede zwischen der
eingestellten und tatsächlichen Verlustrate entstehen.

Kleine Gruppengrößen haben eine bessere Fehlerkorrektur,
dafür aber auch einen höheren Overhead (p/k).

| Gruppengröße | Overhead |
|---|---:|
| k=2 | 50% |
| k=6 | 16,67% |
| k=12 | 8,33% |
| k=48 | 2,08% |

### 6.4 Bilddefektwahrscheinlichkeit

Wie in Aufgabe 4 gilt ein Bild als verloren, wenn mindestens
ein RTP-Paket des Bildes fehlt. Bei FEC wird anstelle der
Kanalverlustrate die Restfehlerwahrscheinlichkeit nach FEC
verwendet.

* Ohne FEC: f(x,n)=1-(1-x)**n
* Mit FEC: b(x,k,n)=1-(1-p(x,k))**n
* n = Anzahl der RTP-Pakete pro Bild

Beispiel für 10% Kanalverlustrate und k=2:

| RTPs pro Bild | ohne FEC | mit FEC |
|---|---:|---:|
| 1 | 10,00% | 1,90% |
| 5 | 40,95% | 9,15% |
| 20 | 87,84% | 31,86% |

Je mehr RTP-Pakete ein Bild enthält, desto höher ist die
Wahrscheinlichkeit eines Bilddefekts. Durch FEC kann diese
deutlich reduziert werden. Bei 20 RTPs pro Bild sinkt die
theoretische Bilddefektwahrscheinlichkeit von ca. 88% auf 32%.

Die Rechnung mit FEC ist nur eine Näherung, da die
Restfehler innerhalb einer FEC-Gruppe nicht unbedingt
unabhängig voneinander sind.


