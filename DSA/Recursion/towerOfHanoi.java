
public class towerOfHanoi {

    public static void towerOfHanoi(int n, String src, String helper, String dest) {
        if (n == 1) {
            System.out.println("Transfer disk " + n + "from " + src + " to " + dest);
            return;
        }

        //transfering n-1 disks from src to helper using destination as helper
        towerOfHanoi(n - 1, src, dest, helper);
        
        System.err.println("Transfer disk " + n + " from " + src + " to " + dest);

        // now transfering n-1 disk from helper to destination using src as helper
        towerOfHanoi(n - 1, helper, src, dest);
    }

    public static void main(String[] args) {
        // no of disks at source
        int n = 3;       
                            
        towerOfHanoi(n, "Source", "Helper", "Destination");
    }
}
