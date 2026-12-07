class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        double max=Double.NEGATIVE_INFINITY;
        double sum=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        max=sum;
        for(int r=k; r<n; r++){
            sum-=nums[r-k];
            sum+=nums[r];
            max=Math.max(max,sum);
        }
        return max/k;
        
    }
}