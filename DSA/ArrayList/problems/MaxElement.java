import java.util.*;
public class MaxElement{
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        //initilaizing elements
       list.add(2);
       list.add(5);
       list.add(9);
       list.add(3);
       list.add(5);

       for(int i = 0; i < list.size(); i++){
        int currElem = list.get(i);
        if(currElem > max){
            max = currElem;
        }
        //max = Math.max(max, list.get(i));
       }

       System.out.print("Max Element is : " + max);

    }
}