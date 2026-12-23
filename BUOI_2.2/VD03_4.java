import java.io.*;

// VD03-4: đọc lại đúng thứ tự các kiểu dữ liệu đã ghi bởi VD03-3 bằng DataInputStream
public class VD03_4 {
    static final String DIR = "du_lieu/";

    public static void main(String[] args) throws IOException {
        try (DataInputStream dis = new DataInputStream(new FileInputStream(DIR + "filedata.txt"))) {
            int item = dis.readInt();
            for (int i = 0; i <= item; i++) {
                int n = dis.readInt();
                System.out.print(n + " ");
            }
            System.out.println("\n" + dis.readUTF());
            System.out.println(dis.readDouble());
        }
    }
}
