class Solution {
    public String reverseWords(String s) {
        char[] chars = s.toCharArray();
        int n = chars.length;
        int i = 0;

        for (int j = 0; j <= n; j++) {
            if (j == n || chars[j] == ' ') {
                int l = i , r = j - 1;
                while(l < r) {
                    char t = chars[l];
                    chars[l] = chars[r];
                    chars[r] = t;

                    l++;
                    r--;
                }
                i = j + 1;
            }
        }
        return new String(chars);
    }
}