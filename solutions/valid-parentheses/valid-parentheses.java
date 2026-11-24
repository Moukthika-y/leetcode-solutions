class Solution {
            static boolean isMatch(char c1,char c2)
        {
            if (c1=='(')
                return c2==')';
            else if(c1=='[')
                return c2==']';
            else 
                return c2=='}';
        }
    public boolean isValid(String s) {

        Stack<Character>st = new Stack<>();

        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(st.isEmpty() || (ch=='('||ch=='{'||ch=='['))
                st.push(ch);
            else if(Solution.isMatch(st.peek(),ch))
                st.pop();
            else
                return false;
        }
        if(st.isEmpty())
            return true;
        else
            return false;
    }
}