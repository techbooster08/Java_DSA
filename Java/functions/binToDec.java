import java.util.*;
public class binToDec {

    public static int  toDecimal(int n){
        int dec = 0;
        int pow = 0;
        while (n>0){
            int lastDigit = n%10;
            n/=10;
             dec += ( lastDigit * Math.pow(2,pow++));
        }
           return dec;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        int bin = sc.nextInt();
        
         int dec = toDecimal(bin);
        
        System.out.print("Decimal no : "+dec);
        sc.close();
    }
}