// VD6-1-Server: đề VD06-1 - Server đa tiến trình Echo cổng 2008, mỗi Client một thread.
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

class VD6_1_Server {
    static class EchoServer extends Thread {
        private final Socket socket;

        EchoServer(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try (Socket s = socket;
                 BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                 PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
                System.out.println("Serving: " + s);
                while (true) {
                    System.out.println("....Server is waiting...");
                    String line = in.readLine();
                    if (line == null) {
                        break;
                    }
                    System.out.println("Received: " + line);
                    out.println(line.toUpperCase());
                    System.out.println("From: " + s);
                }
            } catch (IOException e) {
                System.err.println("Loi xu ly Client: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) throws IOException {
        int port = 2008;
        ServerSocket server = new ServerSocket(port);
        System.out.println("TCP/Server : " + InetAddress.getLocalHost() + " ,Port " + port);
        while (true) {
            Socket client = server.accept();
            new EchoServer(client).start();
        }
    }
}
