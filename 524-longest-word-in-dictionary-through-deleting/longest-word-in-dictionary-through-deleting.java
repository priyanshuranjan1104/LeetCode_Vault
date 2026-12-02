class Solution {
    public String findLongestWord(final String s, final List<String> dictionary) {
        final int n = s.length();
        final char[] sArr = s.toCharArray();

        String longest = "";

        for(final String word : dictionary) {
            if(word.length() == longest.length() && longest.compareTo(word) < 0 || word.length() < longest.length())
                continue;

            final int m = word.length();

            final char[] wordArr = word.toCharArray();

            int i = 0, j = 0;
            
            while(i < n && j < m && m - j <= n - i) {
                if(sArr[i] == wordArr[j])
                    j++;
                
                i++;
            }

            if(j == m)
                longest = word;
        }

        return longest;
    }
}