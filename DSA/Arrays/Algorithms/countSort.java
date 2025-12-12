
public class countSort{
    // Time Complexity = O(n + max-element-array)
    public static void countSort(int arr[]){
       int largest = Integer.MIN_VALUE;
    //    find the largest element in array
        for(int i = 0; i < arr.length; i++){
           largest = Math.max(largest, arr[i]);
        }

        int count[] = new int[largest+1];
        // tracking the count of element in array
        for(int i = 0; i < arr.length; i++){
            count[arr[i]]++;
        }

       //sorting
       int j = 0;
       for (int i = 0; i < count.length; i++){
        while(count[i] >0){
            arr[j] = i;
            j++;
            count[i]--;
        }
       } 
    }

    public static void printArray(int arr[]){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
    public static void main(String[] args){
        int arr[] = {5,4,1,3,2};
        countSort(arr);
        printArray(arr);
    }
}

