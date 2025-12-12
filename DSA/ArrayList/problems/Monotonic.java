import java.util.*;
public class Monotonic {

    
    public static boolean isMonotonic(ArrayList<Integer> list){
        boolean inc = true;
        boolean dec = true;

        for(int i = 1; i < list.size(); i++){

            if(list.get(i) < list.get(i-1)){
                inc = false; // list is not Monotoni inc
            }

            if(list.get(i) > list.get(i-1)){
                dec = false; // list is not Monotonic inc
            }
            
        }
        return dec ||  inc;
    }
    public static void main(String args[]){
        //monotonic inc
        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(2);
        list1.add(3);
        System.out.println("List1 is Monotonic : " + isMonotonic(list1));

        //monotonic dec
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(6);
        list2.add(5);
        list2.add(4);
        list2.add(4);
        System.out.println("List2 is Monotonic : " + isMonotonic(list2));

        //non monitonic
        ArrayList<Integer> list3 = new ArrayList<>();
        list3.add(1);
        list3.add(3);
        list3.add(2);
        list3.add(4);
        System.out.println("List3 is Monotonic : " + isMonotonic(list3));
    }    
}
