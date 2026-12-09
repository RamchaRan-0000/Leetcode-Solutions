import java.util.*;

class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> s = new Stack<>();
        int score = 0;

        for (int i = 0; i < operations.length; i++) {

            if (operations[i].equals("+")) {
                int a = s.pop();
                int b = s.peek();

                s.push(a);
                s.push(a + b);

                score += a + b;
            }

            else if (operations[i].equals("D")) {
                int n = 2 * s.peek();

                s.push(n);
                score += n;
            }

            else if (operations[i].equals("C")) {
                score -= s.pop();
            }

            else {
                int n = Integer.valueOf(operations[i]);

                s.push(n);
                score += n;
            }
        }

        return score;
    }
}