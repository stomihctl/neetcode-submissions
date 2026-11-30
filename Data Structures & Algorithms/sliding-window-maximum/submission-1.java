class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        List<Integer> res = new ArrayList<>();
        Deque<Integer> queue = new ArrayDeque<>();

        int l = 0;
        int r = 0;

        for(r = 0; r < nums.length; r++){

            while(!queue.isEmpty() && nums[r] > queue.peekLast()){
                queue.pollLast();
            }
            queue.offerLast(nums[r]);

            if(r - l + 1 == k){
                res.add(queue.peekFirst());
                
                if(nums[l] == queue.peekFirst()){
                    queue.pollFirst();
                }
                l++;
            }
        }

        int[] rr = new int[res.size()];
        for(int i = 0; i < rr.length; i++){
            rr[i] = res.get(i);
        }
        return rr;
    }
}
