// VD6-1-Server-MR: mở rộng VD07-6 - nhận file do Client gửi lên qua UDP và lưu vào thư mục (cổng 9878).
import java.io.File;
import java.io.FileOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

class VD6_1_Server_MR {
    public static void main(String[] args) throws Exception {
        DatagramSocket serverSocket = new DatagramSocket(9878);
        System.out.println("FTP Server (UDP) dang lang nghe cong 9878...");
        // Nâng cấp: tạo thư mục lưu file nhận từ Client (tương đương C:\LTM trên Windows)
        File thuMucLuu = new File("nhan_upload");
        if (!thuMucLuu.exists()) {
            thuMucLuu.mkdirs();
        }
        byte[] buffer = new byte[65000];

        while (true) {
            DatagramPacket goiNhan = new DatagramPacket(buffer, buffer.length);
            serverSocket.receive(goiNhan);
            InetAddress diaChiClient = goiNhan.getAddress();
            int congClient = goiNhan.getPort();
            int doDai = goiNhan.getLength();

            // Nâng cấp: tách tên file và nội dung theo định dạng "tenFile\n<noiDungByte>"
            byte[] data = goiNhan.getData();
            int viTriXuongDong = -1;
            for (int i = 0; i < doDai; i++) {
                if (data[i] == '\n') {
                    viTriXuongDong = i;
                    break;
                }
            }
            if (viTriXuongDong == -1) {
                byte[] baoLoi = "LOI: Goi tin khong hop le!".getBytes();
                serverSocket.send(new DatagramPacket(baoLoi, baoLoi.length, diaChiClient, congClient));
                continue;
            }

            String tenFile = new File(new String(data, 0, viTriXuongDong).trim()).getName();
            int viTriNoiDung = viTriXuongDong + 1;
            int kichThuocNoiDung = doDai - viTriNoiDung;
            File fileLuu = new File(thuMucLuu, tenFile);

            try (FileOutputStream fos = new FileOutputStream(fileLuu)) {
                fos.write(data, viTriNoiDung, kichThuocNoiDung);
                System.out.println("Da nhan file " + tenFile + " va luu tai " + thuMucLuu.getPath());
                byte[] phanHoi = ("OK: Da luu " + tenFile + " (" + kichThuocNoiDung + " byte)").getBytes();
                serverSocket.send(new DatagramPacket(phanHoi, phanHoi.length, diaChiClient, congClient));
            } catch (Exception e) {
                byte[] baoLoi = ("LOI: " + e.getMessage()).getBytes();
                serverSocket.send(new DatagramPacket(baoLoi, baoLoi.length, diaChiClient, congClient));
            }
        }
    }
}
