// VD2-1-Server-MR: mở rộng VD06-2 - hỗ trợ mảng kích thước bất kỳ, in mảng nhận được và kết quả tính toán.
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

class VD2_1_Server_MR extends Thread {
    // Nâng cấp: định dạng mảng thành chuỗi ngăn cách bởi dấu phẩy
    static String dinhDangMang(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(arr[i]);
        }
        return sb.toString();
    }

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
            try {
                x = (ArrayObject) ois.readObject();
                y = (ArrayObject) ois.readObject();
                int a1[] = x.getArray();
                int a2[] = y.getArray();
                // Nâng cấp: cấp phát mảng kết quả theo kích thước thực tế thay vì cố định 7
                int r[] = new int[a1.length];
                for (int i = 0; i < a1.length; i++) {
                    r[i] = a1[i] * a2[i];
                }
                // Nâng cấp: in chi tiết 2 mảng nhận được, kết quả tính toán và xác nhận đã gửi
                System.out.println("Nhận mảng 1: " + dinhDangMang(a1));
                System.out.println("Nhận mảng 2: " + dinhDangMang(a2));
                System.out.println("Kết quả tính toán: " + dinhDangMang(r));
                ArrayObject res = new ArrayObject();
                res.setArray(r);
                oos.writeObject(res);
                oos.flush();
                System.out.println("Đã gửi cho Client");
                ois.close();
                client.close();
            } catch (Exception e) {
            }
        }
    }

    private ServerSocket ss;

    public static void main(String args[]) throws Exception {
        new VD2_1_Server_MR();
    }

    public VD2_1_Server_MR() throws Exception {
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
