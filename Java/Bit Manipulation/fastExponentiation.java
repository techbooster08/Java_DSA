public class fastExponentiation{

    public static int fastExpo(int a, int n){
        // function finds a^n
        int ans = 1;
        while(n > 0){
            if((n & 1) != 0){
            ans *= a;    
            }
            a *= a;
            n >>= 1;
        }
        return ans;
    }

    public static void main(String args[]){
        System.out.print(fastExpo(3,5));
        //output : 243
    }
}