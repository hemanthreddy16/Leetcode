class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder s1=new StringBuilder();
         StringBuilder t1=new StringBuilder();
         int skip=0;
         for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            if(ch=='#'){
                skip++;
            }
            else if(skip>0){
               skip--;
            }
            else{
                s1.append(ch);
            }
         }
         skip=0;
         for(int i=t.length()-1;i>=0;i--){
            char ch=t.charAt(i);
            if(ch=='#'){
              skip++;
            }else if(skip>0){
                skip--;
            }
            else{
               t1.append(ch);
            }
         }
         return s1.toString().equals(t1.toString());
        
    }
}