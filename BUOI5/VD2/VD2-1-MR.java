// VD2-1-MR: mở rộng VD05-2 - in chuỗi kết quả gốc từ server và giải mã sang ngày giờ địa phương (dd/MM/yyyy HH:mm:ss).
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

class VD2_1_MR {
    public static void main(String[] args) throws IOException {
        String hostname = "time.nist.gov";

        try {
            Socket theSocket = new Socket(hostname, 13);
            InputStream timeStream = theSocket.getInputStream();
            StringBuffer time = new StringBuffer();
            int c;
            while ((c = timeStream.read()) != -1) {
                time.append((char) c);
            }
            String timeString = time.toString().trim();

            // Nâng cấp: in chuỗi gốc từ server và giải mã ngày giờ UTC (yy-MM-dd HH:mm:ss) sang giờ địa phương
            System.out.println("Ket qua nhan duoc la: " + timeString);
            String[] parts = timeString.split("\\s+");
            if (parts.length >= 3) {
                SimpleDateFormat utcFmt = new SimpleDateFormat("yy-MM-dd HH:mm:ss");
                utcFmt.setTimeZone(TimeZone.getTimeZone("UTC"));
                Date date = utcFmt.parse(parts[1] + " " + parts[2]);

                SimpleDateFormat localFmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                localFmt.setTimeZone(TimeZone.getDefault());
                System.out.println("Giai ma ngay gio: " + localFmt.format(date));
            }
        } catch (UnknownHostException ex) {
            System.err.println(ex);
        } catch (IOException ex) {
            System.err.println(ex);
        } catch (ParseException ex) {
            System.err.println(ex);
        }
    }
}
