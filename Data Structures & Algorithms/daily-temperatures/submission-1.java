class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<>();
        int[] res = new int[temperatures.length];
        Arrays.fill(res,0);
        for(int i=temperatures.length-1;i>=0;i--){
            if(stack.isEmpty()){
                stack.push(i);
                continue;
            }
            if(temperatures[stack.peek()]>temperatures[i]){
                res[i] = stack.peek() - i;
                stack.push(i);
            } else{
                while(!stack.isEmpty() && temperatures[stack.peek()]<=temperatures[i]){
                    stack.pop();
                }
                if(stack.isEmpty()){
                    stack.push(i);
                } else {
                    res[i] = stack.peek() - i;
                    stack.push(i); 
                }
            }
        }
        return res;
    }
}
