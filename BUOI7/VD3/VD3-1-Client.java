// VD3-1-Client: code mẫu trong VD07-3-6.pdf (VD07-3) - Client chat 2 chiều qua UDP (cổng 8888).
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;

class VD3_1_Client {
    public static void main(String[] args) throws UnknownHostException, IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        InetAddress ip_server = InetAddress.getByName("localhost");
        byte[] buffer = new byte[1024];
        int port_server = 8888;
        try {
            DatagramSocket socket = new DatagramSocket();
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            boolean client_end = false;
            String st_send = "", st_receive = "";

            do {
                byte[] send_data;
                System.out.print("\nClient: ");
                st_send = in.readLine();
                send_data = st_send.getBytes();
                DatagramPacket send_packet = new DatagramPacket(send_data,
                        send_data.length, ip_server, port_server);
                socket.send(send_packet);

                if (!st_send.equalsIgnoreCase("bye")) {
                    socket.receive(packet);
                    st_receive = new String(packet.getData(), 0, packet.getLength());
                    System.out.print("Server: " + st_receive);
                }

                if (st_send.equalsIgnoreCase("bye") || st_receive.equalsIgnoreCase("bye")) {
                    client_end = true;
                }
            } while (!client_end);
            socket.close();
        } catch (SocketException e) {
        }
    }
}
