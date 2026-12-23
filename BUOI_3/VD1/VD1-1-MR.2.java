import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

// VD1-1-MR.2: VD1-1 chạy theo pha, mỗi pha cách nhau 1s. Thread 0 và 1 chạy trước;
// sau 2 pha của hai thread này thì Thread 2 mới in dòng đầu tiên.
class VD1_1_MR_2 {
    static final int MAC_DINH = 500;

    public static void main(String[] args) throws InterruptedException, IOException {
        int soPha = nhapSoPha();
        MyThread t1 = new MyThread(soPha);
        MyThread t2 = new MyThread(soPha);
        t1.start();
        t2.start();
        Thread.sleep(2000);
        MyThread t3 = new MyThread(soPha);
        t3.start();
    }

    // Enter = 500 pha; nhập số = số pha đó; nhập sai thì dùng 500.
    static int nhapSoPha() throws IOException {
        BufferedReader kb = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        System.out.print("Nhap so pha (Enter = " + MAC_DINH + "): ");
        String s = kb.readLine();
        if (s == null || s.trim().isEmpty()) {
            return MAC_DINH;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            System.out.println("Khong hop le, dung " + MAC_DINH + " pha");
            return MAC_DINH;
        }
    }

    static class MyThread extends Thread {
        private final int soPha;

        MyThread(int soPha) {
            this.soPha = soPha;
        }

        @Override
        public void run() {
            try {
                int i = 0;
                while (i < soPha) {
                    System.out.println(getName() + " " + i);
                    Thread.sleep(1000);
                    i++;
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
