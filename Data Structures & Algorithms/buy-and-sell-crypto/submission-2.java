class Solution {
    public int maxProfit(int[] prices) {
        int i = 0;
        int profit = 0;
        for(int j = 0;j<prices.length;j++){
            int sum = prices[j] - prices[i];
            if(sum < 0){
                i++;
                j--;
            }else if(sum > 0){
                profit = Math.max(profit,sum);
            }
        }
        return profit;
    }
}
