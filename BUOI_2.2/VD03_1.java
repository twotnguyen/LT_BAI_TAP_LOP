import java.io.*;

// VD03-1: ghi một chuỗi ra file qua FilterOutputStream bọc quanh FileOutputStream.
// Mở rộng: nhập chuỗi từ bàn phím (Enter = "LAP TRINH MANG")
public class VD03_1 {
    static final String DIR = "du_lieu/";

    public static void main(String[] args) throws IOException {
        BufferedReader kb = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));
        System.out.print("Nhap chuoi (Enter = LAP TRINH MANG): ");
        String str = kb.readLine();
        if (str == null || str.isEmpty()) {
            str = "LAP TRINH MANG";
        }

        try (FileOutputStream fos = new FileOutputStream(DIR + "testout.txt");
             FilterOutputStream filter = new FilterOutputStream(fos)) {
            byte[] b = str.getBytes();
            filter.write(b);
            filter.flush();
        }
        System.out.println("Xong!!!");
    }
}
