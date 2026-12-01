## Aufgabe 4

### Videoanzeige
| Verlustrate  | ohne Restart-Marker  |  mit Restart-Marker |
|---|---|---|
| 1%  | Verlust spürbar, aber Video noch erkennbar | ab und zu Balken, Inhalt sehr gut erkennbar |
| 5%  |  Verlust sehr deutlich, teilweise ganze Frames, nicht angenehm | viele Balken, ab und zu "Lost Image", Inhalt trotzdem gut erkennbar |
| 10%  | "Lost Image" häufiger, sehr unangenehm, starke Störung | "Lost Image" häufiger, viele Balken, Inhalt noch erkennbar |
| 25%  | "Lost Image" fast konstant, Farben kaputt, fast unschaubar | "Lost Image" sehr oft, viele Balken, Inhalt erkennbar |
| 50%  | kaum richtiges Material, unschaubar | Hälfte des Bildschirms voller Balken, Inhalt dezent erkennbar, aber fast unschaubar |
| >75%  | fast nur noch "Lost Image" | fast nur noch "Lost Image" oder überwiegend graue Balken |

### Grenze
* ohne Restart-Marker: ab 1% schon nicht zumutbar für Fremde, ab 20-30% geht der Kontext verloren
* mit Restart-Markern: ab 2-5% irritierend, bis 40-50% ist der Kontext noch erkennbar

### Bildverlust

Ein Bild gilt als verloren, wenn mindestens ein RTP-Paket des Bildes fehlt. Die Gegenwahrscheinlichkeit ist, dass alle Pakete ankommen.

* Formel: Bild-Verlust-Wahrscheinlichkeit = 1 - (1 - Paket-Verlust-Wahrscheinlichkeit) ^ Anzahl Pakete
* f(x,n)=1-(1-x)**n

| RTPs pro Bild | 2% Paketverlust | 10% Paketverlust |
|---|---|---|
| 1 | 2,00% | 10,00% |
| 2 | 3,96% | 19,00% |
| 5 | 9,61% | 40,95% |
| 10 | 18,29% | 65,13% |
| 20 | 33,24% | 87,84% |

### Vergleich

Die Werte wurden nach einigen Sekunden direkt aus der GUI abgelesen. Dabei hatten wir ungefähr 17-21 RTP-Pakete pro Bild. Das ist nur ein ungefährer Wert, weil nicht jedes Bild gleich groß ist und die Messung während der Übertragung gestoppt wurde.

| RTP-Verlustrate | RTPs | Bilder | fragmentiert | verloren | beeinträchtigte Bilder |
|---|---:|---:|---:|---:|---:|
| 2% | 3089 | 139 | 50 | 2 | 52 = 37% |
| 5% | 3383 | 164 | 103 | 5 | 108 = 66% |
| 10% | 3128 | 168 | 140 | 18 | 158 = 94% |
| 20% | 3151 | 196 | 152 | 43 | 195 = 99% |

Die 37%, 66%, 94% und 99% sind der Anteil von fragmentierten und vollständig verlorenen Bildern. Nach der Aufgabenstellung zählen beide Fälle als Bildverlust, weil schon ein fehlendes RTP-Paket reicht.

Nur vollständig verlorene Bilder ergeben bei 2%: 2 von 139 = ca. 1,5% und bei 10%: 18 von 168 = ca. 11%. Diese Werte standen zuerst als tatsächlicher Bildverlust in der Messung, passen aber nicht zur Definition der Aufgabe.

Bei 2% liegen die 37% ungefähr bei den theoretischen Werten für viele RTPs pro Bild. Bei 10% sind die 94% etwas höher als die Rechnung für 17-21 RTPs. Die Paketanzahl pro Bild war nur abgelesen, außerdem war die Messung relativ kurz. Deshalb sind kleine Abweichungen zu erwarten.




