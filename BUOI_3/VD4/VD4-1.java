import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

// VD04-1: code mẫu trong VD04.pdf - 1 thread ghi các số 50..60 vào PipedOutputStream,
// thread còn lại đọc và hiển thị từ PipedInputStream đã kết nối.
class VD4_1 {
    public static void main(String[] args) throws IOException {
        final PipedOutputStream pout = new PipedOutputStream();
        final PipedInputStream pin = new PipedInputStream();

        pout.connect(pin);

        Thread thread1;
        thread1 = new Thread() {
            @Override
            public void run() {
                try {
                    for (int i = 50; i <= 60; i++) {
                        pout.write(i);
                        System.out.println("PipedOutputStream Writing i =" + i);
                        Thread.sleep(1000);
                    }
                    pout.close();
                } catch (IOException | InterruptedException exe) {
                }
            }
        };

        Thread thread2;
        thread2 = new Thread() {
            @Override
            public void run() {
                try {
                    int i;
                    while ((i = pin.read()) != -1) {
                        System.out.println("PipedInputStream Reading i = " + i);
                    }
                    pin.close();
                } catch (IOException exe) {
                }
            }
        };

        thread1.start();
        thread2.start();
    }
}
