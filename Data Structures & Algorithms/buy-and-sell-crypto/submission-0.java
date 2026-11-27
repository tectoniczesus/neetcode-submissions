class Solution {
    public int maxProfit(int[] prices) {
        int max = 0;
        int sum = 0;
        for(int i = 0;i<prices.length;i++){
            for(int j = i+1;j<prices.length;j++){
                sum = prices[j] - prices[i];
                if(sum>max){
                    max = sum;
                }else{
                    continue;
                }
            }
        }
        return max;
    }
}
