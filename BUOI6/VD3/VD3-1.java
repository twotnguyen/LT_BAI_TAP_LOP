// VD3-1: code mẫu trong VD03.pdf (VD06-3) - ghi danh sách SinhVien xuống sinhvien.dat và đọc lại.
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

class VD3_1 {
    public static void main(String[] args) {
        String tenFile = "sinhvien.dat";

        ArrayList<SinhVien> ds = new ArrayList<>();
        ds.add(new SinhVien("2280600001", "Nguyen Van An", 8.5, "abc123"));
        ds.add(new SinhVien("2280600002", "Tran Thi Binh", 7.25, "xyz789"));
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
