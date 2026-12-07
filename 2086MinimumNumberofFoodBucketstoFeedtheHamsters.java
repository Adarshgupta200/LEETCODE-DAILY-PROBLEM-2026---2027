class 2086MinimumNumberofFoodBucketstoFeedtheHamsters {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;

        for(int i=0;i<n;i++)
        {
            if(hamsters.charAt(i) == 'H')
            {
                if(i+1<n && hamsters.charAt(i+1)=='.')
                {
                    ans++;
                    i+=2;
                }
                else if(i>0 && hamsters.charAt(i-1)=='.')
                {
                    ans++;
                }
                else
                {
                    return -1;
                }
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        2086MinimumNumberofFoodBucketstoFeedtheHamsters solution = new 2086MinimumNumberofFoodBucketstoFeedtheHamsters();
        String hamsters = "H..H";  
        int result = solution.minimumBuckets(hamsters); 
        System.out.println("Minimum number of food buckets needed: " + result);
    }
}