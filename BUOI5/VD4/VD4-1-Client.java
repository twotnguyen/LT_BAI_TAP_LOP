// VD4-1-Client: code mẫu trong VD04.pdf (VD05-4) - TCP Client gửi chuỗi và nhận kết quả in hoa từ Server (cổng 2007).
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

class VD4_1_Client {
    public static void main(String[] args) {
        String hostname = "127.0.0.1";
        if (args.length > 0) {
            hostname = args[0];
        }
        PrintWriter pw = null;
        BufferedReader br = null;
        try {
            Socket s = new Socket(hostname, 2007);
            br = new BufferedReader(new InputStreamReader(s.getInputStream()));
            BufferedReader user;
            user = new BufferedReader(new InputStreamReader(System.in));
            pw = new PrintWriter(s.getOutputStream());
            System.out.println("Server connected ! ");

            while (true) {
                String st = user.readLine();
                if (st.equals("exit")) {
                    break;
                }
                pw.println(st);
                pw.flush();
                System.out.println(br.readLine());
            }
        } catch (IOException e) {
            System.err.println(e);
        } finally {
            try {
                if (br != null) {
                    br.close();
                }
                if (pw != null) {
                    pw.close();
                }
            } catch (IOException e) {
                System.err.println(e);
            }
        }
    }
}
