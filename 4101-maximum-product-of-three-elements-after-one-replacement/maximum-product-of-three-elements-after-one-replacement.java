class Solution {
    public long maxProduct(int[] nums) {
        final long M = 100000L;
        int n = nums.length;

        // Indices of top 3 largest and bottom 3 smallest elements
        int[] maxIdx = {-1, -1, -1};
        int[] minIdx = {-1, -1, -1};

        for (int i = 0; i < n; i++) {
            int cur = i;
            for (int k = 0; k < 3; k++) {
                if (maxIdx[k] == -1 || nums[cur] > nums[maxIdx[k]]) {
                    int tmp = maxIdx[k];
                    maxIdx[k] = cur;
                    cur = tmp;
                }
            }

            cur = i;
            for (int k = 0; k < 3; k++) {
                if (minIdx[k] == -1 || nums[cur] < nums[minIdx[k]]) {
                    int tmp = minIdx[k];
                    minIdx[k] = cur;
                    cur = tmp;
                }
            }
        }

        long ans = Long.MIN_VALUE;

        // If n > 3, we can replace an unused element with 0 and pick 3 original elements
        if (n > 3) {
            long top3 = (long) nums[maxIdx[0]] * nums[maxIdx[1]] * nums[maxIdx[2]];
            long bot2Top1 = (long) nums[minIdx[0]] * nums[minIdx[1]] * nums[maxIdx[0]];
            ans = Math.max(top3, bot2Top1);
        }

        // Try replacing index `idx` with +M or -M and pairing with two other distinct elements
        for (int idx = 0; idx < n; idx++) {
            long[] topVals = new long[2];
            long[] botVals = new long[2];
            int tCnt = 0;
            int bCnt = 0;

            for (int k = 0; k < 3 && tCnt < 2; k++) {
                if (maxIdx[k] != idx) {
                    topVals[tCnt++] = nums[maxIdx[k]];
                }
            }
            for (int k = 0; k < 3 && bCnt < 2; k++) {
                if (minIdx[k] != idx) {
                    botVals[bCnt++] = nums[minIdx[k]];
                }
            }

            if (tCnt == 2 && bCnt == 2) {
                long bestPosPair = Math.max(topVals[0] * topVals[1], botVals[0] * botVals[1]);
                long bestNegPair = botVals[0] * topVals[0];

                ans = Math.max(ans, M * bestPosPair);
                ans = Math.max(ans, -M * bestNegPair);
            }
        }

        return ans;
    }
}