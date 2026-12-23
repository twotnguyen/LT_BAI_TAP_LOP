// VD1-1-MR: VD1-1 + thread thứ 3 chạy trễ hơn thread thứ nhất 2 giây.
class VD1_1_MR {
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        t1.start();
        t2.start();
        Thread.sleep(2000);
        MyThread t3 = new MyThread();
        t3.start();
    }

    static class MyThread extends Thread {
        @Override
        public void run() {
            int i = 0;
            while (i < 500) {
                System.out.println(getName() + " " + i);
                i++;
            }
        }
    }
}
