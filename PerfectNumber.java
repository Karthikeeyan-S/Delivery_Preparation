import java.util.Scanner;

public class PerfectNumber {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int input = sc.nextInt();

        int sum = 0;

        for(int i=1;i<=input/2;i++){
            if(input%i==0){
                sum+=i;
            }
        }
        if(sum==input){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
    
}
