// VD3-1-MR: mở rộng VD05-3 - hiển thị thêm địa chỉ IP WAN trong phần thông tin tại máy cục bộ.
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.Socket;
import java.net.URI;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.Scanner;

class VD3_1_MR {
    // Nâng cấp: lấy địa chỉ IP WAN qua dịch vụ trả về IP dạng văn bản thuần
    static String layIpWan() {
        try {
            URLConnection conn = URI.create("https://api.ipify.org").toURL().openConnection();
            conn.setConnectTimeout(4000);
            conn.setReadTimeout(4000);
            try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                String ip = br.readLine();
                if (ip != null && !ip.trim().isEmpty()) {
                    return ip.trim();
                }
            }
        } catch (IOException ignored) {
        }
        return "Khong lay duoc";
    }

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
            // Nâng cấp: in thêm địa chỉ IP WAN ngay dưới cổng cục bộ
            System.out.println("Dia chi IP WAN: " + layIpWan());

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
