public class SubSet{
    // Time Complexity O(2^n * n)
    public static void getSubSets(String str, String ans, int idx){

        //base case 
        if(idx == str.length()){

            if(ans.length() == 0){
                System.out.println("NULL");
            }else{
                System.out.println(ans);
            }
            return;

        }

        //recursion
        //yes - character wants to be a part of subSet
        getSubSets(str, ans+str.charAt(idx), idx+1);


        //No - character dont want to be a part of subSet
        getSubSets(str, ans, idx+1);
    }

    public static void main(String[] args) {
        String str = "abc";
        getSubSets(str,"",0);
    }
}