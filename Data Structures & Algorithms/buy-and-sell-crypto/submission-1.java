class Solution {
    public int maxProfit(int[] prices) {
        int l = 0, r = 1, max = 0;

        while (r < prices.length) {
            if (prices[l] >= prices[r]) {
                l = r;
            } else {
                
                max = (prices[r] - prices[l]) > max ? (prices[r] - prices[l]) : max;
            }
            r++;
        }

        return max;
    }
}
