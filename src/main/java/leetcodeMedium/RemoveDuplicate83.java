package leetcodeMedium;

public class RemoveDuplicate83 {
    void main() {

    }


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

    static class Solution {
        public ListNode deleteDuplicates(ListNode head) {
            if (head == null || head.next == null)
                return head;
            int currentVal = head.val;
            int nextVal = head.next.val;
            if (currentVal == nextVal) {
                head.next = deleteDuplicates(head.next.next);
            } else
                head.next = deleteDuplicates(head.next);
            return null;
        }
    }
}
