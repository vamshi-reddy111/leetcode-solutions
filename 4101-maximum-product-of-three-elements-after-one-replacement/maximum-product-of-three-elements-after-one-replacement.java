class Solution {
    public long maxProduct(int[] nums) {
        long pos = 100_000L;
        long neg = -100_000L;

        long h1 = 0;
        long h2 = 0;

        for (int i = 0; i < nums.length; i++) {
            long val = nums[i];
            if (Math.abs(val) > Math.abs(h1)) {
                h2 = h1;
                h1 = val;
            } else if (Math.abs(val) > Math.abs(h2)) {
                h2 = val;
            }
        }

        if (h1 < 0 && h2 < 0) {
            return h1 * h2 * pos;
        } else if (h1 < 0 || h2 < 0) {
            return h1 * h2 * neg;
        } else {
            return h1 * h2 * pos;
        }
    }
}