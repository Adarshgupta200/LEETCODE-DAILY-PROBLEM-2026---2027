class ResultingStringAfterAdjacentRemovals {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for(int i=0;i<s.length();i++) {
            char c = s.charAt(i);

            if(st.length()>0) {
                char a = st.charAt(st.length()-1);

                if(Math.abs(a-c)==1 || Math.abs(a-c)==25) {
                    st.deleteCharAt(st.length()-1);
                } else {
                    st.append(c);
                }
            } else {
                st.append(c);
            }
        }

        return st.toString();
    }
    public static void main(String[] args) {
        ResultingStringAfterAdjacentRemovals solution = new ResultingStringAfterAdjacentRemovals();
        String s = "abccba";  
        String result = solution.resultingString(s); 
        System.out.println("Resulting string after adjacent removals: " + result);
    }
}