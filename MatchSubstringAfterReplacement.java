class MatchSubstringAfterReplacement {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] dp = new boolean[128][128];
        for(int i=0; i<mappings.length; i++){
            dp[mappings[i][0]][mappings[i][1]] = true;
        }

        for(int i=0; i<=s.length()-sub.length(); i++){
            boolean ok = true;
            for(int j=0; j<sub.length(); j++){
                char a = sub.charAt(j);
                char b = s.charAt(i+j);
                if(a!=b && !dp[a][b]){
                    ok = false;
                    break;
                }
            }
            if(ok){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        MatchSubstringAfterReplacement solution = new MatchSubstringAfterReplacement();
        String s = "fool3e7bar";
        String sub = "leet";
        char[][] mappings = {{'e', '3'}, {'t', '7'}};
        boolean result = solution.matchReplacement(s, sub, mappings);
        System.out.println("Match found: " + result);
    }
}