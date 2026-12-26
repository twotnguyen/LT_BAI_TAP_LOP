// VD3-1-Server: code mẫu trong VD07-3-6.pdf (VD07-3) - Server chat 2 chiều qua UDP (cổng 8888).
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

class VD3_1_Server {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        byte[] buffer = new byte[1024];
        int port = 8888;
        try {
            DatagramSocket socket = new DatagramSocket(port);
            System.out.println("Server connect port 8888 ...");
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            boolean server_end = false;
            String st_send = "", st_receive = "";

            do {
                socket.receive(packet);
                st_receive = new String(packet.getData(), 0, packet.getLength());
                System.out.print("Client: " + st_receive);

                if (!st_receive.equalsIgnoreCase("bye")) {
                    InetAddress ip_client = packet.getAddress();
                    int port_client = packet.getPort();
                    byte[] send_data;
                    System.out.print("\nServer: ");
                    st_send = in.readLine();
                    send_data = st_send.getBytes();
                    DatagramPacket send_packet = new DatagramPacket(send_data, send_data.length,
                            ip_client, port_client);
                    socket.send(send_packet);
                }

                if (st_receive.equalsIgnoreCase("bye") || st_send.equalsIgnoreCase("bye")) {
                    server_end = true;
                }
            } while (!server_end);
        } catch (SocketException e) {
        }
    }
}
