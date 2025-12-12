
import java.util.*;

public class Majority_Element {

    public static int bruteForce_Approach(int arr[]) {
        for (int val : arr) {
            int freq = 0;
            for (int elem : arr) {
                if (elem == val) {
                    freq++;
                }
            }
            if (freq > arr.length / 2) {
                return val;
            }
        }
        return -1;
    }

    public static int sortingApproach(int arr[]) {
        Arrays.sort(arr);

        //return array elemnt if array is of size 1
        if (arr.length == 1) {
            return arr[0];
        }

        int ans = arr[0], freq = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]) {
                freq++;
            } else {
                freq = 1;
                ans = arr[i];
            }

            if (freq > arr.length / 2) {
                return ans;
            }
        }
        return -1;
    }

    // moore's voting algorithm  :  time complexity O(n)
    public static int majorityElement_mooresAlgo(int arr[]) {
        int freq = 0, ans = 0;

        for (int i = 0; i < arr.length; i++) {

            if (freq == 0) {
                ans = arr[i];
            }

            if (arr[i] == ans) {
                freq++;
            } else {
                freq--;
            }

        }

        return ans;
    }

    // Main Solution Starts Here 👇
    //   divide & conquer Approach
    //    time complexity O(nlog(n))
    private static int countInRange(int arr[], int elem, int lo, int hi) {
        int count = 0;

        for (int i = lo; i <= hi; i++) {
            if (arr[i] == elem) {
                count++;
            }
        }

        return count;
    }

    private static int majorityElementRec(int arr[], int lo, int hi) {

        // base case
        if (lo == hi) {
            return arr[lo];
        }

        //find mid
        int mid = (hi - lo) / 2 + lo;
        int left = majorityElementRec(arr, lo, mid); // majority element at leftSide
        int right = majorityElementRec(arr, mid + 1, hi); // majority element at rightSide

        //return majority element if both left-side and right-side majority element are same
        if (left == right) {
            return left;
        }

        // otherwise, count each element and returnthe "winner".
        int leftCount = countInRange(arr, left, lo, hi);
        int rightCount = countInRange(arr, right, lo, hi);

        return leftCount > rightCount ? left : right;
    }

    public static int majorityElement(int arr[]) {
        return majorityElementRec(arr, 0, arr.length - 1);
    }

    public static void main(String args[]) {
        int arr[] = {1, 3, 1, 1, 3};

        System.out.print("Majority Element : " + majorityElement(arr));
    }
}
