import java.io.*;

// VD04-1: so sánh thời gian ghi file có vùng đệm (BufferedOutputStream) và không có vùng đệm.
// Ghi sang du_lieu/timing.txt để không ghi đè data.txt.
public class VD04_1 {
    static final String DIR = "du_lieu/";

    public static void main(String[] args) throws IOException {
        String fileName = DIR + "timing.txt";
        long n = 50000;

        long t = System.currentTimeMillis();
        try (BufferedOutputStream bo = new BufferedOutputStream(new FileOutputStream(fileName))) {
            for (int i = 0; i < n; i++) {
                bo.write(i);
            }
        }
        t = System.currentTimeMillis() - t;
        System.out.println("Ghi co vung dem: " + t + " ms");

        t = System.currentTimeMillis();
        try (FileOutputStream fo = new FileOutputStream(fileName)) {
            for (int i = 0; i < n; i++) {
                fo.write(i);
            }
        }
        t = System.currentTimeMillis() - t;
        System.out.println("Ghi KHONG co vung dem: " + t + " ms");
    }
}
