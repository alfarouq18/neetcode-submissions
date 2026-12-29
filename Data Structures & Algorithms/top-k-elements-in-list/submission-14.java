class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> minheap = new PriorityQueue<>((a, b) -> Integer.compare(a.getValue(), b.getValue()));

        for(Map.Entry<Integer, Integer> entry : freq.entrySet()){
            minheap.offer(entry);
            if(minheap.size() > k){
                minheap.poll();
            }
        }

        int[] res = new int[k];

        int size = minheap.size();
        for(int i = 0; i < size; i++){
            res[i] = minheap.poll().getKey();
        }
        return res;
    }
}
