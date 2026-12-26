// VD6-1-Server: code mẫu trong VD07-3-6.pdf (VD07-6) - FTP Server UDP gửi nội dung file cho Client (cổng 9878).
import java.io.File;
import java.io.FileInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

class VD6_1_Server {
    public static void main(String[] args) throws Exception {
        DatagramSocket serverSocket = new DatagramSocket(9878);
        System.out.println("FTP Server (UDP) dang lang nghe cong 9878...");
        byte[] buffer = new byte[1024];

        while (true) {
            DatagramPacket goiYeuCau = new DatagramPacket(buffer, buffer.length);
            serverSocket.receive(goiYeuCau);
            String tenTapTin = new String(goiYeuCau.getData(), goiYeuCau.getOffset(),
                    goiYeuCau.getLength()).trim();
            InetAddress diaChiClient = goiYeuCau.getAddress();
            int congClient = goiYeuCau.getPort();
            System.out.println("Client " + diaChiClient.getHostAddress() + ":" + congClient
                    + " xin tap tin: " + tenTapTin);

            File file = new File(tenTapTin);
            if (!file.exists()) {
                byte[] baoLoi = "LOI: Khong tim thay tap tin!".getBytes();
                serverSocket.send(new DatagramPacket(baoLoi, baoLoi.length, diaChiClient,
                        congClient));
                continue;
            }

            try (FileInputStream fis = new FileInputStream(file)) {
                byte[] noiDung = new byte[(int) file.length()];
                fis.read(noiDung);
                byte[] tieuDe = "OK:".getBytes();
                byte[] goiTraVe = new byte[tieuDe.length + noiDung.length];
                System.arraycopy(tieuDe, 0, goiTraVe, 0, tieuDe.length);
                System.arraycopy(noiDung, 0, goiTraVe, tieuDe.length, noiDung.length);
                serverSocket.send(new DatagramPacket(goiTraVe, goiTraVe.length,
                        diaChiClient, congClient));
                System.out.println("Da gui xong tap tin (" + noiDung.length + " byte)");
            } catch (Exception e) {
                byte[] baoLoi = ("LOI: " + e.getMessage()).getBytes();
                serverSocket.send(new DatagramPacket(baoLoi, baoLoi.length, diaChiClient,
                        congClient));
            }
        }
    }
}
