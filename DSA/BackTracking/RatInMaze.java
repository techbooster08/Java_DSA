public class RatInMaze{

    // You are given a starting position for a rat which is stuck in a maze at an initial point(0,0)(the maze can be thought of as a 2-dimensionalplane).The maze would be given in the form of a square matrix of order N*N where the cell swith value 0 represent the maze’s blocked locations while value 1 is the open/available path that the rat can take to reach its destination.The rat's destination is at (N - 1, N - 1).Your task is to find all the possible paths that the rat can take to reach from source to destination in the maze.The possible directions that it can take to move in the maze are 'U'(up)i.e.(x,y-1),'D'(down)i.e. (x, y + 1) , 'L' (left) i.e. (x - 1, y), 'R' (right) i.e. (x + 1, y).(This problem is similar to Grid ways.)

    public static void printSoln(int maze[][]){
        for(int i = 0; i < maze.length; i++){
            for(int j = 0; j < maze.length; j++){
                System.out.print(maze[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean isSafe(int maze[][], int x, int y){
        //if (x,y outside maze) return false
        return (x >= 0 && x < maze.length && y >= 0 && y < maze.length && maze[x][y] == 1);
    }

    public static boolean solveMazeUtil(int maze[][], int x, int y, int soln[][]){
        //base case
        if(x == maze.length-1 && y == maze.length-1 && maze[x][y] == 1){
            soln[x][y] = 1;
            return true;
        }        

        //kaam
        //check if maze[x][y] is valid
        if(isSafe(maze,x,y) == true){
            if (soln[x][y] == 1)
               return false;
            
            soln[x][y] = 1;

            if(solveMazeUtil(maze, x+1, y, soln))
               return true;
            
            if(solveMazeUtil(maze, x, y+1, soln))
               return true;
            
            soln[x][y] = 0;
            return false;
        }
        return false;
    }

    public static boolean solveMaze(int maze[][]){
        int N = maze.length;
        // soln maze
        int soln[][] = new int[N][N];

        //check if soln doesn't exist
        if(solveMazeUtil(maze,0,0,soln) == false){
            System.out.println("sol'n doesn't exist!");
            return false;
        }
        printSoln(soln);
        return true;
    }

    // my approach for printing path
        public static void solveMaze(int maze[][], int x, int y, String path){
        
        if(x == maze.length-1 && y == maze.length-1){
            System.out.println(path);
            return;
        }

        //check curr cell is safe or not to visit
        if(x < 0 || y < 0 || x >= maze.length || y >= maze.length || maze[x][y] == 0 || maze[x][y] == -1){
            return;
        }

        maze[x][y] = -1; //mark visited


        // Move Right
        solveMaze(maze,x,y+1,path+"R");
        // Move Down
        solveMaze(maze,x+1,y,path+"D");
        //Move up
        solveMaze(maze,x-1,y,path+'U');
        //Move Left
        solveMaze(maze,x,y-1,path+'L');
        

        maze[x][y] = 1; // mark unvisited
        return;
    }

    public static void main(String args[]){
        int maze[][] = {
            {1, 0, 1, 1},
            {1, 1, 1, 1},
            {0, 0, 0, 1},
            {1, 1, 0, 1}
        };
        
        solveMaze(maze, 0, 0, "");
    }
}



// geek for geek soln approach
class Solution {
	
	public void findpath(int [][] maze, int stRow, int stCol, String finalPath, ArrayList<String> list) {
		int n = maze.length;
		
		if (stRow >= n || stCol >= n || stRow < 0 || stCol < 0 || maze[stRow][stCol] != 1) {
			return;
		}
		
		if (stRow == n - 1 && stCol == n - 1) {
			list.add(finalPath);
			return;
		}
		
		 maze[stRow][stCol] = 0;
		
		findpath(maze, stRow + 1, stCol, finalPath + "D", list); // Down
		findpath(maze, stRow, stCol - 1, finalPath + "L", list); // Left
		findpath(maze, stRow, stCol + 1, finalPath + "R", list); // Right
		findpath(maze, stRow - 1, stCol, finalPath + "U", list); // Up
		
		maze[stRow][stCol] = 1;
		
	}
	
	public ArrayList<String> ratInMaze(int[][] maze) {
		
		// code here
		ArrayList<String> list = new ArrayList<>();
		if (maze == null || maze.length == 0 || maze[0].length == 0) {
			return list;
		}
		findpath(maze, 0, 0, "", list);
		return list;
	}
}
