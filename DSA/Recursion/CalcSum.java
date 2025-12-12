public class CalcSum{

    public static int calcSum(int n){
        if(n == 1){
            return 1;
        }
        int sumNm1 = calcSum(n-1);
        int sumN = n + sumNm1;
        return sumN;
    }

    public static void main(String args[]){
        System.out.println(calcSum(5));
    }
}