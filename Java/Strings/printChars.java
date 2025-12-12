import java.util.*;
public class printChars{
    
    public static void printChar(String str){
        for(int i = 0; i < str.length(); i++){
            System.out.print(str.charAt(i)+" ");
        }
    }
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string : ");
        String str = sc.nextLine();
        printChar(str);
    }
}