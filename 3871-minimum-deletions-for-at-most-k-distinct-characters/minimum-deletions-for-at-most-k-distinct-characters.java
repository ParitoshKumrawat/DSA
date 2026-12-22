class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for(char ch: s.toCharArray()){
            freq[ch - 'a']++;
        }

        ArrayList<Integer> frequencies = new ArrayList<>();
        int distinctElements = 0;

        for(int f: freq){
            if(f > 0){
                frequencies.add(f);
                distinctElements++;
            }
        }

        if(distinctElements <= k){
            return 0;
        }

        Collections.sort(frequencies);

        int delete = 0;
        int remove = distinctElements - k;

        for(int i = 0; i < remove; i++){
            delete += frequencies.get(i);
        }

        return delete;
    }
}