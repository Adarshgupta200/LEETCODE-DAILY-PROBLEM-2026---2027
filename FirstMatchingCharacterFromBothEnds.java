class FirstMatchingCharacterFromBothEnds {
    public int firstMatchingIndex(String s){
        int n=s.length();
        for(int i = 0;i<=n/2; i++){
            if(s.charAt(i)==s.charAt(n- i- 1)){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        FirstMatchingCharacterFromBothEnds solution = new FirstMatchingCharacterFromBothEnds();
        String s = "abca";  
        int index = solution.firstMatchingIndex(s); 
        System.out.println("Index of first matching character: " + index);  
    }
}