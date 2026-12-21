class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        int[] pge = new int[n];
        int[] nge = new int[n];
        int[] pse = new int[n];
        int[] nse = new int[n];

        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < n; i++){
            while(
                !stack.isEmpty() &&
                nums[stack.peek()] <= nums[i]
            ){
                stack.pop();
            }

            if(stack.isEmpty()){
                pge[i] = -1;
            }else{
                pge[i] = stack.peek();
            }

            stack.push(i);
        }

        stack.clear();

        for(int i = n - 1; i >= 0; i--){
            while(
                !stack.isEmpty() &&
                nums[stack.peek()] < nums[i]
            ){
                stack.pop();
            }

            if(stack.isEmpty()){
                nge[i] = n;
            }else{
                nge[i] = stack.peek();
            }

            stack.push(i);
        }

        stack.clear();

        for(int i = 0; i < n; i++){
            while(
                !stack.isEmpty() &&
                nums[stack.peek()] >= nums[i]
            ){
                stack.pop();
            }

            if(stack.isEmpty()){
                pse[i] = -1;
            }else{
                pse[i] = stack.peek();
            }

            stack.push(i);
        }

        stack.clear();

        for(int i = n - 1; i >= 0; i--){
            while(
                !stack.isEmpty() &&
                nums[stack.peek()] > nums[i]
            ){
                stack.pop();
            }

            if(stack.isEmpty()){
                nse[i] = n;
            }else{
                nse[i] = stack.peek();
            }

            stack.push(i);
        }

        long maxSum = 0;
        long minSum = 0;

        for(int i = 0; i < n; i++){
            maxSum += (long)nums[i] * (i - pge[i]) * (nge[i] - i);
            minSum += (long)nums[i] * (i - pse[i]) * (nse[i] - i);
        }

        return maxSum - minSum;

    }

    
}