class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<>();

        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }

        int max = 0;
        int length = 0;
        
        for(int num : set){
            if(!set.contains(num - 1)){
                while(set.contains(num++)){
                    length++;
                }
                max = Math.max(length, max);
            }
            length = 0;
        }
        return max;
    }
}
