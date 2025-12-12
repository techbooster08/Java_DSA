public class swapping{

    public static void main(String args[]){
        int a = 10;
        int b = 20;
        System.out.println("before Swapping \n a = " + a +"\nb = " + b);
         a = a ^ b;
         b = a ^ b;
         a = a ^ b;
         System.out.println("After Swapping \na = " + a +"\nb = " + b);
        //  output : 
        //  before Swapping 
        //  a = 10
        //  b = 20
        //  After Swapping
        //  a = 20
        //  b = 10
    }
}