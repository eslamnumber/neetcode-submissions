class Solution {
        public int numDecodings(String s) {
        int n = s.length();
        int []  dp = new int[n+1];
        if(s.charAt(0)=='0')
            return 0;
        dp[s.length()]=1;
        for(int i =n-1; i>=0; i--){
          if(s.charAt(i)!='0'){
              dp[i]=dp[i+1];
              int x = Integer.parseInt(s.substring(i, Math.min(i + 2, s.length())));
              if(x>=1&&x<=26 &&i+2<dp.length)
                  dp[i]+=dp[i+2];
          }

        }



        return dp[0];

    }



}
