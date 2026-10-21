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
        if (state != State.READY) {
            log.warning("RTSP State: " + state);
            return false;
        }
        RTSPSeqNb++;
        send_RTSP_request("PLAY");
        log.info("Wait for response...");
        int code = parse_server_response();

        if (code != 200) {
            log.warning("Invalid response");
            return false;
        } else {
            state = State.PLAYING;
            log.info("New RTSP state: PLAYING");
            return true;
        }
    }

    @Override
    public boolean pause() {
        if (state != State.PLAYING) {
            log.warning("RTSP State: " + state);
            return false;
        }
        RTSPSeqNb++;  
        send_RTSP_request("PAUSE");
        log.info("Wait for response...");
        int code = parse_server_response();
        
        if (code != 200) {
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
        if ((state != State.PLAYING) && (state != State.READY)) {
            log.warning("RTSP State: " + state);
            return false;
        }
        RTSPSeqNb++; 
        send_RTSP_request("TEARDOWN");
        log.info("Wait for response...");
        int code = parse_server_response();
        
        if (code != 200) {
            log.warning("Invalid response");
            return false;
        } else {
            state = State.INIT;
            log.info("New RTSP state: INIT");
            return true;
        }
    }

    @Override
    public void describe() {
        RTSPSeqNb++; 
        send_RTSP_request("DESCRIBE");
        log.info("Wait for response...");
        int code = parse_server_response();
        if (code != 200) {
            log.warning("Invalid response for DESCRIBE");
        }
    }

    @Override
    public void options() {
        RTSPSeqNb++; 
        send_RTSP_request("OPTIONS");
        log.info("Wait for response...");
        int code = parse_server_response();
        if (code != 200) {
            log.warning("Invalid response for OPTIONS");
        }
    }

    @Override
    public void send_RTSP_request(String request_type) {
        try {
            String requestLine;
            if (request_type.equals("OPTIONS")) {
                requestLine = request_type + " * RTSP/1.0" + CRLF;
            } else if (request_type.equals("SETUP")) {
                requestLine = request_type + " " + url.toString() + "/trackID=0 RTSP/1.0" + CRLF;
            } else {
                requestLine = request_type + " " + url.toString() + " RTSP/1.0" + CRLF;
            }
            RTSPBufferedWriter.write(requestLine);
            log.config(requestLine.trim()); 

            String cseqLine = "CSeq: " + RTSPSeqNb + CRLF;
            RTSPBufferedWriter.write(cseqLine);
            log.config(cseqLine.trim());

            if (request_type.equals("SETUP")) {
                String transportLine = "Transport: RTP/AVP;unicast;client_port=" + RTP_RCV_PORT + "-" + (RTP_RCV_PORT + 1) + CRLF;
                RTSPBufferedWriter.write(transportLine);
                log.config(transportLine.trim());
            }

            if (request_type.equals("PLAY") || request_type.equals("PAUSE") || request_type.equals("TEARDOWN")) {
                String sessionLine = "Session: " + RTSPid + CRLF;
                RTSPBufferedWriter.write(sessionLine);
                log.config(sessionLine.trim());
            }

            RTSPBufferedWriter.write(CRLF);
            
            RTSPBufferedWriter.flush();

        } catch (IOException e) {
            log.severe("Exception caught: " + e);
            throw new RuntimeException(e);
        }
    }
}
