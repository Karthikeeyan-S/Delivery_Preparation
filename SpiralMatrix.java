import java.util.Scanner;

public class SpiralMatrix {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[][] arr = new int[n][n];
        int top=0, bottom = n-1;
        int left=0, right = n-1;
        int num = 1;
        int target = n*n;

        while(num<=target){

            for(int j=left;j<=right && num<=target;j++){
                arr[top][j] = num++;
            }
            top++;

            for(int i=top;i<=bottom && num<=target;i++){
                arr[i][right] = num++;
            }
            right--;

            for(int j=right;j>=left && num<=target;j--){
                arr[bottom][j] = num++;
            }
            bottom--;

            for(int i=bottom;i>=top && num<=target;i--){
                arr[i][left] = num++;
            }
            left++;

        }
        for(int[] row: arr){
            for(int val:row){
                System.out.print(val+" ");
            }
            System.out.println();
        }
    }
}
