// VD1-2-MR: mở rộng - nhập tên miền cụ thể và tên miền muốn kiểm tra tất cả IP từ bàn phím.
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

class VD1_2_MR {
    public static void main(String[] args) throws UnknownHostException {
        Scanner sc = new Scanner(System.in);

        InetAddress ip = InetAddress.getLocalHost();
        System.out.println("Host name: " + ip.getHostName());
        System.out.println("Host name: " + ip.getHostAddress());

        // Nâng cấp 1: nhập tên miền cụ thể từ bàn phím thay vì cố định "www.hutech.edu.vn"
        System.out.print("\nNhap ten mien cu the: ");
        String d1 = sc.nextLine();
        ip = InetAddress.getByName(d1);
        System.out.println("Host Name: " + ip.getHostName());
        System.out.println("IP Address: " + ip.getHostAddress());

        // Nâng cấp 2: nhập tên miền muốn kiểm tra tất cả IP từ bàn phím thay vì cố định "www.google.com"
        System.out.print("\nNhap ten mien muon kiem tra IP: ");
        String d2 = sc.nextLine();
        System.out.println("All Address of " + d2 + ":");
        InetAddress sw[] = InetAddress.getAllByName(d2);
        for (int i = 0; i < sw.length; i++) {
            System.out.println(sw[i]);
        }
    }
}
