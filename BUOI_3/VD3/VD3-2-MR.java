// VD3-2-MR: VD3-2 + in lần lượt bảng nhân 5 rồi bảng nhân 100, có dấu nhân, dấu =, số canh phải.
class VD3_2_MR {
    public static void main(String[] args) throws InterruptedException {
        Table obj = new Table();
        MyThread1 t1 = new MyThread1(obj);
        MyThread2 t2 = new MyThread2(obj);
        t1.start();
        t1.join();
        t2.start();
        t2.join();
    }

    static class Table {
        void printTable(int n) {
            for (int i = 1; i <= 5; i++) {
                System.out.printf("%4d x %3d = %5d%n", n, i, n * i);
                try {
                    Thread.sleep(400);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        }
    }

    static class MyThread1 extends Thread {
        Table t;

        MyThread1(Table t) {
            this.t = t;
        }

        public void run() {
            t.printTable(5);
        }
    }

    static class MyThread2 extends Thread {
        Table t;

        MyThread2(Table t) {
            this.t = t;
        }

        @Override
        public void run() {
            t.printTable(100);
        }
    }
}
