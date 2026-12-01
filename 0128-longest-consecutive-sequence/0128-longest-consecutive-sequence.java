class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> map=new HashSet<>();
        if(nums.length==0 || nums==null){
            return 0;
        }
        for(int num:nums){
            map.add(num);
        }

        int max=0;

        for(int num:map){
            if(!map.contains(num-1)){
                int current = num;
                int cnt = 1;
                while(map.contains(current+1)){
                    cnt++;
                    current++;
                }
                max=Math.max(cnt,max);
            }
        }
        return max;
    }
}