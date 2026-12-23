import java.io.*;

// VD01-3: đọc toàn bộ file input.txt và ghi (copy) sang out.txt, dùng FileInputStream và FileOutputStream
public class VD01_3 {
    static final String DIR = "du_lieu/";

    public static void main(String[] args) throws IOException {
        try (FileInputStream in = new FileInputStream(DIR + "input.txt");
             FileOutputStream out = new FileOutputStream(DIR + "out.txt")) {
            int c;
            while ((c = in.read()) != -1) {
                out.write(c);
            }
        }
        System.out.println("Da copy sang out.txt");
    }
}
