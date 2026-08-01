// Day 147 : Rotate List

class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0)
            return head;
        ListNode curr = head;
        int len = 1;
        while (curr.next != null) {
            curr = curr.next;
            len++;
        }
        curr.next = head;
        for (int i = 1; i <= len - k % len; i++) {
            head = head.next;
            curr = curr.next;
        }
        curr.next = null;
        return head;
    }
}
