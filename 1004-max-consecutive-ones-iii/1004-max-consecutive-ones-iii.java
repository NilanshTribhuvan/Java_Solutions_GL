class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0;
        int n=nums.length;
        int zcnt=0;
        int maxlen=0;
        for(int r=0;r<n;r++){
            if(nums[r]==0){
                zcnt++;
            }
            while(zcnt>k){
                if(nums[l]==0){
                    zcnt--;
                }
                l++;
            }
            maxlen=Math.max(maxlen,r-l+1);
        }
        return maxlen;
    }
}