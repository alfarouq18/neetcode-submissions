class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        int res = 0;
        int max = 0;
        int l = 0;
        for(int r = 0; r < s.length(); r++){
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0) + 1);
            max = Math.max(max, map.get(s.charAt(r)));
            if(r - l + 1 - max <= k ){
                res = Math.max(r - l + 1, res);
            }else{
                while(r - l + 1 - max > k){
                    max = Math.max(max, map.get(s.charAt(l)));
                    if(r - l + 1 - max <= k){
                        break;
                    }
                    map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                    l++;
                }
            }
        }
        return res;
        
    }
}
