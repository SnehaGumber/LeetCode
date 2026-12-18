class Solution {
    public int dfs(int r, int c, boolean[][] visited, int[][] grid){
        if(r<0 || r>=grid.length || c<0 || c>=grid[0].length || visited[r][c] || grid[r][c]==0) return 0;
        visited[r][c] = true;
        int area = 1;
        int left = dfs(r-1, c, visited, grid);
        int right = dfs(r+1, c, visited, grid);
        int up = dfs(r, c-1, visited, grid);
        int down = dfs(r, c+1, visited, grid);
        area += (left + right + up + down);
        return area;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int maxArea = 0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 1){
                    int area = dfs(i, j, visited, grid);
                    maxArea = Math.max(area, maxArea);
                }
            }
        }
        return maxArea;
    }
}