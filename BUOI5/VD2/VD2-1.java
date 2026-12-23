// VD2-1: code mẫu trong VD02.pdf (VD05-2) - Client Daytime Protocol (RFC867) kết nối time.nist.gov:13.
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.net.UnknownHostException;

class VD2_1 {
    public static void main(String[] args) throws IOException {
        String hostname = "time.nist.gov";

        try {
            Socket theSocket = new Socket(hostname, 13);
            InputStream timeStream = theSocket.getInputStream();
            StringBuffer time = new StringBuffer();
            int c;
            while ((c = timeStream.read()) != -1) {
                time.append((char) c);
            }
            String timeString = time.toString().trim();
            System.out.println("It is " + timeString + " at " + hostname);
        } catch (UnknownHostException ex) {
            System.err.println(ex);
        } catch (IOException ex) {
            System.err.println(ex);
        }
    }
}