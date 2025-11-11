import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Leader {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];
        ArrayList<Integer> result = new ArrayList<>();

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        for(int i=arr.length-1;i>=0;i--){
            
            if(arr[i]>=max){
                max = arr[i];
                result.add(max);
            }
        }
        Collections.reverse(result);
        System.out.println(result);
    }
}
