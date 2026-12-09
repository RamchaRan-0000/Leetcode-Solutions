class Solution {
    public String clearDigits(String s) {
        Stack <Character> st = new Stack<>();
        StringBuilder ans = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isLetter(ch)){
                st.push(ch);
            }
            if(Character.isDigit(ch) && !st.isEmpty()){
                st.pop();
            }
            
        }
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        ans.reverse();
        return ans.toString();  
    }
}