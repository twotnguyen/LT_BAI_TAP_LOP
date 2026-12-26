// VD3-1-Client-MR: mở rộng VD07-3 - giao diện form Swing cho UDP Client Chat 2 chiều (cổng 8888).
import java.awt.BorderLayout;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

class VD3_1_Client_MR extends JFrame {
    // Nâng cấp: thiết kế giao diện form Swing với khung lịch sử, ô nhập và nút Gửi
    private final JTextArea txtChat = new JTextArea(14, 38);
    private final JTextField txtMsg = new JTextField();
    private final JButton btnGui = new JButton("Gui");
    private DatagramSocket socket;
    private InetAddress ipServer;
    private final int portServer = 8888;

    VD3_1_Client_MR() {
        super("UDP Chat Client - Port 8888");
        txtChat.setEditable(false);
        add(new JScrollPane(txtChat), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        bottom.add(txtMsg, BorderLayout.CENTER);
        bottom.add(btnGui, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);

        btnGui.addActionListener(e -> guiTin());
        txtMsg.addActionListener(e -> guiTin());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        new Thread(this::langNghe).start();
    }

    private void themDong(String s) {
        SwingUtilities.invokeLater(() -> txtChat.append(s + "\n"));
    }

    private void langNghe() {
        try {
            socket = new DatagramSocket();
            ipServer = InetAddress.getByName("localhost");
            themDong("Client san sang gui den localhost:8888");
            byte[] buffer = new byte[1024];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            while (true) {
                socket.receive(packet);
                String msg = new String(packet.getData(), 0, packet.getLength());
                themDong("Server: " + msg);
                if (msg.equalsIgnoreCase("bye")) {
                    themDong("Server da ket thuc cuoc tro chuyen.");
                }
            }
        } catch (IOException e) {
            themDong("Loi: " + e.getMessage());
        }
    }

    private void guiTin() {
        String msg = txtMsg.getText().trim();
        if (msg.isEmpty() || socket == null || ipServer == null) {
            return;
        }
        try {
            byte[] data = msg.getBytes();
            socket.send(new DatagramPacket(data, data.length, ipServer, portServer));
            themDong("Client: " + msg);
            txtMsg.setText("");
            if (msg.equalsIgnoreCase("bye")) {
                themDong("Da gui lenh bye.");
            }
        } catch (IOException e) {
            themDong("Loi gui: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(VD3_1_Client_MR::new);
    }
}
