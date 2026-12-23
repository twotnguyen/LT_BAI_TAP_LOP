// VD1-1-Server-MR: mở rộng VD06-1 - Server cổng 100, hiển thị tên/IP/port và thông tin Client kết nối.
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

class VD1_1_Server_MR {
    // Nâng cấp: lấy IPv4 nội bộ theo tuyến mạng mặc định
    static InetAddress diaChiNoiBo(InetAddress macDinh) {
        try (DatagramSocket u = new DatagramSocket()) {
            u.connect(InetAddress.getByName("8.8.8.8"), 53);
            return u.getLocalAddress();
        } catch (IOException e) {
            return macDinh;
        }
    }

    static class EchoServe extends Thread {
        private Socket socket;
        private BufferedReader in;
        private PrintWriter out;

        public EchoServe(Socket s) throws IOException {
            socket = s;
            // Nâng cấp: in thông tin Client kết nối theo mẫu mở rộng
            System.out.println("Nhận yêu cầu từ: client (" + socket.getInetAddress().getHostName()
                    + " / " + socket.getInetAddress().getHostAddress() + " / " + socket.getPort() + ")");
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())), true);
            start();
        }

        @Override
        public void run() {
            try {
                while (true) {
                    String str = in.readLine();
                    if (str == null || str.equals("exit")) {
                        break;
                    }
                    // Nâng cấp: in chuỗi nhận được và kết quả xử lý
                    System.out.println("Chuỗi nhận được: " + str);
                    String upper = str.toUpperCase();
                    System.out.println("KQ xử lý: " + upper);
                    out.println(upper);
                }
            } catch (IOException e) {
            } finally {
                System.out.println("Server đang lắng nghe tại cổng " + PORT);
                try {
                    socket.close();
                } catch (IOException e) {
                }
            }
        }
    }

    // Nâng cấp: đổi cổng mặc định sang 100 theo yêu cầu mở rộng
    static int PORT = 100;

    public static void main(String[] args) throws IOException {
        if (args.length == 1) {
            PORT = Integer.parseInt(args[0]);
        }
        ServerSocket s = new ServerSocket(PORT);
        InetAddress addrs = InetAddress.getLocalHost();
        InetAddress ipNoiBo = diaChiNoiBo(addrs);
        System.out.println("Server: " + addrs.getHostName() + " / " + ipNoiBo.getHostAddress());
        System.out.println("Server đang lắng nghe tại cổng " + s.getLocalPort());
        try {
            while (true) {
                Socket socket = s.accept();
                try {
                    new EchoServe(socket);
                } catch (IOException e) {
                    socket.close();
                }
            }
        } finally {
            s.close();
        }
    }
}
