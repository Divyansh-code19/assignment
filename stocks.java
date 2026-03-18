class Solution {
    public int maxProfit(int[] prices) {
        int i=0;
        int j=0;
        int max=0;
        while(j<prices.length){
            int curr=prices[j]-prices[i];
            if(curr>max){
                max=curr;
            }
            if(prices[j]<prices[i]){
                while(prices[j]<prices[i]){
                    i++;
                }
            }
            j++;



        }

        return max;


    }
}