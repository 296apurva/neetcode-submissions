class Solution {
    public boolean isAnagram(String s, String t) {
        s = s.toLowerCase().trim();
        t = t.toLowerCase().trim();
        char[] S = s.toCharArray();
        char[] T = t.toCharArray();
        Arrays.sort(S);
        Arrays.sort(T);
        String s1 = String.valueOf(S);
        String t1 = String.valueOf(T);
        return s1.equals(t1);
    }
}
