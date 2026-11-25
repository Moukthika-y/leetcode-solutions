class Solution {
    public String sortVowels(String s) {
        ArrayList<Character>l = new ArrayList<>();
        String v= "aeiouAEIOU";
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(v.indexOf(ch)!=-1)
                l.add(ch);
        }
        Collections.sort(l);
        String res = "";
        int p=0;
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(v.indexOf(ch)!=-1)
            {
                res+=l.get(p);
                p+=1;
            }   
            else
                res+=ch;
        }
        return res;
    }
}