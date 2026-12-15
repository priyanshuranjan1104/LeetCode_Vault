class Solution {
    public int findIntegers(int n) {
        int[] dp = new int[32];
        dp[0] = 1;
        dp[1] = 2;

        for(int i=2; i<32; i++)
        {
            dp[i] = dp[i-1] + dp[i-2];
        }

        int ans = 0;
        int _prev_is_one = 0;
        int _cur_is_one = 0;

        for(int i=31; i>=0; i--)
        {
            _prev_is_one = _cur_is_one;
            if(((n >> i) & 1) == 1)
            {
                ans += dp[i];
                if(_prev_is_one == 1)
                {
                    return ans;
                }
                _cur_is_one = 1;
            }
            else
            {
                _cur_is_one = 0;
            }
        }

        return ans + 1;
    }
}