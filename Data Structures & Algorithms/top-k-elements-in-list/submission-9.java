class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] res = new int[k];

        HashMap<Integer, Integer> freq = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> queue = new PriorityQueue<>((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        int index = 0;
        for(Map.Entry<Integer, Integer> entry : freq.entrySet()){
            queue.offer(entry);
        }

        for(int i = 0; i < res.length; i++){
            res[i] = queue.poll().getKey();
        }

        return res;
    }
}
