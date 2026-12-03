class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int left=0;
        int zcnt=0;
        int maxlen=0;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                zcnt++;
            }
            while(zcnt>k){
                if(nums[left]==0){
                    zcnt--;
                }
                left++;
            }
            maxlen=Math.max(maxlen,i-left+1);
        }
        return maxlen;
    }
}