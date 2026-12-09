class Solution {
    public int maxSubArray(int[] nums)     {
        int max_sum=nums[0],sum=0, i;
        for(i=0; i<nums.length; i++)        {
            sum+=nums[i];
            if(sum>max_sum)
                max_sum=sum;
            if(sum<0)
                sum=0;        }
        return max_sum;    }}