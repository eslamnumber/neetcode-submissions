class Solution {
      private  HashMap<Integer,Integer> hx ;
    public int lengthOfLIS(int[] nums) {
        hx= new HashMap<>();
        return lengthOfLISHelper(nums,0,Integer.MIN_VALUE);
    }


    public int lengthOfLISHelper(int[] nums, int j, int curr) {

        int max =0;
        if(hx.containsKey(j))
            return hx.get(j);
        for(int i =j;i<nums.length;i++){
            if(nums[i]>curr) {
                int x =1+lengthOfLISHelper(nums, i, nums[i]);
                 max =Math.max(max,x);
                 hx.putIfAbsent(i,x-1);

            }

        }
       return max;
    }


}
