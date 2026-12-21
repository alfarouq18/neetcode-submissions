class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        
        for(int i = 0; i < strs.length; i++){
            int[] count = new int[26];
            for(int j = 0; j < strs[i].length(); j++){
                count[strs[i].charAt(j) - 'a']++;
            }

            String c = Arrays.toString(count);

            if(map.get(c) != null){
                map.get(c).add(strs[i]);
            }else{
                map.put(c, new ArrayList<>());
                map.get(c).add(strs[i]);
            }
        }
        List<List<String>> res = new ArrayList<>();
        for(Map.Entry<String, List<String>> entry : map.entrySet()){
            res.add(entry.getValue());
        }
        return res;
    }
}
