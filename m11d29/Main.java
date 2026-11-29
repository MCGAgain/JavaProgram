package m11d29;

import java.io.*;
import java.nio.file.*;

public class Main {
    
    private static String filePath = System.getProperty("user.dir");
    public static void main(String[] args) throws FileNotFoundException, IOException {

        BufferedReader br = new BufferedReader(new FileReader(Paths.get(filePath, "m11d29", "poem.dat").toString()));
        System.out.println(filePath);

        String s;
        File out = new File(filePath + "/m11d29/out.dat");
        FileWriter fw = new FileWriter(out, true);
        while ((s = br.readLine()) != null) {
            fw.write(s + "\r\n");
        }
        br.close();
        fw.close();
    }
}
