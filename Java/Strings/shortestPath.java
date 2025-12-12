import java.util.*;
public class shortestPath{
    public static float shortestPath(String directions){
        int x=0,y=0;
        for(int i = 0; i < directions.length(); i++){
            switch(directions.charAt(i)){
                case 'E' :
                    x++;
                    break;
                case 'W' :
                    x--;
                    break;
                case 'N' :
                    y++;
                    break;
                case 'S' :
                    y--;
                    break;
            }
        }
        // displacement = sqrt[(x2-x1)^2  +  (y2-y1)^2]
                        // sqrt[(x2-0)^2  +  (y2-0)^2]  because starting position is always  zero
                        //sqrt[(x2)^2  +  (y2)^2]
        int X2 = x*x;
        int Y2 = y*y;
        return (float)Math.sqrt(X2 + Y2);
    }

    public static void main(String args[]){
        String directions = "WNEENESENNN";
        System.out.print(shortestPath(directions));
    }
}