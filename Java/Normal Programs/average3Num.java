import java.util.*;

public class average3Num {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the 3 number: ");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        int average = (a + b + c) / 3 ;
        System.out.print("Average is ");
        System.out.print(average);
    }
}