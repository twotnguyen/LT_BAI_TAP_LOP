// VD1-1: code mẫu trong VD07-1+2.pdf (VD07-1) - minh họa cấu trúc gói tin DatagramPacket.
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.UnknownHostException;

class VD1_1 {
    public static void main(String[] args) {
        String s = "Hello Hutech";
        byte[] data = s.getBytes();
        try {
            InetAddress ia = InetAddress.getByName("www.hutech.edu.vn");
            int port = 7;
            DatagramPacket dp;
            dp = new DatagramPacket(data, data.length, ia, port);
            System.out.println("Address: " + dp.getAddress());
            System.out.println("Port: " + dp.getPort());
            System.out.println("Length: " + dp.getLength());
            System.out.println("Data: ");
            s = new String(dp.getData(), dp.getOffset(), dp.getLength());
            System.out.println(s);
        } catch (UnknownHostException e) {
            System.out.println(e);
        }
    }
}
