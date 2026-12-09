class Solution {
    public int maxDepth(String s) {
       Stack <Character> st = new Stack<>();
       int maxCount = 0;
       for(int i=0;i<s.length();i++){
           if(s.charAt(i)=='('){
                st.push(s.charAt(i));
            } 
            if(s.charAt(i)==')'){
                st.pop();
            }
            maxCount = Math.max(maxCount,st.size());
        }
        return maxCount;
    }
}