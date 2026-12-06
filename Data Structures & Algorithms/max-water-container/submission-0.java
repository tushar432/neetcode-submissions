class Solution {
    public int maxArea(int[] heights) {
        int j = 0, k = heights.length -1, max = 0 ;

        while(j<k) {
            int area = Math.min(heights[j], heights[k]) * (k-j);

            if(area > max) {
                max = area;
            }

            if(heights[j] < heights[k]) {
                j++;
            } else {
                k--;
            }
        }
        return max;
    }
}
