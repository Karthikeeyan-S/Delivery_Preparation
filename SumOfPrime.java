import java.util.Scanner;

public class SumOfPrime {


    public static boolean checkPrime(int n){
        if(n<2){
            return false;
        }
        else{
            for(int i=2;i<=Math.sqrt(n);i++){
                if(n%i==0) return false;
            }
            return true;
        }
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int result = 0;

        for(int i=a;i<=b;i++){
            if(checkPrime(i)){
                result+=i;
            }
        }
        System.out.println(result);
    }
    
}
