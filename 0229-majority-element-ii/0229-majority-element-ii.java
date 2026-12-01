class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length; 
    
       List<Integer> res=new ArrayList<>();
       int p1=0,p2=0;
       int cnt1=0,cnt2=0;

       for(int i=0;i<nums.length;i++){
        if(cnt1==0 && p2!=nums[i]){
            p1=nums[i];
            cnt1++;
        }else if(cnt2==0 && p1!=nums[i]){
            p2=nums[i];
            cnt2++;
        }else if(nums[i]==p1){
            cnt1++;
        }else if(nums[i]==p2){
            cnt2++;
        }else{
            cnt1--;
            cnt2--;
        }
       }
       cnt1=0;
       cnt2=0;
       for(int num:nums){
        if(num == p1){
            cnt1++;
        }else if(num==p2){
            cnt2++;
        }
       }
       if(cnt1>n/3){
            res.add(p1);
       }
       if(cnt2>n/3){
        res.add(p2);
       }
       return res;
    }
}