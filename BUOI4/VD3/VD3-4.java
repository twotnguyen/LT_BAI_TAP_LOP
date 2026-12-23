// VD3-4: code mẫu trong VD03-4.pdf - tải mã nguồn HTML bằng HttpURLConnection (kèm menu chọn 2 trường hợp).
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

class VD3_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Trang chay duoc (https://www.google.com)");
        System.out.println("2. Trang bao loi (https://www.hutech.edu.vn)");
        System.out.print("Chon (1/2, Enter = 1): ");
        String chon = sc.hasNextLine() ? sc.nextLine().trim() : "1";
        String websiteURL = "2".equals(chon) ? "https://www.hutech.edu.vn" : "https://www.google.com";

        try {
            URL url = new URL(websiteURL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String line;
            StringBuilder sourceCode = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                sourceCode.append(line).append("\n");
            }
            reader.close();

            String fileName = "source_code.html";
            FileWriter fileWriter = new FileWriter(fileName);
            fileWriter.write(sourceCode.toString());
            fileWriter.close();

            System.out.println("Ma nguon da duoc tai ve va luu vao file '" + fileName + "'.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
