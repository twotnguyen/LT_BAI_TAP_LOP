// VD1-1-MR: mở rộng - liệt kê tất cả địa chỉ IP thuộc tên miền và xác định lớp mạng (IPv4).
import java.net.InetAddress;
import java.net.URI;
import java.util.Scanner;

class VD1_1_MR {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhap ten mien can kiem tra (Enter = hutech.edu.vn): ");
            // Nâng cấp 1: đọc an toàn (tránh lỗi khi EOF), cắt khoảng trắng và gán mặc định nếu nhấn Enter rỗng
            String s = sc.hasNextLine() ? sc.nextLine().trim() : "";
            if (s.isEmpty()) {
                s = "hutech.edu.vn";
            }
            // Nâng cấp 5: nếu người dùng dán nguyên URL (https://... hoặc có dấu /), tự tách lấy phần tên miền
            if (s.contains("://")) {
                String hostOnly = new URI(s).getHost();
                if (hostOnly != null && !hostOnly.isEmpty()) {
                    s = hostOnly;
                }
            } else if (s.contains("/")) {
                s = s.substring(0, s.indexOf('/'));
            }

            // Nâng cấp 2: dùng getAllByName() thay vì getByName() để lấy toàn bộ danh sách IP của tên miền
            InetAddress[] hosts = InetAddress.getAllByName(s);
            System.out.println("Host name: " + hosts[0].getHostName());
            System.out.println("Tong so dia chi IP: " + hosts.length);

            for (int k = 0; k < hosts.length; k++) {
                InetAddress host = hosts[k];
                System.out.println("IP " + (k + 1) + ": " + host.getHostAddress());
                byte[] b = host.getAddress();
                // Nâng cấp 3: chỉ xét lớp mạng A/B/C với địa chỉ IPv4 (4 byte), tránh xét nhầm byte đầu của IPv6 (16 byte)
                if (b.length == 4) {
                    int i = b[0] >= 0 ? b[0] : 256 + b[0];
                    if ((i >= 1) && (i <= 126)) {
                        System.out.println("  -> Dia chi thuoc lop A");
                    } else if ((i >= 128) && (i <= 191)) {
                        System.out.println("  -> Dia chi thuoc lop B");
                    } else if ((i >= 192) && (i <= 223)) {
                        System.out.println("  -> Dia chi thuoc lop C");
                    } else {
                        // Nâng cấp 4: xử lý thêm các dải IPv4 ngoài lớp A/B/C (0, 127 loopback, lớp D/E)
                        System.out.println("  -> Dia chi thuoc lop khac (D/E/loopback)");
                    }
                } else {
                    System.out.println("  -> Dia chi IPv6");
                }
            }
        } catch (Exception e) {
            System.out.println("Khong tim thay dia chi!");
        }
    }
}
