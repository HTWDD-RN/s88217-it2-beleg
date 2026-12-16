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
        Integer fecNumber = fecNr.get(nr);
        if (fecNumber == null) {
            return false;
        }

        //Sequenznummern der RTP-Pakete im FEC-Block
        List<Integer> list = fecList.get(nr);
        if (list == null) {
            return false;
        }

        int missing = 0;
        for (int seqNr : list) {
            if (!mediaPackets.containsKey(seqNr)) {
                missing++;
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
