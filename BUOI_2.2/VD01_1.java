import java.io.*;

// VD01-1: ghi 2 byte đơn (write(int)) và một chuỗi (chuyển thủ công sang byte[]) vào file
public class VD01_1 {
    static final String DIR = "du_lieu/";

    public static void main(String[] args) throws IOException {
        String path = DIR + "out-data.txt";
        byte b[] = new byte[15];
        try (FileOutputStream os = new FileOutputStream(path)) {
            os.write(73);          // 'I'
            os.write((int) 'T');   // 'T'
            String s = "HUTECH-ILOVE";
            char c[] = s.toCharArray();
            for (int i = 0; i < c.length; i++) {
                b[i] = (byte) c[i];
            }
            os.write(b, 0, c.length); // chỉ ghi 12 byte có dữ liệu (đề ghi cả 15 byte, thừa 3 byte 0)
        }
        System.out.println("Da ghi file: " + path);
    }
}
