# Aufgabe 7

## JPEG Restart Marker

* jpegtran -restart 1 -copy none -outfile restart.jpg original.jpg
* restart 1: fügt Restart-Marker nach jeweils einer MCU-Zeile ein
* copy none: übernimmt keine vorhandene Metadaten
* im hex editor fehler eingefüght - restart marker funktionieren

![Ohne Marker](videos/htw-0080.jpeg) ![Mit Marker](videos/restart.jpg)

## Video Beobachtung

* test

# Aufgabe 8

* ab 20 regelmäßige artefakte
* ab 30 noch gut erkennbar aber unangenehm 