class Solution {
    public boolean isValid(String s) {
        if (s.length() % 2 != 0) {
            return false;
        }

        StringBuilder check = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') check.append(')');
            else if (c == '{') check.append('}');
            else if (c == '[') check.append(']');
            else {
                int lastIndex = check.length() - 1;
                
                if (lastIndex < 0 || check.charAt(lastIndex) != c) {
                    return false;
                }
                check.deleteCharAt(lastIndex);
            }
        }

        return check.length() == 0;
    }
}
