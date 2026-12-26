// VD5-1-Server-MR: mở rộng VD07-5 - hiển thị IP LAN của Server để demo trên 3 máy cùng mạng LAN (cổng 9877).
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

class VD5_1_Server_MR {
    // Nâng cấp: lấy IPv4 nội bộ LAN để các máy Client nhập kết nối
    static InetAddress diaChiNoiBo(InetAddress macDinh) {
        try (DatagramSocket u = new DatagramSocket()) {
            u.connect(InetAddress.getByName("8.8.8.8"), 53);
            return u.getLocalAddress();
        } catch (IOException e) {
            return macDinh;
        }
    }

    static class XuLyGoiTin extends Thread {
        private final DatagramSocket socket;
        private final byte[] duLieu;
        private final int doDai;
        private final InetAddress diaChiClient;
        private final int congClient;

        public XuLyGoiTin(DatagramSocket socket, byte[] duLieu, int doDai,
                          InetAddress diaChiClient, int congClient) {
            this.socket = socket;
            this.duLieu = duLieu;
            this.doDai = doDai;
            this.diaChiClient = diaChiClient;
            this.congClient = congClient;
        }

        @Override
        public void run() {
            try {
                String cauNhan = new String(duLieu, 0, doDai);
                String cauTraLoi = cauNhan.toUpperCase();
                byte[] goiTraLoi = cauTraLoi.getBytes();
                DatagramPacket phanHoi = new DatagramPacket(goiTraLoi, goiTraLoi.length,
                        diaChiClient, congClient);
                socket.send(phanHoi);
                System.out.println("Da xu ly (" + cauNhan + " -> " + cauTraLoi + ") va tra loi cho " +
                        diaChiClient.getHostAddress() + ":" + congClient);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) throws SocketException, IOException {
        int port = 9877;
        if (args.length == 1) {
            port = Integer.parseInt(args[0]);
        }
        DatagramSocket serverSocket = new DatagramSocket(port);
        InetAddress local = InetAddress.getLocalHost();
        InetAddress ipLan = diaChiNoiBo(local);
        System.out.println("Server IP: " + ipLan.getHostAddress() + " | Port: " + port);
        System.out.println("UDP Server da tuyen dang lang nghe cong " + port + "...");
        byte[] buffer = new byte[1024];

        while (true) {
            DatagramPacket goiNhan = new DatagramPacket(buffer, buffer.length);
            try {
                serverSocket.receive(goiNhan);
                byte[] banSao = new byte[goiNhan.getLength()];
                System.arraycopy(goiNhan.getData(), goiNhan.getOffset(), banSao, 0,
                        goiNhan.getLength());
                XuLyGoiTin luong = new XuLyGoiTin(serverSocket, banSao, banSao.length,
                        goiNhan.getAddress(), goiNhan.getPort());
                luong.start();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
