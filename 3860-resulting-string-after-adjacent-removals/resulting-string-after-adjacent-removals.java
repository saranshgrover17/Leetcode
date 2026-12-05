class Solution {
    public static String resultingString(String s) {
        Stack<Character> st = new Stack();
        for(int i = 0 ; i < s.length() ; i++){
            if(st.empty()){
                st.add(s.charAt(i));
            }
            else{
                int diff = Math.abs(st.peek()-s.charAt(i));
                if(diff==1||diff==25){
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