class Solution {
    public int getMinDistance(int[] nums, int target, int start) {
        int s = Integer.MAX_VALUE, e = Integer.MAX_VALUE;

        // check right side
        for (int i = start; i < nums.length; i++) {
            if (nums[i] == target) {
                s = i - start;
                break;
            }
        }

        // check left side
        for (int i = start; i >= 0; i--) {
            if (nums[i] == target) {
                e = start - i;
                break;
            }
        }

        if (s == Integer.MAX_VALUE && e == Integer.MAX_VALUE) {
            return -1;
        }

        return (s < e) ? s : e;
    }
}
