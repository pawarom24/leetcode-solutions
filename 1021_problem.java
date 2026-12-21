class Solution {
    public String removeOuterParentheses(String s) {
         StringBuilder s1 = new StringBuilder();
        int low = 0;
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                if (low> 0) {
                    s1.append(c);
                }
                low++;
            } else {
                low--;
                if (low > 0) {
                    s1.append(c);
                }
            }
        }
        
        return s1.toString();
    }
}
