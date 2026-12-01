class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stk = new Stack<>();
        int i = 0, a, b;
        for (String s : tokens) {
            if (s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")) {
                b = stk.peek();
                stk.pop();
                a = stk.peek();
                stk.pop();

                stk.push(applyOperator(s, a, b));
                continue;
            }

            i = Integer.parseInt(s);

            if (i > -201 && i < 201) {
                stk.push(i);
            }
        }

        return stk.peek();
    }

    public static int applyOperator(String op, int a, int b) {
        return switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a* b;
            case "/" -> {
                if (b == 0)
                    throw new ArithmeticException("Division by zero");
                yield a / b;
            }
            default -> throw new IllegalArgumentException("Unknown operator: " + op);
        };
    }
}
