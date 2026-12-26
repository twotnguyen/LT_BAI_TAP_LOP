// VD2-1-Server-MR: mở rộng VD07-2 - đổi sang cổng 8000 và in chi tiết trạng thái xử lý.
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

class VD2_1_Server_MR {
    public static void main(String args[]) throws Exception {
        // Nâng cấp: đổi cổng giao tiếp sang 8000 và in thông báo lắng nghe
        DatagramSocket serverSocket = new DatagramSocket(8000);
        System.out.println("-Đang lắng nghe từ cổng 8000");

        byte[] receiveData = new byte[1024];
        byte[] sendData = new byte[1024];

        while (true) {
            DatagramPacket receivePacket
                    = new DatagramPacket(receiveData, receiveData.length);
            serverSocket.receive(receivePacket);
            // Nâng cấp: cắt đúng offset/length để tránh ký tự thừa trong buffer
            String sentence = new String(receivePacket.getData(), receivePacket.getOffset(), receivePacket.getLength());
            System.out.println("-Client đã kết nối");
            System.out.println("-Đã nhận được chuỗi: " + sentence);

            InetAddress IPAddress = receivePacket.getAddress();
            int port = receivePacket.getPort();

            String capitalizedSentence = sentence.toUpperCase();
            System.out.println("-Kết quả xử lý: " + capitalizedSentence);
            sendData = capitalizedSentence.getBytes();

            DatagramPacket sendPacket
                    = new DatagramPacket(sendData, sendData.length, IPAddress, port);

            serverSocket.send(sendPacket);
        }
    }
}
