class Solution {
    class DisjointSet{
        ArrayList<Integer>parent= new ArrayList<>();
        public DisjointSet(int n){
            for(int i=0; i<n ;i++){
                parent.add(i);
            }
        }
        public int findult(int x){
            if(x==parent.get(x)){
                return x;
            }
            int ultx=findult(parent.get(x));
            parent.set(x, ultx);
            return parent.get(x);
        }
        public void union(int u, int v){
            int ultu=findult(u);
            int ultv=findult(v);
            if(ultv==ultu){
                return;
            }
            parent.set(ultu, ultv);
        }
    }
    public int makeConnected(int n, int[][] connections) {
        DisjointSet dj=new DisjointSet(n);
        int extra=0;
        for(int i=0; i<connections.length; i++){
            int u=connections[i][0];
            int v=connections[i][1];
            if(dj.findult(u)==dj.findult(v)){
                extra++;
            }else{
                dj.union(u,v);
            }
        }
        int cnc=0;
        for(int i=0; i<n ;i++){
            if(dj.parent.get(i)==i){
                cnc++;
            }
        }
        int ans=cnc-1;
        if(extra>=ans){
            return ans;
        }
        return -1;
    }
}