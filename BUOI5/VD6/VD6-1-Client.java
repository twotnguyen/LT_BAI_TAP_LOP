// VD6-1-Client: code mẫu trong VD06.pdf (VD05-6) - TCP Client kết nối Server tự tạo và in ngày giờ nhận được (cổng 2021).
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.UnknownHostException;

class VD6_1_Client {
    public static void main(String[] args) throws IOException {
        String hostname = "127.0.0.1";
        int port = 2021;

        try {
            Socket socket = new Socket(hostname, port);
            InputStream input = socket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            String time = reader.readLine();
            System.out.println(time);
        } catch (UnknownHostException e) {
            System.out.println("Server not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O error: " + e.getMessage());
        }
    }
}
