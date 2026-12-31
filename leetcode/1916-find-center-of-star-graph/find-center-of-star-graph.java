class Solution {
    public int findCenter(int[][] edges) {

        int[] freq = new int[100001];

        for(int[] ed : edges){
            freq[ed[0]]++;
            freq[ed[1]]++;
        }

        for(int i=0;i<freq.length;i++)if(freq[i] == edges.length)return i;

        return -1;
    }
}