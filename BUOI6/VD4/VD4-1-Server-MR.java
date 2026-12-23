// VD4-1-Server-MR: mở rộng VD06-4 - Server FTP đa tiến trình cổng 100, hiển thị tên máy/IP/port và thông tin Client.
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;

class VD4_1_Server_MR {
    // Nâng cấp: đổi cổng mặc định sang 100 theo yêu cầu mở rộng (demo 2 máy cùng Wi-Fi)
    static int PORT = 100;

    // Nâng cấp: lấy IPv4 LAN theo tuyến mạng mặc định
    static InetAddress diaChiNoiBo(InetAddress macDinh) {
        try (DatagramSocket u = new DatagramSocket()) {
            u.connect(InetAddress.getByName("8.8.8.8"), 53);
            return u.getLocalAddress();
        } catch (IOException e) {
            return macDinh;
        }
    }

    static class XuLyClient extends Thread {
        private final Socket socket;

        XuLyClient(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (Socket s = socket;
                 ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
                 ObjectInputStream ois = new ObjectInputStream(s.getInputStream())) {
                String duongDan = (String) ois.readObject();
                System.out.println("Yeu cau tap tin: " + duongDan);
                File file = new File(duongDan);
                GoiTinFile goi;
                if (!file.exists() || !file.isFile()) {
                    goi = new GoiTinFile(null, null, "Khong tim thay tap tin: " + duongDan);
                } else {
                    try {
                        byte[] data = Files.readAllBytes(file.toPath());
                        goi = new GoiTinFile(file.getName(), data, null);
                    } catch (IOException e) {
                        goi = new GoiTinFile(null, null, "Loi doc tap tin: " + e.getMessage());
                    }
                }
                oos.writeObject(goi);
                oos.flush();
                if (goi.getLoi() == null) {
                    System.out.println("Da gui file " + goi.getTenFile() + " (" + goi.getNoiDung().length + " bytes) cho Client");
                } else {
                    System.out.println("Da gui thong bao loi: " + goi.getLoi());
                }
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Loi xu ly Client: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) throws IOException {
        if (args.length == 1) {
            PORT = Integer.parseInt(args[0]);
        }
        try (ServerSocket server = new ServerSocket(PORT)) {
            InetAddress local = InetAddress.getLocalHost();
            InetAddress ipNoiBo = diaChiNoiBo(local);
            System.out.println("Server: " + local.getHostName() + " / " + ipNoiBo.getHostAddress());
            System.out.println("FTP Server dang lang nghe tai cong " + PORT);
            while (true) {
                Socket client = server.accept();
                System.out.println("Nhan ket noi tu Client: " + client.getInetAddress().getHostName()
                        + " / " + client.getInetAddress().getHostAddress() + " / " + client.getPort());
                new XuLyClient(client).start();
            }
        }
    }
}
