class Solution {
    public String intToRoman(int num) {
        LinkedHashMap<String,Integer>d = new LinkedHashMap<>();
        d.put("M",1000);
        d.put("CM",900);
        d.put("D",500);
        d.put("CD",400);
        d.put("C",100);
        d.put("XC",90);
        d.put("L",50);
        d.put("XL",40);
        d.put("X",10);
        d.put("IX",9);
        d.put("V",5);
        d.put("IV",4);
        d.put("I",1);
        String res = "";
        for(String s: d.keySet())
        {
            while(num>=d.get(s))
            {
                res=res+s;
                num=num-d.get(s);
            }
        }
        return res;

    }
    }
