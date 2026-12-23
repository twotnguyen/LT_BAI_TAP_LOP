import java.io.*;
import java.nio.charset.StandardCharsets;

public class TH3 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        System.out.print("Nhap 1 chuoi: ");
        String s = reader.readLine();
        if (s == null) {
            s = "";
        }
        if (s.indexOf('�') >= 0) {
            System.out.println("Canh bao: dau vao co ky tu thay the U+FFFD (thuong do bo go chen vao). Hay copy/dan lai chuoi.");
        }
        int kichThuocKhoi = readBlockSize(reader);

        byte[] khoi = new byte[kichThuocKhoi];
        try (ByteArrayInputStream bais = new ByteArrayInputStream(s.getBytes(StandardCharsets.UTF_8))) {
            int soByteDoc;
            int lanDoc = 0;
            while ((soByteDoc = bais.read(khoi)) != -1) {
                lanDoc++;
                System.out.printf("Khoi %2d (%d byte): ", lanDoc, soByteDoc);
                for (int i = 0; i < soByteDoc; i++) {
                    System.out.print((char) khoi[i]);
                }
                System.out.println();
            }
        }
    }

    // Kích thước khối phải là số nguyên dương; hỏi lại nếu nhập sai
    static int readBlockSize(BufferedReader reader) throws IOException {
        while (true) {
            System.out.print("Nhap kich thuoc khoi doc (vd 3): ");
            String line = reader.readLine();
            if (line == null) {
                return 3;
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
