class Solution 
{
    public boolean isPalindrome(String s) 
    {
        String new_s= s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        if(new_s=="")
            return true;
        int i, j, l;
        l=new_s.length();
        for(i = 0, j = l - 1; i < j; i++, j--)
        {
            if(new_s.charAt(i) != new_s.charAt(j))
                return false;
            
        }
        return true;
    }
}