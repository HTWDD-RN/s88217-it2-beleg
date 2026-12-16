## Aufgabe 7 – Generierung von Restart-Markern

Restart-Marker für jede MCU-Zeile mit `jpegtran`:

```bash
jpegtran -restart 1 -copy none -outfile restart.jpg original.jpg
```

* `-restart 1`: Restart-Marker zwischen den MCU-Zeilen
* `-copy none`: keine Metadaten vom Ausgangsbild übernehmen

Danach haben wir mit einem Hexeditor Fehler in beide JPEGs eingebaut und die Bilder verglichen.

| Ohne Restart-Marker | Mit Restart-Markern |
|---|---|
| ![JPEG ohne Restart-Marker mit grauer unterer Bildhälfte](images/htw-0080.jpeg) | ![JPEG mit Restart-Markern und einem gestörten Streifen im unteren Bildbereich](images/restart.jpg) |
| ab etwa der Bildmitte alles grau | unten ein gestörter Streifen, darunter Bildinhalt wieder erkennbar |

Ohne Restart-Marker kann ein Fehler das ganze restliche Bild betreffen. Am nächsten intakten Restart-Marker kann sich der Decoder wieder synchronisieren.

Weiteres Beispiel mit Restart-Markern:

![JPEG mit Restart-Markern und mehreren grauen horizontalen Streifen](images/htw-restart-1-error.jpeg)

### Videoanzeige bei 10 % Paketverlust

| Mit Restart-Markern | Ohne Restart-Marker |
|---|---|
| mehrere graue horizontale Balken | große Teile des Bildes fehlerhaft |
| Farben und Positionen im restlichen Bild korrekt | Farbfehler und verschobene Bildinhalte |
| Bildinhalt noch gut erkennbar | Bildinhalt teilweise kaum erkennbar |

Restart-Marker verhindern keine Paketverluste, begrenzen aber die Störung auf die betroffenen Bildstreifen.

## Aufgabe 8 – Fehlerkaschierung

`setTransparency()` in [JpegDisplay.java](src/JpegDisplay.java) kopiert für jeden fehlenden Streifen die Pixel an derselben Stelle aus dem Vorgängerbild.

Beim Demovideo ist eine MCU-Zeile 16 Pixel hoch. Wir kopieren ab `slice * 16` über die ganze Bildbreite. `Math.min()` begrenzt den letzten Streifen bei 360 Pixeln Bildhöhe auf 8 Pixelzeilen.

* ab etwa 20 % Paketverlust regelmäßig sichtbare Artefakte
* bei etwa 30 % Bildinhalt noch gut erkennbar, aber unangenehm anzusehen

Für ein weitgehend störungsfreies Bild lag die Grenze also unter etwa 20 %. Ob Fehlerkaschierung und FEC mit `k = 2` dabei gleichzeitig aktiv waren, steht nicht in den Notizen.
