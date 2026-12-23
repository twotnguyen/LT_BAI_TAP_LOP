import java.io.*;
import java.util.*;

// VD03-4 (mở rộng): nhập chuỗi từ bàn phím, tự phân loại từng từ thành số nguyên, chuỗi, số thực,
// lưu theo thứ tự số nguyên -> chuỗi -> số thực rồi đọc lại.
public class VD03_4MR {
    static final String DIR = "du_lieu/";

    public static void main(String[] args) throws IOException {
        BufferedReader kb = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));
        System.out.print("Nhap du lieu (cach nhau bang khoang trang): ");
        String line = kb.readLine();
        if (line == null || line.trim().isEmpty()) {
            System.out.println("Chua nhap du lieu.");
            return;
        }

        List<Integer> ints = new ArrayList<>();
        List<String> strs = new ArrayList<>();
        List<Double> dbls = new ArrayList<>();
        for (String t : line.trim().split("\\s+")) {
            try {
                ints.add(Integer.parseInt(t));
            } catch (NumberFormatException e1) {
                try {
                    dbls.add(Double.parseDouble(t));
                } catch (NumberFormatException e2) {
                    strs.add(t);
                }
            }
        }

        String path = DIR + "phanloai.txt";
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(path))) {
            dos.writeInt(ints.size());
            for (int n : ints) dos.writeInt(n);
            dos.writeInt(strs.size());
            for (String s : strs) dos.writeUTF(s);
            dos.writeInt(dbls.size());
            for (double d : dbls) dos.writeDouble(d);
        }

        try (DataInputStream dis = new DataInputStream(new FileInputStream(path))) {
            System.out.print("So nguyen:");
            for (int i = dis.readInt(); i > 0; i--) System.out.print(" " + dis.readInt());
            System.out.println();
            System.out.print("Chuoi:");
            for (int i = dis.readInt(); i > 0; i--) System.out.print(" " + dis.readUTF());
            System.out.println();
            System.out.print("So thuc:");
            for (int i = dis.readInt(); i > 0; i--) System.out.print(" " + dis.readDouble());
            System.out.println();
        }
    }
}
