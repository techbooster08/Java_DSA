public class Inversion{
    private static void printArr(int arr[]){
        for(int elem : arr){
            System.out.print( elem + " ");
        }
    }

    public static int mergeSort(int arr[], int si, int ei){
        int invCount = 0;

        if(ei > si){
            int mid = si + (ei-si)/2;
            invCount = mergeSort(arr, si, mid); //get inversion count from left part
            invCount += mergeSort(arr, mid+1, ei); // get inversion count from right part
            invCount += merge(arr, si, mid, ei);
        }

        return invCount;
    }

    private static int merge(int arr[], int si, int mid, int ei){
        int invCount = 0;
        int i = si, j = mid+1, k = 0;
        int temp[] = new int[ei-si+1];

        while(i <= mid && j <= ei){
            if(arr[i] < arr[j]){
                temp[k] = arr[i++];
            }else{
                temp[k] = arr[j++];
                invCount += mid-i+1;
            }
            k++;
        }

        while(i <= mid){
            temp[k++] = arr[i++];
        }

        while(j <= ei){
            temp[k++] = arr[j++];
        }

        for(i = si, k= 0; k < temp.length; i++, k++){
            arr[i] = temp[k];
        }

        return invCount;
    }

    public static int InversionCount(int arr[]){
        return mergeSort(arr, 0, arr.length-1);
    }
    public static void main(String args[]){
        //Condition for inversion
        // i<j && a[i] > a[j]
        int arr[] = {2, 4, 1, 3, 5};
        System.out.println("Inversion Count : " + InversionCount(arr));
        printArr(arr);
    }
}