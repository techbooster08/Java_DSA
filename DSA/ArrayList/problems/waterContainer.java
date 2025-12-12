import java.util.*;

public class waterContainer{

    // brute force Algorithm - O(n^2)
    public static int storeWater_bf(ArrayList<Integer> height){
        int maxWater = 0;
        // bruteforce
        for(int i = 0; i < height.size(); i++){
            for(int j = i+1; j < height.size(); j++){
                //calculate water area
                int ht = Math.min(height.get(i), height.get(j));
                int width = j -i;
                int currWater = ht*width;
                maxWater = Math.max(maxWater, currWater);
            }
        }
        return maxWater;
    }

    //2 Pointer Approach - O(n)
    public static int storeWater_2PA(ArrayList<Integer> height){
        int maxWater = 0;
        int lb = 0; //left pointer
        int rb = height.size()-1; //right pointer

        while(lb < rb){
            //calculate 
            int ht = Math.min(height.get(lb), height.get(rb));
            int width = rb-lb;
            int currWater = ht * width;
            maxWater = Math.max(currWater, maxWater);

            //upadte pointer
            if(height.get(lb) < height.get(rb)){
                lb++;
            }else{
                rb--;
            }
        }

        return maxWater;
    }
    public static void main(String args[]){
        ArrayList<Integer> height = new ArrayList<>();
        // 1, 8, 6, 2, 5, 4, 8, 3, 7
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
        System.out.println("Maximum Store Water : " + storeWater_2PA(height));
        
        
    }
}