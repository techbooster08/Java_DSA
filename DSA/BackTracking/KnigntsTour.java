public class KnigntsTour{
    //size of board
    public static int N = 8;

    public static void printSoln(int board[][]){
        System.out.println("------ Soln Board -----");
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                System.out.print(board[i][j] + "  ");
            }
            System.out.println();
        }
    }

    public static boolean isSafe(int x, int y, int board[][]){
        return (x >= 0 && x < N && y >= 0 && y < N && board[x][y] == -1); //if true visiting at location x,y is safe
    }


    public static boolean solveKnigntsUtil(int x, int y, int moveNo, int board[][], int xMoves[], int yMoves[]){

        if(moveNo == N*N){
            return true;
        }
        
        int next_x, next_y, i;

        for(i = 0; i < xMoves.length ; i++){
            next_x = x + xMoves[i];
            next_y = y + yMoves[i];

            if(isSafe(next_x,next_y,board)){
                board[next_x][next_y] = moveNo;

                if(solveKnigntsUtil(next_x,next_y,moveNo+1,board,xMoves,yMoves)){
                    return true;
                }else{
                    board[next_x][next_y] = -1;
                }
            }
        }

        return false;
    }

    public static void solveKnignts(){
        int board[][] = new int[N][N]; // cless board
        
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                board[i][j] = -1;
            }
        }

        int xMoves[] = {2, 1, -1, -2, -2, -1, 1, 2};
        int yMoves[] = {1, 2, 2, 1, -1, -2, -2, -1};

        board[0][0] = 0;
        if(solveKnigntsUtil(0, 0, 1, board, xMoves, yMoves)){
            printSoln(board);
        }else{
            System.out.println("soln doesn't exist");
        }
    }
    public static void main (String args[]){
        solveKnignts();
    }
}