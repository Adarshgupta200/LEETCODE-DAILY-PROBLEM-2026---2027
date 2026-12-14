import java.util.*;
class CountFertilePyramidsinaLand {
    public int countPyramids(int[][] grid) {
        int m=grid.length,n=grid[0].length,ans=0;
        int[][] dp=new int[m][n];
        for(int i=m-1;i>=0;i--){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    if(i+1<m&&j-1>=0&&j+1<n){
                        dp[i][j]=1+Math.min(dp[i+1][j-1],Math.min(dp[i+1][j],dp[i+1][j+1]));
                    }else{
                        dp[i][j]=1;
                    }
                    ans+=dp[i][j]-1;
                }
            }
        }
        dp=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    if(i-1>=0&&j-1>=0&&j+1<n){
                        dp[i][j]=1+Math.min(dp[i-1][j-1],Math.min(dp[i-1][j],dp[i-1][j+1]));
                    }else{
                        dp[i][j]=1;
                    }
                    ans+=dp[i][j]-1;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        CountFertilePyramidsinaLand solution = new CountFertilePyramidsinaLand();
        int[][] grid = {
            {0, 1, 1, 0},
            {1, 1, 1, 1},
            {0, 1, 1, 0}
        };
        int result = solution.countPyramids(grid);
        System.out.println(result);
    }
}