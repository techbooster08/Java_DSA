public class bubbleSort {
    
    // Time Complexity = O(n^2)
    public static void bubbleSort(int arr[]){ 
        for(int turn = 0; turn < arr.length -1; turn++){
            int swap = 0;
            for(int j =0; j < arr.length-1-turn; j++){
                if( arr[j] > arr[j+1]){
                    //Swapping
                    arr[j] = arr[j]+arr[j+1];
                    arr[j+1] = arr[j]-arr[j+1];
                    arr[j] = arr[j]-arr[j+1];
                    swap++;
                }
            }
            if(swap == 0){
                System.out.println("Already Sorted!");
                return;
            }
        }
    }

    public static void printArray(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    
    public static void main(String[] args) {
        int arr[] = {5,2,4,3,1};
        // int arr[] = {1,2,3,4,5};
        bubbleSort(arr);
        printArray(arr); 
    }
}