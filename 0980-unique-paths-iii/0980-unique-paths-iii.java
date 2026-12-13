class Solution {
    int m, n;
    int emptyCells;
    int result = 0;
    int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public void solve(int[][] grid, int curr_count, int i, int j){
        if(i<0 || i>=m || j<0 || j>=n || grid[i][j] == -1) return;
        if(grid[i][j] == 2){
            if(curr_count == emptyCells){
                result++;
            }
            return;
        }
        grid[i][j] = -1;
        for(int[] dir : directions){
            int new_i = i + dir[0];
            int new_j = j + dir[1];
            solve(grid, curr_count+1, new_i, new_j);
        }
        grid[i][j] = 0;
    }
    public int uniquePathsIII(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        emptyCells = 0;
        result = 0;
        int start_x = 0;
        int start_y = 0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 0){
                    emptyCells++;
                }
                if(grid[i][j] == 1){
                    start_x = i;
                    start_y = j;
                }
            }
        }
        emptyCells += 1;
        int curr_count = 0;
        solve(grid, curr_count, start_x, start_y);
        return result;
    }
}