// VD2-1-Server: code mẫu trong VD02.pdf (VD06-2) - Server nhận 2 ArrayObject, nhân từng phần tử và gửi trả (cổng 1234).
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

class VD2_1_Server extends Thread {
    static class Connect extends Thread {
        private Socket client = null;
        private ObjectInputStream ois;
        private ObjectOutputStream oos;

        public Connect() {
        }

        public Connect(Socket client) {
            this.client = client;
            try {
                ois = new ObjectInputStream(client.getInputStream());
                oos = new ObjectOutputStream(client.getOutputStream());
            } catch (Exception e) {
                System.err.println(e);
            }
            this.start();
        }

        @Override
        public void run() {
            ArrayObject x = null;
            ArrayObject y = null;
            int a1[] = new int[7];
            int a2[] = new int[7];
            int r[] = new int[7];
            try {
                x = (ArrayObject) ois.readObject();
                y = (ArrayObject) ois.readObject();
                a1 = x.getArray();
                a2 = y.getArray();
                for (int i = 0; i < a1.length; i++) {
                    r[i] = a1[i] * a2[i];
                }
                ArrayObject res = new ArrayObject();
                res.setArray(r);
                oos.writeObject(res);
                oos.flush();
                ois.close();
                client.close();
            } catch (Exception e) {
            }
        }
    }

    private ServerSocket ss;

    public static void main(String args[]) throws Exception {
        new VD2_1_Server();
    }

    public VD2_1_Server() throws Exception {
        ss = new ServerSocket(1234);
        System.out.println("Server running on port " + 1234);
        this.start();
    }

    @Override
    public void run() {
        while (true) {
            try {
                System.out.println("Waiting for client...");
                Socket s = ss.accept();
                System.out.println("Accepting a connection from:" + s.getInetAddress());
                Connect c = new Connect(s);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
