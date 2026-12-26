// VD4-1-MR: mở rộng VD07-4 - nhập khoảng cổng UDP cần kiểm tra và thống kê tổng số cổng không bind được.
import java.net.DatagramSocket;
import java.net.SocketException;
import java.util.Scanner;

class VD4_1_MR {
    public static void main(String[] args) {
        // Nâng cấp: cho phép nhập khoảng cổng bắt đầu và kết thúc từ bàn phím
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap cong bat dau: ");
        int batDau = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nhap cong ket thuc: ");
        int ketThuc = Integer.parseInt(sc.nextLine().trim());

        // Nâng cấp: đếm tổng số cổng không thể bind
        int dem = 0;
        for (int port = batDau; port <= ketThuc; port++) {
            try {
                DatagramSocket server = new DatagramSocket(port);
                server.close();
            } catch (SocketException e) {
                System.out.println("Port: " + port + " in use");
                dem++;
            }
        }
        System.out.println("Tong cong khong bind duoc: " + dem);
    }
}
