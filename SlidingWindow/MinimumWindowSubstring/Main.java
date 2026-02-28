import java.util.*;

class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) return "";

        Map<Character, Integer> freq = new HashMap<>();
        for (char c : t.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        int required = freq.size();
        int formed = 0;

        Map<Character, Integer> window = new HashMap<>();

        int l = 0, r = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        while (r < s.length()) {
            char c = s.charAt(r);
            window.put(c, window.getOrDefault(c, 0) + 1);

            if (freq.containsKey(c) && window.get(c).intValue() == freq.get(c).intValue()) {
                formed++;
            }

            while (l <= r && formed == required) {
                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    start = l;
                }

                char leftChar = s.charAt(l);
                window.put(leftChar, window.get(leftChar) - 1);

                if (freq.containsKey(leftChar) &&
                    window.get(leftChar) < freq.get(leftChar)) {
                    formed--;
                }
                l++;
            }
            r++;
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}

 
public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        String result = sol.minWindow("ab", "b");
        System.out.println(result);
    }
}