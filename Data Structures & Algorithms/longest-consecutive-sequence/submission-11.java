class Solution {
    public int longestConsecutive(int[] nums) {
        int res = 0;
        int count = 0;
        Set<Integer> newSet = new HashSet<>();
        for(int num : nums){
            newSet.add(num);
        }
        for(int i = 0; i < nums.length; i++){
            count = 0;
            if(!newSet.contains(nums[i] - 1)){
                while(newSet.contains(nums[i] + count)){
                    count++;
                }
            }
            res = Math.max(res, count);
        }
        return res;
    }
}