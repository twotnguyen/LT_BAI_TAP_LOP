import java.io.*;

// VD05-2: dùng PrintWriter ghi nhiều kiểu dữ liệu (chuỗi, số thực, boolean) mà không tự chuyển sang String
public class VD05_2 {
    static final String DIR = "du_lieu/";

    public static void main(String[] args) throws IOException {
        try (PrintWriter pw = new PrintWriter(DIR + "ketqua.txt", "UTF-8")) {
            pw.println("Ket qua Bai 2");
            pw.print("Diem: ");
            pw.println(9.5);
            pw.println(true);
        }
        System.out.println("Da ghi xong file ketqua.txt");
    }
}
