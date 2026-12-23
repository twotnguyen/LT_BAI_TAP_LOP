// VD3-1: code mẫu trong VD03-1.pdf - đọc nội dung trang qua URLConnection (kèm menu chọn 2 trường hợp).
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

class VD3_1 {
    public static void main(String[] args) throws MalformedURLException {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Trang chay duoc (https://example.com)");
        System.out.println("2. Trang bao loi (https://www.hutech.edu.vn)");
        System.out.print("Chon (1/2, Enter = 1): ");
        String chon = sc.hasNextLine() ? sc.nextLine().trim() : "1";
        String s = "2".equals(chon) ? "https://www.hutech.edu.vn" : "https://example.com";

        String thisLine;
        URL u = new URL(s);
        try {
            URLConnection uc = u.openConnection();
            DataInputStream dis = new DataInputStream(uc.getInputStream());
            BufferedReader br = new BufferedReader(new InputStreamReader(dis));
            while ((thisLine = br.readLine()) != null) {
                System.out.println(thisLine);
            }
        } catch (IOException ex) {
            System.err.println("Error!");
        }
    }
}
