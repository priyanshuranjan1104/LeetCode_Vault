class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> allowed = new HashMap<>();

        for (char[] mapping : mappings) {
            allowed.computeIfAbsent(mapping[0], k -> new HashSet<>())
                   .add(mapping[1]);
        }

        int n = s.length();
        int m = sub.length();

        for (int start = 0; start <= n - m; start++) {
            boolean valid = true;

            for (int j = 0; j < m; j++) {
                char c = sub.charAt(j);
                char actual = s.charAt(start + j);

                if (actual != c &&
                    (!allowed.containsKey(c) ||
                     !allowed.get(c).contains(actual))) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                return true;
            }
        }

        return false;
    }
}