import java.util.*;

public class areaCircle {
    public static void main(String args[]){
        float PI = 3.14f, r;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter radius of circle");
        r = input.nextFloat();
        float area = PI * (r * r) ;
        System.out.print("Area of circle is ");
        System.out.print(area);
    }
}