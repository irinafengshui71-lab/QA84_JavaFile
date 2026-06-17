import java.io.*;

public class MainJavaFoldersFiles {
    public static void main(String[] args) {

        String home = System.getProperty("user.home");
        System.out.println(home);
        //C:\Users\750033
        System.out.println(File.separator);
        // \ Windows  // / Mag

        String folderPath = home + File.separator + "myFolder";


              //               "/Users/kristinatomas" + "/" + "myFolder"
             //   folderPath = "/Users/kristinatomas/myFolder";Mac
            //   folderPath = "C:\Users\750033\myFolder";Windows
        File fld = new File(folderPath);
        fld.mkdirs();

        folderPath = home + File.separator + "1" + File.separator + "2";
        fld = new File(folderPath);
       // fld.mkdirs();
       // fld.delete();
        File test = new File(home);
        File[] files = test.listFiles();
        for (File f: files){
            System.out.println(f);
        }

        System.out.println("end");

    }
}
