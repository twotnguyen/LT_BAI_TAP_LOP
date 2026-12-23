import java.io.*;
import java.nio.charset.StandardCharsets;

public class BT2 {
    public static void main(String[] args) throws IOException {
        // Mở rộng: nhập chuỗi từ bàn phím; Enter để dùng chuỗi mặc định
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        System.out.print("Nhap chuoi (Enter = HUTECH UNIVERSITY!): ");
        String s = reader.readLine();
        if (s == null || s.isEmpty()) {
            s = "HUTECH UNIVERSITY!";
        }
        if (s.indexOf('�') >= 0) {
            System.out.println("Canh bao: dau vao co ky tu thay the U+FFFD (thuong do bo go chen vao). Hay copy/dan lai chuoi.");
        }

        try (ByteArrayInputStream bais = new ByteArrayInputStream(s.getBytes(StandardCharsets.UTF_8))) {
            int n;
            while ((n = bais.read()) != -1) {
                System.out.printf("%4d----->%c%n", n, (char) n);
            }
        }
    }
}
