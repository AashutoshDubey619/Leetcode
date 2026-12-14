class Solution {
    public long countPairs(int[] nums, int d) {

        int n = nums.length;

        for(int i=0;i<n;i++){
            int sum = 0;
            int x = nums[i];

            while(x > 0){
                sum += x % 10;
                x /= 10;
            }

            nums[i] = sum;
        }

        int[] freq = new int[82];

        long count = 0;

        for(int j=d;j<n;j++){

            freq[nums[j-d]]++;

            count += freq[nums[j]];
        }

        return count;
    }
}