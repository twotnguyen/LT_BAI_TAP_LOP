// VD5-1-Server: code mẫu trong VD07-3-6.pdf (VD07-5) - UDP Server đa tuyến chuyển chữ in hoa (cổng 9877).
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

class VD5_1_Server {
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
                System.out.println("Da xu ly va tra loi cho " +
                        diaChiClient.getHostAddress() + ":" + congClient);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) throws SocketException {
        DatagramSocket serverSocket = new DatagramSocket(9877);
        System.out.println("UDP Server da tuyen dang lang nghe cong 9877...");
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
