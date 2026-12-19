class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        int[] a=new int[n];
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<n;i++){
            a[i]=-1;
        }
        for(int i=2*n-1;i>=0;i--){
            int num=nums[i%n];
            while(!s.isEmpty() && s.peek()<=num){
                s.pop();
            }
            if(i<n && !s.isEmpty()){
                a[i]=s.peek();
            }
            s.push(num);
        }
        return a;
        
    }
}