class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> prefix=new HashMap<>();
        int n=nums.length;
        prefix.put(0,1);
        int sum=0;
        int count=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            int previouspresentsum=sum-k;
            if(prefix.containsKey(previouspresentsum)){
               count+= prefix.get(previouspresentsum);
            }
              prefix.put(sum,prefix.getOrDefault(sum,0)+1);
        }
      
        return count;
    }
}