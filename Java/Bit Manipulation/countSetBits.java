import java.util.*;
public class countSetBits{

    public static int countSetBits(int n){
        int count = 0;
        while(n > 0){
            if((n & 1) != 0 ){ // check LSB - least significant bit
               count++;
            }
            n >>= 1; // n = n >> 1
        }
        return count;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        System.out.print(countSetBits(n));
    }
}