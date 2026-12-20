class SumofSubarrayRanges {
    public long subArrayRanges(int[] nums) {
        long ans = 0;

        for(int i=0;i<nums.length;i++){
            int min = nums[i];
            int max = nums[i];

            for(int j=i;j<nums.length;j++){
                min = Math.min(min,nums[j]);
                max = Math.max(max,nums[j]);

                ans += max-min;
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        SumofSubarrayRanges obj = new SumofSubarrayRanges();
        int[] nums = {1, 2, 3};
        long result = obj.subArrayRanges(nums);
        System.out.println("Sum of subarray ranges: " + result); // Output: 4
    }
}