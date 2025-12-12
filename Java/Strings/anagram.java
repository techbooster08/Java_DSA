import java.util.*;
public class anagram{
    public static void main(String args[]){
        String str1 = "earth";
        String str2 = "heart";

        //convert string to lowercase
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        // first check if length is same
        if(str1.length() == str2.length()){
            // convert the strings to array
            char  str1CharArray[] = str1.toCharArray();
            char  str2CharArray[] = str2.toCharArray();
            // sort the char Arrays
            Arrays.sort(str1CharArray);
            Arrays.sort(str2CharArray);
            // now check arrays are equal
            boolean result = Arrays.equals(str1CharArray,str2CharArray);
            if(result){
                 System.out.print("Anagram");
            }else{
                 System.out.print("Not Anagram");
            }
        }else{
            System.out.print("Not Anagram");
        }
        
    }
}