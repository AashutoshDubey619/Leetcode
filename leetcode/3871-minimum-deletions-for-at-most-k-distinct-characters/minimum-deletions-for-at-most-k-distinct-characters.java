class Solution {
    public int minDeletion(String s, int k) {
        ArrayList<Integer> count = new ArrayList<>();

        int del = 0;
        
        int[] freq = new int[26];

        for(char c : s.toCharArray())freq[c-'a']++;

        for(int f : freq)if(f != 0)count.add(f);

        Collections.sort(count);

        if(count.size() <= k)return del;
        else{
            int d = count.size() - k;
            for(int i=0;i<d;i++){
                del += (count.get(i));
            }
        }

        return del;
    }
}