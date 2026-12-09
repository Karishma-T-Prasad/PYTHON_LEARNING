class Solution {
    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n= grid[0].length;
        int cnt=0;
        for(int i=0; i<m; i++)
        {
            for(int j=0; j<n; j++)
            {
                if(grid[i][j]=='1')
                {
                    cnt++;
                    traverseid(grid,i,j,m,n);
                }
            }
        }
        return cnt;
    }
    static void traverseid(char[][] grid, int i, int j, int m, int n)
    {
        if(i<0 || j<0 || i>=m || j>=n || grid[i][j]=='0')
            return;
        grid[i][j] = '0';
        traverseid(grid,i,j+1,m,n);
        traverseid(grid,i+1,j,m,n);
        traverseid(grid,i,j-1,m,n);
        traverseid(grid,i-1,j,m,n);
    }
}