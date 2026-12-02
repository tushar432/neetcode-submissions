class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        
        int[] res = new int[temperatures.length];
        Stack<int[]> stk = new Stack<>(); 

        for(int i = 0; i < temperatures.length; i++) {
            int t = temperatures[i],  index=-1;
            while(!stk.isEmpty() && stk.peek()[0] < t) {
                index = stk.peek()[1];
                stk.pop();
                res[index] = i - index;
            }
            stk.push(new int[]{t,i});
        }

        return res;
    }
}
