class Solution {
    public int[] getAverages(int[] nums, int k) {
        int n=nums.length;
        long sum=0;
        int window=2*k+1;
        int[] res=new int[n];
        Arrays.fill(res,-1);

        if(window>n){
            return res;
        }
        for(int i=0;i<window;i++){
            sum+=nums[i];
        }

        res[k]=(int)(sum/window);

        for(int i=window;i<n;i++){
            sum+=nums[i];
            sum-=nums[i-window];

            res[i-k]=(int)(sum/window);
        }
        return res;
    }
}