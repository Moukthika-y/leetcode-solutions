class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer>d1 = new HashMap<>();
        HashMap<Character,Integer>d2 = new HashMap<>();
        if(s.length() != t.length())
            return false;
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            char ch1 = t.charAt(i);
            if(d1.containsKey(ch))
                d1.put(ch,d1.get(ch)+1);
            else
                d1.put(ch,1);
            if(d2.containsKey(ch1))
                d2.put(ch1,d2.get(ch1)+1);
            else
                d2.put(ch1,1);
        }
        if (d1.equals(d2))
        {
            return true;
        }
        return false;
    }
}