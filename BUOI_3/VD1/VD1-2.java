import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;

// VD1-2: code mẫu trong VD01.pdf - đồng hồ hiển thị mỗi giây, tự dừng sau 10 lần.
class VD1_2 implements Runnable {
    private Thread clock_thread = null;

    public VD1_2() {
        clock_thread = new Thread(this, "Clock");
    }

    public void startClock() {
        clock_thread.start();
    }

    private String getTime() {
        Calendar cl = Calendar.getInstance();
        Date date = cl.getTime();
        DateFormat date_formatter = DateFormat.getDateInstance();
        return date_formatter.format(date);
    }

    @Override
    public void run() {
        int count = 0;
        Thread my_thread = Thread.currentThread();
        while (clock_thread == my_thread) {
            System.out.println(getTime());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (count++ == 9) {
                clock_thread = null;
            }
        }
    }

    public static void main(String[] args) {
        VD1_2 clock = new VD1_2();
        clock.startClock();
    }
}
