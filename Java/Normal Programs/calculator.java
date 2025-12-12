import java.util.*;

public class calculator{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter  operation : ");
        int num1 = sc.nextInt();
        char operator = sc.next().charAt(0);
        int num2 = sc.nextInt();
        // System.out.println("Enter Operator : ");

        switch (operator){
            case '+' : System.out.println(num1 + " + " + num2 + " = " + (num1+num2));
                       break;
            case '-' : System.out.println(num1 + " - " + num2 + " = " + (num1-num2));
                       break;
            case '*' : System.out.println(num1 + " * " + num2 + " = " + (num1*num2));
                       break;
            case '/' : System.out.println(num1 + " / " + num2 + " = " + (num1/num2));
                       break;
            case '%' : System.out.println(num1 + " % " + num2 + " = " + (num1%num2));
                       break;
           default : System.out.println("Operator is invalid");
                       
                    
        }
    }
}