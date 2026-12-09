class Solution {
    public int maxProfit(int[] prices) 
    {
        int i, l, lowest, p;
        l=prices.length;
        int[] profit= new int[l];
        lowest=prices[0];
        for(i=0; i<l; i++)
        {
            if(prices[i]<lowest)
                lowest=prices[i];
            p=prices[i]-lowest;
            profit[i] = p; 
            
        }
        Arrays.sort(profit); 
        int max = profit[l-1]; 
        return max;
    }
}