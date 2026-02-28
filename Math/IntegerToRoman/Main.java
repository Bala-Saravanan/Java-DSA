import java.util.*;

class Solution {
    public String intToRoman(int num) {
        Stack<String> st = new Stack<>();
        Map<Integer, String> map = new HashMap<>();
            map.put(1, "I");
            map.put(2, "II");
            map.put(3, "III");
            map.put(4, "IV");
            map.put(5, "V");
            map.put(6, "VI");
            map.put(7, "VII");
            map.put(8, "VIII");
            map.put(9, "IX");
            map.put(10, "X");
            map.put(40, "XL");
            map.put(50, "L");
            map.put(90, "XC");
            map.put(100, "C");
            map.put(400, "CD");
            map.put(500, "D");
            map.put(900, "CM");
            map.put(1000, "M");
        int i = 0;
        while (num > 0) {
            int d = num % 10;
            d = (int) (d * Math.pow(10, i));
            num = num / 10;
            if (map.containsKey(d)) {
                st.push(map.get(d));
            } else {
                StringBuilder sb = new StringBuilder();
                while (d > 0) {
                    if (d - (5 * Math.pow(10, i)) >= 0) {
                        sb.append(map.get((int)(5*Math.pow(10, i))));
                        d = (int) (d - (5 * Math.pow(10, i)));
                    } else if (d - (1 * Math.pow(10, i)) >= 0) {
                        sb.append(map.get((int)(1 * Math.pow(10, i))));
                        d = (int) (d - (1 * Math.pow(10, i)));
                    }
                }
                st.push(sb.toString());
            }
            i ++;
        }
        StringBuilder res = new StringBuilder();
        while (st.size() != 0) {
            res.append(st.pop());
        }
        return res.toString();
    }
}

class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.intToRoman(3999));
    }
}