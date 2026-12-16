import java.util.*;
class LongestNoDecreasingSubarrayAfterReplacingatMostOneElement {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int[] left=new int[n];
        int[] right=new int[n];
        Arrays.fill(left,1);
        Arrays.fill(right,1);
        for(int i=1;i<n;i++){
            if(nums[i]>=nums[i-1]){
                left[i]=left[i-1]+1;
            }
        }
        for(int i=n-2;i>=0;i--){
            if(nums[i]<=nums[i+1]){
                right[i]=right[i+1]+1;
            }
        }
        int ans=Math.min(n,Arrays.stream(left).max().getAsInt()+1);
        for(int i=1;i<n-1;i++){
            if(nums[i-1]<=nums[i+1]){
                ans=Math.max(ans,left[i-1]+1+right[i+1]);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        LongestNoDecreasingSubarrayAfterReplacingatMostOneElement solution = new LongestNoDecreasingSubarrayAfterReplacingatMostOneElement();
        int[] nums = {1, 3, 2, 4, 5};
        int result = solution.longestSubarray(nums);
        System.out.println(result);
    }
}