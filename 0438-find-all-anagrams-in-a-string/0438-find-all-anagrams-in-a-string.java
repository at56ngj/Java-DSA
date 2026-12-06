class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<>();
        if(p.length()>s.length())return list;
         int[] need = new int[26];
        int[] window = new int[26];
        for(int i=0;i<p.length();i++){
            need[p.charAt(i)-'a']++;
            window[s.charAt(i)-'a']++;
        }
        if(java.util.Arrays.equals(need,window))list.add(0);

        for(int i=p.length();i<s.length();i++){
            window[s.charAt(i)-'a']++;
            window[s.charAt(i-p.length())-'a']--;
             if(java.util.Arrays.equals(need,window))list.add(i-p.length()+1);
        }
        return list;


        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna