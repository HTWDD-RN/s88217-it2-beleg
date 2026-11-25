## Aufgabe 4

### Videoanzeige
| Verlustrate  | ohne Restart-Marker  |  mit Restart-Marker |
|---|---|---|
| 1%  |  Verlust spürbar, aber Video noch erkennbar | ab und zu Balken, Inhalt sehr gut erkennbar | 
| 5%  |  Verlust sehr deutlich, teilweise ganze Frames, nicht angenehm | viele Balken, ab und zu "Lost Image", Inhalt trotzdem gut erkennbar |
| 10%  | "Lost Imgage" frquenter, sehr unangenehm, starke Störung | "Lost Image" frequenter, sehr viele Balken, aber Inhalt noch erkennbar | 
| 25%  |  "Lost image" sogut wie konstant, Farben kaputt, fast unschaubar | "Lost Image" sehr oft, unangenehm viele Balken, Inhalt erkennbar | 
| 50%  |  kaum richtiges Material, unschaubar | Hälfte des Bildschrims voller Balken, Inhalt dezent erkennbar, aber sogut wie unschaubar | 
| >75%  |  fast nurnoch "Lost Image" | fast nurnoch "Lost Image" oder überweigend graue Balken |

### Grenze: 
* ohne Restart-Marker: ab 1% schon nicht zumutbar für Fremde, ab 20-30% Kontext geht verloren <br>
* mit Resart-Makrer: ab 2-5% irritierend, bis 40-50% Kontext erkennbar 

### Bildverlust

* Formel: Bild-Verlust-Wahrscheinlichkeit = 1 - (1 - Paket-Verlust-Wahrscheinlichkeit) ^ Anzahl Pakete <br>
* f(x,n)=1-(1-x)**n

### Vergleich

-in unserer App haben wir ca 17-21 Pakete pro Bild gemessen 
-RTP Verlustrtate 2%: 3089 RTP, 139 Bilder, 50 frag, 2 veloren -> 37% verlustrate (Formel) -> 1,5% tatsächlicher verlust
-RTP Verlustate 5%: 3383 RTP, 164 Bilder, 103 frag, 5 verloren -> 65% verlustrate (Formel), 3% tatsächlicher Bild-Verlust
-RTP Verlustrate 10%: 3128 RTP, 168 Bilder, 140 frag, 18 verloren -> 94% Verlustrate (Fromel), 11% tatsächlicher Bildverlust
-RTP Verlustrate 20%: 3151 RTP, 196 Bilder, 152 frag, 43 verloren -> 99% verlustrate (Formel), 22% tatsächlicher BIldverlust




