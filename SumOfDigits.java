import java.math.BigInteger;
import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        BigInteger bi = sc.nextBigInteger();

        BigInteger result = BigInteger.ONE.add(bi.subtract(BigInteger.ONE)).mod(BigInteger.valueOf(9)); // 1+(n-1)%9

        System.out.print(result);
    }
}
