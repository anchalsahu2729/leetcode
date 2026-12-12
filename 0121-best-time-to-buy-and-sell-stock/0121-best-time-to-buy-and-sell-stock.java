class Solution {
    public int maxProfit(int[] prices) {
        int max_prices = 0;
        int buy_prices=prices[0];
        int n=prices.length;
        for(int i=1; i<n;i++){
           int current_profit = prices[i] -buy_prices ;
            if(current_profit > max_prices){
                max_prices = current_profit;
            }
            if(prices[i] <buy_prices){
            buy_prices = prices[i];
            }
        }
         return max_prices;
    }

}
           

    

