class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0){
            return 0;
        }
        int l = 0;
        int r = 1;

        /*int[] map = new int[26];

        map[s.charAt(l) - 'a'] = l;*/
        HashMap<Character, Integer> map = new HashMap<>();
        map.put(s.charAt(l), l);
        int len = 1;

        for(r = 1; r < s.length(); r++){
            if(map.getOrDefault(s.charAt(r), -1) >= l){
                len = Math.max(len, r - l);
                l = map.get(s.charAt(r)) + 1;
                //map[s.charAt(r) - 'a'] = r;
                //map.put(s.charAt(r));
            }
                //map[s.charAt(r) - 'a'] = r;
            map.put(s.charAt(r), r);
        }
        len = Math.max(len, r - l);
        return len;
    }
}
