import java.io.*;
import java.nio.charset.StandardCharsets;

public class TH2 {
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

        int soHoa = 0, soThuong = 0, soKhoangTrang = 0, soKhac = 0;
        try (ByteArrayInputStream bais = new ByteArrayInputStream(s.getBytes(StandardCharsets.UTF_8))) {
            int n;
            while ((n = bais.read()) != -1) {
                if (n >= 65 && n <= 90) {
                    soHoa++;
                } else if (n >= 97 && n <= 122) {
                    soThuong++;
                } else if (n == 32) {
                    soKhoangTrang++;
                } else {
                    soKhac++;
                }
            }
        }

        System.out.printf("%-20s%d%n", "So chu hoa:", soHoa);
        System.out.printf("%-20s%d%n", "So chu thuong:", soThuong);
        System.out.printf("%-20s%d%n", "So khoang trang:", soKhoangTrang);
        System.out.printf("%-20s%d%n", "So ky tu khac:", soKhac);
    }
}
