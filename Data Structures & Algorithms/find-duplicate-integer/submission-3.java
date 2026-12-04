class Solution {
    public int findDuplicate(int[] nums) {
        /*for(int i = 0; i < nums.length - 1; i++){
            for(int j = i + 1; j < nums.length; j++){
                if(nums[i] == nums[j]){
                    return nums[i];
                }
            }
        }
        return -1;*/
        int slow = nums[0];
        int fast = nums[nums[0]];
        int slow2 = 0;
        while(fast != slow){
            slow = nums[slow];
            fast = nums[nums[fast]];
        }
        while(slow != slow2){
            slow = nums[slow];
            slow2 = nums[slow2];
        }
        return slow;
    }
}
