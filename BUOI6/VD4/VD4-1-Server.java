// VD4-1-Server: đề VD06-4 - Server FTP đa tiến trình dùng tuần tự hóa GoiTinFile (cổng 2121).
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;

class VD4_1_Server {
    static int PORT = 2121;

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
                System.out.println("Da xu ly yeu cau: " + duongDan + " -> " + (goi.getLoi() == null ? "OK" : goi.getLoi()));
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
            System.out.println("FTP Server running on port " + PORT);
            while (true) {
                Socket client = server.accept();
                System.out.println("Client connected: " + client.getInetAddress().getHostAddress() + ":" + client.getPort());
                new XuLyClient(client).start();
            }
        }
    }
}
