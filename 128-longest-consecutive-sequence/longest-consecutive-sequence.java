class Solution {
    public int longestConsecutive(int[] nums) {
       HashSet<Integer> hash = new HashSet<>();
       int cnt = 0;

       for(int num: nums)hash.add(num);

       for(int num: hash){

         if(!hash.contains(num - 1)){
            int cur = num;
            int length = 1;
        
            while(hash.contains(cur + 1)){
                cur++;
                length++;
            }

            cnt = Math.max(cnt, length);
         }

       } 

       return cnt;
    }
}