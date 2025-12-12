    // Q. Given a "2 * n" board and tiles of  size "2 * 1".
    // count the no. of ways to tile the give board of 2 * 1 tiles
    // (A tile can either be placed horizontally or vertically)
public class TilingProblem{

    public static int calculateWays(int n){
        if(n ==0 || n ==1){
            return 1;  // if n = 0 or n = 1 then there is only one way to tile the board
        }
        //vertical choice
        // int fnm1 = calculateWays(n-1);
        // // horizonal choice
        // int fnm2 = calculateWays(n-2);

        // int totalTiles = fnm1 + fnm2;
        // return totalTiles;
        return calculateWays(n-1) + calculateWays(n-2);
    }
    public static void main(String[] args) {
        System.out.print(calculateWays(4));
    }
}