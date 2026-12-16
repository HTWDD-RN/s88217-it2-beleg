## Aufgabe 1 – RTSP-Protokoll

Die Buttonhandler in [Rtsp.java](src/rtsp/Rtsp.java) orientieren sich an `setup()`. Bei `PLAY`, `PAUSE` und `TEARDOWN` prüfen wir vor dem Senden den Zustand und passen ihn nach erfolgreicher Antwort an.

`send_RTSP_request()` ergänzt die Header:

* bei jedem Request: `CSeq` mit der Sequenznummer
* bei `SETUP`: `Transport` mit den Client-Ports
* bei `PLAY`, `PAUSE` und `TEARDOWN`: `Session` mit der Session-ID

## Aufgabe 2 – SDP-Protokoll

Für `DESCRIBE` haben wir `getDescribe()` in `Rtsp.java` überschrieben. In der SDP-Antwort stehen drei Streams:

| Medienformat | Payload Type | Track-ID |
|---|---:|---:|
| MJPEG | 26 | 0 |
| H.264 | 96 | 2 |
| G.711 (PCMU) | 0 | 1 |

Übertragen wird nur MJPEG. H.264 und G.711 sind Beispiele. Für FEC beim MJPEG-Stream ist der Payload Type 127 angegeben.

Framerate und Videodauer übernehmen wir aus den Metadaten, falls vorhanden.

## Aufgabe 3 – RTP-Protokoll

`setRtpHeader()` in [RtpPacket.java](src/rtp/RtpPacket.java) setzt die Felder im 12 Byte langen RTP-Header mit Bitverschiebungen und bitweisen Operatoren.

Danach ließ sich das Demovideo abspielen.
