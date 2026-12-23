import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;

// VD1-2-MR: VD1-2 + sau 5 lần hiển thị thì nghỉ 3 giây, rồi tiếp tục đến đủ 10 lần.
class VD1_2_MR implements Runnable {
    private Thread clock_thread = null;

    public VD1_2_MR() {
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
                if (count == 4) {
                    System.out.println("đang nghỉ 3s");
                    Thread.sleep(3000);
                }
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (++count == 10) {
                clock_thread = null;
            }
        }
    }

    public static void main(String[] args) {
        VD1_2_MR clock = new VD1_2_MR();
        clock.startClock();
    }
}
