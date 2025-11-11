import java.util.Scanner;

class LongestWord{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();

        String[] arr = sentence.split(" ");

        String longest = "";

        for(String word:arr){
            if(word.length()>longest.length()){
                longest = word;
            }
        }

        System.out.println(longest);
    }
}