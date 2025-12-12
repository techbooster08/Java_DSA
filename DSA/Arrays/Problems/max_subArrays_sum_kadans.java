import java.util.*;
public class max_subArrays_sum_kadans{
    
    // Time Complexity = O(n)
    public static void print_max_subArray_sum(int arr[]) {
        int maxSum = Integer.MIN_VALUE; 
        int currSum = 0;

        for(int i = 0; i < arr.length; i++){
            currSum+= arr[i];
            if(currSum < 0){
                currSum = 0;
            }
            maxSum = Math.max(currSum, maxSum);
        }

        System.out.print("Maximum sum : " + maxSum);
    }
    
    public static void main(String[] args) {
        // int numbers[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        int numbers[] = {2, 4, 6, 8, 10};
        print_max_subArray_sum(numbers); 
    }
} 