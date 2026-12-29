class Solution {
    public int[][] merge(int[][] intervals) {
        int n=intervals.length;
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        List<int[]> res=new ArrayList<>();
        res.add(intervals[0]);

        int i=1;
        while(i<n){

            int[] current=intervals[i];
            int[] last=res.get(res.size()-1);

            if(current[0]<=last[1]){
                last[1]=Math.max(last[1],current[1]);
            }else{
                res.add(intervals[i]);
            }
            i++;
        }
        return res.toArray(new int[res.size()][]);
    }
}