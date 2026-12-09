class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        HashMap<Character,Integer> map=new HashMap<>();
        HashMap<Character,Integer> smap=new HashMap<>();
        int k=p.length();
        int n=s.length();

        if(k>n){
            return res;
        }

        for(int i=0;i<k;i++){
            char ch=p.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(int i=0;i<n;i++){
            if(i>=k){
                char ch=s.charAt(i-k);
                smap.put(ch,smap.get(ch)-1);
                    if(smap.get(ch)==0){
                    smap.remove(ch);
                    }
            }
            
            char incoming=s.charAt(i);
            smap.put(incoming,smap.getOrDefault(incoming,0)+1);
            if(smap.equals(map)){
                res.add(i-k+1);
            }

        }
        return res;
    }
}