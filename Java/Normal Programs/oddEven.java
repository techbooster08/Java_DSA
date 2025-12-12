import java.util.*;

public class oddEven {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a numbers :");
        int n =sc.nextInt();

        if(n%2 == 0){
            System.out.println(n + " is even number");
        }else{
            System.out.println(n + " is odd number");
        }
        
    }
}