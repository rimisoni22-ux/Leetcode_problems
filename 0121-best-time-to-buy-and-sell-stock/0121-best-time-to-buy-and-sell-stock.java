class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = prices[0];
         
         int MaxProfit = 0;
         for(int i=1;i<prices.length;i++){
            minPrice = Math.min(prices[i],minPrice);
          int  profit = prices[i]-minPrice;
            MaxProfit = Math.max(profit,MaxProfit);
         }
         return MaxProfit;

    }

}