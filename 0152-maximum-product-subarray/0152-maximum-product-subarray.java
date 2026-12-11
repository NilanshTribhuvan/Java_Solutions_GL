class Solution {
    public int maxProduct(int[] nums) {
        int res=nums[0];
        int currmax=nums[0];
        int currmin=nums[0];

        for(int i=1;i<nums.length;i++){
            int n=nums[i];

            int tempmax=Math.max(n,Math.max(currmax*n,currmin*n));
            currmin=Math.min(n,Math.min(currmax*n,currmin*n));
            currmax=tempmax;

            res=Math.max(res,currmax);

        }
            return res;

    }
}