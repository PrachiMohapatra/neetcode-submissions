class Solution {
    public int maxProfit(int[] prices) {
        int minPrice=prices[0];
        int maxProfit=0;
        if(prices.length==1){
            return 0;
        }
            for(int sell=1;sell<prices.length;sell++){
                if(minPrice>prices[sell]){
                    minPrice=prices[sell];
                    continue;
                }
                maxProfit=Math.max(maxProfit,prices[sell]-minPrice);
            }
        return maxProfit;
    }
}
