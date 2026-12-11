class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        int idx = 0;
        for (int j = 0; j < m && idx < n; j++) {
            if (t.charAt(j) == s.charAt(idx)) {
                left[idx] = j;
                idx++;
            }
        }
        while (idx < n) {
            left[idx] = -1;
            idx++;
        }

        // Already a subsequence without any replacements
        if (left[n - 1] != -1) {
            return true;
        }

        int[] right = new int[n];
        int rIdx = n - 1;
        for (int j = m - 1; j >= 0 && rIdx >= 0; j--) {
            if (t.charAt(j) == s.charAt(rIdx)) {
                right[rIdx] = j;
                rIdx--;
            }
        }
        while (rIdx >= 0) {
            right[rIdx] = -1;
            rIdx--;
        }

        for (int k = 0; k < n; k++) {
            int l = (k == 0) ? -1 : left[k - 1];
            int r = (k == n - 1) ? m : right[k + 1];

            boolean leftOk = (k == 0) || (l != -1);
            boolean rightOk = (k == n - 1) || (r != -1);

            if (leftOk && rightOk && l + 1 < r) {
                return true;
            }
        }

        return false;
    }
}