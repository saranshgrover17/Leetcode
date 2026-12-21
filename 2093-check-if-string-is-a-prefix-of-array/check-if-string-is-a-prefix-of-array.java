class Solution {
    public static boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        for (int i = 0; i < words.length; i++) {
            if(idx + words[i].length()>s.length()){
                return false;
            }
            if(!words[i].equals(s.substring(idx, idx+words[i].length()))){
                return false;
            }
            idx += words[i].length();
            if(idx==s.length()){
                return true;
            }
        }
        return false;
    }
}