class Solution {
    public int countSubarrays(int[] nums) {
        int count = 0;
        
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int x : nums)map.put(x , map.getOrDefault(x , 0)+1);


        for(int k : map.keySet()){
            if(map.get(k) >= 2)count += map.get(k)-1;
        }

        return count;
    }
}