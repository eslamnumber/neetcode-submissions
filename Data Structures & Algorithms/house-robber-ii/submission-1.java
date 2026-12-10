class Solution {
  public int robHelper(int[] nums) {
        int n = nums.length;
        int [] dp = new int [n+1];
          if(nums.length==1)
            return nums[0];
        dp[0]=nums[0];
        dp[1]=Math.max(dp[0],nums[1]);
        for(int i =2;i<=n;i++){
            dp[i]=Math.max(dp[i-2]+(i<n?nums[i]:0),dp[i-1]);
        }

        return dp[n];

    }

    public int rob(int[] nums) {
          if(nums.length==1)
            return nums[0];
        int[] nums1 = Arrays.copyOfRange(nums, 1, nums.length);
        int[] nums2 = Arrays.copyOfRange(nums, 0, nums.length-1);
        return Math.max(robHelper(nums1),robHelper(nums2));
    }

}
