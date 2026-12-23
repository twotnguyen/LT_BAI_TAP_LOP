import java.io.*;

// VD01-2: ghi 2 byte đơn và một chuỗi (chuyển bằng getBytes())
public class VD01_2 {
    static final String DIR = "du_lieu/";

    public static void main(String[] args) throws IOException {
        String path = DIR + "out-data2.txt";
        try (FileOutputStream fos = new FileOutputStream(path)) {
            fos.write(73);          // 'I'
            fos.write((int) 'T');   // 'T'
            String s = "HUTECH";
            byte b[] = s.getBytes();
            fos.write(b);
        }
        System.out.println("Da ghi file: " + path);
    }
}
