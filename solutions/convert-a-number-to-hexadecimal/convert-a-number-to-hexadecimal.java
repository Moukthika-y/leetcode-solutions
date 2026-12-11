class Solution {
    public String toHex(int num) {
        String res = "";
        char[] hex = {'0','1','2','3','4','5','6','7','8','9','a','b','c','d','e','f'};
        if (num==0)
            return "0";
        while(num!=0)
        {
            res = hex[(num & 15)] + res;
            num = num>>>4;
        }
        return res;
    //     HashMap<Integer,Character> d = new HashMap<>();
    //     char j='a';
    //    for(int i=10;i<=15;i++,j++)
    //         d.put(i,j);
    //     int rem;
    //     String s = "";
    //     for(int i=0;num>0;i++)
    //     {
    //         rem = num%16;
    //         if(rem>=10)
    //             s+=d.get(rem);
    //         else
    //             s+=rem;
    //         num/=16;
    //     }
    //     StringBuilder st = new StringBuilder(s);
    //     return st.reverse().toString();

    }
}