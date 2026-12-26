// VD3-1-Server-MR: mở rộng VD07-3 - giao diện form Swing cho UDP Server Chat 2 chiều (cổng 8888).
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

class VD3_1_Server_MR extends JFrame {
    // Nâng cấp: thiết kế giao diện form Swing với khung lịch sử, ô nhập và nút Gửi
    private final JTextArea txtChat = new JTextArea(14, 38);
    private final JTextField txtMsg = new JTextField();
    private final JButton btnGui = new JButton("Gui");
    private DatagramSocket socket;
    private InetAddress ipClient;
    private int portClient = -1;

    VD3_1_Server_MR() {
        super("UDP Chat Server - Port 8888");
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
            socket = new DatagramSocket(8888);
            themDong("Server connect port 8888 ...");
            byte[] buffer = new byte[1024];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            while (true) {
                socket.receive(packet);
                ipClient = packet.getAddress();
                portClient = packet.getPort();
                String msg = new String(packet.getData(), 0, packet.getLength());
                themDong("Client: " + msg);
                if (msg.equalsIgnoreCase("bye")) {
                    themDong("Client da ngat ket noi.");
                }
            }
        } catch (IOException e) {
            themDong("Loi: " + e.getMessage());
        }
    }

    private void guiTin() {
        String msg = txtMsg.getText().trim();
        if (msg.isEmpty() || socket == null || ipClient == null || portClient == -1) {
            return;
        }
        try {
            byte[] data = msg.getBytes();
            socket.send(new DatagramPacket(data, data.length, ipClient, portClient));
            themDong("Server: " + msg);
            txtMsg.setText("");
        } catch (IOException e) {
            themDong("Loi gui: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(VD3_1_Server_MR::new);
    }
}
