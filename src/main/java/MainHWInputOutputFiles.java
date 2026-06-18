import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class MainHWInputOutputFiles {
    public static void main(String[] args) throws IOException {
        TreeSet<String> fruits = new TreeSet<>();

        fillList(fruits);

        System.out.println("\nTreeSet: ");

        for (String fruit : fruits){
            System.out.println(fruit);
        }
        fruitListToFile(fruits);
        System.out.println("\nReding from file: ");
        List<String>fruitsFromFile = new ArrayList<>();
        redNamesFromFile(fruitsFromFile);
        for (String fruit : fruitsFromFile){
            System.out.println(fruit);
        }


    }

    private static void fruitListToFile(TreeSet<String> list) {

        String home = System.getProperty("user.home");
        String folderPath = home + File.separator + "fruits";
        File folder = new File(folderPath);

        if (!folder.exists()) {
            folder.mkdirs();
        }
        String filePath = folderPath + File.separator + "myFavoriteFruits.txt";

            try {
                BufferedWriter bw =new BufferedWriter(
                        new FileWriter(filePath));
                for (String fruit : list){
                    bw.write(fruit);
                    bw.newLine();
                }
                bw.close();
                System.out.println("File saved: ");
                System.out.println(filePath);

            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
    }
    private static void fillList(TreeSet<String> list) {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        while (true) {
            try {
                System.out.print("enter fruit >>>");
                String fruit  = br.readLine();

                list.add(fruit);

                System.out.print("continue? yes/no >>>");
                String answer = br.readLine();

                if (answer.equalsIgnoreCase("no")) {
                    break;
                }

            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

    }
    private static void redNamesFromFile(List<String>list) throws IOException {
        String home = System.getProperty("user.Home");
        String filePath = home + File.separator + "MyFavoriteFruits.txt";
        try {
                BufferedReader br = new BufferedReader(new FileReader(filePath));
                String line;
                while ((line = br.readLine()) != null)
                {
                    list.add(line);
                }
                br.close();

            } catch (IOException e) {
                System.out.println(e.getMessage());
            }

        }

    }

/*
    homework
    1. create folder -> "fruits" in user.home

    2. in folder "fruits" create file "myFavoriteFruits.txt"
    3. Ask user to enter any fruits and add them TreeSet<String>
    4. Write all fruits from TreeSet to File

#2
Advanced
write methods public void readNamesFromFile(list);



 */