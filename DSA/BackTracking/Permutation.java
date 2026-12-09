public class Permutation{

    // time completity O(n * n!)
    public static void findPermutation(String str, String newStr){
        //base case
        if(str.length() == 0){
            System.out.println(newStr);
            return;
        }

        //recursion
        for(int i = 0; i < str.length(); i++){
            char currChar = str.charAt(i);
            String modifiedStr = str.substring(0, i) + str.substring(i+1);
            findPermutation(modifiedStr,newStr+currChar);
        }
    }

    public static void main(String args[]){
        findPermutation("akash","");   
    }
}