import java.util.*;
public class bill {
    public static void main(String args[]){
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter price of Pencil, Pen , Eraser : ");
         float pencil = sc.nextFloat();
         float pen = sc.nextFloat();
         float eraser = sc.nextFloat();
         float total = pencil+eraser+pen;
         float gst = (total/100) * 18 ;
         float total_bill = total + gst ;
         System.out.println("Total Bill : "+total_bill);
    }
}