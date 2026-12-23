// VD2-2-MR: mở rộng - lưu mã HTML đọc được thành file .html và mở chạy local.
import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.MalformedURLException;
import java.net.URL;

class VD2_2_MR {
    public static void main(String[] args) {
        String s = "https://dantri.vn/";
        String thisLine;
        try {
            URL u = new URL(s);
            try {
                DataInputStream dis = new DataInputStream(u.openStream());
                // Đọc luồng theo chuẩn UTF-8 để giữ đúng tiếng Việt có dấu
                BufferedReader br = new BufferedReader(new InputStreamReader(dis, "UTF-8"));

                // Nâng cấp 1: tạo file trang_tai_ve.html (UTF-8) và ghi từng dòng HTML vào file
                PrintWriter pw = new PrintWriter("trang_tai_ve.html", "UTF-8");
                while ((thisLine = br.readLine()) != null) {
                    pw.println(thisLine); // ghi 1 dòng HTML vào file thay vì in ra màn hình
                }
                pw.close(); // đẩy hết dữ liệu từ bộ đệm xuống ổ cứng và đóng file
                br.close();
                System.out.println("Da luu file trang_tai_ve.html");

                // Nâng cấp 2: kiểm tra máy có hỗ trợ giao diện desktop rồi mở file HTML bằng trình duyệt mặc định
                if (Desktop.isDesktopSupported()) {
                    // toURI() đổi đường dẫn file thành dạng file:///... để trình duyệt mở chạy local
                    Desktop.getDesktop().browse(new File("trang_tai_ve.html").toURI());
                }
            } catch (IOException e) {
                System.err.println(e);
            }
        } catch (MalformedURLException e) {
            System.err.println(e);
        }
    }
}
