class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;
        int n = nums.length;

        for(int num: nums){
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int result = 0;

        for(int i = 0; i < n; i++){
            leftSum += nums[i];
            long leftavg = leftSum / (i + 1);

            long rightAvg = 0;

            if(i != n - 1){
               long rightSum = totalSum - leftSum;
               rightAvg = rightSum / (n - i - 1);
            }

            long diff = Math.abs(
                leftavg - rightAvg
            );

            if(diff < minDiff){
                minDiff = diff;
                result = i;
            }
        }

        return result;
    }
}