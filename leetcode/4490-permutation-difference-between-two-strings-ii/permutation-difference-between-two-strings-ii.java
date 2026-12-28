class Solution {
    public long findPermutationDifference(String s, String t) {
        long cost = 0;

        HashMap<String , ArrayList<Integer>> map = new HashMap<>();

        for(int i=0;i<s.length();i++){
            map.putIfAbsent(s.charAt(i) + "s" , new ArrayList<>());
            map.get(s.charAt(i) + "s").add(i);

            map.putIfAbsent(t.charAt(i) + "t" , new ArrayList<>());
            map.get(t.charAt(i)+ "t").add(i);
        }
            

        for(String key : map.keySet()){
            
            if(key.endsWith("s")){
                int i = 0;
                char c = key.charAt(0);

                while(map.containsKey(c + "s") && i < map.get(c + "s").size()){
                    cost += Math.abs(map.get(c + "s").get(i) - map.get(c + "t").get(i));
                    i++;
                }
            }

        }

        return cost;
    }
}