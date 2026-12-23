// VD3-1-MR: VD3-1 + đồng bộ hóa Trans() và in tên thread để thấy x là của thread nào.
class VD3_1_MR {
    public static void main(String[] args) {
        MyThread08[] T = new MyThread08[3];
        for (int i = 0; i < T.length; i++) {
            T[i] = new MyThread08();
            T[i].start();
        }
    }

    static class MyThread08 extends Thread {
        public static int x = 5;
        public static boolean stop = false;

        public static synchronized void Trans() {
            if (x > 0) {
                try {
                    sleep(100);
                } catch (InterruptedException E) {
                    return;
                }
                x--;
            }
        }

        @Override
        public void run() {
            do {
                Trans();
                System.out.println(getName() + ": x = " + x);
            } while (x > 0);
        }
    }
}
