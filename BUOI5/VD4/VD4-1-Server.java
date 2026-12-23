// VD4-1-Server: code mẫu trong VD04.pdf (VD05-4) - TCP Server nhận chuỗi và trả về chữ in hoa (cổng 2007).
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

class VD4_1_Server {
    public static void main(String[] args) {
        int port = 2007;
        try {
            ServerSocket ss = new ServerSocket(port);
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
                        if (line.equals("exit")) {
                            break;
                        }
                        String upper = line.toUpperCase();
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
