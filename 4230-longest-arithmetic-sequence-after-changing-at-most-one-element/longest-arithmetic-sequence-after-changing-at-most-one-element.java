class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // leftLen[i]: length of arithmetic subarray ending at i with difference nums[i] - nums[i - 1]
        int[] leftLen = new int[n];
        leftLen[0] = 1;
        leftLen[1] = 2;
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                leftLen[i] = leftLen[i - 1] + 1;
            } else {
                leftLen[i] = 2;
            }
        }

        // rightLen[i]: length of arithmetic subarray starting at i with difference nums[i + 1] - nums[i]
        int[] rightLen = new int[n];
        rightLen[n - 1] = 1;
        rightLen[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                rightLen[i] = rightLen[i + 1] + 1;
            } else {
                rightLen[i] = 2;
            }
        }

        int ans = 2;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, leftLen[i]);
            ans = Math.max(ans, rightLen[i]);
        }

        // Extend an existing arithmetic run by replacing one adjacent element
        for (int i = 0; i < n - 1; i++) {
            ans = Math.max(ans, leftLen[i] + 1);
        }
        for (int i = 1; i < n; i++) {
            ans = Math.max(ans, rightLen[i] + 1);
        }

        // Bridge across index idx by replacing nums[idx] with (nums[idx - 1] + nums[idx + 1]) / 2
        for (int idx = 1; idx < n - 1; idx++) {
            long diffSpan = (long) nums[idx + 1] - nums[idx - 1];
            if (diffSpan % 2 == 0) {
                long d = diffSpan / 2;

                int leftCount = 1;
                if (idx >= 2 && (long) nums[idx - 1] - nums[idx - 2] == d) {
                    leftCount = leftLen[idx - 1];
                }

                int rightCount = 1;
                if (idx + 2 < n && (long) nums[idx + 2] - nums[idx + 1] == d) {
                    rightCount = rightLen[idx + 1];
                }

                ans = Math.max(ans, leftCount + 1 + rightCount);
            }
        }

        return ans;
    }
}
