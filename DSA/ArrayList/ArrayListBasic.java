import java.util.ArrayList;
public class ArrayListBasic{

    public static void main(String args[]){
        //defining an ArrayList
        // ArrayList<datatype> variableName = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Boolean> list2 = new ArrayList<>();
        ArrayList<String> list3 = new ArrayList<>();

        //operations on Array List

        //Add Operation  Time complexity : O(1)
        list.add(1);
        list.add(2);
        list.add(4);
        list.add(7);
        list.add(9);

        // System.out.println(list);
        //adds value at index i and rearrange elements accordingly
        list.add(1, 11); //param : (index, value)  time complexity : O(n) 

        System.out.println(list);

        //Get Operation  Time complexity : O(1) 
        int elem = list.get(1); // 1 is index
        System.out.println("Element : " + elem);

        //Delete Operation Time complexity : O(n) 
        list.remove(2);
        System.out.println(list);

        //Set Operation Time complexity : O(n)
        list.set(2, 10); // param : index, value for that index
        System.out.println(list); 

        //contains Opration  Time complexity : O(1)
        System.out.println(list.contains(4)); //return true if elmement present else return false
        System.out.println(list.contains(13));

        //size() returns size of list
        System.out.println(list.size());

        //iterating on list using loop
        for(int i = 0; i < list.size(); i++){
            System.out.print(list.get(i) + " ");
        }

    }
}