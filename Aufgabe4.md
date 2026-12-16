## Aufgabe 4 – Fehlerstatistik ohne Fehlerkorrektur

### Videoanzeige

| Paketverlustrate | Ohne Restart-Marker | Mit Restart-Markern |
|---|---|---|
| 1 % | Verlust spürbar, Video noch erkennbar | ab und zu Balken, Inhalt sehr gut erkennbar |
| 5 % | deutliche Störungen, teils fehlen ganze Bilder, unangenehm | viele Balken, ab und zu „Lost Image“, Inhalt trotzdem gut erkennbar |
| 10 % | häufiger „Lost Image“, starke Störungen, sehr unangenehm | häufiger „Lost Image“, viele Balken, Inhalt noch erkennbar |
| 25 % | fast ständig „Lost Image“, starke Farbfehler, kaum noch anzusehen | sehr oft „Lost Image“, viele Balken, Inhalt erkennbar |
| 50 % | kaum noch fehlerfreie Bilder, nicht mehr anzusehen | halber Bildschirm voller Balken, Inhalt noch ansatzweise erkennbar, kaum noch anzusehen |
| über 75 % | fast nur noch „Lost Image“ | fast nur noch „Lost Image“ oder überwiegend graue Balken |

* ohne Restart-Marker: ab 1 % schon zu störend, um das Video anderen zu zeigen, ab 20–30 % geht der Zusammenhang verloren
* mit Restart-Markern: ab 2–5 % störende Balken, Zusammenhang bis 40–50 % erkennbar

### Bildverlust

Fehlt ein RTP-Paket, zählt das Bild als verloren. Bei unabhängigen Verlusten kommen alle `n` Pakete mit der Wahrscheinlichkeit `(1 - Pe)^n` an. `Pe` ist die Kanalverlustrate.

* Bildverlustwahrscheinlichkeit: `Pb = 1 - (1 - Pe)^n`
* Gnuplot: `f(x,n)=1-(1-x)**n`

| RTPs pro Bild | 2 % Paketverlust | 10 % Paketverlust |
|---:|---:|---:|
| 1 | 2,00 % | 10,00 % |
| 2 | 3,96 % | 19,00 % |
| 5 | 9,61 % | 40,95 % |
| 10 | 18,29 % | 65,13 % |
| 20 | 33,24 % | 87,84 % |

**Gnuplot-Diagramm für Aufgabe 4:** [rtp-fec-aufgabe4.gp](statistics/rtp-fec-aufgabe4.gp)

Für die Übersicht haben wir die Gnuplot-Vorlage des Professors auf die Aufgaben 4 und 6 aufgeteilt. Hier sind die fünf theoretischen Kurven ohne FEC.

Start im Projektverzeichnis:

```bash
cd statistics
gnuplot rtp-fec-aufgabe4.gp
```

### Vergleich mit der Simulation

Die Werte haben wir nach einigen Sekunden aus der GUI abgelesen. Für den Anteil zählen wir fragmentierte und fehlende Bilder zusammen.

| Kanalverlustrate | Empfangene RTPs | Bilder | Fragmentiert | Fehlend | Beeinträchtigte Bilder (Anteil) |
|---|---:|---:|---:|---:|---:|
| 2 % | 3089 | 139 | 50 | 2 | 52 (37,41 %) |
| 5 % | 3383 | 164 | 103 | 5 | 108 (65,85 %) |
| 10 % | 3128 | 168 | 140 | 18 | 158 (94,05 %) |
| 20 % | 3151 | 196 | 152 | 43 | 195 (99,49 %) |

Ohne die fragmentierten Bilder wären es bei 2 % Paketverlust nur 2 von 139 (1,44 %) und bei 10 % nur 18 von 168 (10,71 %).

Vergleich mit der Rechnung für 20 RTPs pro Bild:

* 2 % Paketverlust: 37,41 % beeinträchtigte Bilder statt 33,24 %
* 10 % Paketverlust: 94,05 % statt 87,84 %

Die 17–21 RTPs pro Bild waren nur geschätzt. Die Bildgröße schwankt und die GUI zählt schon RTPs für Bilder im Jitterpuffer. Die genaue Anzahl pro Bild lässt sich so nicht ablesen. Auch die kurze Messdauer und zufällige Verluste können die Abweichungen erklären.
