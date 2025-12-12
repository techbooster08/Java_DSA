import java.util.*;
public class primeInRange {
    public static boolean checkPrime(int n){
         if(n == 2){
            return true;
         }
         for(int i = 2; i <= Math.sqrt(n); i++){
            if(n % i == 0){
                return false;
            }
         }
         return true;
    }

    public static void printPrimeNums(int n){ 
          for(int i = 2; i <= n; i++){
            boolean isPrime = checkPrime(i);
            if(isPrime){
                System.out.println(i);
            }
          }
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number");
        int n = sc.nextInt();
        System.out.println("Prime Numbers are :");
        printPrimeNums(n);

    }
}