class Solution {
    public static void dfs(int city,boolean [] visited , List<List<Integer>> adjls){
        visited[city] = true;
        
        for(int nextcity : adjls.get(city)){
            if(!visited[nextcity]){
                dfs(nextcity,visited,adjls);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        List<List<Integer>> adjls = new ArrayList<>();

        for(int i=0;i<n;i++){
            adjls.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(isConnected[i][j] ==1 && i!=j){
                    adjls.get(i).add(j);
                    adjls.get(j).add(i);
                }
            }
        }

        boolean [] visited = new boolean[n];
        int count =0;
        for(int i=0;i<n;i++){
            if(!visited[i]){
                count++;
                dfs(i,visited,adjls);
            }
        } 
        return count;
    }
}