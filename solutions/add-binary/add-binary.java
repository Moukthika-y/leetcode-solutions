class Solution {
    public String addBinary(String a, String b) {
        int i=a.length()-1;
        int j=b.length()-1;
        int c=0,sum=0;
        StringBuilder res = new StringBuilder();

        while(i>=0 || j>=0 || c!=0)
        {
            int x=0,y=0;
            if(i>=0)
                x = a.charAt(i--)-'0';
            if(j>=0)
                y = b.charAt(j--)-'0';
            sum = x+y+c;
            res.append(sum%2);
            c=sum/2;
        }
        return res.reverse().toString();
    }
}