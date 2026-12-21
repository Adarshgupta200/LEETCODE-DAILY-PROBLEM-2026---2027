import java.util.*;
class CheckifanOriginalStringExistsGivenTwoEncodedStrings {
    private String s1;
    private String s2;
    private Map<String, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.memo = new HashMap<>();
        return dp(0, 0, 0);
    }

    private List<int[]> nums(String s, int start) {
        List<int[]> out = new ArrayList<>();
        int val = 0;
        int end = start;
        while (end < s.length() && Character.isDigit(s.charAt(end)) && end - start < 3) {
            val = val * 10 + (s.charAt(end) - '0');
            out.add(new int[]{val, end + 1});
            end++;
        }
        return out;
    }

    private boolean dp(int i, int j, int gap) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return gap == 0;
        }

        String key = i + "," + j + "," + gap;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        boolean ans = false;

        if (i < n && Character.isDigit(s1.charAt(i))) {
            for (int[] pair : nums(s1, i)) {
                if (dp(pair[1], j, gap + pair[0])) {
                    ans = true;
                    break;
                }
            }
        } else if (j < m && Character.isDigit(s2.charAt(j))) {
            for (int[] pair : nums(s2, j)) {
                if (dp(i, pair[1], gap - pair[0])) {
                    ans = true;
                    break;
                }
            }
        } else if (gap > 0) {
            ans = j < m && dp(i, j + 1, gap - 1);
        } else if (gap < 0) {
            ans = i < n && dp(i + 1, j, gap + 1);
        } else if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
            ans = dp(i + 1, j + 1, 0);
        }

        memo.put(key, ans);
        return ans;
    }
    public static void main(String[] args) {
    CheckifAllAsAppearsBeforeAllBs obj = new CheckifAllAsAppearsBeforeAllBs();
    String s1 = "a2b";              
    String s2 = "a1b1";             
        boolean result = obj.possiblyEquals(s1, s2);
        System.out.println("Do the encoded strings possibly equal the original string? " + result); // Output: true                     
    }
}
