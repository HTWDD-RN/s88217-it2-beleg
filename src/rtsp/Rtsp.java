package rtsp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.net.URI;

public class Rtsp extends RtspDemo {
    public Rtsp(URI url, int rtpRcvPort) {
        super(url, rtpRcvPort);
    }

    public Rtsp(BufferedReader RTSPBufferedReader, BufferedWriter RTSPBufferedWriter) {
        super(RTSPBufferedReader, RTSPBufferedWriter);
    }

    @Override
    public boolean play() {
        if (state != State.READY)
        {
            log.warning("RTSP State: " + state);
            return false;
        }
        RTSPSeqNb++;
        send_RTSP_request("PLAY");
        log.info("Wait for response...");
        int code = parse_server_response();

        if(code != 200) {
            log.warning("Invalid response");
            return false;
        } else {
            state = State.READY;
            log.info("New RTSP state: RUNNING");
            return true;
        }
    }

    @Override
    public boolean pause() {
        if (state != State.PLAYING)
        {
            log.warning("RTSP State: " + state);
            return false;
        }
        RTSPSeqNb++;  // increase RTSP sequence number for every RTSP request sent
        send_RTSP_request("PAUSE");
        log.info("Wait for response...");
        int code = parse_server_response();
        if(code != 200) {
            log.warning("Invalid response");
            return false;
        } else {
            state = State.READY;
            log.info("New RTSP state: READY");
            return true;
        }
    }

    @Override
    public boolean teardown() {
        if ((state != State.PLAYING) && (state != State.READY))
        {
            log.warning("RTSP State: " + state);
            return false;
        }
        RTSPSeqNb++;  // increase RTSP sequence number for every RTSP request sent
        send_RTSP_request("TEARDOWN");
        log.info("Wait for response...");
        int code = parse_server_response();
        if(code != 200) {
            log.warning("Invalid response");
            return false;
        } else {
            state = State.INIT;
            log.info("New RTSP state: READY");
            return true;
        }
    }

    @Override
    public void describe() {
        send_RTSP_request("DESCRIBE");
        log.info(String.valueOf(parse_server_response()));
    }

    @Override
    public void options() {

    }

    @Override
    public void send_RTSP_request(String request_type) {
        if(request_type.equals("SETUP"))
        {
            try {
                RTSPBufferedWriter.write(request_type + url.toString() + "RTSP/1.0");
                RTSPBufferedWriter.write("CSeq: " + RTSPSeqNb);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        else
        {
            try {s
                RTSPBufferedWriter.write(request_type + url.toString() + "RTSP/1.0");
                RTSPBufferedWriter.write("CSeq: " + RTSPSeqNb);
                RTSPBufferedWriter.write("Session: " + RTSPid);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
