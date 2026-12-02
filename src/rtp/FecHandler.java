package rtp;

import java.util.HashMap;
import java.util.List;

public class FecHandler extends FecHandlerDemo {
    public FecHandler(boolean useFec) {
        super(useFec);
    }

    public FecHandler(int size) {
        super(size);
    }

    @Override
    boolean checkCorrection(int nr, HashMap<Integer, RtpPacket> mediaPackets) {
        //ist erhaltenes rtp paket in fec list enthalten
        Integer fecNumber = fecNr.get(nr);
        if (fecNumber == null) {
            return false;
        }

        //gibt alle sequenznummern zurück die in einem fec block zusammengehören
        List<Integer> list = fecList.get(nr);
        if (list == null) {
            return false;
        }

        int missing = 0;
        for (int seqNr : list) {
            //prüft ob ein paket aus dem fec block in den empfangenen paketen fehlt
            if (!mediaPackets.containsKey(seqNr)) {
                missing++;
                //mehr als ein paket fehlt -> nicht reparierbar
                if (missing > 1) {
                    return false;
                }
            }
        }
        //nur reparierbar wenn genau eins fehlt
        return missing == 1;
    }

    @Override
    RtpPacket correctRtp(int nr, HashMap<Integer, RtpPacket> mediaPackets) {
        //holt das zugehörige fec paket
        FecPacket fecPacket = fecStack.get(fecNr.get(nr));

        //verrechnet alle erhaltenen pakete aus dem fec block
        for (int seqNr : fecList.get(nr)) {
            RtpPacket rtp = mediaPackets.get(seqNr);
            if (rtp != null) {
                fecPacket.addRtp(rtp);
            }
        }

        //erstellt das fehlende rtp paket
        return fecPacket.getLostRtp(nr);
    }
}
