// VD1-3-MR: VD1-3 + Thread dừng tại đếm = 10. Main chờ đến khi đếm đủ 10 rồi mới interrupt().
class VD1_3_MR {
    public static void main(String[] args) throws InterruptedException {
        DemThread task = new DemThread();
        Thread worker = new Thread(task);
        worker.start();

        while (task.dem < 10) {
            Thread.sleep(20);
        }

        System.out.println("Main: goi interrupt() de dung thread dang sleep");
        worker.interrupt();
    }

    static class DemThread implements Runnable {
        volatile int dem = 0; // đổi từ biến cục bộ để main đọc được

        @Override
        public void run() {
            try {
                while (true) {
                    System.out.println("Dang chay... dem = " + dem);
                    dem++;
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.out.println("Thread bi dung boi interrupt() khi dang sleep, dem cuoi = " + dem);
            }
        }
    }
}
