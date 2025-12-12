import java.util.*;
public class decToBin {

    public static int toBinary(int dec){
       int bin = 0,pow = 1;
       while(dec > 0){
         int rem = (dec % 2);
         dec/=2;
         bin += rem*pow;
         pow *= 10;
       }
       System.out.print(bin);
       return bin;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a decimal number:");
        int dec = sc.nextInt();
        toBinary(dec);
    }
}