// VD1-1: code mẫu trong VD01.pdf - 2 thread kế thừa Thread, mỗi thread in 0..499 kèm tên.
class VD1_1 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        t1.start();
        t2.start();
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
