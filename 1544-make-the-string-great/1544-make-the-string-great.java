class Solution {
    public String makeGood(String s) {
        Stack<Character> st=new Stack<>();
        StringBuilder a=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(!st.isEmpty() && Math.abs(ch-st.peek())==32){
                st.pop();
            }else{
                st.push(ch);
            }
        }
        while(!st.isEmpty()){
            a.append(st.pop());
        }
        return a.reverse().toString();
        
        
    }
}