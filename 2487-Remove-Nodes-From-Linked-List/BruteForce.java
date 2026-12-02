// LeetCode 2487 - Brute Force
// Time: O(n^2), auxiliary space: O(1)
class Solution {
    public ListNode removeNodes(ListNode head) {
        ListNode dum = new ListNode(0);
        dum.next = head;
        ListNode cur = head;
        ListNode prev = dum;
        while (cur != null) {
            ListNode temp = cur.next;
            boolean found = false;
            while (temp != null) {
                if (temp.val > cur.val) {
                    found = true;
                    break;
                }
                temp = temp.next;
            }
            if (found) {
                prev.next = cur.next;
            } else {
                prev = cur;
            }
            cur = cur.next;
        }
        return dum.next;
    }
}
