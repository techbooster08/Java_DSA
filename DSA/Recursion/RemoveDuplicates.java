
public class RemoveDuplicates{

    public static void rmDuplicates(String str, int idx, StringBuilder newStr, boolean map[]){
        if(idx == str.length()){
            System.out.print(newStr);
            return;
        }
        char currChar = str.charAt(idx);

        if(map[currChar - 'a'] == true){ // character already present in the string
            rmDuplicates(str, idx+1, newStr, map);
        }else{ // character not present in the string
            map[currChar- 'a'] = true; // mark the character as present
            rmDuplicates(str, idx+1, newStr.append(currChar), map);
        }
    }
    public static void main(String[] args){
        String str = "appnacollege";
        rmDuplicates(str, 0, new StringBuilder(""), new boolean[26]);
    }
}