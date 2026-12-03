import java.util.Stack;

class Solution {
    class Pair {
        int count;
        char ch;

        Pair(char c, int n) {
            this.ch = c;
            this.count = n;
        }
    }

    public String removeDuplicates(String s, int k) {
        Stack<Pair> stack = new Stack<>();
        for (char cur : s.toCharArray()) {
            if (!stack.isEmpty() && cur == stack.peek().ch) {
                stack.peek().count++;
                if (stack.peek().count == k) {
                    stack.pop();
                }
            } else {
                stack.push(new Pair(cur, 1));
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            Pair p = stack.pop();
            for (int i = 0; i < p.count; i++) {
                sb.append(p.ch);
            }
        }
        return sb.reverse().toString();
    }
}
