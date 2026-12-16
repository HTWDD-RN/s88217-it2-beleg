package rtsp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.net.URI;
import video.VideoMetadata;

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

            String cseqLine = "CSeq: " + RTSPSeqNb + CRLF;
            RTSPBufferedWriter.write(cseqLine);

            if (request_type.equals("SETUP")) {
                String transportLine = "Transport: RTP/AVP;unicast;client_port=" + RTP_RCV_PORT + "-" + (RTP_RCV_PORT + 1) + CRLF;
                RTSPBufferedWriter.write(transportLine);
            }

            if (request_type.equals("PLAY") || request_type.equals("PAUSE") || request_type.equals("TEARDOWN")) {
                String sessionLine = "Session: " + RTSPid + CRLF;
                RTSPBufferedWriter.write(sessionLine);
            }

            RTSPBufferedWriter.write(CRLF);
            RTSPBufferedWriter.flush();

        } catch (IOException e) {
            log.severe("Exception caught: " + e);
            throw new RuntimeException(e);
        }
    }

    @Override
    String getDescribe(VideoMetadata meta, int RTP_dest_port) {
        StringWriter rtspHeader = new StringWriter();
        StringWriter rtspBody = new StringWriter();

        // Write the body first, so we can get the size later

        // Session description
        rtspBody.write("v=0" + CRLF); // protocol version
        rtspBody.write("o=- 0 0 IN IP4 0.0.0.0" + CRLF); // owner/creator and session identifier
        rtspBody.write("s=RTSP-Streaming" + CRLF); // session name
        rtspBody.write("i=" + CRLF); // session information

        // Time description
        rtspBody.write("t=0 0" + CRLF); // time the session is active

        // Stream control
        rtspBody.write("a=control:*" + CRLF); // control attribute for whole session

        // Media description: MJPEG
        rtspBody.write("m=video 0 RTP/AVP " + MJPEG_TYPE + " 127" + CRLF); // payload type 26 (JPEG/MJPEG)
        rtspBody.write("a=control:trackID=0" + CRLF);
        rtspBody.write("a=rtpmap:" + MJPEG_TYPE + " JPEG/90000" + CRLF); // 90,000 Hz RTP clock
        rtspBody.write("a=rtpmap:127 ulpfec/90000" + CRLF);
        // rtspBody.write("a=mimetype:string;\"video/mjpeg\"" + CRLF);
        rtspBody.write("a=framerate:" + meta.getFramerate() + CRLF);

        // Media description: H.264
        rtspBody.write("m=video 0 RTP/AVP 96" + CRLF); // payload type 96 (dynamic)
        rtspBody.write("a=control:trackID=2" + CRLF);
        rtspBody.write("a=rtpmap:96 H264/90000" + CRLF); // 90,000 Hz RTP clock

        // Media description: G.711 audio
        rtspBody.write("m=audio 0 RTP/AVP 0" + CRLF); // payload type 0 (PCMU)
        rtspBody.write("a=control:trackID=1" + CRLF);
        rtspBody.write("a=rtpmap:0 PCMU/8000" + CRLF); // 8,000 Hz RTP clock

        // Duration of the video
        rtspBody.write("a=range:npt=0-");
        if (meta.getDuration() > 0.0) {
            rtspBody.write(Double.toString(meta.getDuration()));
        }
        rtspBody.write(CRLF);

        // RTSP response header
        // rtspHeader.write("Content-Base: " + VideoFileName + CRLF);
        rtspHeader.write("Content-Type: application/sdp" + CRLF);
        rtspHeader.write("Content-Length: " + rtspBody.toString().length() + CRLF);
        rtspHeader.write(CRLF);

        return rtspHeader + rtspBody.toString();
    }

}
