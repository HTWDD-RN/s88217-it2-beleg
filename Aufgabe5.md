## Aufgabe 5 – Implementierung des FEC-Schutzes

Ergänzungen in [FecHandler.java](src/rtp/FecHandler.java):

* `checkCorrection()`: über `fecNr` und `fecList` die Gruppe ermitteln und fehlende Medienpakete zählen
* `correctRtp()`: FEC-Paket aus `fecStack` holen, mit `addRtp()` die erhaltenen Pakete der Gruppe per XOR verrechnen und mit `getLostRtp()` das fehlende Paket rekonstruieren

Die XOR-Berechnung ist in [FecPacket.java](src/rtp/FecPacket.java) vorgegeben. Die Korrektur klappt nur, wenn das FEC-Paket da ist und genau ein Medienpaket fehlt.
