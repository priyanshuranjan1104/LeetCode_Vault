class Solution {
    public void fillMap(String s,int n,HashMap<Character,List<Integer>> map) {
        for(int i=0; i<n; i++)  {
            char ch = s.charAt(i);
            if(!map.containsKey(ch)) {
                map.put(ch,new ArrayList<>());
            }
            map.get(ch).add(i);
        }
    }
    public long findPermutationDifference(String s, String t) {
        HashMap<Character,List<Integer>> map1 = new HashMap<>();
        HashMap<Character,List<Integer>> map2 = new HashMap<>();
        fillMap(s,s.length(),map1);
        fillMap(t,t.length(),map2);
        long ans = 0;
        for(char ch: map1.keySet()) {
            List<Integer> l1 = map1.get(ch);
            List<Integer> l2 = map2.get(ch);
            for(int i=0; i<l1.size(); i++) {
                ans+=Math.abs(l1.get(i)-l2.get(i));
            }
        }
        return ans;
    }
}