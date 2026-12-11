class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        int[] prefix = new int[m + 1];
        Arrays.fill(prefix, -1);

        // Step 1: Match prefix from left to right
        int j = 0;

        for (int i = 0; i < n && j < m; i++) {
            if (t.charAt(i) == s.charAt(j)) {
                j++;
                prefix[j] = i;
            }
        }

        // Step 2: Match suffix from right to left
        int[] suffix = new int[m + 1];
        Arrays.fill(suffix, -1);
        suffix[m] = n;

        j = m - 1;

        for (int i = n - 1; i >= 0 && j >= 0; i--) {
            if (t.charAt(i) == s.charAt(j)) {
                suffix[j] = i;
                j--;
            }
        }

        // Step 3: Try replacing each character of s
        for (int i = 0; i < m; i++) {

            boolean validPrefix = (i == 0 || prefix[i] != -1);
            boolean validSuffix = (i == m - 1 || suffix[i + 1] != -1);

            if (validPrefix && validSuffix &&
                prefix[i] + 1 < suffix[i + 1]) {
                return true;
            }
        }

        return false;
    }
}