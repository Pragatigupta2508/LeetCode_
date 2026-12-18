class Solution {
    public int maxProfit(int[] prices) {
     int n=prices.length;
     int buy=Integer.MAX_VALUE;
    int max=0;
    for(int i=0;i<n;i++){
        if(buy<prices[i]){
            int profit=prices[i]-buy;
            max=Math.max(max,profit);
        }else{
            buy=prices[i];
        }
    }
    return max;

    //  int idx=0;
    //  int sell=0;
    //  for(int i=0;i<n;i++){
    //     if(prices[i]<buy){
    //         buy=prices[i];
    //         idx=i;
    //     }
    //  }   
    //  for(int i=idx;i<n;i++){
    //     if(prices[i]>sell){
    //         sell=prices[i];
    //     }
    //  }
    //  return sell-buy;
    }
}