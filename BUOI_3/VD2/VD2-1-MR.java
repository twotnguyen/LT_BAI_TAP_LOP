// VD2-1-MR: VD2-1 + chạy 3 thread đồng thời; thread thứ 2 chạy sau thread thứ 3 đúng 3 giây.
class VD2_1_MR {
    public static void main(String[] args) throws InterruptedException {
        Runnable r1 = new MyRunnable();
        Runnable r2 = new MyRunnable();
        Runnable r3 = new MyRunnable();
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        Thread t3 = new Thread(r3);
        t1.start();
        t3.start();
        Thread.sleep(3000);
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
