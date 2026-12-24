class Solution {
    public int reverse(int x) {

        int r =0;

        while (x!=0){

            int lastdigit=x%10;

            if(r>Integer.MAX_VALUE/10 || r<Integer.MIN_VALUE/10){
                return 0;
            }
            
            r=r*10+lastdigit;
            x=x/10;
        }
        return r;
    }
}