class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (st.size() != 0) {
                char top = st.peek();
                int diff = Math.abs(ch - top);

                if (diff == 1 || diff == 25) {
                    st.pop();
                }
                else {
                    st.push(ch);
                }
            }
            else {
                st.push(ch);
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}