public class subArrays {
    
    public static void print_sub_arrays(int arr[]){

        int totalArr = 0;

        for( int i = 0; i < arr.length; i++ ){
            
            for(int j = i; j < arr.length; j ++){

                for(int k = i; k <=j; k++){
                    System.out.print(arr[k] + " ");
                }
                System.out.print("  ");
                totalArr++;
            }
            System.out.println();
        }
        System.out.println("Total number of subarrays: " + totalArr);
    }
    
    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,10};
        print_sub_arrays(numbers);
    }
}