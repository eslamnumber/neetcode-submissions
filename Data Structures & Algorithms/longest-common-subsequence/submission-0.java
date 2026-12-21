class Solution {
     private int [][] hs ;

    public int longestCommonSubsequence(String text1, String text2) {
        hs = new int[text1.length()][text2.length()];
        for (int[] row : hs) {
            Arrays.fill(row, -1);
        }
        return longestCommonSubsequenceHelper(text1,text2,0,0);
    }


    public int longestCommonSubsequenceHelper(String text1, String text2, int i , int j ) {
        if(i==text1.length()||j==text2.length())
            return 0;
        if(text1.charAt(i)==text2.charAt(j)) {
            if(hs[i][j]!=-1)
                return hs[i][j];
            hs[i][j]= 1 + longestCommonSubsequenceHelper(text1, text2, i + 1, j + 1);
        }
        if(hs[i][j]!=-1)
            return hs[i][j];
        hs[i][j]=Math.max(longestCommonSubsequenceHelper(text1,text2,i,j+1), longestCommonSubsequenceHelper(text1,text2,i+1,j));
        return hs[i][j];

    }
}
