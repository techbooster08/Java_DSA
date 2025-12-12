import java.util.*;
public class Pairsum{

    //brute force O(n^2)
    public static boolean pairSum_bf(ArrayList<Integer> list, int tarSum){
        for(int i = 0; i < list.size(); i++ ){
            for(int j = i+1; j< list.size(); j++){
                if(list.get(i) + list.get(j) == tarSum)
                  return true;
            }
        }
        return false;
    }

    //2 Pointer Approach O(n^2)
    public static boolean pairSum_2PA(ArrayList<Integer> list, int tarSum){
        int fp = 0;
        int sp = list.size()-1;

        while(fp != sp){

            if(list.get(fp) + list.get(sp) == tarSum){
                return true;
            }

            if(list.get(fp) + list.get(fp) > tarSum){
                sp--;
            }else{
                fp++;
            }
        }

       return false;
    }
    
    
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);

        System.out.println("target sum is available? : " + pairSum_2PA(list,11));
    }
}