class Solution {
    public void dfs(int r, int c, int[][] image, int original, int color){
        if(r<0 || r>=image.length || c<0 || c>=image[0].length || image[r][c] == color || image[r][c] != original) return;
        image[r][c] = color;
        dfs(r-1, c, image, original, color);
        dfs(r+1, c, image, original, color);
        dfs(r, c-1, image, original, color);
        dfs(r, c+1, image, original, color);
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;

        if(image[sr][sc] == color) return image;

        int orgColor = image[sr][sc];

        dfs(sr, sc, image, orgColor, color);

        return image;
    }
}