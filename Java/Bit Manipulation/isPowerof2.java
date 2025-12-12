import java.util.*;
public class isPowerof2{

    public static boolean isPowerOfTwo(int n){
        return ((n & n-1) == 0);
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        System.out.print(isPowerOfTwo(n));
    }
}