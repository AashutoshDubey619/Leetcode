class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        List<List<String>> res = new ArrayList<>();

        int i = 0;


        while(i < s1.length()){
            if(s1.charAt(i) != s2.charAt(i)){
                ArrayList<String> list = new ArrayList<>();
                int min_idx =i;
                int max_idx = -1;

                while(i < s1.length() && s1.charAt(i) != s2.charAt(i)){
                    max_idx = i;
                    i++;
                }

                list.add(s1.substring(min_idx,max_idx+1));
                list.add(s2.substring(min_idx,max_idx+1));
                res.add(list);
            }
            i++;   
        }

        return res;
    }
}