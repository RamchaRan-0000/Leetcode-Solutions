class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int left = 0;
        int maxLen = 0; 
        HashMap<Character,Integer>  h = new HashMap<>();
        for(int right=0;right<n;right++){
            char current = s.charAt(right);
            if(h.containsKey(current) && h.get(current)>=left){
                left = h.get(current)+1;

            }
            h.put(current,right);
            maxLen = Math.max(maxLen,right-left+1);
        }
        return maxLen;
        
        
    }
}