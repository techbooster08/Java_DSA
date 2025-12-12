public class SearchRotatedArray{

    public static int search(int arr[], int key, int si, int ei){

        if(si > ei){
            return -1;
        }

        int mid = si + (ei-si) /2;
        
        //case 1 : key lies on mid
        if(arr[mid] == key){
            return mid;
        }

        //case 2 : mid lies on line -> 1
        if(arr[si] <= arr[mid]){
            
            //case a: key lies on left side of line 1
            if(arr[si] <= key && key <= arr[mid]){
                return search(arr, key, si, mid -1);
            }else{
                // case b : ley lies on right side of line 1
                return search(arr, key, mid+1, ei);
            }
        }else{
        //case 3: mid lies on line -> 2
            
            //case a: key lies on right side of line 2
            if(arr[mid] <= key && key <= arr[ei]){
                return search(arr, key, mid+1, ei);
            }else{
                //case b : key lies on left side of line 2
                return search(arr, key, si, mid -1);
            }
        }
        

    }

    public static void main(String args[]){
        int arr[] = {4, 5, 6, 7, 0, 1, 2};
        int key = 6; // output -> 5
        System.out.println("key is at Index : " + search(arr, key, 0, arr.length-1));
    }
}