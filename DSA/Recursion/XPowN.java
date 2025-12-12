public class XPowN{

    //Time Complexity O(n)
    public static int xPowN(int x, int n){
        if(n == 1){ // base condition
            return x;
        }
        int xToPowNm1 = xPowN(x, n-1);
        int xToPowN = x * xToPowNm1;
        return  xToPowN;
    }

    // Time Complexity O(logn)
    public static int optmisedXPowN(int x, int n){
        if(n == 0){
            return  1;
        }
        int halfXpowN = optmisedXPowN(x, n/2);
        int halfXpowNSquare = halfXpowN * halfXpowN;

        if(x % 2 != 0){
            halfXpowNSquare = x * halfXpowNSquare;
        } 

        return  halfXpowNSquare;
    }
    public static void main(String args[]){
        System.out.println(optmisedXPowN(3, 3));
    }
}