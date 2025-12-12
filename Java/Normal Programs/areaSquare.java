import java.util.*;

public class areaSquare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the side of the square: ");
        int square = input.nextInt();
        int area = square * square;
        System.out.println("The area of the square is: " + area);
    }
}