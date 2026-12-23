import java.io.*;

// Đọc file bằng FileInputStream. Đường dẫn: tham số dòng lệnh, mặc định là data.txt trong thư mục BUOI_2
public class BT1 {
    public static void main(String[] args) throws IOException {
        String path = args.length > 0 ? args[0] : "data.txt";
        try (FileInputStream fis = new FileInputStream(path)) {
            int code;
            while ((code = fis.read()) != -1) {
                char ch = (char) code;
                System.out.printf("%4d = %c%n", code, ch);
            }
        }
    }
}
