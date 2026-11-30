class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);

        if (nums.length == 0) {
            return 0;
        }

        if (nums.length == 1) {
            return 1;
        }

        int maxCount = 1, currentCount = 1, i = 0;

        while(i<nums.length-1) {
            
            if(nums[i] == nums[i+1]) {
                i++;
                continue;
            } else if(nums[i] + 1 == nums[i+1]) {
                currentCount++;
            } else {

                if(currentCount > maxCount) {
                    maxCount = currentCount;
                }
                currentCount = 1;
            } 
            i++;
        }

        if(currentCount > maxCount) {
            return currentCount;
        }

        return maxCount;
    }
}
