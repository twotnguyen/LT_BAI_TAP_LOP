// VD3-1: code mẫu trong VD03.pdf (VD05-3) - đọc thông tin Socket cục bộ và máy đích trên cổng 80.
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

class VD3_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten mien can ket noi (cong 80): ");
        String host = sc.nextLine();

        try (Socket socket = new Socket(host, 80)) {
            System.out.println("--- Thong tin Socket tai may cuc bo ---");
            InetAddress diaChiCucBo = socket.getLocalAddress();
            int congCucBo = socket.getLocalPort();
            System.out.println("Dia chi cuc bo: " + diaChiCucBo.getHostAddress());
            System.out.println("Cong cuc bo: " + congCucBo);

            System.out.println("--- Thong tin Socket cua may ket noi (cong 80) ---");
            InetAddress diaChiMayDich = socket.getInetAddress();
            int congMayDich = socket.getPort();
            System.out.println("Dia chi may dich: " + diaChiMayDich.getHostAddress());
            System.out.println("Cong may dich: " + congMayDich);
        } catch (UnknownHostException e) {
            System.out.println("Khong tim thay may chu!");
        } catch (IOException e) {
            System.out.println("Loi ket noi: " + e.getMessage());
        }
    }
}
