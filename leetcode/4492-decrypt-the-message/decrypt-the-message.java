class Solution {
    public String decryptMessage(String s) {
        
        String[] tokens = s.split(" ");
        StringBuilder res = new StringBuilder();


        for(String t : tokens){
            
            StringBuilder sb = new StringBuilder();

                int idx = t.indexOf("#");
                String token = t.substring(0,idx);
                int key = Integer.parseInt(t.substring(idx+1)) % 26;

                for(int i=0;i<idx;i++){
                    if(((int)t.charAt(i) - key) < 97)sb.append((char)((int)t.charAt(i) + (26-key)));
                    else sb.append((char)((int)t.charAt(i) - key));
                }
              

            sb.append(" ");
            res.append(sb);
        }

        return res.toString().trim(); 
    }
}