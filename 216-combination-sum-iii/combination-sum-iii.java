class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        generate(k, n, 1, current, result);

        return result;
    }

    private void generate(int k, int rem, int start, List<Integer> current, List<List<Integer>> result){
        if(current.size() == k){
            if(rem == 0){
                result.add(new ArrayList<>(current));
            }
            return;
        }

        if(rem <= 0){
            return;
        }

        for(int i = start; i <= 9; i++){
            if(i > rem){
                break;
            }
            current.add(i);
            generate(k, rem - i, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
}