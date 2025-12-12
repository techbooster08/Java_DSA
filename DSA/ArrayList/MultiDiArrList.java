import java.util.*;
public class MultiDiArrList{
    public static void main(String args[]){
        //creating a MultiDimentional ArrayList
        ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
        
        //defining lists to add in main list
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();

        //adding elements to list1, Lis2 & list3
        for(int i = 1; i <= 5; i++){
            list1.add(i); //storing : [1, 2, 3, 4, 5]
            list2.add(i*2);  //[2, 4, 6, 8, 10]
            list3.add(i*3); //[3, 6, 9, 12, 15]
        }

        //adding list1, 2 & 3 to mainlist
        mainList.add(list1);
        mainList.add(list2);
        mainList.add(list3);

        //printing mainlist
        // System.out.println(mainList);

        // iterating main list & its subLists
        for(int i = 0; i < mainList.size(); i++){
            ArrayList<Integer> currList = mainList.get(i); // getting list at ith index in mainList
            // iterating currList
            for(int j=0; j<currList.size();j++){
                System.out.print(currList.get(j) + " ");
            }
            System.out.println();
        }
    }
}