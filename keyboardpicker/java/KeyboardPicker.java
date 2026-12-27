import java.io.File; // Files
import java.io.FileWriter;   // Import the FileWriter class
import java.io.IOException;  // Import the IOException class
import java.io.FileNotFoundException; // Import this class to handle errors
import java.util.Scanner;             // Import the Scanner class to read text files
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class KeyboardPicker {
    public static void main(String[] args) {
        // String[] keybs = {"QazISO", "Brisure", "Eden", "4ourty", "KLON", "Caeseura", "Cygnus", "Ximi", "Keychronv2", "Corne"};
        // System.out.println(getRandKeyb(keybs));
        
        File KeybList = new File("KeybList.txt");
        File UsedKeybList = new File("UsedKeybList.txt");
        System.out.println(getRandKeybFromFile(KeybList, UsedKeybList));
    }

    // public static String getRandKeyb(String[] keybs){
    //     return keybs[(int)(Math.random()*10)];
    // }

    public static String getRandKeybFromFile(File KeybList, File UsedKeybList){
        Set<String> used = readLines(UsedKeybList);
        List<String> available = new ArrayList<>();

        try (Scanner reader = new Scanner(KeybList)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                if (!line.isEmpty() && !used.contains(line)) {
                    available.add(line);
                }
            }
        }catch(FileNotFoundException e){
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        if (available.isEmpty()) {
            return "You've used all the keyboards!";
        }
        int idx = (int) (Math.random() * available.size());
        String chosen = available.get(idx);

        try{
            FileWriter writer = new FileWriter("UsedKeybList.txt", true);
            writer.write(chosen + "\n");
            writer.close();
        } catch(IOException e){
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        return chosen;
    }

    private static Set<String> readLines(File file){
        HashSet<String> set = new HashSet<>();

        if(file == null || !file.exists()){
            return set;
        }

        try(Scanner reader = new Scanner(file)){
            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                if (!line.isEmpty()) {
                    set.add(line);
                }
            }
        }catch(FileNotFoundException e){/*empty because not a problem*/}

        return set;
    }
}
