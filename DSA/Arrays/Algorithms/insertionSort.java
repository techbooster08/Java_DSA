import java.util.*;

public class insertionSort{
    // Time Complexity = O(n^2)
    public static void insertionSort(int arr[]){
        for(int i = 1; i < arr.length; i++){
            int curr = arr[i];
            int prevPos = i-1;
            // finding out the current posotion to insert
            while(prevPos >= 0 && curr < arr[prevPos]){
                arr[prevPos+1] = arr[prevPos];
                prevPos--;
            }
            // insettion
            arr[prevPos+1] = curr;
        }
    }

    public static void printArray(int arr[]){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
    public static void main(String[] args){
        int arr[] = {5,4,1,3,2};
        // insertionSort(arr);
        Arrays.sort(arr);
        printArray(arr);
    }
}

