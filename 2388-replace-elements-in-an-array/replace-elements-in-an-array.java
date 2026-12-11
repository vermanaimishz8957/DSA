import java.util.Arrays;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        final int MAX_VAL = 1_000_000;
        int[] pos = new int[MAX_VAL + 1];
        Arrays.fill(pos, -1);

        for (int i = 0; i < nums.length; i++) {
            pos[nums[i]] = i;
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            int idx = pos[oldVal];

            nums[idx] = newVal;
            pos[oldVal] = -1;
            pos[newVal] = idx;
        }

        return nums;
    }
}