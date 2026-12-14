class Solution {
    public int carFleet(int target, int[] position, int[] speed) 
    {
        int answer = 0;
        Map<Integer,Integer> speedMap = new HashMap<>();
         for(int i=0;i<position.length;i++) {
            speedMap.put(position[i],speed[i]);
         }
         Arrays.sort(position);
         Stack<Double> stack = new Stack<>();
         for(int j=position.length - 1;j>=0;j--) {
            int currentSpeed = speedMap.get(position[j]);
            double timeToReachDestination = ((double)(target-position[j])/currentSpeed);
            if(stack.empty()) {
                answer++;
                stack.push(timeToReachDestination);
            }
            else {
                double top = stack.peek();
                if(top<timeToReachDestination) {
                stack.push(timeToReachDestination);
                answer++;
                }
            }
         }
         return answer;
    }
}
