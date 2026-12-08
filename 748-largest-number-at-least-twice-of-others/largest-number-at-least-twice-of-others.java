class Solution {
    public int dominantIndex(int[] nums) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            hm.put(nums[i], i);
        }

        Arrays.sort(nums);

        int big = nums.length - 1;

        for(int i = 0; i < nums.length - 1; i++){
            if(nums[i] * 2 > nums[big])return -1;
        }

        return hm.get(nums[big]);
    }
}