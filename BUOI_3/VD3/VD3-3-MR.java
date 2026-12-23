// VD3-3-MR: VD3-3 + in lần lượt bảng cửu chương 2 đến 10, có dấu nhân, dấu =, số canh phải.
class VD3_3_MR {
    public static void main(String[] args) throws InterruptedException {
        TableDongBo obj = new TableDongBo();
        for (int n = 2; n <= 10; n++) {
            MyThread t = new MyThread(obj, n);
            t.start();
            t.join();
        }
    }

    static class TableDongBo {
        synchronized void printTable(int n) {
            for (int i = 1; i <= 10; i++) {
                System.out.printf("%4d x %3d = %5d%n", n, i, n * i);
                try {
                    Thread.sleep(400);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        }
    }

    static class MyThread extends Thread {
        private final TableDongBo t;
        private final int n;

        MyThread(TableDongBo t, int n) {
            this.t = t;
            this.n = n;
        }

        @Override
        public void run() {
            t.printTable(n);
        }
    }
}
