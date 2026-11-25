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

        //ist erhaltenes rpt paket überhaupt in fec list enhalten
        if (!fecList.containsKey(nr)) {
            return false;
        }

        //gibt alle sequenznummern zurück, die in einem fec block zusammengehören
        List<Integer> list = fecList.get(nr);

        int missing = 0;

        for (int seqNr : list) {
            //prüft ob ein packet aus dem aktuellen fec block in den anegkommenen paketen fehlt
            if (!mediaPackets.containsKey(seqNr)) {
                missing++;

                //mehr als ein paket im fec block fehlt -> nicht reparierbar
                if (missing > 1) {
                    return false;
                }
            }
        }

        //nur reparierbar, wenn genau eins fehlt
        return (missing == 1);
    }

    @Override
    RtpPacket correctRtp(int nr, HashMap<Integer, RtpPacket> mediaPackets) {
        return null;
    }
}
