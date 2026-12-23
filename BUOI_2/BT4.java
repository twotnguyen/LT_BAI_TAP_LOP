import java.io.*;
import java.nio.charset.StandardCharsets;

public class BT4 {
    public static void main(String[] args) throws IOException {
        // Đường dẫn: tham số dòng lệnh, mặc định là data.txt trong thư mục BUOI_2
        String path = args.length > 0 ? args[0] : "data.txt";
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        int blockSize = readBlockSize(reader);

        try (FileInputStream fis = new FileInputStream(path)) {
            byte[] byte_arr = new byte[blockSize];
            int code = -1, count = 0;
            while ((code = fis.read(byte_arr)) != -1) {
                count++;
                System.out.println("---Read th: " + count + "---");
                System.out.println(">> Number of byte read: " + code + "\n");
                for (int i = 0; i < code; i++) {
                    int ma = byte_arr[i] & 0xFF;
                    System.out.printf("%4d %4d %c%n", byte_arr[i], ma, (char) ma);
                }
            }
        }
    }

    // Mở rộng: kích thước khối nhập từ bàn phím; Enter = 5. Kích thước phải là số nguyên dương
    // (0 làm read(byte[]) trả về 0 mãi, gây lặp vô hạn).
    static int readBlockSize(BufferedReader reader) throws IOException {
        while (true) {
            System.out.print("Nhap kich thuoc khoi (Enter = 5): ");
            String line = reader.readLine();
            if (line == null || line.trim().isEmpty()) {
                return 5;
            }
            try {
                int size = Integer.parseInt(line.trim());
                if (size > 0) {
                    return size;
                }
            } catch (NumberFormatException e) {
                // nhập không phải số: hỏi lại
            }
            System.out.println("Kich thuoc khoi phai la so nguyen duong.");
        }
    }
}
