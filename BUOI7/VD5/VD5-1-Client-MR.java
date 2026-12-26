// VD5-1-Client-MR: mở rộng VD07-5 - nhập IP và port Server để demo trên 3 máy cùng mạng LAN.
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

class VD5_1_Client_MR {
    public static void main(String[] args) throws Exception {
        DatagramSocket clientSocket = new DatagramSocket();
        BufferedReader banPhim = new BufferedReader(new InputStreamReader(System.in));

        // Nâng cấp: nhập IP và port Server (Enter dùng mặc định localhost:9877)
        System.out.print("Nhap IP Server (Enter = localhost): ");
        String ipStr = banPhim.readLine();
        if (ipStr == null || ipStr.trim().isEmpty()) {
            ipStr = "localhost";
        }
        System.out.print("Nhap port Server (Enter = 9877): ");
        String portStr = banPhim.readLine();
        int portServer = (portStr == null || portStr.trim().isEmpty()) ? 9877 : Integer.parseInt(portStr.trim());

        InetAddress diaChiServer = InetAddress.getByName(ipStr.trim());
        System.out.println("Gui du lieu toi Server " + diaChiServer.getHostAddress() + ":" + portServer);

        byte[] duLieuNhan = new byte[1024];

        while (true) {
            System.out.print("Nhap chuoi can gui (\"exit\" de thoat): ");
            String cauNhap = banPhim.readLine();
            if (cauNhap == null || cauNhap.equalsIgnoreCase("exit")) {
                break;
            }
            byte[] duLieuGui = cauNhap.getBytes();
            DatagramPacket goiGui = new DatagramPacket(duLieuGui, duLieuGui.length,
                    diaChiServer, portServer);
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
