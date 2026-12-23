// VD3-3: code mẫu trong VD03-3.pdf - lấy thời điểm server trả về dữ liệu (kèm menu chọn 2 trường hợp).
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;
import java.util.Scanner;

class VD3_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Trang chay duoc (https://example.com)");
        System.out.println("2. Trang khong lay duoc Date (https://127.0.0.1:59999)");
        System.out.print("Chon (1/2, Enter = 1): ");
        String chon = sc.hasNextLine() ? sc.nextLine().trim() : "1";
        String s = "2".equals(chon) ? "https://127.0.0.1:59999" : "https://example.com";

        try {
            URL url = new URL(s);
            URLConnection connection = url.openConnection();

            long lastModified = connection.getDate();
            if (lastModified != 0) {
                Date date = new Date(lastModified);
                System.out.println("Last Modified Date: " + date);
            } else {
                System.out.println("Last Modified Date is not available.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
