public class search{
    

    public static void search(int matrix[][], int key){
        int rows = matrix.length;
        int cols = matrix[0].length;

        for(int i = 0; i < rows; i++){
            int start = 0;
            int end = cols-1;
            while(start <= end){
                int mid = start + (end - start) / 2;
                if(matrix[i][mid] == key){
                    System.out.print("key is present at index : matrix[" + i +"][" + mid + "]" );
                    return;
                }else if (matrix[i][mid] > key){
                    end = mid-1;
                }else{
                    start = mid + 1;
                }
            }
        }
        System.out.print("key not found");
    }

    public static void main(String args[]){
        int arr[][] = {
            {1,2,3,4,5},
            {6,7,8,9,10},
            {11,12,13,14,15},
            {16,17,18,19,20}
        };
        search(arr,14);
    }
}