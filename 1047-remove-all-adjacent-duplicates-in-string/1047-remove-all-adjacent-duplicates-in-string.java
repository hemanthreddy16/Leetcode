class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st=new Stack<>();
        StringBuilder a=new StringBuilder();
        for(char ch:s.toCharArray()){
            if (st.isEmpty() || ch != st.peek()) {
    st.push(ch);
}else {
                st.pop();
                
            }
        }
       while(!st.isEmpty()){
        a.append(st.pop());
       }
       return a.reverse().toString();
        
    }
}