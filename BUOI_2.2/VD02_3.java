import java.io.*;

// VD02-3: ghi một chuỗi ra file bằng FileWriter, rồi đọc lại theo khối 5 ký tự bằng FileReader.
// Mở rộng: nhập chuỗi từ bàn phím (Enter = chuỗi mặc định). Mỗi khối in trên một dòng,
// dòng cuối gộp lại toàn bộ chuỗi.
public class VD02_3 {
    static final String DIR = "du_lieu/";

    public static void main(String[] args) throws IOException {
        BufferedReader kb = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));
        System.out.print("Nhap chuoi (Enter = mac dinh): ");
        String s = kb.readLine();
        if (s == null || s.isEmpty()) {
            s = "Hello file Reader-Writer";
        }
        String fileName = DIR + "data2.txt";
        System.out.println("Du lieu ban dau: " + s);

        try (FileWriter fw = new FileWriter(fileName)) {
            fw.write(s);
        }

        StringBuffer sb = new StringBuffer();
        char ca[] = new char[5];
        int khoi = 0;
        try (FileReader fr = new FileReader(fileName)) {
            int len;
            while ((len = fr.read(ca)) != -1) {
                khoi++;
                System.out.println("Khoi " + khoi + ": " + new String(ca, 0, len));
                sb.append(ca, 0, len);
            }
        }
        System.out.println("Du lieu duoc doc: " + sb);
    }
}
