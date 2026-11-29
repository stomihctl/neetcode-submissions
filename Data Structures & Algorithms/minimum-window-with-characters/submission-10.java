class Solution {
    public String minWindow(String s, String t) {

        //Map<Character, Integer> map = new HashMap<>();
        int[] map = new int[58];
        for(int i = 0; i < t.length(); i++){
            //map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0) + 1);
            map[t.charAt(i) - 'A']++;
        }

        //int cnt = map.size();
        int cnt = 0;
        for(int i = 0; i < map.length; i++){
            if(map[i] > 0){
                cnt++;
            }
            else{
                map[i] = (s.length() + 1) * -1;
            }
        }

        int l = -1;
        int r = 0;

        int min = s.length() + 1;
        int minl = l;
        int minr = r;

        for(r = 0; r < s.length(); r++){
            if(l == -1 && map[s.charAt(r) - 'A'] < -1 * s.length()){
                continue;
            }
            else if(map[s.charAt(r) - 'A'] >= -1 * s.length()){
                if(l == -1){
                    l = r;
                }
                
                map[s.charAt(r) - 'A']--;
                if(map[s.charAt(r) - 'A'] == 0){
                    cnt--;
                }
            }

            while(cnt == 0 && l <= r){
                if(r - l + 1 < min){
                    min = r - l + 1;
                    minl = l;
                    minr = r;
                }
                if(map[s.charAt(l) - 'A'] >= -1 * s.length()){
                    map[s.charAt(l) - 'A']++;
                    if(map[s.charAt(l) - 'A'] == 1){
                        cnt++;
                    }
                }
                l++;
            }

        }

        return min > s.length() ? "" : s.substring(minl, minr + 1);

    }
}
