// VD5-1-Client: code mẫu trong VD07-3-6.pdf (VD07-5) - UDP Client gửi chuỗi lên Server đa tuyến (cổng 9877).
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

class VD5_1_Client {
    public static void main(String[] args) throws Exception {
        DatagramSocket clientSocket = new DatagramSocket();
        InetAddress diaChiServer = InetAddress.getByName("localhost");
        BufferedReader banPhim = new BufferedReader(new InputStreamReader(System.in));

        byte[] duLieuNhan = new byte[1024];

        while (true) {
            System.out.print("Nhap chuoi can gui (\"exit\" de thoat): ");
            String cauNhap = banPhim.readLine();
            if (cauNhap.equalsIgnoreCase("exit")) {
                break;
            }
            byte[] duLieuGui = cauNhap.getBytes();
            DatagramPacket goiGui = new DatagramPacket(duLieuGui, duLieuGui.length,
                    diaChiServer, 9877);
            clientSocket.send(goiGui);

            DatagramPacket goiNhan = new DatagramPacket(duLieuNhan, duLieuNhan.length);
            clientSocket.receive(goiNhan);
            String ketQua = new String(goiNhan.getData(), goiNhan.getOffset(),
                    goiNhan.getLength());
            System.out.println("Server tra loi: " + ketQua);
        }
        clientSocket.close();
    }
}
