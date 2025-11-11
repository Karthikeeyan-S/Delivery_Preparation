import java.util.Scanner;

public class SudokuValidator {
    
    public static boolean validator(int[] arr){
        boolean[] seen = new boolean[10];

        for(int num:arr){
           if(seen[num]) return false;
           seen[num] = true;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i]= sc.nextInt();
        }
        if(validator(arr)){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
        
    }
}
