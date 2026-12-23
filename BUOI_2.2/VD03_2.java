import java.io.*;

// VD03-2: đọc lại file testout.txt (do VD03-1 tạo) qua BufferedInputStream và in ra màn hình
public class VD03_2 {
    static final String DIR = "du_lieu/";

    public static void main(String[] args) throws IOException {
        try (FileInputStream file = new FileInputStream(DIR + "testout.txt");
             BufferedInputStream filter = new BufferedInputStream(file)) {
            int k;
            while ((k = filter.read()) != -1) {
                System.out.print((char) k);
            }
        }
        System.out.println();
    }
}
