# Aufgabe 9 – RS-Coding

## Codierung

* RS-Code: RS(7,5,3) über GF(8)
* primitives Polynom: `x³ + x + 1`
* S-Nummer: `88217`
* Infowort (jede Ziffer modulo 8): `(0, 0, 2, 1, 7)`
* Generatorpolynom: `g(x) = x² + 6x + 3`

Wie in der Vorlesung sind die Koeffizienten nach aufsteigenden Exponenten geordnet. Die beiden Prüfsymbole `(1, 6)` stehen vor dem Infowort.

Codewort: `(1, 6, 0, 0, 2, 1, 7)`

![Händische Rechnung: Generatorpolynom, Prüfsymbole und Codewort](images/aufgabe9-1.png)

## Ausfallstellenkorrektur

Die letzten beiden Ziffern der S-Nummer modulo 7 ergeben die Ausfallpositionen 1 und 0. Für die Syndromberechnung setzen wir die beiden fehlenden Symbole auf 0.

* Empfangswort: `(X, X, 0, 0, 2, 1, 7)`
* Syndrom: `S₁ = 6`, `S₂ = 4`
* berechnete Fehlerwerte: `e₁ = 6`, `e₀ = 1`

Damit ergibt sich wieder das ursprüngliche Codewort `(1, 6, 0, 0, 2, 1, 7)`.

![Händische Rechnung: Syndrom, Fehlerwerte und rekonstruiertes Codewort](images/aufgabe9-2.png)

## Programmierung

In [RSCodierung.java](src/RSCodierung.java) nutzen wir den Encoder und Decoder von ZXing. Da ZXing als JAR eingebunden ist, legen wir GF(8) direkt mit `new GenericGF(0b1011, 8, 1)` an. `0b1011` steht für `x³ + x + 1`, die Generatorbasis ist 1.

In der Vorlesung beginnen wir mit dem niedrigsten Polynomexponenten, ZXing mit dem höchsten. Deshalb drehen wir das Infowort vor der Codierung um. Für den Vergleich mit der händischen Rechnung drehen wir das erzeugte Codewort wieder um.

| Darstellung | Codewort |
|---|---|
| ZXing | `(7, 1, 2, 0, 0, 6, 1)` |
| ZXing umgedreht | `(1, 6, 0, 0, 2, 1, 7)` |
| Händische Rechnung | `(1, 6, 0, 0, 2, 1, 7)` |

Das Ergebnis ist gleich, nur die Reihenfolge der Symbole unterscheidet sich. Die Ausfallpositionen 1 und 0 liegen bei ZXing an den Indizes 5 und 6.

Mit den zwei Prüfsymbolen unseres RS-Codes können wir entweder einen Fehler an unbekannter Position oder zwei Ausfälle an bekannten Positionen korrigieren. Bei der händischen Rechnung kennen wir beide Positionen und müssen nur die fehlenden Werte berechnen.

Dem `ReedSolomonDecoder` von ZXing können wir die Ausfallpositionen nicht direkt übergeben. Deshalb probieren wir an der ersten Stelle die Werte 0 bis 7 aus und setzen die zweite auf 0. Sobald der erste Wert stimmt, bleibt höchstens ein Fehler übrig. Den kann `decoder.decode()` korrigieren.

Wir übernehmen das Ergebnis nur, wenn alle empfangenen Symbole unverändert geblieben sind und die erneute Codierung dasselbe Codewort ergibt. So reichen höchstens acht Versuche und wir brauchen keinen eigenen Decoder. Das Original nutzen wir erst danach zum Vergleich.

Konsolenausgabe:

```text
Infowort: [0, 0, 2, 1, 7]
Codewort (ZXing): [7, 1, 2, 0, 0, 6, 1]
Codewort (Vorlesung): [1, 6, 0, 0, 2, 1, 7]
Auslöschung (Pos. 1, 0): [-1, -1, 0, 0, 2, 1, 7]
Korrigiertes Codewort: [1, 6, 0, 0, 2, 1, 7]
Mit dem Original identisch: true
```
