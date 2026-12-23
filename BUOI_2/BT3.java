import java.io.*;

public class BT3 {
    public static void main(String[] args) throws IOException {
        // Đề ghi kết quả "This is text." nên mảng có thêm byte 46 ('.')
        byte byte_array[] = new byte[]{84, 104, 105, 115, 32, 105, 115, 32, 116, 101, 120, 116, 46};
        try (ByteArrayInputStream bais = new ByteArrayInputStream(byte_array)) {
            int b;
            while ((b = bais.read()) != -1) {
                char ch = (char) b;
                System.out.printf("%4d = %c%n", b, ch);
            }
        }

        // Mở rộng: họ tên – MSSV (viết không dấu vì in byte từng ký tự sẽ lỗi với chữ có dấu)
        System.out.println("--- Mo rong ---");
        try (ByteArrayInputStream ext = new ByteArrayInputStream("Nguyen Ngoc Tinh - 2380614851".getBytes(java.nio.charset.StandardCharsets.UTF_8))) {
            int b;
            while ((b = ext.read()) != -1) {
                System.out.printf("%4d = %c%n", b, (char) b);
            }
        }
    }
}
