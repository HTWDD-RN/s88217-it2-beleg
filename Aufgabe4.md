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

* ohne Restart-Marker: schon bei 1 % störend, ab 20–30 % geht der Zusammenhang verloren
* mit Restart-Markern: ab 2–5 % störende Balken, Zusammenhang bis 40–50 % erkennbar

### Bildverlust

Ein fehlendes RTP-Paket reicht für einen Bildverlust. Bei unabhängigen Verlusten gilt für `n` RTPs pro Bild und die Kanalverlustrate `Pe`:

* alle Pakete kommen an: `(1 - Pe)^n`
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

Start im Projektverzeichnis:

```bash
cd statistics
gnuplot rtp-fec-aufgabe4.gp
```

### Vergleich mit der Simulation

GUI-Werte nach wenigen Sekunden. Beeinträchtigt = fragmentiert + fehlend

| Kanalverlustrate | Empfangene RTPs | Bilder | Fragmentiert | Fehlend | Beeinträchtigte Bilder (Anteil) |
|---|---:|---:|---:|---:|---:|
| 2 % | 3089 | 139 | 50 | 2 | 52 (37,41 %) |
| 5 % | 3383 | 164 | 103 | 5 | 108 (65,85 %) |
| 10 % | 3128 | 168 | 140 | 18 | 158 (94,05 %) |
| 20 % | 3151 | 196 | 152 | 43 | 195 (99,49 %) |

Vergleich bei angenommenen 20 RTPs pro Bild:

* 2 % Paketverlust: 37,41 % gemessen, 33,24 % berechnet
* 10 % Paketverlust: 94,05 % gemessen, 87,84 % berechnet

Nur die fehlenden Bilder zu zählen wäre zu wenig: 1,44 % bzw. 10,71 %.

Die 17–21 RTPs pro Bild sind nur grob geschätzt. Die Bildgröße schwankt und der RTP-Zähler erfasst auch Pakete für Bilder im Jitterpuffer. Dazu kommen die kurze Messdauer und zufällige Verluste.
