class Solution {
    public int findShortestSubArray(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        HashMap<Integer, Integer> last = new HashMap<>();
        HashMap<Integer, Integer> first = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            int n = nums[i];

            freq.put(n, freq.getOrDefault(n, 0) + 1);

            last.put(n, i);

            first.putIfAbsent(n, i);
        }

        int degree = 0;
        int result = 0;

        for(int n: freq.keySet()){
            int count = freq.get(n);

            if(count > degree){
                degree = count;
                result = last.get(n) - first.get(n) + 1;
            }

            else if(degree == count){
                result = Math.min(
                    result,
                    last.get(n) - first.get(n) + 1
                );
            }
        }

        return result;
    }
}