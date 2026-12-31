class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<>();

        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }

        int[] arr = new int[set.size()];

        int index = 0;
        
        for(int num : set){
            if(!set.contains(num - 1)){
                while(set.contains(num++)){
                    arr[index]++;
                }
            }
            index++;
        }
        int max = 0;
        for(int i = 0; i < index; i++){
            max = Math.max(max, arr[i]);
        }
        return max;
    }
}
