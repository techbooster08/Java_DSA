public class ArrayBackTracking{

    public static void printArr(int arr[]){
        for(int elem : arr){
            System.out.print( elem +" ");
        }
    }

    // backtracking Ex-1
    public static void setNum(int arr[], int idx) {
        //base case
        if(idx == arr.length){
            return;
        }

        setNum(arr, idx+1);

        arr[idx] = idx+1;
    }

    //backtracking Ex-2
    public static void changeNum(int arr[], int idx, int val){

        if(idx == arr.length){
            printArr(arr);
            return;
        }
        arr[idx] = val;
        changeNum(arr,idx+1, val+1);
        arr[idx] -= 2;
    }

    public static void main(String args[]){
        int arr[] = new int[5];
        changeNum(arr, 0,1);
        System.out.println();
        printArr(arr);
    }
}