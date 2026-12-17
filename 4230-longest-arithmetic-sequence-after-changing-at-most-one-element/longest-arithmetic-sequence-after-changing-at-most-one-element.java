
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Initialize
        Arrays.fill(left, 2);
        Arrays.fill(right, 2);

        left[0] = 1;
        right[n - 1] = 1;

        // Step 2: Calculate arithmetic lengths ending at i
        for (int i = 2; i < n; i++) {

            int diff1 = nums[i] - nums[i - 1];
            int diff2 = nums[i - 1] - nums[i - 2];

            if (diff1 == diff2) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Step 3: Calculate arithmetic lengths starting at i
        for (int i = n - 3; i >= 0; i--) {

            int diff1 = nums[i + 1] - nums[i];
            int diff2 = nums[i + 2] - nums[i + 1];

            if (diff1 == diff2) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Step 4: Consider replacing first or last element
        int ans = Math.max(left[n - 2], right[1]) + 1;

        // Step 5: Try replacing every middle element
        for (int i = 1; i < n - 1; i++) {

            // Extend only left or only right
            int curr = Math.max(left[i - 1], right[i + 1]) + 1;

            int diff = nums[i + 1] - nums[i - 1];

            // Can both sides be connected?
            if (diff % 2 == 0) {

                int d = diff / 2;

                int a = 1;
                int b = 1;

                // Extend the left arithmetic sequence
                if (i > 1 &&
                    nums[i - 1] - nums[i - 2] == d) {

                    a = left[i - 1];
                }

                // Extend the right arithmetic sequence
                if (i + 2 < n &&
                    nums[i + 2] - nums[i + 1] == d) {

                    b = right[i + 1];
                }

                curr = Math.max(curr, a + b + 1);
            }

            ans = Math.max(ans, curr);
        }

        return ans;
    }
}
