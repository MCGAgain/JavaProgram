package m11d29.edit;

import java.io.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) {
        Process proc;
        String fileDir = Paths.get(System.getProperty("user.dir"), "m11d29", "edit").toString();
        try {
            String target = Paths.get(fileDir, "Test.java").toString();
            proc = Runtime.getRuntime().exec("javac " + target);
            
            BufferedReader br = new BufferedReader(new InputStreamReader(proc.getErrorStream()));
            String info;

            FileWriter fw = new FileWriter(new File(target), true);
            fw.write("\r\n\r\n\r\n");

            boolean ce = false;
            StringBuffer outInfo = new StringBuffer();

            while ((info = br.readLine()) != null) {
                outInfo.append("//" + info + "\r\n");
                if (info.contains("错误")) ce = true;
            }


            fw.write(ce == true ? "//程序有错\r\n" : "//编译通过\r\n");
            fw.write(outInfo.toString());
            br.close();
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            
        } catch(IOException e) {
            e.printStackTrace();
        }
        
    }
}
