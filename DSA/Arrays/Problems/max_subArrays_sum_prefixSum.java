import java.util.*;
public class max_subArrays_sum_prefixSum {
    
    // Time Complexity = O(n^2)
    public static void print_max_subArray_sum(int arr[]) {
        int maxSum = Integer.MIN_VALUE; 
        int currSum = 0;
        int prefix[] = new int[arr.length];
        prefix[0] = arr[0];
        for(int i = 1; i < arr.length; i++){
            prefix[i] = prefix[i-1]+ arr[i];
        }

        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++ ){
                currSum = (i==0) ? prefix[j] : prefix[j] - prefix[i-1];   
                if(currSum > maxSum){
                    maxSum = currSum;
                }
            }
        }

        System.out.print("Maximum sum : " + maxSum);
    }
    
    public static void main(String[] args) {
        int numbers[] = {2,4, 6, 8, 10};
        print_max_subArray_sum(numbers); 
    }
} 