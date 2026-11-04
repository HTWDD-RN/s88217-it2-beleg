package rtp;

import jdk.jfr.Timespan;
import jdk.jfr.Timestamp;

import java.util.Arrays;

public class RtpPacket extends RtpPacketDemo {
    public RtpPacket(int PType, int Framenb, int Time, int Mar, byte[] data, int data_length) {
        super(PType, Framenb, Time, Mar, data, data_length);
    }

    public RtpPacket(byte[] packet, int packet_size) {
        super(packet, packet_size);
    }

    /**
     * Fill the header array of byte with RTP header fields (12 bytes)
     * header[0] =
     * ...
     * header[11] =
     */

        /*
          0                   1                   2                   3
          0 1 2 3 4 5 6 7 8 9 0 1 2 3 4 5 6 7 8 9 0 1 2 3 4 5 6 7 8 9 0 1
         +-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
         |V=2|P|X|  CC   |M|     PT      |       sequence number         |
         +-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
         |                           timestamp                           |
         +-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
         |           synchronization source (SSRC) identifier            |
         +=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+
         |            contributing source (CSRC) identifiers             |
         |                             ....                              |
         +-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
         */
    @Override
    void setRtpHeader() {
        Arrays.fill(header, (byte)0);

        header[0] |= (byte) (Version << 6);
        header[0] |= (byte) (Padding << 5);
        header[0] |= (byte) (Extension << 4);
        header[0] |= (byte) (CC);

        header[1] |= (byte) (Marker << 7);
        header[1] |= (byte) (PayloadType);

        header[2] |= (byte) (SequenceNumber >> 8);
        header[3] |= (byte) (SequenceNumber & 0xFF);

        header[4] |= (byte) (TimeStamp >> 24);
        header[5] |= (byte) ((TimeStamp >> 16) & 0xFF);
        header[6] |= (byte) ((TimeStamp >> 8) & 0xFF);
        header[7] |= (byte) ((TimeStamp & 0xFF) & 0xFF);

        header[8] |= (byte) (Ssrc >> 24);
        header[9] |= (byte) ((Ssrc >> 16) & 0xFF);
        header[10] |= (byte) ((Ssrc >> 8) & 0xFF);
        header[11] |= (byte) ((Ssrc & 0xFF) & 0xFF);
    }
}
