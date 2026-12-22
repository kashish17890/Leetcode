class Solution {
    public int coinChange(int[] coins, int sum) {
        int[] dp=new int[sum+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=0;
        for(int i=0;i<coins.length;i++){
            for(int j=coins[i];j<=sum;j++){
                int k=coins[i];
                if(dp[j-k]!=Integer.MAX_VALUE)
                dp[j]=Math.min(dp[j],dp[j-k]+1);
            }
        }
        return dp[sum]==Integer.MAX_VALUE ? -1 : dp[sum];
    }
}