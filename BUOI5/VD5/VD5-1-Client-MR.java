// VD5-1-Client-MR: mở rộng VD05-5 Client - kiểm soát lỗi nhập số nguyên và phép toán, in thông báo kết nối và nhãn kết quả.
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

class VD5_1_Client_MR {
    // Nâng cấp: hàm đọc số nguyên có kiểm soát lỗi nhập sai định dạng
    static int nhapSoNguyen(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Gia tri khong hop le! Vui long nhap so nguyen.");
            }
        }
    }

    // Nâng cấp: hàm đọc phép toán chỉ chấp nhận +, -, *, / (và tránh chia cho 0)
    static String nhapPhepToan(Scanner sc, int so2) {
        while (true) {
            System.out.print("Nhap phep toan (+-*/): ");
            String op = sc.nextLine().trim();
            if (!op.equals("+") && !op.equals("-") && !op.equals("*") && !op.equals("/")) {
                System.out.println("Phep toan khong hop le! Chi nhap +, -, *, /.");
                continue;
            }
            if (op.equals("/") && so2 == 0) {
                System.out.println("Khong the chia cho 0! Vui long chon phep toan khac.");
                continue;
            }
            return op;
        }
    }

    public static void main(String[] args) {
        Socket socket = null;
        PrintWriter out = null;
        Scanner in = null;

        int so1, so2;
        String pheptoan, chuoi, ketqua;

        in = new Scanner(System.in);
        so1 = nhapSoNguyen(in, "Nhap so thu 1: ");
        so2 = nhapSoNguyen(in, "Nhap so thu 2: ");
        pheptoan = nhapPhepToan(in, so2);
        chuoi = so1 + "@" + pheptoan + "@" + so2;
        try {
            socket = new Socket("127.0.0.1", 1234);
            // Nâng cấp: thông báo đã kết nối Server và hiển thị "Nhan ket qua: ..."
            System.out.println("Server connected !");
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new Scanner(socket.getInputStream());
            out.println(chuoi);
            ketqua = in.nextLine().trim();
            System.out.println("Nhan ket qua: " + ketqua);
            socket.close();
        } catch (IOException e) {
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException ex) {
                }
            }
        }
    }
}
