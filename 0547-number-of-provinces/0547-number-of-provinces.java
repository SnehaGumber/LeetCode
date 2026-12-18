class Solution {
    public void dfs(int i,  boolean[] visited, ArrayList<Integer> nodes, int[][] adj){
        visited[i] = true;
        for(int j=0; j<adj.length; j++){
            if(adj[i][j] == 1 && !visited[j]){
                dfs(j, visited, nodes, adj);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int count = 0;
        int m = isConnected.length;
        int n = isConnected[0].length;
        ArrayList<Integer> nodes = new ArrayList<>();
        boolean[] visited = new boolean[m];
        for(int i=0; i<m; i++){
            if(!visited[i]){
                count++;
                dfs(i, visited, nodes, isConnected);
            }
        }
        return count;
    }
}