class Solution {
       public String longestPalindrome(String s) {
        int n = s.length();
        int[][] dp = new int [n][n];
        int st =0;
        int en =0;
        int mx =0;
        for(int i =n-1;i>=0;i--)
            for(int j =i;j<n;j++){
                if(i==j) {
                    dp[i][j] = 1;
                    continue;
                }
                boolean b = s.charAt(i) == s.charAt(j);
                if(j==i+1)
                {
                    if(b) {
                        dp[i][j] = 1;
                        if(mx<j-i+1)
                        {
                            mx=j-i+1;
                            st=i;
                            en=j;
                        }
                    }
                    continue;
                }
                if(b && dp[i+1][j-1]==1) {
                    dp[i][j] = 1;
                    if(mx<j-i+1)
                    {
                        mx=j-i+1;
                        st=i;
                        en=j;
                    }
                }

                    

            }

      return s.substring(st,en+1);
    }


}
