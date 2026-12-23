import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

// VD1-1.2: VD1-1 chạy theo pha. Mỗi pha mỗi thread in 1 dòng rồi ngủ 0.1s,
// sau đó chờ thread kia xong mới qua pha tiếp. Thứ tự trong cùng một pha là ngẫu nhiên.
class VD1_1_2 {
    static final int MAC_DINH = 500;

    public static void main(String[] args) throws InterruptedException, IOException {
        int soPha = nhapSoPha();
        CyclicBarrier pha = new CyclicBarrier(2);
        MyThread t1 = new MyThread(pha, soPha);
        MyThread t2 = new MyThread(pha, soPha);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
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
        private final CyclicBarrier pha;
        private final int soPha;

        MyThread(CyclicBarrier pha, int soPha) {
            this.pha = pha;
            this.soPha = soPha;
        }

        @Override
        public void run() {
            try {
                int i = 0;
                while (i < soPha) {
                    System.out.println(getName() + " " + i);
                    Thread.sleep(100);
                    pha.await();
                    i++;
                }
            } catch (InterruptedException | BrokenBarrierException e) {
                e.printStackTrace();
            }
        }
    }
}
