class Solution {
    public int maxProfit(int[] prices) {
        int l = 0;

        int max = 0;
        for(int r = 0; r < prices.length; r++){
            if(prices[r] < prices[l]){
                l = r;
            }

            max = Math.max(prices[r] - prices[l], max);
        }

        return max;
    }
}
