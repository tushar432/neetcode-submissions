class Solution {
    public int search(int[] nums, int target) {
        
        int l = 0, r = nums.length - 1;

        while (l < r){
            int m = (l + r) / 2;

            if( nums[m] > nums[r]) {
                l = m + 1;
            } else {
                r = m;
            }
        }

        if(target == nums[l]) {
            return l;
        }
        if(target > nums[l] && target <= nums[nums.length - 1]) {
            r = nums.length - 1;
        } else {
            r = l - 1;
            l = 0;
        }

        while(l <= r) {
            int m = (l+r) / 2;

            if(nums[m] == target) {
                return m;
            } else if (nums[m] < target) {
                l = m + 1;
            } else {
                r = m - 1;
            }
        }

        return -1;

    }
}
