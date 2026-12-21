class Solution {
    public int[] productExceptSelf(int[] nums) {
        int lPref = 1;
        int[] leftPrefixes = new int[nums.length];

        for(int i = 0; i < nums.length; i++){
            leftPrefixes[i] = lPref;
            lPref *= nums[i];
        }

        int rPref = 1;
        int[] rightPrefixes = new int[nums.length];

        for(int i = nums.length - 1; i >= 0; i--){
            rightPrefixes[i] = rPref;
            rPref *= nums[i];
        }

        int[] res = new int[nums.length];

        for(int i = 0; i < res.length; i++){
            res[i] = leftPrefixes[i] * rightPrefixes[i];
        }

        return res;

    }
}  
