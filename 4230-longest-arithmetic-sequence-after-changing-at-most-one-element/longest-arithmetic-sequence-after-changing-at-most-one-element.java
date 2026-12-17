class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        if (n <= 2)
            return n;

        int res = 2, l = 0;
        long d = (long)nums[1] - nums[0];
        int r = 2;

        while (r < n) {
            long d2 = (long)nums[r] - nums[r - 1];

            if (d2 == d) {
                r++;
                continue;
            }

            if (r + 1 < n &&
                (long)nums[r + 1] - nums[r - 1] == 2 * d) {
                int i = r + 2;

                while (i < n &&
                       (long)nums[i] - nums[i - 1] == d) {
                    i++;
                }

                res = Math.max(res, i - l);

                if (i > r + 2) {
                    l = r + 1;
                    r = i;
                    continue;
                }
            }
            else if (l > 1 &&
                     (long)nums[l] - nums[l - 2] == 2 * d) {
                res = Math.max(res, r - l + 2);
            }
            else {
                res = Math.max(res, r - l + 1);
            }

            d = d2;
            l = r - 1;
            r++;
        }

        if (l > 1 && (long)nums[l] - nums[l - 2] == 2 * d)
            res = Math.max(res, n - l + 2);
        else
            res = Math.max(res, n - l + (l > 0 ? 1 : 0));

        return res;
    }
}