import java.util.*;

class Solution {
    public int matrixSum(int[][] nums) {
        int m = nums.length;
        int n = nums[0].length;

        for (int i = 0; i < m; i++) {
            Arrays.sort(nums[i]);
        }

        int max = Integer.MIN_VALUE;
        int maxSum = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (nums[j][i] > max) {
                    max = nums[j][i];
                }
            }

            maxSum = maxSum + max;
            max = Integer.MIN_VALUE;
        }

        return maxSum;
    }
}