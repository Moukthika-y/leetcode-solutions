class Solution {
    public String convert(String s, int numRows) {
        if (numRows <= 1 || numRows >= s.length()) {
            return s;
        }

        int totalRows = Math.min(numRows, s.length());
        StringBuilder[] rows = new StringBuilder[totalRows];
        for (int i = 0; i < totalRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currRow = 0;
        boolean goingDown = false;

        for (int i = 0; i < s.length(); i++) {
            rows[currRow].append(s.charAt(i));

            // Reverse direction at the top or bottom row
            if (currRow == 0 || currRow == totalRows - 1) {
                goingDown = !goingDown;
            }

            currRow += goingDown ? 1 : -1;
        }

        StringBuilder result = new StringBuilder(s.length());
        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }
}