class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] reversedGrid = new int[m][n];
        for(int i = 0; i < m; i++){
            reversedGrid[i] = grid[m - 1 - i].clone();
        }
        return count(grid, m, n) + count(reversedGrid, m, n);
    }
    private int count(int[][] grid, int m, int n){
        int[][] dp = new int[m][n];
        int totalPyramids = 0;
        for (int j = 0; j < n; j++){
            dp[m - 1][j] = grid[m - 1][j];
        }
        for(int i = m - 2; i >= 0; i--){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1){
                    if(j == 0 || j == n - 1){
                        dp[i][j] = 1;
                    }else{
                        dp[i][j] = 1 + Math.min(
                            dp[i + 1][j - 1],
                            Math.min(dp[i + 1][j], dp[i + 1][j + 1])
                        );
                    }
                    totalPyramids += dp[i][j] - 1;
                }
            }
        }
        return totalPyramids;
    }
}