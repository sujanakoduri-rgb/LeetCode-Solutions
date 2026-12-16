
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        int[] suf = new int[n];
        pre[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1])
                pre[i] = pre[i - 1] + 1;
            else
                pre[i] = 1;
        }
        suf[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1])
                suf[i] = suf[i + 1] + 1;
            else
                suf[i] = 1;
        }

        int max = 1;

        for (int i = 0; i < n; i++) {

            max = Math.max(max, pre[i]);
            max = Math.max(max, suf[i]);

            if (i > 0)
                max = Math.max(max, pre[i - 1] + 1);

            if (i < n - 1)
                max = Math.max(max, suf[i + 1] + 1);

            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                max = Math.max(max,
                    pre[i - 1] + 1 + suf[i + 1]);
            }
        }

        return Math.min(max, n);
    }
}
