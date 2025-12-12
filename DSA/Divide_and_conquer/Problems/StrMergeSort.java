public class StrMergeSort{

    public static void printArr(String arr[]){
        for(String str : arr){
            System.out.print(str+" ");
        }
    }

    public static String[] sort(String arr[], int si, int ei){
        if(si == ei){
            String A[] = {arr[si]};
            return A;
        }
        int mid = si + (ei-si)/2;

        String arr1[] = sort(arr, si, mid);
        String arr2[] = sort(arr, mid+1, ei);

        String sortedArr[] = merge(arr1, arr2);
        return sortedArr;
    }

    public static String[] merge(String arr1[], String arr2[]){
        int l1 = arr1.length;
        int l2 = arr2.length;

        String temp[] = new String[l1+l2];
        int k = 0; // iterator for temp arr;

        int i = 0;
        int j = 0;
        
        while(i < l1 && j <l2){
             if(isAlphabaticallySmaller(arr1[i], arr2[j])){
                temp[k++] = arr1[i++];
             }else{
                temp[k++] = arr2[j++];
             }
        }

        while(i < l1){
            temp[k++] = arr1[i++];
        }

        while(j < l2){
            temp[k++] = arr2[j++];
        }

        return temp;
    }


    public static boolean isAlphabaticallySmaller(String str1, String str2){
        if(str1.compareTo(str2) < 0){
            return true;
        }
        return false;
    }


    public static void main(String args[]){
        String arr[] =  { "sun", "earth", "mars", "mercury"};
        String sortedArr[] = sort(arr, 0, arr.length-1);
        printArr(sortedArr);
    }
}