class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        StringBuilder sb = new StringBuilder();
        

        for(String word : words){
            sb.append(word);
            if(s.equals(sb.toString()))return true;
            if(!s.startsWith(sb.toString()))return false;
        }

        return (sb.length() != s.length()) ? false : true;
    }
}