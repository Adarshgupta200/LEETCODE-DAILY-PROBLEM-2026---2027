import java.util.Arrays;
class MaximumProfitfromValidTopologicalOrderinDAG {
    public int maxProfit(int n,int[][] edges,int[] score) {
        int[] pre=new int[n];

        for(int[] e:edges){
            int a=e[0];
            int b=e[1];
            pre[b]|=(1<<a);
        }

        int total=1<<n;
        long[] dp=new long[total];

        Arrays.fill(dp,-1L);
        dp[0]=0;

        for(int mask=0;mask<total;mask++){
            if(dp[mask]==-1L){
                continue;
            }

            int pos=Integer.bitCount(mask)+1;

            for(int i=0;i<n;i++){
                if(((mask>>i)&1)!=0){
                    continue;
                }

                if((mask&pre[i])==pre[i]){
                    int next=mask|(1<<i);

                    long profit=dp[mask]+(long)score[i]*pos;

                    if(profit>dp[next]){
                        dp[next]=profit;
                    }
                }
            }
        }

        return (int)dp[total-1];
    }
    public static void main(String[] args) {
        MaximumProfitfromValidTopologicalOrderinDAG obj = new MaximumProfitfromValidTopologicalOrderinDAG();
        int n = 4;
        int[][] edges = {{0, 1}, {1, 2}, {2, 3}};
        int[] score = {10, 20, 30, 40};
        int result = obj.maxProfit(n, edges, score);
        System.out.println("Maximum profit: " + result);
    }
}