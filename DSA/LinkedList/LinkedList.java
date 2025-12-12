public class LinkedList{
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data; // current node data
            this.next = null; //reference to next node
        }
    }
    public static Node head; // head of linkedList
    public static Node tail; // tail of linkedList
    public static int size = 0; // for tracking size of linked list

    //Methods in LikedList

    //adding Node in first position of list O(1)
    public static void addFirst(int data){ 
        //step 1: create a node 
        Node newNode = new Node(data);
        size++;

        //if linkedList is empty
        if(head == null){
            head = tail = newNode;
            return;
        }

        //step 2: newNode next = head
        newNode.next = head; //link
        
        //step 3: newNode = head;
        head = newNode; 
    }

    //adding node in last position of linked list O(1)
    public static void addLast(int data){
        
        //step 1: create a new node
        Node newNode = new Node(data);
        size++;

        //if linked list is empty
        if(head == null){
            head = tail = newNode;
            return;
        }

        //step 2:currentTail next = newNode 
        tail.next = newNode;

        //step 3: tail = newNode;
        tail = newNode;

    }

    //adding node in anywhere middle of the linke list O(n)
    public static void add(int index, int data){
        if(index == 0){
            addFirst(data);
            return;
        }

        //step 1 : create a new node
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0; //for tracking index
      
        while (i < index-1) {
            temp = temp.next;
            i++;
        }

        //now you are at previous
        newNode.next = temp.next;
        temp.next = newNode;
    }

    //remove firstNode/head from linked list
    public static int removeFirst(){
        if(size == 0){
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }

        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    // remove last/tail node from linkedList O(n-1)
    public static int removeLast(){
        if(size == 0){
            System.out.println("ll is empty!");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        // prev = i = size-2
        Node prev = head;
        for(int i = 0; i < size-2; i++){
            prev = prev.next;
        } 
        int val = prev.next.data; //tail.data
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }

    //print linked list
    public static void print(){
        // if head is null
        if(head == null){
            System.out.println("linked list is empty");
            return;
        }

        // -- create a temp node for traversal
        Node temp = head;
        while(temp != null) {
            System.out.print( temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList(); //creating linked list
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.addLast(4); 
        add(3, 9);
        print(); 
        System.out.println("Size of linked list is " + size);
        removeFirst();
        print();
        System.out.println("Size of linked list is " + size);
        removeLast();
        print();
        System.out.println("Size of linked list is " + size);
    }
}