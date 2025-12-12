import java.util.*;
public class LargestElement{

   
    public static int getLargest(int arr[]){
        
        int lar = Integer.MIN_VALUE; // -infinity
        
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > lar){
                lar =  arr[i];
            }
        }
        return lar;
    }

    public static void main(String[] args){
        int arr[] = {1, 7, 6, 9, 5};
        System.out.println("Largest element is " + getLargest(arr));
    }
}