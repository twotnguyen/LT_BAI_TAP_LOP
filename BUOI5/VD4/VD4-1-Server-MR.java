// VD4-1-Server-MR: mở rộng VD05-4 Server - hiển thị trạng thái lắng nghe, chuỗi nhận được và kết quả xử lý.
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

class VD4_1_Server_MR {
    public static void main(String[] args) {
        int port = 2007;
        try {
            ServerSocket ss = new ServerSocket(port);
            // Nâng cấp: in thông báo khi Server bắt đầu lắng nghe
            System.out.println("Server listening...");
            Socket s = null;
            while (true) {
                try {
                    s = ss.accept();
                    PrintWriter pw;
                    BufferedReader br;
                    pw = new PrintWriter(new OutputStreamWriter(s.getOutputStream()));
                    br = new BufferedReader(new InputStreamReader(s.getInputStream()));
                    while (true) {
                        String line = br.readLine();
                        if (line == null || line.equals("exit")) {
                            break;
                        }
                        // Nâng cấp: in chuỗi nhận được và kết quả sau khi chuyển in hoa
                        System.out.println("Da nhan chuoi: " + line);
                        String upper = line.toUpperCase();
                        System.out.println("Da xu ly, KQ là: " + upper);
                        pw.println(upper);
                        pw.flush();
                    }
                } catch (IOException e) {
                } finally {
                    try {
                        if (s != null) {
                            s.close();
                        }
                    } catch (IOException e) {
                    }
                }
            }
        } catch (IOException e) {
        }
    }
}
