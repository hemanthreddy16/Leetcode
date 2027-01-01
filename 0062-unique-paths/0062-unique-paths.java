class Solution {
    public int uniquePaths(int m, int n) {
        int[][] a=new int[m][n];
        return countPaths(m-1,n-1,a);
        
    }
    int countPaths(int row,int col,int[][] a){
        if(row==0 || col==0){
            return 1;
        }
        if(a[row][col]!=0){
            return a[row][col];
        }
        a[row][col]=countPaths(row-1,col,a)+countPaths(row,col-1,a);
        return a[row][col];
    }
}