import java.util.*;

public class largestOf3Num {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 3 numbers");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a>b && a>c){
            System.out.println("Largest number is "+a);
        }else if(b > c) {
            System.out.println("Largest number is "+b);
        }else {
            System.out.println("Largest number is "+c);
        }
    }
}
