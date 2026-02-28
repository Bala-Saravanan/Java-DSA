package Math.ReverseInteger;

class Solution {
    public int reverseInteger(int x) {
        int rev = 0;
        while (x != 0) {
            int last = x % 10;
            if (rev > (Integer.MAX_VALUE - last)/10) return 0;
            rev = rev * 10 + last;
            x /= 10;
        }
        return (rev < 0) ? -rev : rev;
    }
}

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int result = sol.reverseInteger(1234567899);
        System.out.println(result);
    }
}