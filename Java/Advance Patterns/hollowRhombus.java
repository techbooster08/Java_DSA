public class hollowRhombus{

    public static void hollowRhombhs(int n){
        for(int i = n; i >= 1; i--){

            //spaces
            for (int j = 1; j<= i; j++){
                System.out.print("  ");
            }
   
          //rhombus
            for(int j = 1; j <=n; j++){
                if(i==1 || j == 1 || i == n || j == n){
                    System.out.print("* ");
                }else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

    }
    
    public static void main(String[] args) {
        hollowRhombhs(5);
    }
}