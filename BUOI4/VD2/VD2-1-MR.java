// VD2-1-MR: mở rộng - chạy URL khác, sử dụng 2 port khác nhau.
import java.net.MalformedURLException;
import java.net.URL;

class VD2_1_MR {
    // Nâng cấp 1: tách thành hàm dùng chung để kiểm tra nhiều URL với các port khác nhau
    static void hienThiURL(String rawUrl) throws MalformedURLException {
        URL u = new URL(rawUrl);
        System.out.println("URL: " + rawUrl);
        System.out.println("The protocol is: " + u.getProtocol());
        System.out.println("The host is: " + u.getHost());
        System.out.println("The port is: " + u.getPort());
        System.out.println("The file is: " + u.getFile());
        System.out.println("The anchor is: " + u.getRef());
        System.out.println("The query is: " + u.getQuery());
    }

    public static void main(String[] args) {
        try {
            // Nâng cấp 2: chạy 2 URL khác nhau với 2 port khác nhau (80 và 8080), có query và anchor
            hienThiURL("http://example.com:80/index.html?page=1#top");
            System.out.println("---");
            hienThiURL("https://www.google.com:8080/search?q=laptrinhmang#result");
        } catch (MalformedURLException e) {
            System.err.println("URL khong hop le: " + e.getMessage());
        }
    }
}
