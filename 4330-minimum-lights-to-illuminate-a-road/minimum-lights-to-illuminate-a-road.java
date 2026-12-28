class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark coverage from existing working bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left] += 1;
                diff[right + 1] -= 1;
            }
        }

        // 2. Greedily add radius-1 bulbs for uncovered positions
        int added = 0;
        int curCover = 0;
        int i = 0;

        while (i < n) {
            curCover += diff[i];
            if (curCover > 0) {
                i++;
            } else {
                added++;
                // Place bulb at min(n - 1, i + 1) -> illuminates up to i + 2
                int right = Math.min(n - 1, i + 2);
                int nextI = i + 1;
                while (nextI <= right) {
                    curCover += diff[nextI];
                    nextI++;
                }
                i = nextI;
            }
        }

        return added;
    }
}
