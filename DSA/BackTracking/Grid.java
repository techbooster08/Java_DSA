public class Grid{

    // mathematical formula for this problem [(n-1 + m-1)!] / [(n-1! * m-1!)]
    // this gives linear time complexity n+1
    // note: this formula also used for permutation || findinig combinations

    // i,j are coordinates of current cell ie. (i,j)
    // (n,m) are size of grid ie. (n*m);
    //time complexity O(2^(n+m)) ie. exponential time complexity
    public static int gridWays(int i, int j, int n, int m){

        if(i == n-1 && j == m-1){
            //condition for destination cell
            return 1;
        }else if(i == n || j == m){
            //condition if any one reaches boundry
            return 0;
        }

        int w1 = gridWays(i,j+1,n,m); //move right
        int w2 = gridWays(i+1,j,n,n); //move down

        return w1+w2; // total ways
    }


    public static void main(String args[]){
        int n = 3, m = 3;
        int totalWays = gridWays(0,0,n,m);

        System.out.println("Total no. of ways for this grid are " + totalWays);
    }
}