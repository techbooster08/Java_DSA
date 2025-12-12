import java.util.*;
public class ReverseANumber{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        int rev = 0;
        while(n>0){
            rev = (rev * 10) + (n%10) ;
            n/=10;
        }
        System.out.print("Reverse number is : " + rev);

    }
}