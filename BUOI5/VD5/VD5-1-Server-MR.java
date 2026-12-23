// VD5-1-Server-MR: mở rộng VD05-5 Server - in chi tiết dữ liệu nhận/kết quả và kiểm soát lỗi số, phép toán, chia cho 0.
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

class VD5_1_Server_MR {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(1234);
        // Nâng cấp: in "Server listening..." giống mẫu mở rộng
        System.out.println("Server listening...");
        try {
            Socket socket;
            while ((socket = server.accept()) != null) {
                Scanner in = new Scanner(socket.getInputStream());
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                if (!in.hasNextLine()) {
                    socket.close();
                    continue;
                }
                String chuoi = in.nextLine().trim();
                // Nâng cấp: tách và kiểm soát lỗi định dạng số, phép toán hợp lệ, và chia cho 0
                String[] parts = chuoi.split("@");
                if (parts.length != 3) {
                    String err = "Loi: du lieu khong hop le";
                    System.out.println(err);
                    out.println(err);
                    socket.close();
                    continue;
                }
                int so1, so2;
                try {
                    so1 = Integer.parseInt(parts[0].trim());
                    so2 = Integer.parseInt(parts[2].trim());
                } catch (NumberFormatException e) {
                    String err = "Loi: gia tri so khong hop le";
                    System.out.println(err);
                    out.println(err);
                    socket.close();
                    continue;
                }
                String pheptoan = parts[1].trim();
                System.out.println("Nhan so thu 1: " + so1);
                System.out.println("Nhan so thu 2: " + so2);
                System.out.println("Nhan phep toan: " + pheptoan);

                String kq;
                switch (pheptoan) {
                    case "+":
                        kq = String.valueOf(so1 + so2);
                        break;
                    case "-":
                        kq = String.valueOf(so1 - so2);
                        break;
                    case "*":
                        kq = String.valueOf(so1 * so2);
                        break;
                    case "/":
                        kq = (so2 == 0) ? "Loi: khong the chia cho 0" : String.valueOf((float) so1 / so2);
                        break;
                    default:
                        kq = "Loi: phep toan khong hop le (" + pheptoan + ")";
                        break;
                }
                System.out.println("Ket qua tinh toan: " + kq);
                out.println(kq);
                socket.close();
            }
        } catch (IOException e) {
        }
    }
}
