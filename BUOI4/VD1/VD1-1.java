// VD1-1: code mẫu trong VD01.pdf - nhập tên miền, phân giải IP và xác định lớp mạng A, B, C.
import java.net.InetAddress;
import java.util.Scanner;

class VD1_1 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhap ten mien can kiem tra: ");
            String s = sc.nextLine();

            InetAddress host = InetAddress.getByName(s);
            System.out.println("Host name: " + host.getHostName());
            System.out.println("IP address: " + host.getHostAddress());

            byte[] b = host.getAddress();
            int i = b[0] >= 0 ? b[0] : 256 + b[0];
            if ((i >= 1) && (i <= 126)) {
                System.out.println("Dia chi thuoc lop A");
            }
            if ((i >= 128) && (i <= 191)) {
                System.out.println("Dia chi thuoc lop B");
            }
            if ((i >= 192) && (i <= 223)) {
                System.out.println("Dia chi thuoc lop C");
            }
        } catch (Exception e) {
            System.out.println("Khong tim thay dia chi!");
            return;
        }
    }
}
