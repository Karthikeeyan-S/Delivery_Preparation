import java.util.Scanner;

public class Armstrong {
    
    public static int digitCounter(int n){
        int count = 0;
        while(n>0){
            count+=1;
            n/=10;
        }
        return count;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        int dummy = input;
        int count = digitCounter(input);
        int result = 0;
        if(input<=0){
            System.out.println("YES");
            return;
        }
        while(input>0){
            result += Math.pow(input%10,count);
            input/=10;
        }

        if(dummy == result){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }


    }
}
