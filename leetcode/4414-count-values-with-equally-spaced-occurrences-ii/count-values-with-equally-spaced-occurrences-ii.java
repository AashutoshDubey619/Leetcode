class Solution {
    public int countSpecialIntegers(int[] nums) {
        
        int special = 0;

        HashMap<Integer , ArrayList<Integer>> map = new HashMap<>();
        
        for(int i=0;i<nums.length;i++){
            if(!map.containsKey(nums[i]))map.put(nums[i] , new ArrayList<>());
            map.get(nums[i]).add(i);
        }

        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i]) && map.get(nums[i]).size() >= 3){
                int diff = map.get(nums[i]).get(1) - map.get(nums[i]).get(0);
                boolean flag = true;
                for(int j=2;j<map.get(nums[i]).size();j++){
                    if(map.get(nums[i]).get(j) - map.get(nums[i]).get(j-1) != diff){
                        flag = false;
                        break;
                    }
                }
                if(flag)special++;
            }
            map.remove(nums[i]);
        }
        
        return special;
    }
}