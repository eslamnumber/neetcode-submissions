class Solution {
   private HashMap<String,Boolean> map;
    public boolean canPartition(int[] nums) {
        map= new HashMap<>();
        return canPartitionHelper(nums,0,0,0);

    }


    public boolean canPartitionHelper(int[] nums, int sum1 , int sum2, int i) {
        if(map.containsKey(i+""+sum1))
            return map.get(i+""+sum1);

        if(i==nums.length )
            return sum1==sum2;

        boolean b =canPartitionHelper(nums,sum1+nums[i],sum2,i+1) || canPartitionHelper(nums,sum1,sum2+nums[i],i+1);
        map.put(i+""+sum1,b);
        return b;
    }
}
