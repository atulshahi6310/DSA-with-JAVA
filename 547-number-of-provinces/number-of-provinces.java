class Solution { // adj list approch to solve this problem 
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (isConnected[i][j] == 1 && i != j) {
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }
        boolean[] visited = new boolean[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                count++;
                dfs(i, visited, adj);
            }
        }
        return count;
    }

    public static void dfs(int city, boolean[] visited, List<List<Integer>> adj) {
        visited[city] = true;
        for (int nextcity : adj.get(city)) {
            if (!visited[nextcity]) {
                dfs(nextcity, visited, adj);
            }
        }
    }
}

/* adj materix -- approch 
class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] vis = new boolean[n];
        int count =0;
        for(int city =0; city<n;city++){
            if(!vis[city]){
                count++;
                dfs(city,isConnected,vis);
            }
        }
        return count;
    }

    public static void dfs(int city ,int[][] isConnected ,boolean[] vis){
        vis[city] = true;
        for(int nextcity =0; nextcity <isConnected.length;nextcity++){  
            if(isConnected[city][nextcity] ==1 && vis[nextcity] == false){
                dfs(nextcity,isConnected,vis);
            }
        }
    }
}
*/