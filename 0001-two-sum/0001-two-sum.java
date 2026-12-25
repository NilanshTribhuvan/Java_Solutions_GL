class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
            for(int i=0;i<n;i++){
                int digit = target-nums[i];
                if(map.containsKey(digit)){
                    return new int[]{i,map.get(digit)};
                }
                map.put(nums[i],i);
            }
        return new int[]{-1,-1};
    }
}