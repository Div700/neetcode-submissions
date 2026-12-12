class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < tokens.length; i++) {
            String currentToken = tokens[i];
            if (isOperator(currentToken)) {
                int operand1 = stack.pop();
                int operand2 = stack.pop();
                int result = performOperation(operand1, operand2, currentToken);
                stack.push(result);
            } else {
                int operand = Integer.parseInt(currentToken);
                stack.push(operand);
            }
        }
        return stack.pop();
    }

    boolean isOperator(String token) {
        System.out.println(token);
        if (token.equals("+") || token.equals("*") || token.equals("/") || token.equals("-"))
            return true;
        return false;
    }

    int performOperation(int op1, int op2, String operator) {
        if (operator.equals("+")) {
            return op1 + op2;
        } else if (operator.equals("-")) {
            return op2 - op1;
        } else if (operator.equals("*")) {
            return op1 * op2;
        } else {
            return op2 / op1;
        }
    }
}
