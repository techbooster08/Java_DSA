public class Queens{

    public static void printBoard(char board[][]){
        System.out.println("-------------- Chess Board --------------");
        for(int i = 0; i < board[0].length; i++){
            for(int j = 0; j < board[0].length; j++){
                System.out.print("[" + board[i][j] + "]");
            }
            System.out.println();
        }
    }

    public static boolean isSafe(char board[][], int row, int col){

        //vertical up
        for(int i = row-1; i >= 0; i--){
            if(board[i][col] == 'Q'){
                return false;
            }
        }

        //digonal left
        for(int i = row-1, j = col-1; i >= 0 && j >= 0; i--, j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        //diagonal right
        for(int i = row-1, j = col+1; i >= 0 && j < board.length; i--, j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        return true;
    }

    //function to print all possible solutions
    public static void nQueens(char board[][], int row){

        if(row == board.length){
            // printBoard(board);
            count++;
            return;
        }
        //column loop
        for(int i = 0; i < board.length; i++){

            if(isSafe(board, row, i)){
                board[row][i] = 'Q';
                nQueens(board,row+1);
                board[row][i] = ' ';
            }
           
        }
    }

    //function to print only one  possible solution
    public static boolean nQueens_1Soln(char board[][], int row){

        if(row == board.length){
            return true;
        }

        for(int i = 0; i < board.length; i++){

            if(isSafe(board, row, i)){
                board[row][i] = 'Q';
                if(nQueens_1Soln(board,row+1)){ 
                    return true;
                }
                
                board[row][i] = ' ';
            }
           
        }

        return false;
    }



    static int count = 0;

    public static void main(String args[]){
        int n = 10;
        char board[][] = new char[n][n];

        //initialize
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                board[i][j] = ' ';
            }
        }

        // nQueens(board,0);
        // System.out.print("Total no of way to solve n queens = " + count);


        if(nQueens_1Soln(board,0)){
            printBoard(board);  
        }else{
            System.out.println("No Possible solution!");
        }
    }
}