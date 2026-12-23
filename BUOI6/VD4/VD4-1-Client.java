// VD4-1-Client: đề VD06-4 - Client gửi đường dẫn file lên Server FTP cổng 2121, nhận GoiTinFile và lưu lại.
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

class VD4_1_Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 2121;
        Scanner sc = new Scanner(System.in);
        String macDinh = new File("VD4/mau_ftp.txt").exists() ? "VD4/mau_ftp.txt" : "mau_ftp.txt";
        System.out.print("Nhap duong dan tap tin tren Server (Enter = " + macDinh + "): ");
        String duongDan = sc.hasNextLine() ? sc.nextLine().trim() : "";
        if (duongDan.isEmpty()) {
            duongDan = macDinh;
        }

        try (Socket socket = new Socket(host, port);
             ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream ois = new ObjectInputStream(socket.getInputStream())) {
            oos.writeObject(duongDan);
            oos.flush();

            GoiTinFile goi = (GoiTinFile) ois.readObject();
            if (goi.getLoi() != null) {
                System.out.println("Loi tu Server: " + goi.getLoi());
                return;
            }

            String tenLuu = "nhan_" + goi.getTenFile();
            try (FileOutputStream fos = new FileOutputStream(tenLuu)) {
                fos.write(goi.getNoiDung());
            }
            System.out.println("Ten tap tin: " + goi.getTenFile());
            System.out.println("Noi dung:");
            System.out.println(new String(goi.getNoiDung(), StandardCharsets.UTF_8));
            System.out.println("Da luu thanh: " + tenLuu);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Loi ket noi: " + e.getMessage());
        }
    }
}
