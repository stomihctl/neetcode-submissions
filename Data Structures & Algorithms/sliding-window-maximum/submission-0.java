class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        List<Integer> res = new ArrayList<>();

        Queue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());

        int l = 0;
        int r = 0;

        for(r = 0; r < nums.length; r++){
            heap.offer(nums[r]);
            if(r - l + 1 == k){
                res.add(heap.peek());
                heap.remove(nums[l]);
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
