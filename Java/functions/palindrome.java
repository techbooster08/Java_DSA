import java.util.* ;
public class palindrome {

    public static int reverse(int n){
        int reversed = 0;
        while (n >0){
             
            int lastDigit  = n % 10 ;
            n/=10;
            reversed += (lastDigit);
            reversed *= 10;
            System.out.println("rev : " + reversed);
        }
        System.out.println("rev : " + reversed/10);
        return (reversed/10);
        }

    public static boolean isPalindrome(int n){
        int revNum = reverse(n);
        if (n == revNum){
            return true;
        }else{
            return false;
        }
    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        if(isPalindrome(n)){
            System.out.println(n + " is a palindrome");
        }else{
            System.out.println(n + " is not a palindrome");
        }

    }
}