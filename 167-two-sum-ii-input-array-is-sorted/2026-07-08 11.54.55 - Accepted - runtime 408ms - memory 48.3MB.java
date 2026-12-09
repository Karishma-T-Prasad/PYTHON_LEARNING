class Solution {
    public int[] twoSum(int[] numbers, int target) 
    {
        int i, j, l;
        l=numbers.length;
        for(i=0; i<l; i++)
        {
            for(j=i+1; j<l; j++)
            {
                if(numbers[i]+numbers[j]==target)
                    return new int[] {i+1, j+1};
            }
        }
        return new int[] {};
    }
}