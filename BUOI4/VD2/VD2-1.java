// VD2-1: code mẫu trong VD02.pdf - tách và hiển thị các thành phần của URL.
import java.net.MalformedURLException;
import java.net.URL;

class VD2_1 {
    public static void main(String[] args) {
        try {
            URL u = new URL("https://www.hutech.edu.vn:443/quocte/tuyen-sinh/thong-bao-tuyen-sinh");
            System.out.println("The protocol is: " + u.getProtocol());
            System.out.println("The host is: " + u.getHost());
            System.out.println("The port is: " + u.getPort());
            System.out.println("The file is: " + u.getFile());
            System.out.println("The anchor is: " + u.getRef());
            System.out.println("The query is: " + u.getQuery());
        } catch (MalformedURLException e) {
        }
    }
}
