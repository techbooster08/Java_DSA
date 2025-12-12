import java.util.*;

public class binomialCoefficient{

    public static int  getFactorial(int n){
        int result = 1;
        for(int i = 1; i <= n; i++){
            result *= i;
        }
        return result;
    }

    public static int getBinomialCoefficient(int n, int r){
       int  nFact = getFactorial(n);
        int rFact = getFactorial(r);
        int n_rFact = getFactorial(n - r);
        int binomialCoefficient = nFact / (rFact * n_rFact);
       return binomialCoefficient ;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        System.out.print("Enter r : ");
        int r = sc.nextInt();

        System.out.print("Binomial Coefficient is "+ getBinomialCoefficient(n,r));


    }
}