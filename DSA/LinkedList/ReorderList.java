
//   Definition for singly-linked list.

public class ReorderList {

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

        return slow;
    }

    // time - O(N) && Space O(1);
    public void reorderList(ListNode head) {

        // 1. find mid
        ListNode mid = findMid(head);

        // 2. reverse the second half of linkedList;
        ListNode rightHead = mid.next;
        mid.next = null;

        ListNode prev = null;
        ListNode curr = rightHead;
        ListNode next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // 3. merge both left half & right half
        rightHead = prev;
        ListNode leftHead = head;

        ListNode nextLeft, nextRight;

        while (leftHead != null && rightHead != null) {

            nextLeft = leftHead.next;
            leftHead.next = rightHead;

            nextRight = rightHead.next;
            rightHead.next = nextLeft;

            rightHead = nextRight;
            leftHead = nextLeft;
        }
    }
}