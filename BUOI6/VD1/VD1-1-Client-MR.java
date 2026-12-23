// VD1-1-Client-MR: mở rộng VD06-1 - Client nhập IP/port Server, hiển thị thông tin Client/Server.
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownHostException;

class VD1_1_Client_MR {
    // Nâng cấp: lấy IPv4 nội bộ theo tuyến mạng mặc định
    static InetAddress diaChiNoiBo(InetAddress macDinh) {
        try (DatagramSocket u = new DatagramSocket()) {
            u.connect(InetAddress.getByName("8.8.8.8"), 53);
            return u.getLocalAddress();
        } catch (IOException e) {
            return macDinh;
        }
    }

    public static void main(String[] args) throws IOException {
        try {
            BufferedReader myinput = new BufferedReader(new InputStreamReader(System.in));
            // Nâng cấp: bind cổng tạm trước để hiển thị localport của Client rồi mới nhập IP/port Server
            Socket socket = new Socket();
            socket.bind(new InetSocketAddress(0));
            InetAddress local = InetAddress.getLocalHost();
            InetAddress ipNoiBo = diaChiNoiBo(local);
            System.out.println("Client <" + local.getHostName() + " / " + ipNoiBo.getHostAddress()
                    + " / " + socket.getLocalPort() + ">");
            System.out.println();
            System.out.print("Nhập IP Server: ");
            String host = myinput.readLine().trim();
            System.out.print("Nhập port Server: ");
            int port = Integer.parseInt(myinput.readLine().trim());
            socket.connect(new InetSocketAddress(host, port));
            try {
                System.out.println();
                System.out.println("Đã kết nối Server <" + socket.getInetAddress().getHostName()
                        + " / " + socket.getInetAddress().getHostAddress() + " / Port " + socket.getPort() + ">");
                System.out.println();
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())), true);
                while (true) {
                    System.out.print("Gửi chuỗi: ");
                    String strin = myinput.readLine();
                    if (strin == null || strin.equals("exit")) {
                        out.println("exit");
                        break;
                    }
                    out.println(strin);
                    String strout = in.readLine();
                    if (strout != null && strin.length() == strout.length()) {
                        System.out.println("Nhận kết quả: " + strout);
                    } else {
                        System.out.println("Echo bad -- string unequal " + strout);
                    }
                }
            } finally {
                System.out.println("EOF...exit");
                socket.close();
            }
        } catch (UnknownHostException e) {
            System.err.println("Can't find host");
            System.exit(1);
        } catch (SocketException e) {
            System.err.println("Can't open socket");
            e.printStackTrace();
            System.exit(1);
        }
    }
}
