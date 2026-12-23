import java.io.*;

// VD02-1: đọc từng dòng của file văn bản bằng FileReader + BufferedReader, in ra console
public class VD02_1 {
    static final String DIR = "du_lieu/";

    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(DIR + "data.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
