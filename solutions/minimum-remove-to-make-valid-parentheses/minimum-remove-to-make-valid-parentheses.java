import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

class Solution {
    public String minRemoveToMakeValid(String s) {
        Deque<Integer> openIndices = new ArrayDeque<>();
        Set<Integer> toRemove = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                openIndices.push(i);
            } else if (c == ')') {
                if (!openIndices.isEmpty()) {
                    openIndices.pop();
                } else {
                    toRemove.add(i);
                }
            }
        }

        while (!openIndices.isEmpty()) {
            toRemove.add(openIndices.pop());
        }

        StringBuilder result = new StringBuilder(s.length() - toRemove.size());
        for (int i = 0; i < s.length(); i++) {
            if (!toRemove.contains(i)) {
                result.append(s.charAt(i));
            }
        }

        return result.toString();
    }
}