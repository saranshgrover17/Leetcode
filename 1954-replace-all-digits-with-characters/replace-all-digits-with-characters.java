class Solution {
    public static String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);

        for(int i = 0 ; i < s.length() ; i++){
            if(i%2==1){
                char shift = (char)(s.charAt(i-1) + s.charAt(i)-'0');     
                sb.setCharAt(i, shift);   
            }
        }
        return sb.toString();
    }   
}