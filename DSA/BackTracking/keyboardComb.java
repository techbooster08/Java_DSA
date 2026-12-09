public class keyboardComb{
    public static String keyPad[] = {"", "", "abc", "def", "ghi", "jkl", "mno" ,"pqrs", "tuv", "wxyz"}; 
    public static void printComb(String str, int idx, String solStr){
        //base case
        if(idx == str.length()){
            System.out.println(solStr);
            return;
        }
        char currNum = str.charAt(idx); //ex. 2 or 3
        String letters = keyPad[currNum - '0'];  //ex.'abc'

        for(int i = 0 ; i < letters.length(); i++){
            printComb(str, idx+1, solStr + letters.charAt(i));
        }
    }
    public static void main(String args[]){
        String str = "25274";
        printComb(str, 0, "");
    }
}