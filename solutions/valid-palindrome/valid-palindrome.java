class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        String alphanum = "abcdefghijklmnopqrstuvwxyz1234567890";
        int i=0,j=s.length()-1;
        while(i<j)
        {
            if(alphanum.indexOf(s.charAt(i))==-1)
                i+=1;
            else if (alphanum.indexOf(s.charAt(j))==-1)
                j-=1;
            else if (s.charAt(i)!=s.charAt(j))
                return false;
            else
            {
                i+=1;
                j-=1;
            }
        }
        return true;
        
    }
}