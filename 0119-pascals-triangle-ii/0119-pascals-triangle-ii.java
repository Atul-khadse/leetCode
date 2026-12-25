class Solution {
    public List<Integer> getRow(int rowIndex) {
        
        int[][] dp = new int[rowIndex + 1][rowIndex + 1];

        for(int[] row: dp){
            Arrays.fill(row, -1);
        }

        List<Integer> res = new ArrayList<>();

        for(int col = 0; col <= rowIndex; col++){
            res.add(solve(rowIndex, col, dp));
        }


        return res;

        


    }




    private int solve(int row, int col, int[][] dp){

        if(col == 0 || col == row){
            return 1;
        }

        if(dp[row][col] != -1){
            return dp[row][col];
        }



        dp[row][col] = solve(row-1, col-1, dp) + solve(row-1, col, dp);

        return dp[row][col];


    }
}