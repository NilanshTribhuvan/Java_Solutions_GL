class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character,Integer> s1map=new HashMap<>();
        HashMap<Character,Integer> s2map=new HashMap<>();

        int n=s1.length();

        if(n>s2.length()){
            return false;
        }

        for(int i=0;i<n;i++){
            char ch=s1.charAt(i);
            s1map.put(ch,s1map.getOrDefault(ch,0)+1);
        }

        for(int i=0;i<s2.length();i++){
            
            if(i>=n){
                char ch=s2.charAt(i-n);
                s2map.put(ch,s2map.get(ch)-1);
                if(s2map.get(ch)==0){
                    s2map.remove(ch);
                }
            }
            char incoming=s2.charAt(i);
            s2map.put(incoming,s2map.getOrDefault(incoming,0)+1);
            if(s1map.equals(s2map)){
                return true;
            }
        }
        return false;
    }
}