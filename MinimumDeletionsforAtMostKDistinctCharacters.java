import java.util.Arrays;
class MinimumDeletionsforAtMostKDistinctCharacters {
    public int minDeletion(String s, int k) {
        int[] a = new int[26];
        for(char c : s.toCharArray()) {
            a[c-'a']++;
        }
        Arrays.sort(a);
        int ans = 0;
        for(int i = 0; i < 26-k; i++) {
            ans += a[i];
        }
        return ans;
    }
    public static void main(String[] args) {
        MinimumDeletionsforAtMostKDistinctCharacters solution = new MinimumDeletionsforAtMostKDistinctCharacters();
        String s = "abcabc";
        int k = 2;
        int result = solution.minDeletion(s, k);
        System.out.println("Minimum deletions for at most " + k + " distinct characters: " + result);
    }
}