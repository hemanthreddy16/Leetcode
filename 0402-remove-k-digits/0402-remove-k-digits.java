class Solution {
    public String removeKdigits(String num, int k) {
        StringBuilder a=new StringBuilder();
        for(char ch:num.toCharArray()){
        while(k>0 && a.length()>0 && a.charAt(a.length()-1)>ch){
            a.deleteCharAt(a.length()-1);
            k--;
        }
        a.append(ch);
        }
        a.setLength(a.length()-k);
        int start=0;
        while(start<a.length() && a.charAt(start)=='0'){
            start++;
        } 
        String ans=a.substring(start);
        return ans.isEmpty()? "0" : ans;

    }
}