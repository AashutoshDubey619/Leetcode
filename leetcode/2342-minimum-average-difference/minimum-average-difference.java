class Solution {
    public int minimumAverageDifference(int[] nums) {
        
        int n = nums.length;

        long min_diff = Long.MAX_VALUE;
        int min_idx = -1;

        long ssum = 0;
        long total_sum = 0;

        for(int x : nums)total_sum += x;

        for(int i=n-1;i>=0;i--){
            ssum += nums[i];

            long psum = total_sum - ssum + nums[i];
            long diff = -1;

            if(i == n-1){
                diff = psum / (i+1);
            }
            else{
                diff = Math.abs((psum / (i+1)) - ((ssum - nums[i]) / (n-i-1)));
            }

            if(diff <= min_diff){
                min_diff = diff;
                min_idx = i;
            }
        }

        return min_idx;
    }
}