class Solution {
    public int shipWithinDays(int[] weights, int days) {
        
        int n=weights.length;

        int low=0;
        int high=0;

        for(int i=0;i<n;i++){
            low=Math.max(low,weights[i]);
        }
        for(int i=0;i<n;i++){
            high+=weights[i];
        }

        while(low<=high){
            int mid=low+(high-low)/2;
            if(daysneeded(weights,mid)<=days){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
    public int daysneeded(int[] weights,int mid){
        int dayspassed=1;
        int currload=0;
        for(int weight:weights){
            if(currload+weight>mid){
                dayspassed++;
                currload=weight;
            }else{
                currload+=weight;
            }
        }
        return dayspassed;
    }
}