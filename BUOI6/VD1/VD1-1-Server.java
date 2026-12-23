// VD1-1-Server: code mẫu trong VD01.pdf (VD06-1) - Server Echo đa tiến trình (cổng 2008).
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

class VD1_1_Server {
    static class EchoServe extends Thread {
        private Socket socket;
        private BufferedReader in;
        private PrintWriter out;

        public EchoServe(Socket s) throws IOException {
            socket = s;
            System.out.println("Serving: " + socket);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())), true);
            start();
        }

        @Override
        public void run() {
            try {
                while (true) {
                    System.out.println("....Server is waiting...");
                    String str = in.readLine();
                    if (str == null || str.equals("exit")) {
                        break;
                    }
                    System.out.println("Received: " + str);
                    System.out.println("From: " + socket);
                    String upper = str.toUpperCase();
                    out.println(upper);
                }
                System.out.println("Disconnected with.." + socket);
            } catch (IOException e) {
            } finally {
                try {
                    socket.close();
                } catch (IOException e) {
                }
            }
        }
    }

    static int PORT = 2008;

    public static void main(String[] args) throws IOException {
        if (args.length == 1) {
            PORT = Integer.parseInt(args[0]);
        }
        ServerSocket s = new ServerSocket(PORT);
        InetAddress addrs = InetAddress.getLocalHost();
        System.out.println("TCP/Server : " + addrs + " ,Port " + s.getLocalPort());
        try {
            while (true) {
                Socket socket = s.accept();
                try {
                    new EchoServe(socket);
                } catch (IOException e) {
                    socket.close();
                }
            }
        } finally {
            s.close();
        }
    }
}
