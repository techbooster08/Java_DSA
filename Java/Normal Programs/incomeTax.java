import java.util.*;

public class incomeTax{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your income: ");
        int income = sc.nextInt();
        if(income < 500000){
            System.out.println("Your tax is 0");
        }else if(income >= 500000 && income < 1000000){
            System.out.println("Your tax is 20% of " + (income * 0.2));
        }else if(income >= 1000000){
            System.out.println("Your tax is 30% of " + (income * 0.3));
        }
    }
}