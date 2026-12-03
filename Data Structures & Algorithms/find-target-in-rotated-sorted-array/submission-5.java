class Solution {
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        while(l <= r){
            int m = (l + r) / 2;
            System.out.println(m);
            if(nums[m] == target){
                return m;
            }
            else if(nums[l] <= nums[m]){
                if( target >= nums[l] && target < nums[m]){
                    r = m - 1;
                }
                else{
                    l = m + 1;
                }
            }
            else{
                if(target >= nums[l] || target < nums[m]){
                    r = m - 1;
                }
                else{
                    l = m + 1;
                    System.out.println("sdfsd");
                }
            }
            //System.out.println(l + " " + r);
        }
        return -1;
    }
}
