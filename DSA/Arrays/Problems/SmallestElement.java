import java.util.*;
public class SmallestElement{

   
    public static int getSmallest(int arr[]){
        
        int min = Integer.MAX_VALUE; // +infinity
        
        for(int i = 0; i < arr.length; i++){
            if(arr[i] < min){
                min =  arr[i];
            }
        }
        return min;
    }

    public static void main(String[] args){
        int arr[] = {5, 7, 6, 1, 5};
        System.out.println("smallest element is " + getSmallest(arr));
    }
}