class Solution {
    public int maxArea(int[] height) {
        int l=0;
        int r=height.length-1;
        int max=0;
        for(int i=0;i<height.length;i++){
            int width=r-l;
            int h=Math.min(height[l],height[r]);
            max=Math.max(max,width*h);

            if(height[l]>height[r]){
                r--;
            }else{
                l++;
            }
        }
        return max;
    }
}