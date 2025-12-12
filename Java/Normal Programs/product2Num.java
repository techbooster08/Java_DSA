import java.util.* ;

public class product2Num {
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        int a,b;
        System.out.print("Enter two numbers :");
        a = input.nextInt();
        b = input.nextInt();
        int product = a * b ;
        System.out.print("product is ");
        System.out.print(product);
    }
}