import java.util.Arrays;
class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        long a = nums[0];
        long b = nums[1];
        long c = nums[n-2];
        long d = nums[n-1];

        long x = 100000;

        long ans1 = a * b * x;
        long ans2 = c * d * x;
        long ans3 = a * d * -x;

        return Math.max(ans1, Math.max(ans2, ans3));
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = {-10, -10, 5, 2};
        long result = sol.maxProduct(nums);
        System.out.println(result); // Output: 500
    }
}