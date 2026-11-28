class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] mapTemplate = new int[26];

        for(int i = 0; i < s1.length(); i++){
            mapTemplate[s1.charAt(i) - 'a']++;
        }

        int l = 0;
        int r = 0;
        int[] map = new int[26];
        System.arraycopy(mapTemplate, 0, map, 0, 26);

        while(r < s2.length()){
            map[s2.charAt(r) - 'a']--;
            while(map[s2.charAt(r) - 'a'] < 0){
                map[s2.charAt(l) - 'a']++;
                l++;
                //System.arraycopy(mapTemplate, 0, map, 0, 26);
            }
            if(r - l + 1 == s1.length()){
                return true;
            }
            r++;
        }
        return false;
    }
}
