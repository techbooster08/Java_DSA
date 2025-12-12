import java.util.*;
public class evenOdd{
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        if((n&1) == 0){
             System.out.print("even");
        }else{
            System.out.print("odd");   
        }
    }
}