public class Sodoku{

    public static void printSoduku(int sudoku[][]){
        System.out.println("----- Solved Soduku -----");
        for(int i = 0; i < sudoku.length; i++){
            for(int j = 0; j < sudoku.length; j++){
                System.out.print(sudoku[i][j] + "  ");
            }
            System.out.println();
        }
    }

    public static  boolean isSafe(int sudoku[][], int row, int col, int digit){

        //check row & col 
        for(int i = 0; i < 9; i++){
            if(sudoku[i][col] == digit || sudoku[row][i] == digit){
                return false;
            }
           
        }

        //check curr cell grid
        int stRow = (row/3)*3;
        int stCol = (col/3)*3; 
        for(int i = stRow; i < stRow+3; i++ ){
            for(int j = stCol; j < stCol+3; j++){
                if(sudoku[i][j] == digit){
                    return false;
                }
            }
        }

        return true;
    }

    public static boolean sudokuSolver(int sudoku[][], int row, int col){

        //base case
        if(row == 9){
            return true;
        }

        //recursion

        int nextRow = row,  nextCol = col+1;
        if(col+1 == 9){
            nextRow = row+1;
            nextCol = 0;
        }

        //check if it already have an default digit
        if(sudoku[row][col] != 0){
            return sudokuSolver(sudoku,nextRow,nextCol);
        }

        //placing digit one by one by checking it
        for(int i = 1; i <= 9; i++){
            if(isSafe(sudoku, row, col, i)){
                sudoku[row][col] = i;
                if(sudokuSolver(sudoku, nextRow, nextCol)){
                    return true;
                }
                sudoku[row][col] = 0;
            }
        }

        return false;
    }

    public static void main(String args[]){
       int sudoku[][] = {
            {0, 0, 8, 0, 0, 0, 0, 0, 0},
            {4, 9, 0, 1, 5, 7, 0, 0, 2},
            {0, 0, 3, 0, 0, 4, 1, 9, 0},
            {1, 8, 5, 0, 6, 0, 0, 2, 0},
            {0, 0, 0, 0, 2, 0, 0, 6, 0},
            {9, 6, 0, 4, 0, 5, 3, 0, 0},
            {0, 3, 0, 0, 7, 2, 0, 0, 4},
            {0, 4, 9, 0, 3, 0, 0, 5, 7},
            {8, 2, 7, 0, 0, 9, 0, 1, 3}
        };

        if(sudokuSolver(sudoku,0,0)){
            printSoduku(sudoku);
        }else{
            System.out.print("Soln doesn't exist!");
        }
    }
}