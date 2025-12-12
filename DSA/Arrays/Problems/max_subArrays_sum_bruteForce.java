public class max_subArrays_sum_bruteForce {
    
    // Time Complexity : O(n^3)
    public static void print_max_subArray_sum(int arr[]) {
        int maxSum = Integer.MIN_VALUE; 
        
        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++ ){
                int currSum = 0;
                for(int k = i; k <= j; k++){
                    currSum+=arr[k];
                }
                if(currSum > maxSum){
                    maxSum = currSum;
                }
            }
        }

        System.out.print("Maximum sum : " + maxSum);
    }
    
    public static void main(String[] args) {
        int numbers[] = {5,0, 6, 6, -3};
        print_max_subArray_sum(numbers); 
    }
} 