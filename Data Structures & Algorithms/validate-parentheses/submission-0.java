class Solution {
    public boolean isValid(String s) {
        char[] sarr = s.toCharArray();

        Stack<Character> stk = new Stack<>();

        for (char c : sarr) {
            if (c == '(' || c == '{' || c == '[') {
                stk.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (stk.isEmpty()) {
                    return false;
                }
                if ((c == ')' && stk.peek() == '(') || (c == '}' && stk.peek() == '{')
                    || (c == ']' && stk.peek() == '[')) {
                    stk.pop();
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        return stk.isEmpty();
    }
}
