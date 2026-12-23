import java.io.*;

// VD02-2: đọc ký tự từ mảng char[] bằng CharArrayReader, in từng ký tự một dòng.
// Mở rộng: nhập chuỗi từ bàn phím (Enter = dùng mảng mặc định trong code)
public class VD02_2 {
    public static void main(String[] args) throws IOException {
        char char_array[] = new char[]{'T', 'h', 'i', 's', ' ', 'i', 's', ' ', 't', 'e', 'x', 't'};
        BufferedReader kb = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));
        System.out.print("Nhap chuoi (Enter = mac dinh): ");
        String s = kb.readLine();
        if (s != null && !s.isEmpty()) {
            char_array = s.toCharArray();
        }

        try (CharArrayReader reader = new CharArrayReader(char_array)) {
            int code;
            while ((code = reader.read()) != -1) {
                char ch = (char) code;
                System.out.println(ch);
            }
        }
    }
}
