import java.util.*;
public class PairSum2{

    //2pointer approach with modular method for pivoted list - O(n)
    public static boolean pairSum(ArrayList<Integer> list, int tar){
        int n = list.size();
        int bp = -1;
         for(int i = 0; i < n; i++){ //finding breaking point
            if(list.get(i) > list.get(i+1)){
                bp=i;
                break;
            }
         }
         int lp = bp+1; //smallest
         int rp = bp; //largest

         while(lp != rp){
            if(list.get(lp) + list.get(rp) == tar){
                return true;
            }

            //case 1
            if(list.get(lp) + list.get(rp) < tar){
                lp = (lp+1) % n;
            }else{  
                rp = (n + rp -1) % n;
            }
         }
        return false;
    }

    public static void main(String args[]){
        // pivoted list
        ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);

        
        System.out.println(pairSum(list,16));
    }
}