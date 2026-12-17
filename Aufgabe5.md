## Aufgabe 5 – Implementierung des FEC-Schutzes

Korrektur möglich, wenn das FEC-Paket da ist und genau ein Medienpaket der Gruppe fehlt.

[FecHandler.java](src/rtp/FecHandler.java) mit den vorgegebenen Methoden aus [FecPacket.java](src/rtp/FecPacket.java):

* `checkCorrection()`: Gruppe über `fecNr` und `fecList` ermitteln, fehlende Pakete zählen
* `correctRtp()`: FEC-Paket aus `fecStack` per `addRtp()` mit den empfangenen Paketen XOR-verrechnen, fehlendes Paket über `getLostRtp()` rekonstruieren
