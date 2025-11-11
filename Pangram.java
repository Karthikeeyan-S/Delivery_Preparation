import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Pangram {

    public static void main(String args[] ) throws Exception {
       
       Scanner sc = new Scanner(System.in);

       String input = sc.nextLine();

       String dummy = input.toLowerCase().trim();
       Set<Character> letters = new HashSet<>();

       for(char c: dummy.toCharArray()){
        if(c>='a' && c<='z'){
            letters.add(c);
        }
       }

       if(letters.size()==26){
        System.out.println(input+" :- is a valid Pangram");
       }
       else{
        System.out.print(input+" :- is not a valid Pangram");
       }
    }
    
}
