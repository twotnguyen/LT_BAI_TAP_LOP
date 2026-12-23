// VD6-1-Client-MR: mở rộng VD05-6 Client - thêm nhãn "Du lieu nhan duoc:" trước chuỗi thời gian nhận từ Server.
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.UnknownHostException;

class VD6_1_Client_MR {
    public static void main(String[] args) throws IOException {
        String hostname = "127.0.0.1";
        int port = 2021;

        try {
            Socket socket = new Socket(hostname, port);
            InputStream input = socket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            String time = reader.readLine();
            // Nâng cấp: thêm nhãn "Du lieu nhan duoc:" trước thời gian nhận được
            System.out.println("Du lieu nhan duoc: " + time);
        } catch (UnknownHostException e) {
            System.out.println("Server not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O error: " + e.getMessage());
        }
    }
}
