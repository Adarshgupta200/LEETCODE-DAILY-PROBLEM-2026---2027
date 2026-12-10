import java.util.*;
class ReplaceElementsinanArray {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for(int i = 0; i < operations.length; i++) {
            int a = operations[i][0];
            int b = operations[i][1];

            int index = map.get(a);

            nums[index] = b;

            map.remove(a);
            map.put(b, index);
        }

        return nums;
    }
    public static void main(String[] args) {
        ReplaceElementsinanArray sol = new ReplaceElementsinanArray();
        int[] nums = {1, 2, 4, 6};
        int[][] operations = {{1, 3}, {4, 7}, {6, 1}};
        int[] result = sol.arrayChange(nums, operations);
        System.out.println(Arrays.toString(result));    
    }
}