class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int l=0;
        int r=height.length-1;
        int maxa=0;
        for(int i=0;i<n;i++){
            int w=r-l;
            int h=Math.min(height[l],height[r]);
            maxa=Math.max(maxa,h*w);

            if(height[l]>height[r]){
                r--;
            }else{
                l++;
            }
        }
        
        return maxa;
    }
}