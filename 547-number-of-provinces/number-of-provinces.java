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