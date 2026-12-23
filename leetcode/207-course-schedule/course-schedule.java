class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        
        int[] indeg = new int[numCourses];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int ans_size = 0;

        for(int i=0;i<numCourses;i++)adj.add(new ArrayList<>());

        for(int [] pq : prerequisites){     
            adj.get(pq[1]).add(pq[0]);
            indeg[pq[0]]++;
        }

        Queue<Integer> q = new LinkedList<>();
        
        for(int i=0;i<numCourses;i++){
            if(indeg[i] == 0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int node = q.poll();
            ans_size++;

            for(int el : adj.get(node)){
                if(indeg[el] != 0){
                    indeg[el]--;
                    if(indeg[el] == 0)q.offer(el);
                }
            }
        }

        return ans_size == numCourses;
     }
}