// VD3-1-MR: mở rộng VD06-3 - đọc danh sách SinhVien từ file dssv.txt, lưu thành dssv.dat và đọc lại.
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

class VD3_1_MR {
    public static void main(String[] args) {
        // Nâng cấp: lưu thành dssv.dat thay vì sinhvien.dat
        String tenFile = "dssv.dat";

        // Nâng cấp: nhập đường dẫn tới file dssv.txt (Enter dùng mặc định)
        Scanner sc = new Scanner(System.in);
        String macDinh = new File("VD3/dssv.txt").exists() ? "VD3/dssv.txt" : "dssv.txt";
        System.out.print("Nhap duong dan file dssv.txt (Enter = " + macDinh + "): ");
        String path = sc.hasNextLine() ? sc.nextLine().trim() : "";
        if (path.isEmpty()) {
            path = macDinh;
        }

        // Nâng cấp: đọc danh sách sinh viên từ file dssv.txt (định dạng: mssv,hoTen,diemTB,matKhau)
        ArrayList<SinhVien> ds = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    ds.add(new SinhVien(
                            parts[0].trim(),
                            parts[1].trim(),
                            Double.parseDouble(parts[2].trim()),
                            parts[3].trim()
                    ));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Loi doc file van ban: " + e);
            return;
        }

        System.out.println("Truoc khi ghi:");
        for (SinhVien sv : ds) {
            System.out.println("  " + sv);
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(tenFile))) {
            oos.writeObject(ds);
        } catch (IOException e) {
            System.out.println("Loi ghi file: " + e);
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(tenFile))) {
            @SuppressWarnings("unchecked")
            ArrayList<SinhVien> dsDoc = (ArrayList<SinhVien>) ois.readObject();
            System.out.println("Sau khi doc lai tu " + tenFile + " (truong transient matKhau bi mat):");
            for (SinhVien sv : dsDoc) {
                System.out.println("  " + sv);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Loi doc file: " + e);
        }
    }
}
