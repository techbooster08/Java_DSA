import java.util.*;
public class trappedRainwater {
    // Time Complexity O(n)
    public static void getTrapedRainwater(int height[]) {
        // length of height arr
        int n = height.length;

        // calculate left max boundry -array
        int maxLeft[] = new int[n];
        maxLeft[0] = height[0]; 
        for(int i = 1; i < n; i++){
            maxLeft[i] = Math.max(height[i],maxLeft[i-1]);

        }

        // calculate right max boundry -array
        int maxRight[] = new int[n];
        maxRight[n-1] = height[n-1];
        for(int i = n-2; i >= 0; i--){
            maxRight[i] = Math.max(height[i], maxRight[i+1]);
        }

        int trappedWater = 0;
        //loop 
        for(int i = 0; i < n; i++){
            
            // waterlevel = min(leftMax, RightMAx)
            int WaterLevel = Math.min(maxLeft[i], maxRight[i]);
            //  trappedwater = waterlevel - height[i]
            trappedWater += WaterLevel - height[i];
        }

        //print trapped rainwater
        System.out.println("Trapped water is " + trappedWater);
    }
    public static void main(String[] args){
        int height[] = {4,2,0,6,3,2,5};
       getTrapedRainwater(height);
    }

}