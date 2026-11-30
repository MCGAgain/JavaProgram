package m11d29.edit;

import java.io.*;
import java.nio.file.*;

class Editer {
    Process proc;

    public boolean compile(String path) throws IOException {
        proc = Runtime.getRuntime().exec(new String[]{"javac", path});
        
        BufferedReader br = new BufferedReader(new InputStreamReader(proc.getErrorStream()));

        String info;
        boolean ce = false;
        StringBuffer outInfo = new StringBuffer();

        while ((info = br.readLine()) != null) {
            outInfo.append("//" + info + "\r\n");
            if (info.contains("错误")) ce = true;
        }

        FileWriter fw = new FileWriter(path, true);
        fw.write("\r\n\r\n//==============================\r\n");
        fw.write(ce ? "//编译错误\r\n" : "//编译通过\r\n");
        fw.write(outInfo.toString());
        fw.close();

        return ce;
    }

    public boolean run(String path) throws IOException {

        proc = Runtime.getRuntime().exec(new String[]{"java", "-cp", ".", "m11d29.test.Test"});
        
        StringBuffer outPut = new StringBuffer(), outInfo = new StringBuffer();
        String info;
        FileWriter fw = new FileWriter(path, true);

        BufferedReader br = new BufferedReader(new InputStreamReader(proc.getInputStream()));
        while ((info = br.readLine()) != null) {
            outPut.append("//" + info + "\r\n");
        }


        boolean runTimeError = false;
        br = new BufferedReader(new InputStreamReader(proc.getErrorStream()));
        while ((info = br.readLine()) != null) {
            outInfo.append("//" + info + "\r\n");
            if (info.contains("错误") || info.contains("Exception")) runTimeError = true;
        }

        if (runTimeError) {
            fw.write("//运行错误\r\n");
            fw.write(outInfo.toString());
        }
        else {
            fw.write("//运行成功\r\n");
            fw.write(outPut.toString());
        }

        br.close();
        fw.close();
        return runTimeError;
    }

}

public class Main {
    public static void main(String[] args) {
        String fileDir = Paths.get(System.getProperty("user.dir"), "m11d29", "test").toString();
        Editer editer = new Editer();
        try {
            String compilePath = Paths.get(fileDir, "Test.java").toString();

            if (editer.compile(compilePath) == false) {
                editer.run(compilePath);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
