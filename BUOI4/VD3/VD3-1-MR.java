// VD3-1-MR: mở rộng - thêm User-Agent, báo lỗi cụ thể thay vì "Error!" (kèm menu chọn 2 trường hợp).
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

class VD3_1_MR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Trang chay duoc (https://example.com)");
        System.out.println("2. Trang bao loi (https://www.hutech.edu.vn)");
        System.out.print("Chon (1/2, Enter = 1): ");
        String chon = sc.hasNextLine() ? sc.nextLine().trim() : "1";
        String s = "2".equals(chon) ? "https://www.hutech.edu.vn" : "https://example.com";

        String thisLine;
        try {
            URL u = new URL(s);
            URLConnection uc = u.openConnection();
            // Nâng cấp 1: gán User-Agent giống trình duyệt để tránh bị server chặn User-Agent mặc định của Java
            uc.setRequestProperty("User-Agent", "Mozilla/5.0");

            DataInputStream dis = new DataInputStream(uc.getInputStream());
            BufferedReader br = new BufferedReader(new InputStreamReader(dis, "UTF-8"));
            while ((thisLine = br.readLine()) != null) {
                System.out.println(thisLine);
            }
            br.close();
        } catch (MalformedURLException ex) {
            // Nâng cấp 2: báo lỗi cụ thể cho từng loại ngoại lệ thay vì chỉ in "Error!"
            System.err.println("Loi URL khong hop le: " + ex.getMessage());
        } catch (IOException ex) {
            System.err.println("Loi doc du lieu (" + ex.getClass().getSimpleName() + "): " + ex.getMessage());
        }
    }
}
