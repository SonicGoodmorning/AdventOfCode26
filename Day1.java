import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Day1 {
    public static void main(String[] args) {
        
        int i = 1;
        HashMap<Integer, Integer> IdCount = new HashMap<>();

        try(Scanner Line = new Scanner(new File("Day1.txt"))) {
            
            while(Line.hasNextLine()){
                String txt = Line.nextLine().trim();

                i++;
                
            int current = Integer.parseInt(txt);
            IdCount.put(current, IdCount.getOrDefault(current, 0) + 1);
                
            }
        } catch(FileNotFoundException e){e.printStackTrace();}

        System.out.println(Collections.max(IdCount.entrySet(), Map.Entry.comparingByValue()).getKey());
        // probably not efficient but, rust buster anyways, got finals to study for
        // Oh I need to find greatest N values, be back to this soon.
    }
}
