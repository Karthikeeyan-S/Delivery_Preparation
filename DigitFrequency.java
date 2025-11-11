import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int input = sc.nextInt();

        int[] freq = new int[9];

        while(input>0){
            int digit = input%10;
            freq[digit]++;
            input/=10;
        }
        for(int i=0;i<10;i++){
            if(freq[i]==1)
            System.out.println("Digit "+i+": "+freq[i]+" time");
            else if(freq[i]>1)
            System.out.println("Digit "+i+": "+freq[i]+" times");
        }
    }
}
