class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> hm = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            hm.put(nums[i], i);
        }

        System.out.println(hm);

        for(int j = 0; j < operations.length; j++){
            int oldValue = operations[j][0];
            int newValue = operations[j][1];

            int index = hm.get(oldValue);

            nums[index] = newValue;

            hm.remove(oldValue);
            hm.put(newValue, index);
        }

        return nums;
    }
}