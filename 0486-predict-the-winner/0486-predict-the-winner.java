class Solution {
    public boolean predictTheWinner(int[] nums) {
        int total = 0;
        for (int a : nums) {
            total += a;
        }
        return dfs(check(nums, total, 0, nums.length - 1), total);
    }

    boolean dfs(int ans, int total) {
        return ans >= total - ans;
    }

    int check(int[] arr, int total, int i, int j) {
        if (i > j)
            return 0;
        return total - Math.min(check(arr, total - arr[i], i + 1, j), check(arr, total - arr[j], i, j - 1));
    }
}