public class linearSearch{

    // time completity is O(n) 
    public static int linearSearch(int arr[], int key){ 
        
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == key){
                return i; // returning index
            }
        }
        return -1; // not found
    }

    public static void main(String args[]){
        int arr[] = {13, 75, 34, 43, 5};
        System.out.print(linearSearch(arr,43));
    }
}