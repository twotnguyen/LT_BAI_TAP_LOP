// VD1-1-MR: mở rộng VD07-1 - nhập URL và cổng UDP đích, hiển thị cổng web từ URL và họ tên.
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Scanner;

class VD1_1_MR {
    public static void main(String[] args) {
        // Nâng cấp: nội dung gói tin là họ và tên sinh viên
        String s = "Nguyen Ngoc Tinh";
        byte[] data = s.getBytes();
        Scanner sc = new Scanner(System.in);
        try {
            // Nâng cấp: nhập URL website và cổng UDP đích từ bàn phím
            System.out.print("Nhap URL: ");
            String urlStr = sc.nextLine().trim();
            System.out.print("Nhap cong UDP: ");
            int port = Integer.parseInt(sc.nextLine().trim());

            URL url = new URL(urlStr);
            int webPort = url.getPort() != -1 ? url.getPort() : url.getDefaultPort();
            InetAddress ia = InetAddress.getByName(url.getHost());

            DatagramPacket dp = new DatagramPacket(data, data.length, ia, port);
            System.out.println("Address: " + dp.getAddress());
            System.out.println("Web Port: " + webPort);
            System.out.println("UDP Port: " + dp.getPort());
            System.out.println("Length: " + dp.getLength());
            System.out.println("Data: ");
            s = new String(dp.getData(), dp.getOffset(), dp.getLength());
            System.out.println(s);
        } catch (MalformedURLException | UnknownHostException | NumberFormatException e) {
            System.out.println(e);
        }
    }
}
