import java.util.Scanner;

public class ToggleCase {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        StringBuilder sb = new StringBuilder();

        for(int i=0;i<input.length();i++){
            char c = input.charAt(i);

            if(c>='a' && c<='z'){
                sb.append(Character.toUpperCase(c));
            }
            else if(c>='A' && c<='Z'){
                sb.append(Character.toLowerCase(c));
            }
        }

        System.out.println(sb);
    }
}
