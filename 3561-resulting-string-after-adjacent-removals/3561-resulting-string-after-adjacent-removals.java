class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (char c : s.toCharArray()) {
            int n = st.length();

            if (n > 0) {
                char prev = st.charAt(n - 1);
                int diff = Math.abs(c - prev);

                if (diff == 1 || diff == 25) {
                    st.deleteCharAt(n - 1);
                    continue;
                }
            }

            st.append(c);
        }

        return st.toString();
    }
}
