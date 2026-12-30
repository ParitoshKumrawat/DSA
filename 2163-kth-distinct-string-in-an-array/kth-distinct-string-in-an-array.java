
class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        // First pass: Count frequencies
        for (String str : arr) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        // Second pass: Find kth distinct string
        for (String str : arr) {

            if (map.get(str) == 1) {
                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        return "";
    }
}
