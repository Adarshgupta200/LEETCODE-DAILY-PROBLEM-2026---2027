class 2256MinimumAverageDifference {
    public int minimumAverageDifference(int[] nums) {
        long sum=0;
        long left=0;
        long min=Long.MAX_VALUE;
        int ans=0;
        int n=nums.length;
        for(int a:nums)
        {
            sum+=a;
        }
        for(int i=0;i<n;i++)
        {
            left+=nums[i];
            long a=left/(i+1);
            long b=0;
            if(i!=n-1)
            {
                b=(sum-left)/(n-i-1);
            }
            long diff=Math.abs(a-b);
            if(diff<min)
            {
                min=diff;
                ans=i;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        2256MinimumAverageDifference solution = new 2256MinimumAverageDifference();
        int[] nums = {2, 5, 3, 9, 5, 3};  
        int result = solution.minimumAverageDifference(nums); 
        System.out.println("Index with minimum average difference: " + result);
    }
}