package shodrone.base.showproposal.application;

import java.io.*;
import java.net.Socket;

public class SocketJava {
    private final String serverHost;
    private final int serverPort;

    public SocketJava(String host, int port) {
        this.serverHost = host;
        this.serverPort = port;
    }

    public String sendSimulationFile(File file) throws IOException {
        try (Socket socket = new Socket(serverHost, serverPort);
             FileInputStream fis = new FileInputStream(file);
             OutputStream os = socket.getOutputStream();
             InputStream is = socket.getInputStream()) {

            byte[] buffer = new byte[4096];
            int bytesRead;

            // Send file to C server
            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
            os.flush();
            socket.shutdownOutput();  // Let server know file sending is done

            // Receive report back from C server
            ByteArrayOutputStream responseBuffer = new ByteArrayOutputStream();
            while ((bytesRead = is.read(buffer)) != -1) {
                responseBuffer.write(buffer, 0, bytesRead);
            }

            return responseBuffer.toString("UTF-8");
        }
    }
}
