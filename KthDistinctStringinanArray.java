import java.util.*;
class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String,Integer> map = new HashMap<>();

        for(String s : arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }

        for(String s : arr){
            if(map.get(s) == 1){
                k--;

                if(k == 0){
                    return s;
                }
            }
        }

        return "";
    }
    public static void main(String[] args) {
        Solution obj = new Solution();
        String[] arr = {"d","b","c","b","c","a"};
        int k = 2;
        String result = obj.kthDistinct(arr, k);
        System.out.println("Kth distinct string: " + result);
    }
}
