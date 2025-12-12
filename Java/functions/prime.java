import java.util.*;

public class prime {

    public static boolean checkPrime(int n){
        if (n==2){
            return true;
        }
        for(int i = 2; i <= Math.sqrt(n); i++){
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        
        boolean isPrime = checkPrime(n);
        System.out.println(isPrime);
         if(isPrime){
            System.out.print(n + " is a Prime number ");
         }else {
            System.out.print(n + " is a not a Prime number ");
         }
    }
}