class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> hash = new HashMap<>();

        for(String str: strs){

            char[] seq = str.toCharArray();

            Arrays.sort(seq);
            
            String key = Arrays.toString(seq);

            if(!hash.containsKey(key)){
                List<String> anagramGroup = new ArrayList<>();
                anagramGroup.add(str);
                hash.put(key, anagramGroup);
            }else{
                List<String> anagramGroup = hash.get(key);

                anagramGroup.add(str);
                hash.put(key, anagramGroup);
            }
        }

        List<List<String>> res = new ArrayList<>();

        for(List<String> s: hash.values()){
             res.add(s);
        }

        return res;
    }
}