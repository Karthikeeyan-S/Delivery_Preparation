import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class WordFrequency {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);

    String sentence = sc.nextLine();

    HashMap<String,Integer> frequency = new LinkedHashMap<>();

    for(String word:sentence.split(" ")){
        frequency.put(word,frequency.getOrDefault(word,0)+1);
    }

    frequency.forEach((w,c) -> System.out.println(w+" -> "+c));
    
    }

}
