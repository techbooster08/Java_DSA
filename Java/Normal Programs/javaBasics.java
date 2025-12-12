import java.util.* ;

public class javaBasics {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter numbers : ");
       int n;
       do{ 
         n = sc.nextInt();
        if( n%10==0 ){
        continue;
       }
        System.out.print(n);
      

       }while(true);
         
    }
}