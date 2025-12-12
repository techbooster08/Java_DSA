public class BinarySearch{

    public static int binarySearch(int arr[], int key){
        
        int start = 0, end = arr.length -1;

        while(start <= end){

            // finding mid
            int mid = (start + end) /2 ;
            
            // comparison mid & key
            if(arr[mid] == key){
                return mid; //found
            }else if(arr[mid] > key){
                end = mid -1; //left
            }else{
                start = mid + 1; //right
            }
        }

        return -1; //not found
    }
    
    public static void main(String args[]){
        int numbers[] = {2, 4, 6, 8, 10, 12, 14};
        int key = 8; // element to find

        System.out.print("Element found at index : " + binarySearch(numbers, key));
    }         
}