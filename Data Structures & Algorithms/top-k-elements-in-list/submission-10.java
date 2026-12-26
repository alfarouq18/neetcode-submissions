class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        ArrayList<Integer>[] indexes = new ArrayList[nums.length + 1];

        int[] res = new int[k];

        HashMap<Integer, Integer> freq = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
        }

        for(int i = 0; i < indexes.length; i++){
            indexes[i] = new ArrayList<>();
        }

        for(Map.Entry<Integer, Integer> entry : freq.entrySet()){
            indexes[entry.getValue()].add(entry.getKey());
        }

        int index = 0;
        for(int i = indexes.length - 1; i >= 0; i--){
            if(indexes[i].size() > 0){
                for(int j = 0; j < indexes[i].size(); j++){
                    if(index == res.length){
                        break;
                    }
                    res[index] = indexes[i].get(j);
                    index++;
                }
            }
        }
        return res;
    }
}
