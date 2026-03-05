import java.io.*;
public class ReadSampleFile {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("C:\\Users\\Shravani\\Documents\\sample.txt");
            BufferedReader br = new BufferedReader(fr);
            String line;
            System.out.println("Contents of the file:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
        } 
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}