import java.util.* ;

public class sum2Num {
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        int a,b;
        System.out.print("Enter two numbers : ");
        a = input.nextInt();
        b = input.nextInt();
        int sum = a + b;
        System.out.print("Sum is ");
        System.out.print(sum);

    }
}