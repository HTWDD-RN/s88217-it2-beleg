## Aufgabe 7 – Generierung von Restart-Markern

```bash
jpegtran -restart 1 -copy none -outfile restart.jpg original.jpg
```

* `-restart 1`: Restart-Marker zwischen den MCU-Zeilen
* `-copy none`: keine Metadaten vom Ausgangsbild übernehmen

Fehler mit dem Hexeditor in beide JPEGs eingefügt:

| Ohne Restart-Marker | Mit Restart-Markern |
|---|---|
| ![JPEG ohne Restart-Marker mit grauer unterer Bildhälfte](images/htw-0080.jpeg) | ![JPEG mit Restart-Markern und einem gestörten Streifen im unteren Bildbereich](images/restart.jpg) |
| ab etwa der Bildmitte alles grau | unten ein gestörter Streifen, darunter Bildinhalt wieder erkennbar |

Ohne Marker kann sich der Fehler bis zum Bildende ausbreiten. Am nächsten intakten Restart-Marker kann der Decoder wieder einsteigen.

Weiteres Beispiel mit Restart-Markern:

![JPEG mit Restart-Markern und mehreren grauen horizontalen Streifen](images/htw-restart-1-error.jpeg)

### Videoanzeige bei 10 % Paketverlust

| Mit Restart-Markern | Ohne Restart-Marker |
|---|---|
| mehrere graue horizontale Balken | große Teile des Bildes fehlerhaft |
| Farben und Positionen im restlichen Bild korrekt | Farbfehler und verschobene Bildinhalte |
| Bildinhalt noch gut erkennbar | Bildinhalt teilweise kaum erkennbar |

Die Pakete fehlen trotzdem. Mit Restart-Markern bleibt die Störung auf einzelne Streifen begrenzt.

## Aufgabe 8 – Fehlerkaschierung

`setTransparency()` in [JpegDisplay.java](src/JpegDisplay.java): fehlende Streifen an derselben Stelle aus dem Vorgängerbild kopieren

* Streifenhöhe: 16 Pixel pro MCU-Zeile, ab `slice * 16` über die volle Bildbreite
* letzte Zeile bei 360 Pixeln Bildhöhe nur 8 Pixel hoch (`Math.min()`)

Videoanzeige:

* ab etwa 20 % Paketverlust regelmäßig sichtbare Artefakte
* bei etwa 30 % Bildinhalt noch gut erkennbar, aber unangenehm anzusehen

Weitgehend störungsfrei also nur unter etwa 20 %. Eine eigene Grenze für Fehlerkaschierung mit FEC (`k = 2`) lässt sich daraus nicht ableiten.
