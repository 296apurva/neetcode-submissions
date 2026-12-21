class Solution {
    public int[] twoSum(int[] nums, int target) {
        int num2 = 0;
        for(int i = 0; i < nums.length; i++) {
            num2 = target - nums[i];
            for(int j = i+1; j < nums.length; j++) {
                if(nums[j] == num2){
                    return new int[] {i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }
}
