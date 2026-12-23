class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        s = s+'\0';
        StringBuilder t = new StringBuilder();
        int j = 0;
        for(int i = 0; i < s.length(); i++) {
            if(!Character.isLetterOrDigit(s.charAt(i))) {
                t.append(s.substring(j,i));
                j = i+1;
            }
        }
        String sen = t.toString();
        StringBuilder r = new StringBuilder();
        for(int i = sen.length()-1; i >=0 ; i--) {
            r.append(sen.charAt(i));
        }
        String rev = r.toString();
        return sen.equals(rev);
    }
}
