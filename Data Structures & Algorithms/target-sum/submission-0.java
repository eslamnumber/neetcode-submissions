class Solution {
    private int [][] tarDp;
    int total=0;
    public int findTargetSumWays(int[] nums, int target) {
        for (int x : nums) total += x;
        tarDp=new int[2 * total + 1][nums.length];
        for (int[] row : tarDp) {
            Arrays.fill(row, -1);
        }
       return solve(nums,target,0,0);

    }

    public int solve(int[] nums, int target, int sum , int  idx) {
        if(idx ==nums.length)
            return sum==target?1:0;
        if(tarDp[sum+total][idx]!=-1)
            return tarDp[sum+total][idx];
        int pos = solve(nums,target,sum+nums[idx],idx+1);
        int neg = solve(nums,target,sum-nums[idx],idx+1);
        tarDp[sum +total][idx]=pos+neg;

        return tarDp[sum+total][idx];
    }


}
