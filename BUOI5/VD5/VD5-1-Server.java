// VD5-1-Server: code mẫu trong VD05.pdf (VD05-5) - TCP Server nhận 2 số nguyên và phép toán (+, -, *, /), trả về kết quả (cổng 1234).
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

class VD5_1_Server {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(1234);
        System.out.println("Server listening");
        try {
            Socket socket;
            while ((socket = server.accept()) != null) {
                Scanner in = new Scanner(socket.getInputStream());
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                String chuoi = in.nextLine().trim();
                in = new Scanner(chuoi);
                in.useDelimiter("@");
                int so1 = in.nextInt();
                String pheptoan = in.next();
                int so2 = in.nextInt();
                switch (pheptoan) {
                    case "+":
                        out.println(so1 + so2);
                        break;
                    case "-":
                        out.println(so1 - so2);
                        break;
                    case "*":
                        out.println(so1 * so2);
                        break;
                    case "/":
                        out.println((float) so1 / so2);
                        break;
                    default:
                        break;
                }
            }
        } catch (IOException e) {
        }
    }
}
