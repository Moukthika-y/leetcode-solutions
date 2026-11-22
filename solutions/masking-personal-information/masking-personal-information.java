class Solution {
    public String maskPII(String s) {
        int atIndex = s.indexOf('@');
        
        // Case 1: Email address
        if (atIndex != -1) {
            s = s.toLowerCase();
            return s.charAt(0) + "*****" + s.substring(atIndex - 1);
        }
        
        // Case 2: Phone number
        String digits = s.replaceAll("[^0-9]", "");
        String local = "***-***-" + digits.substring(digits.length() - 4);
        
        int countryCodeLen = digits.length() - 10;
        if (countryCodeLen == 0) {
            return local;
        }
        
        return "+" + "*".repeat(countryCodeLen) + "-" + local;
    }
}