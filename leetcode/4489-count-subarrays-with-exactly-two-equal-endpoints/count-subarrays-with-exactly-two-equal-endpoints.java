class Solution {
    public int countSubarrays(int[] nums) {
        int count = 0;
        
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int x : nums){
            map.put(x , map.getOrDefault(x , 0)+1);
            if(map.get(x) == 2){
                count++;
                map.put(x , map.get(x)-1); 
            } 
        }

        return count;
    }
}