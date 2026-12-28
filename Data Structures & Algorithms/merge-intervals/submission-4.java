class Solution {
    public int[][] merge(int[][] intervals) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> {
        if(a[0] == b[0]){
            return Integer.compare(a[1], b[1]);
        }else{
            return Integer.compare(a[0], b[0]);
        }
    });

        for(int i = 0; i < intervals.length; i++){
            minHeap.offer(intervals[i]);
        }

        ArrayList<int[]> list = new ArrayList<>();
        while(minHeap.size() > 1){
            int[] arr = minHeap.poll();
            int[] arr2 = minHeap.poll();

            if(arr[1] >= arr2[0]){
                int[] mergedArr = new int[2];
                mergedArr[0] = Math.min(arr[0], arr2[0]);
                mergedArr[1] = Math.max(arr[1], arr2[1]);
                minHeap.offer(mergedArr);
            }else{
                list.add(arr);
                minHeap.offer(arr2);
            }
        }

        list.add(minHeap.poll());

        int[][] res = new int[list.size()][2];

        int index = 0;
        for(int i = 0; i < list.size(); i++){
            res[index] = list.get(i);
            index++;
        }

        return res;
    }
}
