import java.util.*;
public class StringMethods{
    public static void main(String args[]){
        String s1 = "tony";
        String s2 = new String("tohy");
        // lexico graphic string comparison
        // 0 then equal | less than 0 then small | greater than 0 then biggger
        System.out.println(s1.compareTo(s2));

        System.out.println(s1.charAt(2));

        Integer a = 10;
        String str = a.toString(a); //convert to string
        System.out.println(str);

        StringBuilder sb = new StringBuilder("");
        for(char ch = 'a'; ch <= 'z'; ch++){
            sb.append(ch);
        }
        System.out.println(sb);

    }
}