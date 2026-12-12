class Solution {
    public String resultingString(String s) {
        
        StringBuilder sb = new StringBuilder();

        sb.append(s.charAt(0));

        for(int i=1;i<s.length();i++){
            if(!sb.isEmpty() && ((int)s.charAt(i) == (int)sb.charAt(sb.length()-1) - 1 || (int)s.charAt(i) == (int)sb.charAt(sb.length()-1) + 1 || (int)s.charAt(i) == (int)sb.charAt(sb.length()-1) - 25 || (int)s.charAt(i) == (int)sb.charAt(sb.length()-1) + 25))sb.deleteCharAt(sb.length()-1);
            else sb.append(s.charAt(i));
        }

        return sb.toString();
    }
}