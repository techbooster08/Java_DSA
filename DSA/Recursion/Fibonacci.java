public class Fibonacci{

    public static int fibonacci(int n){
        // base case
        if(n==1 || n==0){
            return n;
        }
        int fibNm1 = fibonacci(n-1);
        int fibNm2 = fibonacci(n-2);
        int fibN = fibNm2 + fibNm1;
        return fibN;
    }

    public static void main(String args[]){
        System.out.println(fibonacci(5));
    }
}