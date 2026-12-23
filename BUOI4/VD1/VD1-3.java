// VD1-3: code mẫu trong VD01.pdf - nhập 2 tên miền, kiểm tra có cùng địa chỉ IP hay không.
/*
 * Gợi ý tên miền để test:
 * - Cùng IP:
 *   + stackoverflow.com         & superuser.com
 *   + superuser.com             & serverfault.com
 *   + maven.apache.org          & tomcat.apache.org
 *   + httpd.apache.org          & spark.apache.org
 *   + www.w3.org                & validator.w3.org
 *   + en.wikipedia.org          & commons.wikimedia.org
 *   + en.wikipedia.org          & vi.wikipedia.org
 *   + hutech.edu.vn             & www.hutech.edu.vn
 *   + wwms.nkengineering.com.vn & staff.nkengineering.com.vn
 * - Khác IP:
 *   + facebook.com              & youtube.com
 *   + vnexpress.net             & tuoitre.vn
 *   + daotao.hutech.edu.vn      & sinhvien.hutech.edu.vn
 */
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

class VD1_3 {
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
                System.out.println("Hai ten mien co cung dia chi IP: " + address1.getHostAddress());
            } else {
                System.out.println("Hai ten mien khong cung dia chi IP.");
            }
        } catch (UnknownHostException e) {
            System.err.println("Loi: Khong the tim thay dia chi IP cho mot hoac ca hai ten mien.");
        }
    }
}
