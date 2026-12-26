// VD6-1-Client: code mẫu trong VD07-3-6.pdf (VD07-6) - FTP Client UDP xin file từ Server và lưu lại (cổng 9878).
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

class VD6_1_Client {
    public static void main(String[] args) throws Exception {
        DatagramSocket clientSocket = new DatagramSocket();
        InetAddress diaChiServer = InetAddress.getByName("localhost");
        BufferedReader banPhim = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Nhap ten tap tin can xin tu server: ");
        String tenTapTin = banPhim.readLine();

        byte[] duLieuGui = tenTapTin.getBytes();
        DatagramPacket goiGui = new DatagramPacket(duLieuGui, duLieuGui.length,
                diaChiServer, 9878);
        clientSocket.send(goiGui);

        byte[] duLieuNhan = new byte[65000];
        DatagramPacket goiNhan = new DatagramPacket(duLieuNhan, duLieuNhan.length);
        clientSocket.receive(goiNhan);

        int doDai = goiNhan.getLength();
        String tienTo = new String(goiNhan.getData(), 0, Math.min(3, doDai));
        if (tienTo.startsWith("LOI")) {
            System.out.println(new String(goiNhan.getData(), 0, doDai));
        } else {
            int viTriNoiDung = 3;
            String tenTapTinLuu = "nhan_" + tenTapTin;
            try (FileOutputStream fos = new FileOutputStream(tenTapTinLuu)) {
                fos.write(goiNhan.getData(), viTriNoiDung, doDai - viTriNoiDung);
            }
            System.out.println("Da nhan va luu thanh cong: " + tenTapTinLuu + " (" + (doDai
                    - viTriNoiDung) + " byte)");
        }
        clientSocket.close();
    }
}
