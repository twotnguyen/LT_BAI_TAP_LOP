// VD1-3-MR: mở rộng - hiển thị IP từng tên miền khi khác IP, hoặc gộp chung khi cùng IP.
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

class VD1_3_MR {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap ten mien thu nhat: ");
        String domain1 = scanner.nextLine();

        System.out.print("Nhap ten mien thu hai: ");
        String domain2 = scanner.nextLine();

        try {
            InetAddress address1 = InetAddress.getByName(domain1);
            InetAddress address2 = InetAddress.getByName(domain2);

            if (address1.getHostAddress().equals(address2.getHostAddress())) {
                // Nâng cấp 1: hiển thị kèm tên cả 2 tên miền khi cùng IP
                System.out.println("Ten mien " + domain1 + " va ten mien " + domain2 + " co cung IP: " + address1.getHostAddress());
            } else {
                // Nâng cấp 2: hiển thị riêng IP của từng tên miền trước khi báo khác IP
                System.out.println("Ten mien " + domain1 + " - IP: " + address1.getHostAddress());
                System.out.println("Ten mien " + domain2 + " - IP: " + address2.getHostAddress());
                System.out.println("Hai ten mien khong cung IP");
            }
        } catch (UnknownHostException e) {
            System.err.println("Loi: Khong the tim thay dia chi IP cho mot hoac ca hai ten mien.");
        }
    }
}
