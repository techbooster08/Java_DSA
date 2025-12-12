import java.util.*;
public class palindrome{

    public static boolean palindrome(String str){
        int start = 0;
        int end = str.length()-1;
        while(start<=end){
            if(str.charAt(start) != str.charAt(end)){
                // not a palindrome
                return false;
            }
            start++;
            end--;
        }
        // palindrome
        return true;
    }

    public static void  main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String : ");
        String str = sc.next();
        System.out.print("Palindrome : "+palindrome(str));

    }
}