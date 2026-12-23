// VD4-1-Client-MR: mở rộng VD06-4 - Client nhập IP, port Server và đường dẫn tập tin cần tải.
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

class VD4_1_Client_MR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Nâng cấp: nhập IP và port Server (Enter dùng mặc định 127.0.0.1 và 100)
        System.out.print("Nhap IP Server (Enter = 127.0.0.1): ");
        String host = sc.hasNextLine() ? sc.nextLine().trim() : "";
        if (host.isEmpty()) {
            host = "127.0.0.1";
        }
        System.out.print("Nhap port Server (Enter = 100): ");
        String portStr = sc.hasNextLine() ? sc.nextLine().trim() : "";
        int port = portStr.isEmpty() ? 100 : Integer.parseInt(portStr);

        String macDinh = new File("VD4/mau_ftp.txt").exists() ? "VD4/mau_ftp.txt" : "mau_ftp.txt";
        System.out.print("Nhap duong dan tap tin tren Server (Enter = " + macDinh + "): ");
        String duongDan = sc.hasNextLine() ? sc.nextLine().trim() : "";
        if (duongDan.isEmpty()) {
            duongDan = macDinh;
        }

        try (Socket socket = new Socket(host, port);
             ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream ois = new ObjectInputStream(socket.getInputStream())) {
            System.out.println("Da ket noi Server <" + socket.getInetAddress().getHostName()
                    + " / " + socket.getInetAddress().getHostAddress() + " / Port " + socket.getPort() + ">");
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
            System.out.println("Kich thuoc: " + goi.getNoiDung().length + " bytes");
            System.out.println("Noi dung:");
            System.out.println(new String(goi.getNoiDung(), StandardCharsets.UTF_8));
            System.out.println("Da luu thanh: " + tenLuu);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Loi ket noi: " + e.getMessage());
        }
    }
}
