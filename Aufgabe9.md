# Aufgabe 9 – RS-Coding

## Codierung

* RS-Code: RS(7,5,3) über GF(8)
* primitives Polynom: `x³ + x + 1`
* S-Nummer: `88217`
* Infowort (jede Ziffer modulo 8): `(0, 0, 2, 1, 7)`
* Generatorpolynom: `g(x) = x² + 6x + 3`
* Prüfsymbole vor dem Infowort: `(1, 6)`
* Codewort: `(1, 6, 0, 0, 2, 1, 7)`

![Händische Rechnung: Generatorpolynom, Prüfsymbole und Codewort](images/aufgabe9-1.png)

## Ausfallstellenkorrektur

* Ausfallpositionen aus den letzten beiden Ziffern der S-Nummer: `1 mod 7 = 1`, `7 mod 7 = 0`
* Empfangswort: `(X, X, 0, 0, 2, 1, 7)`
* Syndrom mit 0 an beiden Ausfallstellen: `S₁ = 6`, `S₂ = 4`
* berechnete Fehlerwerte: `e₁ = 6`, `e₀ = 1`
* rekonstruiertes Codewort: `(1, 6, 0, 0, 2, 1, 7)`

![Händische Rechnung: Syndrom, Fehlerwerte und rekonstruiertes Codewort](images/aufgabe9-2.png)

## Programmierung

* [RSCodierung.java](src/RSCodierung.java): Encoder und Decoder von ZXing
* ZXing als JAR, deshalb GF(8) direkt über `new GenericGF(0b1011, 8, 1)` mit `x³ + x + 1` und Generatorbasis 1
* Vorlesung: niedrigster Exponent zuerst, ZXing: höchster zuerst
* deshalb Infowort vor der Codierung umdrehen, Codewort zum Vergleich wieder zurückdrehen

| Darstellung | Codewort |
|---|---|
| ZXing | `(7, 1, 2, 0, 0, 6, 1)` |
| ZXing umgedreht | `(1, 6, 0, 0, 2, 1, 7)` |
| Händische Rechnung | `(1, 6, 0, 0, 2, 1, 7)` |

Gleiches Codewort, nur andere Reihenfolge. Die Positionen 1 und 0 entsprechen bei ZXing den Indizes 5 und 6.

Zwei Prüfsymbole reichen für einen Fehler an unbekannter Stelle oder zwei Ausfälle an bekannten Stellen. Der `ReedSolomonDecoder` nimmt aber keine Ausfallpositionen entgegen. Deshalb höchstens acht Versuche:

* an der ersten Stelle 0 bis 7 durchprobieren, die zweite auf 0 setzen
* stimmt der erste Wert, bleibt für `decoder.decode()` höchstens ein Fehler
* Ergebnis nur übernehmen, wenn alle empfangenen Symbole gleich bleiben und erneutes Codieren dasselbe Codewort ergibt

Das Original dient nur zum Vergleich am Ende.

Konsolenausgabe:

```text
Infowort: [0, 0, 2, 1, 7]
Codewort (ZXing): [7, 1, 2, 0, 0, 6, 1]
Codewort (Vorlesung): [1, 6, 0, 0, 2, 1, 7]
Auslöschung (Pos. 1, 0): [-1, -1, 0, 0, 2, 1, 7]
Korrigiertes Codewort: [1, 6, 0, 0, 2, 1, 7]
Mit dem Original identisch: true
```
