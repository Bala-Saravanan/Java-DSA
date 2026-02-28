import java.util.Arrays;

class Solution {
    public int minimumDifference(int[] nums, int k) {
        if (k == 1) return 0;
        Arrays.sort(nums);
        int minDiff = Integer.MAX_VALUE;
        int diff = nums[0];
        for (int i = 1; i < k; i ++) {
            diff -= nums[i];
            diff = Math.abs(diff);
        }
        minDiff = (diff < minDiff) ? diff : minDiff;
        int i = 0;
        while (i < nums.length - k) {
            diff += nums[i];
            i ++;
            if (i < nums.length) {
                diff -= nums[i+k-1];
                diff = Math.abs(diff);
                minDiff = (diff < minDiff) ? diff : minDiff;
            }
        }
        return minDiff;
    }
}

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int res = sol.minimumDifference(new int[] {9, 4, 1, 7}, 2);
        System.out.println(res);
    }
}