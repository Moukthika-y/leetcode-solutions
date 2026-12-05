class Solution {
    public int minAddToMakeValid(String s) {
        int openCount = 0;  // Unmatched '(' waiting for a ')'
        int neededOpen = 0; // Unmatched ')' needing an inserted '('

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                openCount++;
            } else { // c == ')'
                if (openCount > 0) {
                    openCount--;
                } else {
                    neededOpen++;
                }
            }
        }

        return openCount + neededOpen;
    }
}