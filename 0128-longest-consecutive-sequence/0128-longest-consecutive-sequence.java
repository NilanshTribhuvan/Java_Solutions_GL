class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        int max=0;
        HashSet<Integer> set=new HashSet<>();
        if(nums==null||nums.length==0){
            return 0;
        }
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }
        for(int num:set){
            if(!set.contains(num-1)){
                int curr=num;
                int cnt=1;
                while(set.contains(curr+1)){
                    cnt++;
                    curr++;
                }
                max=Math.max(max,cnt);
            }
        }
        return max;
    }
}