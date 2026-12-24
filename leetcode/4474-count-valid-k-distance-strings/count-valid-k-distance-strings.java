class Solution {
    public int countValidStrings(int n, int k) {
        
        long count = 1;

        long MOD = 1000000007;

        int[] arr = new int[n];

        int i = 0;
        int j = i+k;

        while(j < n){
            if(arr[i] == 0){
                arr[i] = 26;
                arr[j] = 25;
            }
            else if(arr[i] != 0)arr[j] = 25;
            
            i++;
            j = i+k;
        }

        for(int x : arr){
            if(x == 0)count = (count * 26)%MOD;
            else count = (count * x)%MOD;
        }

        return (int)(count%MOD);
    }
}