class Solution {
    public int characterReplacement(String s, int k) {
        if(s.length() < 2){
            return s.length();
        }
        int front = 0;
        int rear = 0;
        int map[] = new int[26];
        int max = 0;
        int longest = 0;

        while(front < s.length()){
            map[s.charAt(front) - 'A']++;
            longest = Math.max(map[s.charAt(front) - 'A'], longest);
            if(front - rear + 1 - longest <= k){
                max = Math.max(front - rear + 1, max);
            }
            else{
                while(front - rear + 1 - longest > k){
                    map[s.charAt(rear) - 'A']--;
                    rear++;
                    /*longest = 0;
                    for(int i = 0; i < map.length; i++){
                        if(map[i] > longest){
                            longest = map[i];
                        }
                    }*/
                }
            }
            front++;
        }
        return max;
    }
}
