// VD3-2-MR: mở rộng - khắc phục lỗi không hiển thị header và thêm User-Agent (kèm menu chọn 2 trường hợp).
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

class VD3_2_MR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Trang chay duoc (https://www.hutech.edu.vn)");
        System.out.println("2. Trang bao loi ket noi (https://127.0.0.1:59999)");
        System.out.print("Chon (1/2, Enter = 1): ");
        String chon = sc.hasNextLine() ? sc.nextLine().trim() : "1";
        String s = "2".equals(chon) ? "https://127.0.0.1:59999" : "https://www.hutech.edu.vn";

        try {
            URL u = new URL(s);
            URLConnection uc = u.openConnection();
            // Nâng cấp 1: gán User-Agent để server không từ chối kết nối
            uc.setRequestProperty("User-Agent", "Mozilla/5.0");
            uc.connect();

            // Nâng cấp 2: getHeaderFieldKey(0) là dòng trạng thái HTTP nên key = null; in riêng rồi lặp từ i = 1
            if (uc.getHeaderField(0) != null) {
                System.out.println("Status: " + uc.getHeaderField(0));
            }
            String key = null;
            for (int i = 1; (key = uc.getHeaderFieldKey(i)) != null; i++) {
                System.out.println(key + ": " + uc.getHeaderField(key));
            }
        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
