import java.util.LinkedList;

public class InbuiltLinkedList{

    public static void main(String[] args){
        LinkedList<Integer> ll = new LinkedList<>();
        
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(4);

        ll.addFirst(6);

        System.out.println(ll);
    }
}
