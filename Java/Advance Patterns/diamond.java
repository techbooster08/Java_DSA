public class diamond{

    public static void diamond(int n){

        //upper side
        for (int i = 1; i <= n; i++){
            for (int j = 1; j <= (n-i); j++){
                System.out.print("  ");
            }
            for(int j = 1; j <= (2*i)-1; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        //bottom side
        for (int i = n-1; i >= 1; i--){
            for (int j = 1; j <= (n-i); j++){
                System.out.print("  ");
            }
            for(int j = 1; j <= (2*i)-1; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        
    }
    
    public static void main(String[] args) {
        diamond(12);
    }
}