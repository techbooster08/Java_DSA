import java.util.*;
public class Sort{
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);
        System.out.print("Unsorted List : ");
        System.out.println(list);

        Collections.sort(list); //sort in ascending order
         System.out.print("sorted List Asc Order: ");
        System.out.println(list);

        Collections.sort(list, Collections.reverseOrder());
        System.out.print("sorted List Desc Order: ");
        System.out.println(list);
       
    }
}