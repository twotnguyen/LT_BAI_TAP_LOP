// VD6-1-Client-MR: mở rộng VD07-6 - Client gửi tập tin lên FTP UDP Server (cổng 9878).
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

class VD6_1_Client_MR {
    public static void main(String[] args) throws Exception {
        DatagramSocket clientSocket = new DatagramSocket();
        InetAddress diaChiServer = InetAddress.getByName("localhost");
        BufferedReader banPhim = new BufferedReader(new InputStreamReader(System.in));

        // Nâng cấp: nhập tên/đường dẫn tập tin cần gửi lên Server (Enter dùng mặc định mau_ftp.txt)
        String macDinh = new File("VD6/mau_ftp.txt").exists() ? "VD6/mau_ftp.txt" : "mau_ftp.txt";
        System.out.print("Nhap ten tap tin can gui len server (Enter = " + macDinh + "): ");
        String duongDan = banPhim.readLine();
        if (duongDan == null || duongDan.trim().isEmpty()) {
            duongDan = macDinh;
        }
        File file = new File(duongDan.trim());
        if (!file.exists() || !file.isFile()) {
            System.out.println("LOI: Khong tim thay tap tin: " + duongDan);
            clientSocket.close();
            return;
        }

        byte[] noiDung = new byte[(int) file.length()];
        try (FileInputStream fis = new FileInputStream(file)) {
            fis.read(noiDung);
        }
        // Nâng cấp: đóng gói "tenFile\n<noiDungByte>" rồi gửi lên Server
        byte[] tieuDe = (file.getName() + "\n").getBytes();
        if (tieuDe.length + noiDung.length > 65000) {
            System.out.println("LOI: Tap tin vuot qua gioi han 65000 byte cua goi UDP!");
            clientSocket.close();
            return;
        }
        byte[] goiGuiData = new byte[tieuDe.length + noiDung.length];
        System.arraycopy(tieuDe, 0, goiGuiData, 0, tieuDe.length);
        System.arraycopy(noiDung, 0, goiGuiData, tieuDe.length, noiDung.length);

        clientSocket.send(new DatagramPacket(goiGuiData, goiGuiData.length, diaChiServer, 9878));
        System.out.println("Da gui file " + file.getName() + " len server!");

        byte[] duLieuNhan = new byte[1024];
        DatagramPacket goiNhan = new DatagramPacket(duLieuNhan, duLieuNhan.length);
        clientSocket.receive(goiNhan);
        System.out.println("Server: " + new String(goiNhan.getData(), 0, goiNhan.getLength()));
        clientSocket.close();
    }
}
