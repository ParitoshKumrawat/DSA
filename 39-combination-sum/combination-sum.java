class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();

        generate(candidates, 0, target, cur, res);

        return res;
    }

    private void generate(
        int[] cand,
        int idx,
        int rem,
        List<Integer> cur,
        List<List<Integer>> res
    ){
        if(rem == 0){
            res.add(new ArrayList<>(cur));
            return;
        }

        if(rem < 0 || idx == cand.length){
            return;
        }

        cur.add(cand[idx]);
        generate(cand, idx, rem - cand[idx], cur, res);

        cur.remove(cur.size() - 1);
        generate(cand, idx + 1, rem, cur, res);
    }
}