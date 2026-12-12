class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        if (temperatures.length == 1) {
            return new int[0];
        }
        int result[] = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < temperatures.length; i++) {
            if (stack.empty()) {
                stack.push(i);
                continue;
            }
            while ((!stack.empty()) && (temperatures[i] > temperatures[stack.peek()])) {
                int index = stack.pop();
                int days = i - index;
                result[index] = days;
            }
            stack.push(i);
        }
        result[temperatures.length - 1] = 0;
        return result;
    }
}
