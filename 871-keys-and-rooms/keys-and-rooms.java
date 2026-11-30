class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean []vis=new boolean[n];
        vis[0]=true;
        dfs(rooms, 0, vis);
        for(int i=0; i<n;i++){
            if(vis[i]==false){
                return false;
            }

        }
        return true;
    }
    public void dfs(List<List<Integer>> rooms, int node, boolean[]vis){
        vis[node]=true;
        for(int i=0; i<rooms.get(node).size();i++){
            int neigh=rooms.get(node).get(i);
            if(neigh==node){
                continue;
            }
            if(vis[neigh]==false){
                dfs(rooms,neigh, vis);
            }
        }
        return;
    }
}