// VD3-5: code mẫu trong VD03-5.pdf - kiểm tra mã trạng thái HTTP (kèm menu chọn 200, 403, 404, 500).
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

class VD3_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Trang chay duoc (https://www.google.com -> 200)");
        System.out.println("2. Loi quyen truy cap (https://www.hutech.edu.vn -> 403)");
        System.out.println("3. Khong tim thay trang (https://example.com/khongtontai -> 404)");
        System.out.println("4. Loi phia server (https://httpbin.org/status/500 -> 500)");
        System.out.print("Chon (1-4, Enter = 1): ");
        String chon = sc.hasNextLine() ? sc.nextLine().trim() : "1";

        String s = "https://www.google.com";
        if ("2".equals(chon)) {
            s = "https://www.hutech.edu.vn";
        } else if ("3".equals(chon)) {
            s = "https://example.com/khongtontai";
        } else if ("4".equals(chon)) {
            s = "https://httpbin.org/status/500";
        }

        try {
            URL url = new URL(s);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            int statusCode = connection.getResponseCode();
            System.out.println("Ma tra ve: " + statusCode);

            connection.disconnect();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
