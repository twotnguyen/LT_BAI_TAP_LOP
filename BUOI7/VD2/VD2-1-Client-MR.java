// VD2-1-Client-MR: mở rộng VD07-2 - đổi sang cổng 8000 và in thông báo theo mẫu.
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

class VD2_1_Client_MR {
    public static void main(String args[]) throws Exception {
        DatagramSocket clientSocket = new DatagramSocket();
        InetAddress IPAddress = InetAddress.getByName("localhost");
        // Nâng cấp: in thông báo kết nối và lời nhắc nhập chuỗi
        System.out.println("-Đã kết nối server!");

        BufferedReader inFromUser
                = new BufferedReader(new InputStreamReader(System.in));

        byte[] sendData = new byte[1024];
        byte[] receiveData = new byte[1024];

        System.out.print("-Nhập chuỗi ký tự: ");
        String sentence = inFromUser.readLine();
        sendData = sentence.getBytes();
        // Nâng cấp: đổi cổng đích sang 8000
        DatagramPacket sendPacket
                = new DatagramPacket(sendData, sendData.length, IPAddress, 8000);

        clientSocket.send(sendPacket);

        DatagramPacket receivePacket
                = new DatagramPacket(receiveData, receiveData.length);

        clientSocket.receive(receivePacket);

        String modifiedSentence
                = new String(receivePacket.getData(), receivePacket.getOffset(), receivePacket.getLength());

        System.out.println("-Kết quả nhận được: " + modifiedSentence);
        clientSocket.close();
    }
}
