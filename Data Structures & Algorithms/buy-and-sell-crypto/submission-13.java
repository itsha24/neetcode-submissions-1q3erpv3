class Solution {
    public int maxProfit(int[] prices) {
        int max = 0;
        int first = prices[0];

        for (int i = 1; i < prices.length; i++)
        {
            int curr = prices[i];
            if (curr < first)
                first = prices[i];
            else
            {
                max = Math.max(max, curr - first);
            }
        }

        return max;
    }
}
