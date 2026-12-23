// VD1-2: code mẫu trong VD01.pdf - lấy IP localhost, phân giải tên miền và liệt kê tất cả IP của google.
import java.net.InetAddress;
import java.net.UnknownHostException;

class VD1_2 {
    public static void main(String[] args) throws UnknownHostException {
        InetAddress ip = InetAddress.getLocalHost();
        System.out.println("Host name: " + ip.getHostName());
        System.out.println("Host name: " + ip.getHostAddress());

        ip = InetAddress.getByName("www.hutech.edu.vn");
        System.out.println("\nHost Name: " + ip.getHostName());
        System.out.println("IP Address: " + ip.getHostAddress());

        System.out.println("\nAll Address of google: ");
        InetAddress sw[] = InetAddress.getAllByName("www.google.com");
        for (int i = 0; i < sw.length; i++) {
            System.out.println(sw[i]);
        }
    }
}
