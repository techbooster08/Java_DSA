public class MergeSort {

    // Definition for singly-linked list.
    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public ListNode findMid(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow; // mid
    }

    public static ListNode head;
    public static ListNode tail;


    public void addLast(int data){
        ListNode newNode = new ListNode(data); 
        
        if(head == null){
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    public void print(ListNode head){
        ListNode temp = head;

        while(temp != null){
            System.out.print( temp.val + " -> ");
            temp = temp.next;
        }
    }

    public ListNode merge(ListNode leftHead, ListNode rightHead) {
        ListNode MergeLL = new ListNode(-1);
        ListNode tempList = MergeLL;

        while (leftHead != null && rightHead != null) {
            if (leftHead.val <= rightHead.val) {
                tempList.next = leftHead;
                leftHead = leftHead.next;
            } else {
                tempList.next = rightHead;
                rightHead = rightHead.next;
            }
            tempList = tempList.next;
        }

        while (leftHead != null) {
            tempList.next = leftHead;
            leftHead = leftHead.next;
            tempList = tempList.next;
        }

        while (rightHead != null) {
            tempList.next = rightHead;
            rightHead = rightHead.next;
            tempList = tempList.next;
        }

        return MergeLL.next;
    }

    public ListNode sortList(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        // 1. find mid
        ListNode mid = findMid(head);

        ListNode rightHead = mid.next;
        mid.next = null;

        ListNode newLeft = sortList(head); // sort left hallf
        ListNode newRight = sortList(rightHead); // sort right half

        return merge(newLeft, newRight);
    }

    

    public static void main(String[] args){
        MergeSort ll = new MergeSort();
        ll.addLast(5);
        ll.addLast(1);
        ll.addLast(4);
        ll.addLast(3);
        ll.addLast(2);

        head = ll.sortList(head);
        ll.print(head);
    }
}