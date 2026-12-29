class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        generate(candidates, 0, target, current, result);

        return result;
    }

    private void generate(int[] candidates, int start, int rem, List<Integer> current, List<List<Integer>> result){
        if(rem == 0){
            result.add(new ArrayList<>(current));
            return;
        }

        if(start == candidates.length){
            return;
        }

        for(int i = start; i < candidates.length; i++){
            if(i > start && candidates[i] == candidates[i - 1]){
                continue;
            }

            if(candidates[i] > rem){
                break;
            }

            current.add(candidates[i]);

            generate(candidates, i + 1, rem - candidates[i], current, result);

            current.remove(current.size() - 1);

        }
    }
}