// VD6-1-Client: đề VD06-1 - Client gửi chuỗi lên Server Echo cổng 2008 và nhận chữ in hoa.
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

class VD6_1_Client {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 2008);
        System.out.println("socket = " + socket);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedReader user = new BufferedReader(new InputStreamReader(System.in));
        String line;
        while (true) {
            System.out.println("Nhap chuoi (exit de ket thuc):");
            line = user.readLine();
            if (line == null || line.equals("exit")) {
                break;
            }
            out.println(line);
            System.out.println("Received: " + in.readLine());
        }
        socket.close();
    }
}
