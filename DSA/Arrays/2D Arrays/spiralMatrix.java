public class spiralMatrix{
    
    public static void printSpiralMarix(int matrix[][]) {
        int startingRow = 0;
        int endingRow = matrix.length - 1;
        int startingCol = 0;
        int endingCol = matrix[0].length - 1;

        while(startingRow <= endingRow && startingCol <= endingCol){
            //top
            for(int i = startingCol; i <= endingCol; i++){
                System.out.print(matrix[startingRow][i] + " ");
            }
            // left
            for(int i = startingRow; i < endingRow; i++){
                System.out.print(matrix[i][endingCol] + " ");
            }
            //bottom
            for(int i = endingCol-1; i >= startingRow; i--){
                System.out.print(matrix[endingRow][i] + " ");
            }
            //right
            for(int i = endingRow-1; i >= startingRow+1; i--){
                System.out.print(matrix[i][startingCol] + " ");
            }
            startingRow++;
            endingRow--;
            startingCol++;
            endingCol--;
        }
    }

    public static void main(String[] args) {
        int matrix[][] = {{1,2,3,4},
                          {1,2,3,4},
                          {1,2,3,4},
                          {1,2,3,4}};
        printSpiralMarix(matrix);
    }
}