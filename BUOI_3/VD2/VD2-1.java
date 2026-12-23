// VD2-1: code mẫu trong VD02.pdf - 2 đối tượng Runnable, mỗi đối tượng in 0..49 kèm tên Thread.
class VD2_1 {
    public static void main(String[] args) {
        Runnable r1 = new MyRunnable();
        Runnable r2 = new MyRunnable();
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        t1.start();
        t2.start();
    }

    static class MyRunnable implements Runnable {
        @Override
        public void run() {
            int i = 0;
            while (i < 50) {
                System.out.println(Thread.currentThread().getName() + " " + i);
                i++;
            }
        }
    }
}
