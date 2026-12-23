// VD6-1-Client-MR: mở rộng VD06-1 - Client nhập IP/port Server, gửi chuỗi và nhận chữ in hoa.
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;

class VD6_1_Client_MR {
    static InetAddress diaChiNoiBo(InetAddress macDinh) {
        try (DatagramSocket u = new DatagramSocket()) {
            u.connect(InetAddress.getByName("8.8.8.8"), 53);
            return u.getLocalAddress();
        } catch (IOException e) {
            return macDinh;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader user = new BufferedReader(new InputStreamReader(System.in));
        Socket socket = new Socket();
        socket.bind(new InetSocketAddress(0));
        InetAddress local = InetAddress.getLocalHost();
        InetAddress ipNoiBo = diaChiNoiBo(local);
        System.out.println("Client <" + local.getHostName() + " / " + ipNoiBo.getHostAddress()
                + " / " + socket.getLocalPort() + ">");
        System.out.println();
        System.out.print("Nhập IP Server: ");
        String ip = user.readLine().trim();
        System.out.print("Nhập port Server: ");
        int port = Integer.parseInt(user.readLine().trim());
        socket.connect(new InetSocketAddress(ip, port));
        System.out.println();
        System.out.println("Đã kết nối Server <" + socket.getInetAddress().getHostName()
                + " / " + socket.getInetAddress().getHostAddress() + " / Port " + socket.getPort() + ">");
        System.out.println();
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        while (true) {
            System.out.print("Gửi chuỗi: ");
            String line = user.readLine();
            if (line == null || line.equals("exit")) {
                break;
            }
            out.println(line);
            System.out.println("Nhận kết quả: " + in.readLine());
        }
        socket.close();
    }
}
