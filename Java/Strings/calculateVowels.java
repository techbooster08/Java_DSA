import java.util.*;
public class calculateVowels{

    public static int  calculateVowels(String str){
        int count = 0;
        for(int i =0; i < str.length(); i++){
            switch (str.charAt(i)) {
                case 'a':
                    count++;
                    break;
                case 'e':
                    count++;
                    break;
                case 'i':
                    count++;
                    break;
                case 'o':
                    count++;
                    break;
                case 'u':
                    count++;
                    break;   
            }
        }
        return count;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string : ");
        String str = sc.next();
        System.out.print("String present " + calculateVowels(str)+ " vowels");
    }
} 