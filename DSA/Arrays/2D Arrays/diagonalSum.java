public class diagonalSum {
    
    public static int diagonalSum(int matrix[][]){
        // Method 1 : Time complexity O(n^2)
        int sum = 0;
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[0].length; j++){
                //primary diagonal
                if(i == j){
                    sum+= matrix[i][j];
                }else if(i+j == matrix.length-1){
                    sum+= matrix[i][j];
                }
            }
        }
        return sum;
    }
    
    public static int diagonalSum2(int matrix[][]){
        int sum = 0;
        // method 2: Time Complexity O(n)
        for(int i = 0; i < matrix.length; i++){
            //primary diagonal
            sum += matrix[i][i];
            // secondary diagonal
            if(i != matrix.length-1-i){
                sum += matrix[i][matrix.length-i-1];
            } 
            
        }
        return sum;
    }

    public static void main(String args[]){
        int arr[][] = {
            {1,2,3,4},
            {1,2,3,4},
            {1,2,3,4},
            {1,2,3,4}
        };
        System.out.print("Sum of diagonal elemests is " + diagonalSum2(arr));
    }
}