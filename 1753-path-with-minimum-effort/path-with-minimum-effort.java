class Solution {
    class Pair{
        int row;
        int col;
        int dist;
        public Pair(int r, int c, int d){
            this.row=r;
            this.col=c;
            this.dist=d;
        }
    }
    public int minimumEffortPath(int[][] heights) {
        int n=heights.length;
        int m=heights[0].length;
        int [][]dist= new int[n][m];
        for(int i=0; i<n;i++){
            for(int j=0;j<m;j++){
                dist[i][j]=Integer.MAX_VALUE;
            }
        }
        dist[0][0]=0;
        int []delrow={-1,0,1,0};
        int []delcol={0,1,0,-1};
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(0, 0, 0));

        while (!q.isEmpty()) {
            Pair x = q.remove();
            int r = x.row;
            int c = x.col;
            int dis=x.dist;
            if (dis > dist[r][c]) continue;
            for (int i = 0; i < 4; i++) {
                int nrow = r + delrow[i];
                int ncol = c + delcol[i];

                if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m) {

                    int diff = Math.abs(heights[nrow][ncol] - heights[r][c]);

                    int newEffort = Math.max(dis, diff);

                    if (dist[nrow][ncol] > newEffort) {
                        dist[nrow][ncol] = newEffort;
                        q.add(new Pair(nrow, ncol, newEffort));
                    }
                }
            }
        }
        
        return dist[n-1][m-1];
    }
}