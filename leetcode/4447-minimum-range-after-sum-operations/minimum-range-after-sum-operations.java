class Solution {
    public int minRange(int a, int b, int c) {

        int f = -1;
        int s = -1;
        int t = -1;

        if(a == b && b == c)return 0;

        if(a >= b && a >= c){
            f = a;
            if(b > c){
                s = b;
                t = c;
            }
            else{
                s = c;
                t = b;
            }
        }


        if(b >= a && b >= c){
            f = b;
            if(a > c){
                s = a;
                t = c;
            }
            else{
                s = c;
                t = a;
            }
        }

        if(c >= a && c >= b){
            f = c;
            if(a > b){
                s = a;
                t = b;
            }
            else{
                s = b;
                t = a;
            }
        }
        

        if((s + t) < f)f = s + t;

        return f - t;    
    
    }
}