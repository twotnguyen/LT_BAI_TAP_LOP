// VD5-1-Client: code mẫu trong VD05.pdf (VD05-5) - TCP Client nhập 2 số nguyên và phép toán gửi lên Server (cổng 1234).
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

class VD5_1_Client {
    public static void main(String[] args) {
        Socket socket = null;
        PrintWriter out = null;
        Scanner in = null;

        int so1, so2;
        String pheptoan, chuoi, ketqua;

        in = new Scanner(System.in);
        out = new PrintWriter(System.out, true);
        out.println("Nhap so thu 1: ");
        so1 = in.nextInt();
        out.println("Nhap so thu 2: ");
        so2 = in.nextInt();
        out.println("Nhap phep toan(+-*/): ");
        pheptoan = in.next();
        chuoi = so1 + "@" + pheptoan + "@" + so2;
        try {
            socket = new Socket("127.0.0.1", 1234);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new Scanner(socket.getInputStream());
            out.println(chuoi);
            ketqua = in.nextLine().trim();
            System.out.println("Ket qua: " + ketqua);
            socket.close();
        } catch (IOException e) {
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException ex) {
                }
            }
        }
    }
}
