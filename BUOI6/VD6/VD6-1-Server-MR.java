// VD6-1-Server-MR: mở rộng VD06-1 - Server port 100, hiển thị tên/IP/port, phục vụ nhiều Client.
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Enumeration;

class VD6_1_Server_MR {
    static final int PORT = 100;

    static InetAddress diaChiNoiBo(InetAddress macDinh) throws IOException {
        if (macDinh instanceof Inet4Address && macDinh.isSiteLocalAddress()) {
            return macDinh;
        }
        Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
        while (interfaces != null && interfaces.hasMoreElements()) {
            NetworkInterface ni = interfaces.nextElement();
            if (!ni.isUp() || ni.isLoopback()) {
                continue;
            }
            Enumeration<InetAddress> addresses = ni.getInetAddresses();
            while (addresses.hasMoreElements()) {
                InetAddress address = addresses.nextElement();
                if (address instanceof Inet4Address && address.isSiteLocalAddress()) {
                    return address;
                }
            }
        }
        return macDinh;
    }

    static class EchoServer extends Thread {
        private final Socket socket;

        EchoServer(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try (Socket s = socket;
                 BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                 PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
                String line;
                while ((line = in.readLine()) != null) {
                    System.out.println("Chuỗi nhận được: " + line);
                    String upper = line.toUpperCase();
                    out.println(upper);
                    System.out.println("KQ xử lý: " + upper);
                }
            } catch (IOException e) {
                System.err.println("Lỗi xử lý Client: " + e.getMessage());
            } finally {
                System.out.println("Server đang lắng nghe tại cổng " + PORT);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(PORT);
        InetAddress local = InetAddress.getLocalHost();
        InetAddress ipNoiBo = diaChiNoiBo(local);
        System.out.println("Server: " + local.getHostName() + " / " + ipNoiBo.getHostAddress());
        System.out.println("Server đang lắng nghe tại cổng " + PORT);
        while (true) {
            Socket client = server.accept();
            System.out.println("Nhận yêu cầu từ: client (" + client.getInetAddress().getHostName()
                    + " / " + client.getInetAddress().getHostAddress() + " / " + client.getPort() + ")");
            new EchoServer(client).start();
        }
    }
}
