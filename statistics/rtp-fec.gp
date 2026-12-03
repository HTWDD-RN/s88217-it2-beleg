#!/usr/local/bin/gnuplot --persist

THIRD=ARG3
print "script name        : ", ARG0
print "first argument     : ", ARG1
print "third argument     : ", THIRD 
print "number of arguments: ", ARGC 

ARG1="result.txt"

set title "Ausfallstellenkorrektur mittels Parity-Check-Codes"
#set key title "Parameter"
set xlabel "P_e (Kanal)"
set ylabel "P_e (Bild)"
set grid
set key right bottom
#
# Formel:
f(x,n)=1-(1-x)**n
set xrange [0:1]
set yrange [0:1]
#plot ARG1 with line linewidth 3 title ARG2

plot ARG1 with line linewidth 3 title "1 Frame/B."
replot f(x,2) lw 2 title "2 Frame/B."
replot f(x,5) lw 2 title "5 Frame/B."
replot f(x,10) lw 2 title "10 Frame/B."
replot f(x,20) lw 2 title "20 Frame/B."
# FEC
replot ARG1 using 1:3  w l  lw 3  title "PCC k=  2"
replot ARG1 using 1:4  w l  lw 3  title "PCC k=  3"
replot ARG1 using 1:5  w l  lw 3  title "PCC k=  6"
replot ARG1 using 1:6  w l  lw 3  title "PCC k=12"
replot ARG1 using 1:7  w l  lw 3  title "PCC k=24"
replot ARG1 using 1:8  w l  lw 3  title "PCC k=48"

p(x,k)=x*(1-(1-x)**k)

replot p(x,2) lw 2 title "Theorie k=2"
replot p(x,6) lw 2 title "Theorie k=6"
replot p(x,12) lw 2 title "Theorie k=12"
replot p(x,48) lw 2 title "Theorie k=48"

replot f(p(x,2),5) lw 2 title "5 RTP/Bild mit FEC k=2"
replot f(p(x,2),20) lw 2 title "20 RTP/Bild mit FEC k=2"

# notitle
pause -1