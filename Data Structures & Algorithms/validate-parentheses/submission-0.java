class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            }
            else {
                if (stack.peek() == null) {
                    return false;
                }
                if (c == ')') {
                    if (stack.peek() != '(') {
                        return false;
                    }
                    else {
                        stack.pop();
                    }
                }
                else if (c == ']') {
                    if (stack.peek() != '[') {
                        return false;
                    }
                    else {
                        stack.pop();
                    }
                }
                else {
                    if (stack.peek() != '{') {
                        return false;
                    }
                    else {
                        stack.pop();
                    }
                }
            }
        }
        return (stack.peek() == null);
            
    }
}
