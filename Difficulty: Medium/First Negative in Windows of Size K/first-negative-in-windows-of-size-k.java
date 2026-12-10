class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        List<Integer> res=new ArrayList<>();
        Deque<Integer> q=new ArrayDeque<>();
        
        int n=arr.length;
        
        for(int i=0;i<n;i++){
            
            if(arr[i]<0){
                q.offerLast(i);
            }
            
            if(!q.isEmpty() && q.peekFirst()<=i-k){
                q.pollFirst();
            }
            
            
            
            if(i>=k-1){
                if(q.isEmpty()){
                    res.add(0);
                }else{
                    res.add(arr[q.peekFirst()]);
                }
                
            }
        }
        return res;
        
    }
}