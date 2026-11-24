class Solution {
    public String removeDuplicates(String s) {
        Stack<Character>st = new Stack<>();
        
        for(int i =0;i< s.length(); i++)
        {
            if(st.isEmpty())
                st.push(s.charAt(i));
            else
            {
                if(st.peek()==s.charAt(i))
                    st.pop();
                else
                    st.push(s.charAt(i));
            }
        }
    /*
        String res = "";
        int n = st.size();
        for(int i=0;i<n;i++)
        {
            res+=st.pop();
        }
        StringBuffer sb1 = new StringBuffer(res);
        return sb1.reverse().toString();
        */
        StringBuilder sb = new StringBuilder();
        for(char ch:st)
            sb.append(ch);
        return sb.toString();

    }
}