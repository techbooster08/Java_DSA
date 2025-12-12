import java.util.*;

public class prime{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        boolean prime = true ;
        
         if(n == 2){
            System.out.print(n + " is an Prime Number");
            return;
         }else {
            for(int i = 2; i < Math.sqrt(n) ; i++){
            if(n%i == 0){
              prime = false; 
              break;               
            }
        }
         }
        if(prime){
             System.out.print(n + " is an Prime Number");
        }else {
            System.out.print(n + " is not a Prime Number");
        }
    }
}