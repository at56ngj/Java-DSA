class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet <Integer> set=new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        
        int best=0;
        for(int val:set){
            if(!set.contains(val-1)){
                int i=val;
                int count=1;
                while(set.contains(i+1)){
                    count++;
                    i++;
                }
             best=Math.max(best,count);
                
            }
           
        }
        return best;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna