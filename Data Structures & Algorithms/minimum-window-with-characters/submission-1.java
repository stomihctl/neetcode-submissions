class Solution {
    public String minWindow(String s, String t) {

        Map<Character, Integer> map = new HashMap<>();
        for(int i = 0; i < t.length(); i++){
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0) + 1);
        }

        int cnt = 0;
        for(Map.Entry<Character, Integer> e : map.entrySet()){
            if(e.getValue() > 0){
                cnt++;
            }
        }

        //System.out.println(cnt);

        int l = 0;
        int r = 0;

        int min = s.length() + 1;
        int minl = l;
        int minr = r;

        for(r = 0; r < s.length(); r++){
            if(l == r && map.get(s.charAt(r)) == null){
                continue;
            }
            else if(l == r && map.get(s.charAt(r)) != null){
                l = r;
                map.put(s.charAt(r), map.get(s.charAt(r)) - 1);
                if(map.get(s.charAt(r)) == 0){
                    cnt--;
                }
            }
            else if(map.get(s.charAt(r)) != null){
                map.put(s.charAt(r), map.get(s.charAt(r)) - 1);
                if(map.get(s.charAt(r)) == 0){
                    cnt--;
                }
            }

            while(cnt == 0 && l <= r){
                System.out.println("fgd");
                //min = Math.min(min, r - l + 1);
                if(r - l + 1 < min){
                    min = r - l + 1;
                    minl = l;
                    minr = r;
                }
                if(map.get(s.charAt(l)) != null){
                    map.put(s.charAt(l), map.get(s.charAt(l)) + 1);
                    if(map.get(s.charAt(l)) == 1){
                        cnt++;
                    }
                }
                l++;
            }

        }

        return min > s.length() ? "" : s.substring(minl, minr + 1);

    }
}
