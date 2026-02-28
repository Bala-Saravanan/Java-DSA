import java.util.*;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (words.length == 0) return result;

        int wordLen = words[0].length();
        // int totalLen = wordLen * words.length;

        Map<String, Integer> freq = new HashMap<>();
        for (String w : words) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }

        for (int offset = 0; offset < wordLen; offset++) {
            int left = offset, count = 0;
            Map<String, Integer> seen = new HashMap<>();

            for (int right = offset; right + wordLen <= s.length(); right += wordLen) {
                String curr = s.substring(right, right + wordLen);

                if (!freq.containsKey(curr)) {
                    seen.clear();
                    count = 0;
                    left = right + wordLen;
                    continue;
                }

                seen.put(curr, seen.getOrDefault(curr, 0) + 1);
                count++;

                while (seen.get(curr) > freq.get(curr)) {
                    String leftWord = s.substring(left, left + wordLen);
                    seen.put(leftWord, seen.get(leftWord) - 1);
                    count--;
                    left += wordLen;
                }

                if (count == words.length) {
                    result.add(left);
                }
            }
        }
        return result;
    }
}

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        List<Integer> output = new ArrayList<>();
        String s = "lingmindraboofooowingdingbarrwingmonkeypoundcake";
        String[] words = {"fooo","barr","wing","ding","wing"};
        output = sol.findSubstring(s, words);
        System.out.println(output.toString());
    }
}