class Solution {
    public boolean isBipartite(int[][] graph) {
        
        int n = graph.length;

        int[] col = new int[n];


        for(int i=0;i<n;i++){
            if(col[i] == 0){
                if(!bfs(i , graph , col))return false;
            }
        }

        return true;
    }

    public boolean bfs(int i, int[][] graph , int[] col){

        col[i] = 1;

        Queue<Integer> q = new LinkedList<>();

        q.add(i);

        while(!q.isEmpty()){
            int node = q.poll();

            for(int el : graph[node]){
                if(col[el] == 0){
                    if(col[node] == 1)col[el] = 2;
                    if(col[node] == 2)col[el] = 1;
                    q.add(el);
                }
                else if(col[el] == col[node])return false;
            }
        }
        return true;
    }
}