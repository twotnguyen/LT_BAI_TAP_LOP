// VD1-1-MR: mở rộng VD05-1 - in thêm số giây nhận được từ server trước dòng ngày giờ giải mã.
import java.io.DataInputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.util.Date;

class VD1_1_MR {
    public static void main(String[] args) {
        byte[] buffer;
        DataInputStream in;
        Date now;
        InetAddress ipAddress;
        int port;
        long secondsSince1900, secondsSince1970;
        Socket socket;
        String host;

        if (args.length == 0) {
            host = "time.nist.gov";
        } else {
            host = args[0];
        }

        try {
            ipAddress = InetAddress.getByName(host);

            port = 37;

            socket = new Socket(ipAddress, port);

            in = new DataInputStream(socket.getInputStream());

            socket.setSoTimeout(4000);
            buffer = new byte[4];
            for (int i = 0; i < buffer.length; i++) {
                buffer[i] = in.readByte();
            }

            secondsSince1900 = 0;
            for (int i = 0; i < buffer.length; i++) {
                secondsSince1900 = (secondsSince1900 << 8) | (buffer[i] & 0x000000FF);
            }

            secondsSince1970 = (long) secondsSince1900 - 2208988800L;
            now = new Date(secondsSince1970 * 1000L);

            // Nâng cấp: in thêm số giây nhận được từ server (secondsSince1900) và ghi nhãn cho dòng ngày giờ giải mã
            System.out.println("Ket qua nhan duoc la: " + secondsSince1900);
            System.out.println("Giai ma ngay gio: " + now);

            socket.close();
        } catch (SocketException se) {
            System.err.println("Response timed out. Try another server.");
        } catch (Exception e) {
            System.err.println("Unable to communicate with server.");
        }
    }
}
