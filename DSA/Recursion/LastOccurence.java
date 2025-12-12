public class LastOccurence{

    // time complexity O(n)
    public static int lastOccurence(int[] arr, int index, int target){
        if(index == arr.length){ //base condition
            return -1;
        }
        int isFound = lastOccurence(arr, index + 1, target);
        if(isFound == -1 && arr[index] == target){
            return index;
        }
        return isFound;

    }

    public static void main(String[] args) {
        int[] arr = {1 , 2, 3, 4, 2, 5}; // index = value; 0 = 1; 1 = 2; 2 = 3; 3 = 4; 4 = 2; 5 = 5; 
        
        System.out.println(lastOccurence(arr, 0, 2)); // target is 2
    }
}
// Stack Analysis
// main lo (arr , i = 0 , key = 2)  print 4 
// lo- lo(arr , i == 0, key) //last found = 4 a[i] != key return lastfound .ie 4
// lo- lo(arr , i == 1, key) //lastfound = 4 a[i] == key but lastfound !=-1 so return lastfound .ie 4
// lo- lo(arr , i == 2, key) //lastfound = 4 a[i]!= key  return lasstfound .ie 4
// lo- lo(arr , i == 3, key) //lastfound = 4 a[i]!=key return lastfound .ie 4
// lo- lo(arr , i == 4, key) //lastfound = -1  a[i]==key return i .ie 4; 
// lo- lo(arr , i == 5, key) // lastfound = -1  a[i]!=key return -1; 
// lo- lo(arr , i == 6, key)  // return -1