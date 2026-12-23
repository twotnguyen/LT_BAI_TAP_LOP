// VD2-1-Client-MR: mở rộng VD06-2 - nhập số lượng phần tử, sinh 2 mảng ngẫu nhiên và hiển thị kết quả.
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Random;
import java.util.Scanner;

class VD2_1_Client_MR {
    // Nâng cấp: định dạng mảng thành chuỗi ngăn cách bởi dấu phẩy
    static String dinhDangMang(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(arr[i]);
        }
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        ObjectOutputStream oos = null;
        ObjectInputStream ois = null;
        Socket s = new Socket("localhost", 1234);
        // Nâng cấp: thông báo đã kết nối, nhập n và sinh ngẫu nhiên 2 mảng
        System.out.println("Đã kết nối với server!");
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng phần tử: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        Random rand = new Random();
        int dat1[] = new int[n];
        int dat2[] = new int[n];
        for (int i = 0; i < n; i++) {
            dat1[i] = rand.nextInt(100) + 1;
            dat2[i] = rand.nextInt(100) + 1;
        }
        System.out.println("Sinh mảng 1 ngẫu nhiên gồm " + n + " phần tử: " + dinhDangMang(dat1));
        System.out.println("Sinh mảng 2 ngẫu nhiên gồm " + n + " phần tử: " + dinhDangMang(dat2));

        oos = new ObjectOutputStream(s.getOutputStream());
        ois = new ObjectInputStream(s.getInputStream());
        ArrayObject a1 = new ArrayObject();
        a1.setArray(dat1);
        ArrayObject a2 = new ArrayObject();
        a2.setArray(dat2);
        ArrayObject res = null;
        oos.writeObject(a1);
        oos.writeObject(a2);
        oos.flush();
        res = (ArrayObject) ois.readObject();
        int r[] = res.getArray();
        System.out.println("Kết quả nhận được: " + dinhDangMang(r));
        s.close();
    }
}
