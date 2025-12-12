import java.util.* ;

public class largest_of_2_num {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two Numbers");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if(a > b){
            System.out.println("Greater Number is " + a);
        }else{
            System.out.println("Greater Number is "+ b);
        }

    }
}