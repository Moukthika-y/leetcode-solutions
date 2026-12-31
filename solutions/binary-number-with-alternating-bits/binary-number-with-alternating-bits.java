class Solution {
    public boolean hasAlternatingBits(int n) {
        int x = n>>1;
        n = (n ^ x)+1;

        if((n&(n-1))==0)
            return true;
        return false;
    }
}