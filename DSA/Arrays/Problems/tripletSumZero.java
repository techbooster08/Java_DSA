// Given an integer array nums, return all the triplets [nums[i], nums[j],  nums[k]] such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.Notice that the solution set must not contain duplicate triplets

public class tripletSumZero{
    public static void printTriplets(int arr[]) {
        int l = arr.length;
        for(int i = 1; i < l; i ++){
            for(int j = i; j < l; j ++){
                for(int k = j; k < l; k ++){
                    if(arr[i] + arr[j] + arr[k] == 0){
                        System.out.println("["+ arr[i] + "," + arr[j] + "," + arr[k] + "," +"]");
                    }
                }
            }
        }
    }
    
    public static void main(String[] args) {
        int arr[] = {-1, 0,  1, 2, -1, -4};
        printTriplets(arr);
    }
}