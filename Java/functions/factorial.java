import java.util.*;
public class factorial{

    public static int getFactorial(int n){
        int res = 1;
        for(int i = 1; i <= n; i++){
            res*=i;
        }
        return res;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        System.out.println("Factorial is : "+getFactorial(n));
    }
}