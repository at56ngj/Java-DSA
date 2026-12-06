class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1=s1.length(); int n2=s2.length();
        if(n1>n2)return false;
        int need[]=new int[26]; //s1 ka counts
        int window[]=new int[26]; //curr window ke counts.
        for(int i=0;i<n1;i++){
            need[s1.charAt(i)-'a']++;
            window[s2.charAt(i)-'a']++;
        }
        if(java.util.Arrays.equals(need,window))return true;

        for(int i=n1;i<n2;i++){
            window[s2.charAt(i)-'a']++;
            window[s2.charAt(i-n1)-'a']--;
              if (java.util.Arrays.equals(need, window)) return true;

        }
        return false;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna