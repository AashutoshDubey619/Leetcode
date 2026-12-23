class Solution {
    public int countSubarrays(int[] nums) {
        int count = 0;
        
        HashSet<Integer> set = new HashSet<>();

        for(int x : nums){
            if(!set.add(x))count++;
        }

        return count;
    }
}