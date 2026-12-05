import java.util.*;

class Solution {
    public String resultingString(String s) {

        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {

            if (!st.isEmpty()) {

                char prev = st.peek();

                if (Math.abs(prev - ch) == 1 ||
                    (prev == 'a' && ch == 'z') ||
                    (prev == 'z' && ch == 'a')) {

                    st.pop();
                    continue;
                }
            }

            st.push(ch);
        }

        StringBuilder sb = new StringBuilder();

        for (char ch : st) {
            sb.append(ch);
        }

        return sb.toString();
    }
}