class Solution {
    public int characterReplacement(String s, int k) {
        HashMap <Character,Integer> map=new HashMap<>();
        int l=0;
        int maxfreq=0;
        int best=0;
        for(int r=0;r<s.length();r++){
            char ch=s.charAt(r);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }else{
                map.put(ch,1);
            }
            maxfreq=Math.max(maxfreq,map.get(ch));

            if((r-l+1)-maxfreq>k){
                char left=s.charAt(l);
                map.put(left, map.get(left)-1);
                l++;
            }
            best=Math.max(best, r-l+1);
        }
        return best;
        
        
        
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna