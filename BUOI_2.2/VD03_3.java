import java.io.*;

// VD03-3: ghi nhiều kiểu dữ liệu (số nguyên, chuỗi, số thực) vào cùng một file bằng DataOutputStream
public class VD03_3 {
    static final String DIR = "du_lieu/";

    public static void main(String[] args) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(DIR + "filedata.txt"))) {
            final int NUMBER = 5;
            dos.writeInt(NUMBER);
            for (int i = 0; i <= NUMBER; i++) {
                dos.writeInt(i);
            }
            dos.writeUTF("XIN CHÀO VIỆT NAM");
            dos.writeDouble(100.75);
            dos.flush();
        }
        System.out.println("Da ghi file filedata.txt");
    }
}
