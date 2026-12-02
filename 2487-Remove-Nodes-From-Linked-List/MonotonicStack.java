import java.util.Stack;

// LeetCode 2487 - Monotonic Stack
// Time: O(n), auxiliary space: O(n)
class Solution {
    public ListNode removeNodes(ListNode head) {
        ListNode cur = head;
        Stack<ListNode> stack = new Stack<>();
        while (cur != null) {
            while (!stack.isEmpty() && stack.peek().val < cur.val) {
                stack.pop();
            }
            stack.push(cur);
            cur = cur.next;
        }
        ListNode temp = null;
        while (!stack.isEmpty()) {
            ListNode node = stack.pop();
            node.next = temp;
            temp = node;
        }
        return temp;
    }
}
