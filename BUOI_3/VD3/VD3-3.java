// VD3-3: code mẫu trong VD03.pdf - như VD3-2 nhưng printTable có synchronized nên mỗi thread in trọn khối.
class VD3_3 {
    public static void main(String[] args) {
        TableDongBo obj = new TableDongBo();
        MyThread1DongBo t1 = new MyThread1DongBo(obj);
        MyThread2DongBo t2 = new MyThread2DongBo(obj);
        t1.start();
        t2.start();
    }

    static class TableDongBo {
        synchronized void printTable(int n) {
            for (int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + " " + n * i);
                try {
                    Thread.sleep(400);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        }
    }

    static class MyThread1DongBo extends Thread {
        TableDongBo t;

        MyThread1DongBo(TableDongBo t) {
            this.t = t;
        }

        @Override
        public void run() {
            t.printTable(5);
        }
    }

    static class MyThread2DongBo extends Thread {
        TableDongBo t;

        MyThread2DongBo(TableDongBo t) {
            this.t = t;
        }

        @Override
        public void run() {
            t.printTable(100);
        }
    }
}
