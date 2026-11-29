package m11d29;

import java.io.*;

public class Main {
    
    private static String filePath = System.getProperty("user.dir");
    public static void main(String[] args) throws FileNotFoundException, IOException {
        
        File stdin = new File(Path.get(filePath, "m11"));

        BufferedReader br = new BufferedReader(new FileReader(filePath + "/m11d29/poem.dat"));
        System.out.println(filePath);

        String s;
        File out = new File(filePath + "/m11d29/out.dat");
        FileWriter fw = new FileWriter(out, true);
        while ((s = br.readLine()) != null) {
            fw.write(s + '\n');
            s = br.readLine();
        }
        br.close();
        fw.close();
    }
}
