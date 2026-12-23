// VD4-1-Client-MR: mở rộng VD05-4 Client - thêm lời nhắc nhập và nhãn phản hồi từ Server.
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

class VD4_1_Client_MR {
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
                // Nâng cấp: in lời nhắc nhập chuỗi và nhãn cho phản hồi từ Server
                System.out.print("Nhap chuoi ky tu gui den server: ");
                String st = user.readLine();
                if (st == null || st.equals("exit")) {
                    break;
                }
                pw.println(st);
                pw.flush();
                System.out.println("Nhan phan hoi tu server: " + br.readLine());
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
