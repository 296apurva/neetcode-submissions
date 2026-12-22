class Solution {

    public String encode(List<String> strs) {
        String str = "";
        for(String i : strs) {
            str = str + i + "\0"; 
        }
        String encoded = "";
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int j = (int)ch + ((str.length() - i) % 100); 
            char c = (char)j;
            encoded = encoded + c;
        }
        return encoded;
    }

    public List<String> decode(String str) {
        List<String> decoded = new ArrayList<>();
        if (str.length() == 0) { 
            return decoded;
        }
        String d = "";
        int len = str.length();
        for(int i = 0; i < len; i++) {
            char c = str.charAt(i);
            int n = (int)c;
            int j = n - ((len - i) % 100);
            char ch = (char)j;
            d = d + ch;
        }
        int j = 0;
        for(int i = 0; i < d.length(); i++) {
            if(d.charAt(i) == '\0'){
                String sub = d.substring(j, i);
                j = i + 1;
                decoded.add(sub);
            }
        }
        return decoded;
    }
}
