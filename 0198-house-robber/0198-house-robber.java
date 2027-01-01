class Solution {
    public int rob(int[] nums) {
       int[] a=new int[nums.length];
       Arrays.fill(a,-1);
       return solve(nums,0,a);
       
    }
    public int solve(int[] nums,int i,int[] a){
        if(i>=nums.length){
            return 0;
        }
        if(a[i]!=-1){
            return a[i];
        }
        int b=nums[i]+solve(nums,i+2,a);
        int c=solve(nums,i+1,a);
        a[i]=Math.max(b,c);
        return a[i];

    }
}