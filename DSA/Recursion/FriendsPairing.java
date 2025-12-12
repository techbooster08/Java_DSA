public class FriendsPairing{

    public static int calculatePairingWays(int n){
        if(n == 1 || n == 2){
            return n;
        }

        // // single
        // int fnm1 = calculatePairingWays(n-1);

        // // pair
        // int fnm2 = calculatePairingWays(n-2);
        // int pairWays = (n-1) * fnm2;

        // int toatalWays = fnm1 + pairWays;
        // return  toatalWays; 
        
        // or

        return  calculatePairingWays(n-1) + (n-1) * calculatePairingWays(n-2);
    }

    public static void main(String[] args){
        System.out.println(calculatePairingWays(4));
    }
}