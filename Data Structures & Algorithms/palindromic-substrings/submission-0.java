class Solution {
    public int countSubstrings(String s) {
             int n = s.length();
        int[][] dp = new int [n][n];

        int ans  =0;
        for(int i =n-1;i>=0;i--)
            for(int j =i;j<n;j++){
                if(i==j) {
                    dp[i][j] = 1;
                    ans++;
                    continue;
                }
                boolean b = s.charAt(i) == s.charAt(j);
                if(j==i+1)
                {
                    if(b) {
                        dp[i][j] = 1;
                        ans++;
                    }
                    continue;
                }
                if(b && dp[i+1][j-1]==1) {
                    dp[i][j] = 1;
                    ans++;
                }

                    

            }

      return ans;
        
    }
}
