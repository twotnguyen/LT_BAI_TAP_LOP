// VD6-1-Server-MR: mở rộng VD05-6 Server - in thêm thời gian hiện tại của Server ngay khi bắt đầu lắng nghe.
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;

class VD6_1_Server_MR {
    public static void main(String[] args) throws IOException {
        int port = 2021;

        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Server is listening on port " + port);
            // Nâng cấp: in thêm thời gian hiện tại của Server khi khởi động
            System.out.println("Hien tai la: " + new Date().toString());

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("New client connected");

                OutputStream output = socket.getOutputStream();
                PrintWriter writer = new PrintWriter(output, true);

                writer.println(new Date().toString());
            }
        } catch (IOException e) {
            System.out.println("Server exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
