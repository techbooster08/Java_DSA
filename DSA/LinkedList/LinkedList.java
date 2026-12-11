public class LinkedList {
    public static class Node {
        int data;
        Node next; // reference to next node

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head; // linked list head
    public static Node tail; // -- -- tail
    public static int size;

    // ----- ll methods -----

    // 1. add node in start
    public void addFirst(int data) { // time complexity - O(1)

        // Step 1 - create a new Node
        Node newNode = new Node(data);
        size++;
        // if linkedList is empty
        if (head == null) {
            head = tail = newNode;
            return;
        }

        // step 2 - reference new node to curr head ;
        newNode.next = head;

        // step 3 - make new node the head;
        head = newNode;
    }

    // 2. add node in end
    public void addLast(int data) { // time complexity - O(1)
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    // 3. print linked list
    public void print() { // time complexity - O(n)

        if (head == null) {
            System.out.println("Linked List is empty");
            return;
        }
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // 4. add node in middle at given index
    public void add(int idx, int data) { // time complexity - O(n)

        if (idx == 0) {
            addFirst(9);
            return;
        }

        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;

        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    // remove first node
    public int removeFirst() { // time complexity - O(1)

        if (size == 0) {
            System.out.print("ll is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    // remove last node
    public int removeLast() { // time complexity - O(n)

        if (size == 0) {
            System.out.println("ll is empty!");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        Node temp = head;
        for (int i = 0; i < size - 2; i++) {
            temp = temp.next;
        }
        int val = temp.next.data; // temp.data
        temp.next = null;
        tail = temp;
        size--;
        return val;
    }

    public int itrSearch(int key) { // O(n)
        Node temp = head;
        int i = 0;

        if (size == 0) {
            System.out.print("ll is empty");
            return -1;
        }

        while (temp != null) {
            if (temp.data == key) {
                return i;
            }
            temp = temp.next;
            i++;
        }

        return -1;
    }

    public int searchRecHelper(int key, int idx, Node temp) {
        if (size == 0) {
            return -1;
        } else if (idx == size) {
            return -1;
        }

        if (temp.data == key) {
            return idx;
        }
        return searchRecHelper(key, idx + 1, temp.next);
    }

    public int searchRec(int key) {
        return searchRecHelper(key, 0, head);
    }

    public void reverse() { // O(n)

        Node prev = null;
        Node curr = tail = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
    }

    public void removeNthFromEnd(int n) {

        int size = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            size++;
        }

        Node prev = head;

        for (int i = 1; i < size - n; i++) {
            prev = prev.next;
        }

        prev.next = prev.next.next;
    }

    // find mid (Slow - Fast approach)
    public Node findMid(Node head) { // helper
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next; // +2
            fast = fast.next.next; // +2
        }

        return slow;
    }

    public boolean checkPalindrome() {

        if (head == null || head.next == null) {
            return true;
        }

        // 1. find mid
        Node midNode = findMid(head);

        // 2. reverse list after mid
        Node prev = null;
        Node curr = midNode;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node right = prev;
        Node left = head;

        // 3. check left half & right half
        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }

        return true;
    }

    // return is cycle exist in linkedList on not
    public boolean checkCycle() { // floyd's cycle finding algorithm
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next; // +1
            fast = fast.next.next; // +2

            if (slow == fast) {
                return true; // cycle exist
            }

        }
        return false; // cycle dont exist
    }

    public void removeCycle() {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (fast == slow) {
                slow = head;
                break;
            }
        }

        if (fast == null || fast.next == null) {
            System.out.print("cycle doesnt exist!");
            return;
        }

        if (slow == fast) {
            // Edge case: Cycle starts at head (full circular list)
            while (fast.next != slow) {
                fast = fast.next;
            }
            fast.next = null;
        } else {
            // Standard case: Cycle starts after head
            Node prev = null;
            while (fast != slow) {
                slow = slow.next;
                prev = fast;
                fast = fast.next;
            }
            prev.next = null;
        }

    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = head;

        ll.removeCycle();
        ll.print();
    }
}