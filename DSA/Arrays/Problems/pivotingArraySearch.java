class pivotingArraySearch{

    public static int search(int arr[], int key){
        int start = 0;
        int end = arr.length-1;
        
        while (start <= end){
            int mid = start + (end - start) / 2;
            if(arr[mid] == key){
                return mid;
                //check which side is sorted
            }else if(arr[start] <= arr[mid]){ // left side is sorted

              if(key >= arr[start] && key <= arr[mid]){ // check key is present or not
                end = mid - 1; //key is present
              }else{
                start = mid + 1; //key is not present
              }

            }else { // right side is sorted

              if(key >= arr[mid] && key <= arr[end]){ // check key is present or not
                start = mid + 1; //key is present in this side
              }else{
                end = mid - 1; // key is not present on this side 
              }
            }
        }

        return -1;  
    }

    public static void main(String args[]){
        int nums[] = {4, 5, 6, 7, 0, 1, 2};
        System.out.print("element is found at index : " + search(nums,4));
    }
}