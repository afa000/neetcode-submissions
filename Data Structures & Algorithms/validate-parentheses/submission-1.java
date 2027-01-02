// Valid Parentheses | O(n) time, O(n) space
// Idea: the most recent opening bracket must be closed first, so use a stack.
class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c); // remember it until it's closed
            } else {
                // a closer with nothing open is invalid
                if (stack.isEmpty()) return false;

                // pop() removes the opener; it must match this closer
                char open = stack.pop();
                if ((c == ')' && open != '(')
                        || (c == ']' && open != '[')
                        || (c == '}' && open != '{')) {
                    return false;
                }
            }
        }
        // anything left over was never closed
        return stack.isEmpty();
    }
}
