## Aufgabe 1 – RTSP-Protokoll

Buttonhandler in [Rtsp.java](src/rtsp/Rtsp.java) nach dem Beispiel von `setup()`: Zustand vor dem Senden prüfen, nach erfolgreicher Antwort anpassen

Header in `send_RTSP_request()`:

* bei jedem Request: `CSeq` mit der Sequenznummer
* bei `SETUP`: `Transport` mit den Client-Ports
* bei `PLAY`, `PAUSE` und `TEARDOWN`: `Session` mit der Session-ID

## Aufgabe 2 – SDP-Protokoll

SDP-Antwort auf `DESCRIBE` aus `getDescribe()` in `Rtsp.java`:

| Medienformat | Payload Type | Track-ID |
|---|---:|---:|
| MJPEG | 26 | 0 |
| H.264 | 96 | 2 |
| G.711 (PCMU) | 0 | 1 |

* nur MJPEG wird übertragen, H.264 und G.711 sind Beispiele
* FEC für MJPEG: Payload Type 127
* Framerate und Videodauer aus den Metadaten, falls vorhanden

## Aufgabe 3 – RTP-Protokoll

* `setRtpHeader()` in [RtpPacket.java](src/rtp/RtpPacket.java): 12 Byte RTP-Header, Felder mit Bitverschiebungen und bitweisen Operatoren gesetzt
* danach ließ sich das Demovideo abspielen
