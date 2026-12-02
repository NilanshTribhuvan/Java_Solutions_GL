class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n=nums.length;
        int closestsum=nums[0]+nums[1]+nums[2];
        for(int i=0;i<n-2;i++){
            int j=i+1;
            int k=n-1;
            while (j<k){
                int currentsum=nums[i]+nums[j]+nums[k];
                if(Math.abs(target-currentsum)<Math.abs(target-closestsum)){
                    closestsum=currentsum;
                }
                if(currentsum<target){
                    j++;
                }else if(currentsum>target){
                    k--;
                }else{
                    return currentsum;
                }
            }
        }
        return closestsum;
    }
}