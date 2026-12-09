class Solution {
    public int calPoints(String[] operations) {
        Stack <Integer> s = new Stack<>();
        int score = 0;
        for(int i=0;i<operations.length;i++){
            try {
                Integer.parseInt(operations[i]);
                int n = Integer.parseInt(operations[i]);
                s.push(n);
                score += n;
            }
            
            catch(NumberFormatException e) {
                if(operations[i].equals("+")){
                    int a = s.pop();
                    int b = s.peek();
                    s.push(a);
                    int n = a+b;
                    s.push(n);
                    score+=n;
                }
                if(operations[i].equals("D")){
                    int n = 2*(s.peek());
                    s.push(n);
                    score += n;
                }
                if(operations[i].equals("C")){
                    int n = s.pop();
                    score -= n;
                }


            }
        }
        return score;
    }
}


        
        
    

