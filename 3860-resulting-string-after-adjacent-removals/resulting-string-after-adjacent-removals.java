class Solution {
    public static String resultingString(String s) {
        Stack<Character> st = new Stack();
        for(int i = 0 ; i < s.length() ; i++){
            if(st.empty()){
                st.add(s.charAt(i));
            }
            else{
                if(st.peek()=='a'&&s.charAt(i)=='z'||st.peek()=='z'&&s.charAt(i)=='a'||st.peek()-'a'+1==s.charAt(i)-'a' || st.peek()-'a'-1==s.charAt(i)-'a'){
                    st.pop();
                }
                else {
                    st.add(s.charAt(i));
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char c : st){
            sb.append(c);
        }
        return sb.toString();
    }
}