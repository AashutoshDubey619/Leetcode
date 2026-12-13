class Solution {
    public String replaceDigits(String s) {
        
        StringBuilder sb = new StringBuilder(s);

        for(int i=1;i<sb.length();i+=2){
            char c = sb.charAt(i-1);
            int shift = sb.charAt(i) - '0';

            sb.setCharAt(i , (char)((int)c + shift));
        }

        return sb.toString();
    }
}