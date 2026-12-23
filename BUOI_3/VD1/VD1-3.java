// VD1-3: code mẫu trong VD01.pdf - main gọi interrupt() để dừng thread đang sleep().
class VD1_3 {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(new DemThread());
        worker.start();

        Thread.sleep(2000);

        System.out.println("Main: goi interrupt() de dung thread dang sleep");
        worker.interrupt();
    }

    static class DemThread implements Runnable {
        @Override
        public void run() {
            int dem = 0;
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
