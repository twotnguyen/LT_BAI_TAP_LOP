// VD4-1: code mẫu trong VD07-3-6.pdf (VD07-4) - quét toàn bộ cổng UDP cục bộ (0..65535).
import java.net.DatagramSocket;
import java.net.SocketException;

class VD4_1 {
    public static void main(String[] args) {
        for (int port = 0; port <= 65535; port++) {
            try {
                DatagramSocket server = new DatagramSocket(port);
                server.close();
            } catch (SocketException e) {
                System.out.println("Port: " + port + " in use");
            }
        }
    }
}
