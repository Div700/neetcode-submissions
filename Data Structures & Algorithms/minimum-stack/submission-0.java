class MinStack {
    Stack<Integer> stack;
    Stack<Integer> minStack;
    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int val) {
        stack.push(val);
        if (minStack.empty()) {
            minStack.push(val);
        } else {
            int top = minStack.peek();
            if (val <= top) {
                minStack.push(val);
            }
        }
    }

    public void pop() {
        int ele = stack.pop();
        int top = minStack.peek();
        if (top == ele) {
            minStack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}
