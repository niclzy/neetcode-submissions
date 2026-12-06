class Solution {
    public int maxProfit(int[] prices) {
        int ans = 0;
        int minEntry = prices[0];

        for (int exit: prices) {
            ans = Math.max(ans, exit - minEntry);
            minEntry = Math.min(minEntry, exit);
        }    

        return ans;
    }
}
