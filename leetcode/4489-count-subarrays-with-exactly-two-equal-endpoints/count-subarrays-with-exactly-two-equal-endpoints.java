class Solution {
    public int countSubarrays(int[] nums) {
        int count = 0;
        
        HashMap<Integer , ArrayList<Integer>> map = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.putIfAbsent(nums[i] , new ArrayList<>());
            map.get(nums[i]).add(i);
        }

        for(int k : map.keySet()){
            if(map.get(k).size() >= 2)count += map.get(k).size()-1;
        }

        return count;
    }
}